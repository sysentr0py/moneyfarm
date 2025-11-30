package com.moneyfarm.sections.portfolio;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.legacy.PortfolioIdToGoalId;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.account.AllowanceEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.AllowanceRepository;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.ds.composables.BottomSheetStyle;
import com.moneyfarm.sections.portfolio.composables.SippFADInfoContentKt;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import com.salesforce.marketingcloud.push.g;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$fetchPortfolio$1", f = "PortfolioDetailViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {523, 525, 526, 529, 535, 545, 550, 565}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "$i$a$-also-PortfolioDetailViewModel$fetchPortfolio$1$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "$i$a$-also-PortfolioDetailViewModel$fetchPortfolio$1$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "$i$a$-also-PortfolioDetailViewModel$fetchPortfolio$1$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", g.h, "beneficiaryId", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "$i$a$-also-PortfolioDetailViewModel$fetchPortfolio$1$1$1", "$i$a$-let-PortfolioDetailViewModel$fetchPortfolio$1$1$1$3", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "$i$a$-also-PortfolioDetailViewModel$fetchPortfolio$1$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "$i$a$-also-PortfolioDetailViewModel$fetchPortfolio$1$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2413", "portfolioDefinition", "modelPortfolioId", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioDetailViewModel$fetchPortfolio$1$1", "$i$a$-also-PortfolioDetailViewModel$fetchPortfolio$1$1$2", "$i$a$-let-PortfolioDetailViewModel$fetchPortfolio$1$1$2$1"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$1", "L$2", "L$4", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$fetchPortfolio$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* compiled from: PortfolioDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioTypeEntity.values().length];
            try {
                iArr[PortfolioTypeEntity.ISA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioTypeEntity.JISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$fetchPortfolio$1(PortfolioDetailViewModel portfolioDetailViewModel, Continuation<? super PortfolioDetailViewModel$fetchPortfolio$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$fetchPortfolio$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$fetchPortfolio$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0275, code lost:
    
        r5 = r11.mAccount;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0158: MOVE (r3 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:181:0x0158 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x015c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:179:0x015c */
    /* JADX WARN: Removed duplicated region for block: B:102:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02cc A[Catch: all -> 0x04bc, RaiseCancellationException -> 0x04c5, TryCatch #6 {RaiseCancellationException -> 0x04c5, all -> 0x04bc, blocks: (B:8:0x002b, B:15:0x04a0, B:95:0x02bd, B:97:0x02c3, B:100:0x0338, B:103:0x02cc, B:105:0x02d0, B:106:0x02da, B:107:0x02df, B:111:0x0316, B:113:0x031c, B:114:0x0329, B:116:0x032d, B:117:0x04b6, B:118:0x04bb, B:123:0x0241, B:125:0x0252, B:127:0x0258, B:134:0x0275, B:136:0x027b, B:138:0x0281, B:142:0x02e0, B:146:0x0262, B:156:0x01fc, B:164:0x01c2, B:174:0x0196), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x031c A[Catch: all -> 0x04bc, RaiseCancellationException -> 0x04c5, TryCatch #6 {RaiseCancellationException -> 0x04c5, all -> 0x04bc, blocks: (B:8:0x002b, B:15:0x04a0, B:95:0x02bd, B:97:0x02c3, B:100:0x0338, B:103:0x02cc, B:105:0x02d0, B:106:0x02da, B:107:0x02df, B:111:0x0316, B:113:0x031c, B:114:0x0329, B:116:0x032d, B:117:0x04b6, B:118:0x04bb, B:123:0x0241, B:125:0x0252, B:127:0x0258, B:134:0x0275, B:136:0x027b, B:138:0x0281, B:142:0x02e0, B:146:0x0262, B:156:0x01fc, B:164:0x01c2, B:174:0x0196), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0329 A[Catch: all -> 0x04bc, RaiseCancellationException -> 0x04c5, TryCatch #6 {RaiseCancellationException -> 0x04c5, all -> 0x04bc, blocks: (B:8:0x002b, B:15:0x04a0, B:95:0x02bd, B:97:0x02c3, B:100:0x0338, B:103:0x02cc, B:105:0x02d0, B:106:0x02da, B:107:0x02df, B:111:0x0316, B:113:0x031c, B:114:0x0329, B:116:0x032d, B:117:0x04b6, B:118:0x04bb, B:123:0x0241, B:125:0x0252, B:127:0x0258, B:134:0x0275, B:136:0x027b, B:138:0x0281, B:142:0x02e0, B:146:0x0262, B:156:0x01fc, B:164:0x01c2, B:174:0x0196), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x047f A[Catch: all -> 0x0157, RaiseCancellationException -> 0x015b, TryCatch #7 {RaiseCancellationException -> 0x015b, all -> 0x0157, blocks: (B:10:0x0479, B:12:0x047f, B:26:0x0489, B:28:0x048d, B:29:0x049a, B:30:0x049f, B:35:0x03e8, B:37:0x03ee, B:39:0x03f4, B:40:0x03fa, B:42:0x03fe, B:44:0x0408, B:45:0x0428, B:47:0x042f, B:49:0x0436, B:51:0x043c, B:66:0x0084, B:68:0x0370, B:70:0x0376, B:71:0x0382, B:73:0x0388, B:78:0x03a6, B:80:0x03aa, B:81:0x03b4, B:88:0x03af, B:90:0x04b0, B:91:0x04b5, B:93:0x00b4, B:109:0x00dd, B:154:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e0 A[Catch: all -> 0x04bc, RaiseCancellationException -> 0x04c5, TryCatch #6 {RaiseCancellationException -> 0x04c5, all -> 0x04bc, blocks: (B:8:0x002b, B:15:0x04a0, B:95:0x02bd, B:97:0x02c3, B:100:0x0338, B:103:0x02cc, B:105:0x02d0, B:106:0x02da, B:107:0x02df, B:111:0x0316, B:113:0x031c, B:114:0x0329, B:116:0x032d, B:117:0x04b6, B:118:0x04bb, B:123:0x0241, B:125:0x0252, B:127:0x0258, B:134:0x0275, B:136:0x027b, B:138:0x0281, B:142:0x02e0, B:146:0x0262, B:156:0x01fc, B:164:0x01c2, B:174:0x0196), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0262 A[Catch: all -> 0x04bc, RaiseCancellationException -> 0x04c5, TryCatch #6 {RaiseCancellationException -> 0x04c5, all -> 0x04bc, blocks: (B:8:0x002b, B:15:0x04a0, B:95:0x02bd, B:97:0x02c3, B:100:0x0338, B:103:0x02cc, B:105:0x02d0, B:106:0x02da, B:107:0x02df, B:111:0x0316, B:113:0x031c, B:114:0x0329, B:116:0x032d, B:117:0x04b6, B:118:0x04bb, B:123:0x0241, B:125:0x0252, B:127:0x0258, B:134:0x0275, B:136:0x027b, B:138:0x0281, B:142:0x02e0, B:146:0x0262, B:156:0x01fc, B:164:0x01c2, B:174:0x0196), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0489 A[Catch: all -> 0x0157, RaiseCancellationException -> 0x015b, TryCatch #7 {RaiseCancellationException -> 0x015b, all -> 0x0157, blocks: (B:10:0x0479, B:12:0x047f, B:26:0x0489, B:28:0x048d, B:29:0x049a, B:30:0x049f, B:35:0x03e8, B:37:0x03ee, B:39:0x03f4, B:40:0x03fa, B:42:0x03fe, B:44:0x0408, B:45:0x0428, B:47:0x042f, B:49:0x0436, B:51:0x043c, B:66:0x0084, B:68:0x0370, B:70:0x0376, B:71:0x0382, B:73:0x0388, B:78:0x03a6, B:80:0x03aa, B:81:0x03b4, B:88:0x03af, B:90:0x04b0, B:91:0x04b5, B:93:0x00b4, B:109:0x00dd, B:154:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03fe A[Catch: all -> 0x0157, RaiseCancellationException -> 0x015b, TryCatch #7 {RaiseCancellationException -> 0x015b, all -> 0x0157, blocks: (B:10:0x0479, B:12:0x047f, B:26:0x0489, B:28:0x048d, B:29:0x049a, B:30:0x049f, B:35:0x03e8, B:37:0x03ee, B:39:0x03f4, B:40:0x03fa, B:42:0x03fe, B:44:0x0408, B:45:0x0428, B:47:0x042f, B:49:0x0436, B:51:0x043c, B:66:0x0084, B:68:0x0370, B:70:0x0376, B:71:0x0382, B:73:0x0388, B:78:0x03a6, B:80:0x03aa, B:81:0x03b4, B:88:0x03af, B:90:0x04b0, B:91:0x04b5, B:93:0x00b4, B:109:0x00dd, B:154:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x042f A[Catch: all -> 0x0157, RaiseCancellationException -> 0x015b, TryCatch #7 {RaiseCancellationException -> 0x015b, all -> 0x0157, blocks: (B:10:0x0479, B:12:0x047f, B:26:0x0489, B:28:0x048d, B:29:0x049a, B:30:0x049f, B:35:0x03e8, B:37:0x03ee, B:39:0x03f4, B:40:0x03fa, B:42:0x03fe, B:44:0x0408, B:45:0x0428, B:47:0x042f, B:49:0x0436, B:51:0x043c, B:66:0x0084, B:68:0x0370, B:70:0x0376, B:71:0x0382, B:73:0x0388, B:78:0x03a6, B:80:0x03aa, B:81:0x03b4, B:88:0x03af, B:90:0x04b0, B:91:0x04b5, B:93:0x00b4, B:109:0x00dd, B:154:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0376 A[Catch: all -> 0x0157, RaiseCancellationException -> 0x015b, TryCatch #7 {RaiseCancellationException -> 0x015b, all -> 0x0157, blocks: (B:10:0x0479, B:12:0x047f, B:26:0x0489, B:28:0x048d, B:29:0x049a, B:30:0x049f, B:35:0x03e8, B:37:0x03ee, B:39:0x03f4, B:40:0x03fa, B:42:0x03fe, B:44:0x0408, B:45:0x0428, B:47:0x042f, B:49:0x0436, B:51:0x043c, B:66:0x0084, B:68:0x0370, B:70:0x0376, B:71:0x0382, B:73:0x0388, B:78:0x03a6, B:80:0x03aa, B:81:0x03b4, B:88:0x03af, B:90:0x04b0, B:91:0x04b5, B:93:0x00b4, B:109:0x00dd, B:154:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03af A[Catch: all -> 0x0157, RaiseCancellationException -> 0x015b, TryCatch #7 {RaiseCancellationException -> 0x015b, all -> 0x0157, blocks: (B:10:0x0479, B:12:0x047f, B:26:0x0489, B:28:0x048d, B:29:0x049a, B:30:0x049f, B:35:0x03e8, B:37:0x03ee, B:39:0x03f4, B:40:0x03fa, B:42:0x03fe, B:44:0x0408, B:45:0x0428, B:47:0x042f, B:49:0x0436, B:51:0x043c, B:66:0x0084, B:68:0x0370, B:70:0x0376, B:71:0x0382, B:73:0x0388, B:78:0x03a6, B:80:0x03aa, B:81:0x03b4, B:88:0x03af, B:90:0x04b0, B:91:0x04b5, B:93:0x00b4, B:109:0x00dd, B:154:0x0146), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c3 A[Catch: all -> 0x04bc, RaiseCancellationException -> 0x04c5, TryCatch #6 {RaiseCancellationException -> 0x04c5, all -> 0x04bc, blocks: (B:8:0x002b, B:15:0x04a0, B:95:0x02bd, B:97:0x02c3, B:100:0x0338, B:103:0x02cc, B:105:0x02d0, B:106:0x02da, B:107:0x02df, B:111:0x0316, B:113:0x031c, B:114:0x0329, B:116:0x032d, B:117:0x04b6, B:118:0x04bb, B:123:0x0241, B:125:0x0252, B:127:0x0258, B:134:0x0275, B:136:0x027b, B:138:0x0281, B:142:0x02e0, B:146:0x0262, B:156:0x01fc, B:164:0x01c2, B:174:0x0196), top: B:2:0x000a }] */
    /* JADX WARN: Type inference failed for: r10v7, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64, types: [com.moneyfarm.domain.entities.portfolio.PortfolioEntity] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r8v5, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v6, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        DefaultRaise defaultRaise4;
        Either left;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        DefaultRaise defaultRaise5;
        UserDataSource userDataSource;
        String str;
        Object portfolioDetail;
        PortfolioDetailViewModel portfolioDetailViewModel;
        int i;
        int i2;
        int i3;
        DefaultRaise defaultRaise6;
        DefaultRaise defaultRaise7;
        int i4;
        UserDataSource userDataSource2;
        Object user;
        int i5;
        int i6;
        Object obj2;
        PortfolioDefinition portfolioDefinition;
        PortfolioDetailViewModel portfolioDetailViewModel2;
        Raise raise;
        UserDataSource userDataSource3;
        Object account;
        Object obj3;
        PortfolioDetailViewModel portfolioDetailViewModel3;
        Raise raise2;
        AccountEntity accountEntity;
        int i7;
        AllowanceRepository allowanceRepository;
        Object allowanceISA;
        int i8;
        PortfolioDetailViewModel portfolioDetailViewModel4;
        Object obj4;
        Raise raise3;
        PortfolioDetailViewModel portfolioDetailViewModel5;
        PortfolioDefinition portfolioDefinition2;
        AccountEntity accountEntity2;
        String beneficiaryId;
        AllowanceRepository allowanceRepository2;
        Object allowanceJISA;
        PortfolioDetailViewModel portfolioDetailViewModel6;
        AllowanceEntity allowanceEntity;
        AccountProductEntity product;
        Either either;
        Datamanager datamanager;
        Object portfolioIdToGoalId;
        PortfolioDefinition portfolioDefinition3;
        DefaultRaise defaultRaise8;
        int i9;
        int i10;
        final PortfolioDetailViewModel portfolioDetailViewModel7;
        Either either2;
        ApiResult apiResult;
        String str2;
        String str3;
        ModelPortfolioEntity modelPortfolioEntity;
        Object checkDisinvestmentRequests;
        int i11;
        Object obj5;
        Raise raise4;
        Object obj6;
        String str4;
        AccountEntity accountEntity3;
        PortfolioDefinition portfolioDefinition4;
        ?? r5;
        String modelPortfolioId;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        Datamanager datamanager2;
        Object modelPortfolio;
        PortfolioDetailViewModel portfolioDetailViewModel8;
        PreferencesManager preferencesManager;
        PreferencesManager preferencesManager2;
        AccountProductEntity product2;
        Either either3;
        ModelPortfolioEntity modelPortfolioEntity2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
            } catch (RaiseCancellationException e) {
                e = e;
                defaultRaise4 = defaultRaise3;
            } catch (Throwable th) {
                th = th;
                defaultRaise2 = defaultRaise;
            }
        } catch (RaiseCancellationException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                PortfolioDetailViewModel portfolioDetailViewModel9 = this.this$0;
                defaultRaise5 = new DefaultRaise(false);
                DefaultRaise defaultRaise9 = defaultRaise5;
                userDataSource = portfolioDetailViewModel9.userDataSource;
                str = portfolioDetailViewModel9.portfolioId;
                this.L$0 = portfolioDetailViewModel9;
                this.L$1 = defaultRaise5;
                this.L$2 = defaultRaise9;
                this.L$3 = defaultRaise9;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                portfolioDetail = userDataSource.getPortfolioDetail(str, this);
                if (portfolioDetail == coroutine_suspended) {
                    return coroutine_suspended;
                }
                portfolioDetailViewModel = portfolioDetailViewModel9;
                i = 0;
                i2 = 0;
                i3 = 0;
                defaultRaise6 = defaultRaise9;
                defaultRaise7 = defaultRaise6;
                i4 = 0;
                Object bind = defaultRaise6.bind((Either<? extends Error, ? extends Object>) portfolioDetail);
                PortfolioDefinition portfolioDefinition5 = (PortfolioDefinition) bind;
                portfolioDetailViewModel.mPortfolio = portfolioDefinition5;
                userDataSource2 = portfolioDetailViewModel.userDataSource;
                this.L$0 = portfolioDetailViewModel;
                this.L$1 = defaultRaise5;
                this.L$2 = defaultRaise7;
                this.L$3 = bind;
                this.L$4 = portfolioDefinition5;
                this.L$5 = defaultRaise7;
                this.L$6 = portfolioDetailViewModel;
                this.I$0 = i3;
                this.I$1 = i4;
                this.I$2 = i2;
                this.I$3 = i;
                this.I$4 = 0;
                this.label = 2;
                user = userDataSource2.getUser(this);
                if (user != coroutine_suspended) {
                    return coroutine_suspended;
                }
                i5 = i;
                i6 = 0;
                obj2 = bind;
                portfolioDefinition = portfolioDefinition5;
                portfolioDetailViewModel2 = portfolioDetailViewModel;
                raise = defaultRaise7;
                portfolioDetailViewModel2.mUser = (UserEntity) defaultRaise7.bind((Either) user);
                userDataSource3 = portfolioDetailViewModel.userDataSource;
                String id = portfolioDefinition.getAccount().getId();
                this.L$0 = portfolioDetailViewModel;
                this.L$1 = defaultRaise5;
                this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                this.L$3 = obj2;
                this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                this.L$5 = raise;
                this.L$6 = portfolioDetailViewModel;
                this.I$0 = i3;
                this.I$1 = i4;
                this.I$2 = i2;
                this.I$3 = i5;
                this.I$4 = i6;
                this.label = 3;
                account = userDataSource3.getAccount(id, this);
                if (account != coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj3 = obj2;
                portfolioDetailViewModel3 = portfolioDetailViewModel;
                raise2 = raise;
                portfolioDetailViewModel3.mAccount = (AccountEntity) raise2.bind((Either) account);
                accountEntity = portfolioDetailViewModel.mAccount;
                PortfolioTypeEntity investmentType = (accountEntity != null || (product = accountEntity.getProduct()) == null) ? null : product.getInvestmentType();
                i7 = investmentType != null ? -1 : WhenMappings.$EnumSwitchMapping$0[investmentType.ordinal()];
                if (i7 != 1) {
                    allowanceRepository = portfolioDetailViewModel.allowanceRepository;
                    this.L$0 = portfolioDetailViewModel;
                    this.L$1 = defaultRaise5;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                    this.L$3 = obj3;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                    this.L$5 = portfolioDetailViewModel;
                    this.L$6 = null;
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.I$2 = i2;
                    this.I$3 = i5;
                    this.I$4 = i6;
                    this.label = 4;
                    allowanceISA = allowanceRepository.getAllowanceISA(this);
                    if (allowanceISA != coroutine_suspended) {
                        i8 = i3;
                        portfolioDetailViewModel4 = portfolioDetailViewModel;
                        obj4 = obj3;
                        raise3 = raise;
                        portfolioDetailViewModel5 = portfolioDetailViewModel4;
                        portfolioDefinition2 = portfolioDefinition;
                        either = (Either) allowanceISA;
                        if (!(either instanceof Either.Right)) {
                            allowanceEntity = (AllowanceEntity) ((Either.Right) either).getValue();
                            portfolioDefinition = portfolioDefinition2;
                            portfolioDetailViewModel = portfolioDetailViewModel4;
                            portfolioDetailViewModel6 = portfolioDetailViewModel5;
                            raise = raise3;
                            portfolioDetailViewModel.mAllowance = allowanceEntity;
                            datamanager = portfolioDetailViewModel6.dataManager;
                            this.L$0 = portfolioDetailViewModel6;
                            this.L$1 = defaultRaise5;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                            this.L$3 = obj4;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                            this.L$5 = portfolioDetailViewModel6;
                            this.L$6 = null;
                            this.I$0 = i8;
                            this.I$1 = i4;
                            this.I$2 = i2;
                            this.I$3 = i5;
                            this.I$4 = i6;
                            this.label = 6;
                            portfolioIdToGoalId = datamanager.portfolioIdToGoalId(this);
                            if (portfolioIdToGoalId != coroutine_suspended) {
                            }
                        } else {
                            if (!(either instanceof Either.Left)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            portfolioDefinition = portfolioDefinition2;
                            allowanceEntity = null;
                            portfolioDetailViewModel = portfolioDetailViewModel4;
                            portfolioDetailViewModel6 = portfolioDetailViewModel5;
                            raise = raise3;
                            portfolioDetailViewModel.mAllowance = allowanceEntity;
                            datamanager = portfolioDetailViewModel6.dataManager;
                            this.L$0 = portfolioDetailViewModel6;
                            this.L$1 = defaultRaise5;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                            this.L$3 = obj4;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                            this.L$5 = portfolioDetailViewModel6;
                            this.L$6 = null;
                            this.I$0 = i8;
                            this.I$1 = i4;
                            this.I$2 = i2;
                            this.I$3 = i5;
                            this.I$4 = i6;
                            this.label = 6;
                            portfolioIdToGoalId = datamanager.portfolioIdToGoalId(this);
                            if (portfolioIdToGoalId != coroutine_suspended) {
                            }
                        }
                    }
                } else if (i7 != 2 || accountEntity2 == null || (beneficiaryId = accountEntity2.getBeneficiaryId()) == null) {
                    i8 = i3;
                    portfolioDetailViewModel6 = portfolioDetailViewModel;
                    obj4 = obj3;
                    allowanceEntity = null;
                    portfolioDetailViewModel.mAllowance = allowanceEntity;
                    datamanager = portfolioDetailViewModel6.dataManager;
                    this.L$0 = portfolioDetailViewModel6;
                    this.L$1 = defaultRaise5;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                    this.L$3 = obj4;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                    this.L$5 = portfolioDetailViewModel6;
                    this.L$6 = null;
                    this.I$0 = i8;
                    this.I$1 = i4;
                    this.I$2 = i2;
                    this.I$3 = i5;
                    this.I$4 = i6;
                    this.label = 6;
                    portfolioIdToGoalId = datamanager.portfolioIdToGoalId(this);
                    if (portfolioIdToGoalId != coroutine_suspended) {
                    }
                } else {
                    allowanceRepository2 = portfolioDetailViewModel.allowanceRepository;
                    this.L$0 = portfolioDetailViewModel;
                    this.L$1 = defaultRaise5;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                    this.L$3 = obj3;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                    this.L$5 = portfolioDetailViewModel;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(beneficiaryId);
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.I$2 = i2;
                    this.I$3 = i5;
                    this.I$4 = i6;
                    this.I$5 = 0;
                    this.label = 5;
                    allowanceJISA = allowanceRepository2.getAllowanceJISA(beneficiaryId, this);
                    if (allowanceJISA != coroutine_suspended) {
                        i8 = i3;
                        portfolioDetailViewModel4 = portfolioDetailViewModel;
                        obj4 = obj3;
                        raise3 = raise;
                        portfolioDetailViewModel5 = portfolioDetailViewModel4;
                        portfolioDefinition2 = portfolioDefinition;
                        either2 = (Either) allowanceJISA;
                        if (!(either2 instanceof Either.Right)) {
                            allowanceEntity = (AllowanceEntity) ((Either.Right) either2).getValue();
                        } else {
                            if (!(either2 instanceof Either.Left)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            allowanceEntity = null;
                        }
                        portfolioDefinition = portfolioDefinition2;
                        portfolioDetailViewModel = portfolioDetailViewModel4;
                        portfolioDetailViewModel6 = portfolioDetailViewModel5;
                        raise = raise3;
                        portfolioDetailViewModel.mAllowance = allowanceEntity;
                        datamanager = portfolioDetailViewModel6.dataManager;
                        this.L$0 = portfolioDetailViewModel6;
                        this.L$1 = defaultRaise5;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                        this.L$3 = obj4;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                        this.L$5 = portfolioDetailViewModel6;
                        this.L$6 = null;
                        this.I$0 = i8;
                        this.I$1 = i4;
                        this.I$2 = i2;
                        this.I$3 = i5;
                        this.I$4 = i6;
                        this.label = 6;
                        portfolioIdToGoalId = datamanager.portfolioIdToGoalId(this);
                        if (portfolioIdToGoalId != coroutine_suspended) {
                            portfolioDefinition3 = portfolioDefinition;
                            defaultRaise8 = defaultRaise5;
                            i9 = i6;
                            i10 = i5;
                            portfolioDetailViewModel7 = portfolioDetailViewModel6;
                            apiResult = (ApiResult) portfolioIdToGoalId;
                            if (!(apiResult instanceof ApiResult.Success)) {
                                Iterator it = ((Iterable) ((ApiResult.Success) apiResult).getValue()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj6 = it.next();
                                        String externalId = ((PortfolioIdToGoalId) obj6).getExternalId();
                                        Iterator it2 = it;
                                        str4 = portfolioDetailViewModel7.portfolioId;
                                        if (!Intrinsics.areEqual(externalId, str4)) {
                                            it = it2;
                                        }
                                    } else {
                                        obj6 = null;
                                    }
                                }
                                PortfolioIdToGoalId portfolioIdToGoalId2 = (PortfolioIdToGoalId) obj6;
                                if (portfolioIdToGoalId2 != null) {
                                    str2 = portfolioIdToGoalId2.getGoalId();
                                    portfolioDetailViewModel6.mLegacyId = str2;
                                    str3 = portfolioDetailViewModel7.portfolioId;
                                    this.L$0 = portfolioDetailViewModel7;
                                    this.L$1 = defaultRaise8;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                                    this.L$3 = obj4;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                                    modelPortfolioEntity = null;
                                    this.L$5 = null;
                                    this.I$0 = i8;
                                    this.I$1 = i4;
                                    this.I$2 = i2;
                                    this.I$3 = i10;
                                    this.I$4 = i9;
                                    this.label = 7;
                                    checkDisinvestmentRequests = portfolioDetailViewModel7.checkDisinvestmentRequests(str3, this);
                                    if (checkDisinvestmentRequests != coroutine_suspended) {
                                        i11 = i10;
                                        obj5 = obj4;
                                        raise4 = raise;
                                        accountEntity3 = portfolioDetailViewModel7.mAccount;
                                        if (((accountEntity3 != null || (product2 = accountEntity3.getProduct()) == null) ? modelPortfolioEntity : DomainmodelExtensionsKt.toProductEntity(product2)) == ProductEntity.SIPPDiscretionaryV2FAD) {
                                            preferencesManager = portfolioDetailViewModel7.preferencesManager;
                                            if (!preferencesManager.getFADInfoShown()) {
                                                preferencesManager2 = portfolioDetailViewModel7.preferencesManager;
                                                preferencesManager2.setFADInfoShown();
                                                portfolioDetailViewModel7.showComposeBottomSheet(new ComposeBottomSheetCollector.UIContent(BottomSheetStyle.Modal, ComposableLambdaKt.composableLambdaInstance(206093037, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$fetchPortfolio$1$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj7, Object obj8) {
                                                        Unit invokeSuspend$lambda$13$lambda$8$lambda$7;
                                                        invokeSuspend$lambda$13$lambda$8$lambda$7 = PortfolioDetailViewModel$fetchPortfolio$1.invokeSuspend$lambda$13$lambda$8$lambda$7(PortfolioDetailViewModel.this, (Composer) obj7, ((Integer) obj8).intValue());
                                                        return invokeSuspend$lambda$13$lambda$8$lambda$7;
                                                    }
                                                })));
                                            }
                                        }
                                        portfolioDefinition4 = (PortfolioDefinition) obj5;
                                        r5 = !(portfolioDefinition4 instanceof PortfolioEntity) ? (PortfolioEntity) portfolioDefinition4 : modelPortfolioEntity;
                                        if (r5 != 0 && (modelPortfolioId = r5.getModelPortfolioId()) != null) {
                                            portfolioRecommendationRepository = portfolioDetailViewModel7.portfolioRecommendationRepository;
                                            datamanager2 = portfolioDetailViewModel7.dataManager;
                                            PlatformEntity platformEntity = datamanager2.getPlatformEntity();
                                            this.L$0 = defaultRaise8;
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(raise4);
                                            this.L$2 = obj5;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(portfolioDefinition4);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(modelPortfolioId);
                                            this.L$5 = portfolioDetailViewModel7;
                                            this.I$0 = i8;
                                            this.I$1 = i4;
                                            this.I$2 = i2;
                                            this.I$3 = i11;
                                            this.I$4 = 0;
                                            this.I$5 = 0;
                                            this.label = 8;
                                            modelPortfolio = portfolioRecommendationRepository.getModelPortfolio(modelPortfolioId, platformEntity, this);
                                            if (modelPortfolio != coroutine_suspended) {
                                                portfolioDetailViewModel8 = portfolioDetailViewModel7;
                                                either3 = (Either) modelPortfolio;
                                                if (!(either3 instanceof Either.Right)) {
                                                    modelPortfolioEntity2 = (ModelPortfolioEntity) ((Either.Right) either3).getValue();
                                                } else {
                                                    if (!(either3 instanceof Either.Left)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    modelPortfolioEntity2 = modelPortfolioEntity;
                                                }
                                                modelPortfolioEntity = modelPortfolioEntity2;
                                                portfolioDetailViewModel7 = portfolioDetailViewModel8;
                                            }
                                        }
                                        DefaultRaise defaultRaise10 = defaultRaise8;
                                        portfolioDetailViewModel7.mModelPortfolio = modelPortfolioEntity;
                                        defaultRaise10.complete();
                                        left = new Either.Right((PortfolioDefinition) obj5);
                                        PortfolioDetailViewModel portfolioDetailViewModel10 = this.this$0;
                                        if (!(left instanceof Either.Right)) {
                                            PortfolioDefinition portfolioDefinition6 = (PortfolioDefinition) ((Either.Right) left).getValue();
                                            mutableLiveData2 = portfolioDetailViewModel10.mPortfolioLiveData;
                                            mutableLiveData2.postValue(new LiveDataResult.Success(portfolioDefinition6));
                                        } else {
                                            if (!(left instanceof Either.Left)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) left).getValue();
                                            mutableLiveData = portfolioDetailViewModel10.mPortfolioLiveData;
                                            mutableLiveData.postValue(new LiveDataResult.Failure(mfErrorEntity));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            } else if (!(apiResult instanceof ApiResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            str2 = null;
                            portfolioDetailViewModel6.mLegacyId = str2;
                            str3 = portfolioDetailViewModel7.portfolioId;
                            this.L$0 = portfolioDetailViewModel7;
                            this.L$1 = defaultRaise8;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                            this.L$3 = obj4;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                            modelPortfolioEntity = null;
                            this.L$5 = null;
                            this.I$0 = i8;
                            this.I$1 = i4;
                            this.I$2 = i2;
                            this.I$3 = i10;
                            this.I$4 = i9;
                            this.label = 7;
                            checkDisinvestmentRequests = portfolioDetailViewModel7.checkDisinvestmentRequests(str3, this);
                            if (checkDisinvestmentRequests != coroutine_suspended) {
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                i = this.I$3;
                int i12 = this.I$2;
                int i13 = this.I$1;
                int i14 = this.I$0;
                ?? r8 = (Raise) this.L$3;
                ?? r9 = (Raise) this.L$2;
                DefaultRaise defaultRaise11 = (DefaultRaise) this.L$1;
                portfolioDetailViewModel = (PortfolioDetailViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i2 = i12;
                    defaultRaise5 = defaultRaise11;
                    i3 = i14;
                    defaultRaise7 = r9;
                    defaultRaise6 = r8;
                    i4 = i13;
                    portfolioDetail = obj;
                    Object bind2 = defaultRaise6.bind((Either<? extends Error, ? extends Object>) portfolioDetail);
                    PortfolioDefinition portfolioDefinition52 = (PortfolioDefinition) bind2;
                    portfolioDetailViewModel.mPortfolio = portfolioDefinition52;
                    userDataSource2 = portfolioDetailViewModel.userDataSource;
                    this.L$0 = portfolioDetailViewModel;
                    this.L$1 = defaultRaise5;
                    this.L$2 = defaultRaise7;
                    this.L$3 = bind2;
                    this.L$4 = portfolioDefinition52;
                    this.L$5 = defaultRaise7;
                    this.L$6 = portfolioDetailViewModel;
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.I$2 = i2;
                    this.I$3 = i;
                    this.I$4 = 0;
                    this.label = 2;
                    user = userDataSource2.getUser(this);
                    if (user != coroutine_suspended) {
                    }
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    defaultRaise4 = defaultRaise11;
                    defaultRaise4.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                    PortfolioDetailViewModel portfolioDetailViewModel102 = this.this$0;
                    if (!(left instanceof Either.Right)) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise2 = defaultRaise11;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 2:
                i6 = this.I$4;
                int i15 = this.I$3;
                int i16 = this.I$2;
                int i17 = this.I$1;
                int i18 = this.I$0;
                portfolioDetailViewModel2 = (PortfolioDetailViewModel) this.L$6;
                ?? r10 = (Raise) this.L$5;
                PortfolioDefinition portfolioDefinition7 = (PortfolioDefinition) this.L$4;
                Object obj7 = this.L$3;
                Raise raise5 = (Raise) this.L$2;
                DefaultRaise defaultRaise12 = (DefaultRaise) this.L$1;
                PortfolioDetailViewModel portfolioDetailViewModel11 = (PortfolioDetailViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj7;
                defaultRaise7 = r10;
                i3 = i18;
                i4 = i17;
                i2 = i16;
                i5 = i15;
                defaultRaise5 = defaultRaise12;
                portfolioDefinition = portfolioDefinition7;
                portfolioDetailViewModel = portfolioDetailViewModel11;
                raise = raise5;
                user = obj;
                portfolioDetailViewModel2.mUser = (UserEntity) defaultRaise7.bind((Either) user);
                userDataSource3 = portfolioDetailViewModel.userDataSource;
                String id2 = portfolioDefinition.getAccount().getId();
                this.L$0 = portfolioDetailViewModel;
                this.L$1 = defaultRaise5;
                this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                this.L$3 = obj2;
                this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                this.L$5 = raise;
                this.L$6 = portfolioDetailViewModel;
                this.I$0 = i3;
                this.I$1 = i4;
                this.I$2 = i2;
                this.I$3 = i5;
                this.I$4 = i6;
                this.label = 3;
                account = userDataSource3.getAccount(id2, this);
                if (account != coroutine_suspended) {
                }
                break;
            case 3:
                i6 = this.I$4;
                int i19 = this.I$3;
                int i20 = this.I$2;
                int i21 = this.I$1;
                i3 = this.I$0;
                PortfolioDetailViewModel portfolioDetailViewModel12 = (PortfolioDetailViewModel) this.L$6;
                raise2 = (Raise) this.L$5;
                PortfolioDefinition portfolioDefinition8 = (PortfolioDefinition) this.L$4;
                Object obj8 = this.L$3;
                raise = (Raise) this.L$2;
                DefaultRaise defaultRaise13 = (DefaultRaise) this.L$1;
                PortfolioDetailViewModel portfolioDetailViewModel13 = (PortfolioDetailViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    portfolioDefinition = portfolioDefinition8;
                    obj3 = obj8;
                    portfolioDetailViewModel3 = portfolioDetailViewModel12;
                    portfolioDetailViewModel = portfolioDetailViewModel13;
                    defaultRaise5 = defaultRaise13;
                    i5 = i19;
                    i2 = i20;
                    i4 = i21;
                    account = obj;
                    portfolioDetailViewModel3.mAccount = (AccountEntity) raise2.bind((Either) account);
                    accountEntity = portfolioDetailViewModel.mAccount;
                    if (accountEntity != null) {
                        break;
                    }
                    if (investmentType != null) {
                    }
                    if (i7 != 1) {
                    }
                    return coroutine_suspended;
                } catch (RaiseCancellationException e4) {
                    e = e4;
                    defaultRaise4 = defaultRaise13;
                    defaultRaise4.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                    PortfolioDetailViewModel portfolioDetailViewModel1022 = this.this$0;
                    if (!(left instanceof Either.Right)) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th = th4;
                    defaultRaise2 = defaultRaise13;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            case 4:
                i6 = this.I$4;
                int i22 = this.I$3;
                i2 = this.I$2;
                i4 = this.I$1;
                i8 = this.I$0;
                portfolioDetailViewModel4 = (PortfolioDetailViewModel) this.L$5;
                portfolioDefinition2 = (PortfolioDefinition) this.L$4;
                obj4 = this.L$3;
                raise3 = (Raise) this.L$2;
                DefaultRaise defaultRaise14 = (DefaultRaise) this.L$1;
                portfolioDetailViewModel5 = (PortfolioDetailViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                allowanceISA = obj;
                i5 = i22;
                defaultRaise5 = defaultRaise14;
                either = (Either) allowanceISA;
                if (!(either instanceof Either.Right)) {
                }
                break;
            case 5:
                i6 = this.I$4;
                int i23 = this.I$3;
                i2 = this.I$2;
                i4 = this.I$1;
                i8 = this.I$0;
                portfolioDetailViewModel4 = (PortfolioDetailViewModel) this.L$5;
                portfolioDefinition2 = (PortfolioDefinition) this.L$4;
                obj4 = this.L$3;
                raise3 = (Raise) this.L$2;
                DefaultRaise defaultRaise15 = (DefaultRaise) this.L$1;
                portfolioDetailViewModel5 = (PortfolioDetailViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                allowanceJISA = obj;
                i5 = i23;
                defaultRaise5 = defaultRaise15;
                either2 = (Either) allowanceJISA;
                if (!(either2 instanceof Either.Right)) {
                }
                portfolioDefinition = portfolioDefinition2;
                portfolioDetailViewModel = portfolioDetailViewModel4;
                portfolioDetailViewModel6 = portfolioDetailViewModel5;
                raise = raise3;
                portfolioDetailViewModel.mAllowance = allowanceEntity;
                datamanager = portfolioDetailViewModel6.dataManager;
                this.L$0 = portfolioDetailViewModel6;
                this.L$1 = defaultRaise5;
                this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                this.L$3 = obj4;
                this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                this.L$5 = portfolioDetailViewModel6;
                this.L$6 = null;
                this.I$0 = i8;
                this.I$1 = i4;
                this.I$2 = i2;
                this.I$3 = i5;
                this.I$4 = i6;
                this.label = 6;
                portfolioIdToGoalId = datamanager.portfolioIdToGoalId(this);
                if (portfolioIdToGoalId != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 6:
                int i24 = this.I$4;
                int i25 = this.I$3;
                i2 = this.I$2;
                i4 = this.I$1;
                i8 = this.I$0;
                portfolioDetailViewModel6 = (PortfolioDetailViewModel) this.L$5;
                portfolioDefinition3 = (PortfolioDefinition) this.L$4;
                obj4 = this.L$3;
                Raise raise6 = (Raise) this.L$2;
                defaultRaise8 = (DefaultRaise) this.L$1;
                PortfolioDetailViewModel portfolioDetailViewModel14 = (PortfolioDetailViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                i9 = i24;
                i10 = i25;
                portfolioIdToGoalId = obj;
                portfolioDetailViewModel7 = portfolioDetailViewModel14;
                raise = raise6;
                apiResult = (ApiResult) portfolioIdToGoalId;
                if (!(apiResult instanceof ApiResult.Success)) {
                }
                str2 = null;
                portfolioDetailViewModel6.mLegacyId = str2;
                str3 = portfolioDetailViewModel7.portfolioId;
                this.L$0 = portfolioDetailViewModel7;
                this.L$1 = defaultRaise8;
                this.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                this.L$3 = obj4;
                this.L$4 = SpillingKt.nullOutSpilledVariable(portfolioDefinition3);
                modelPortfolioEntity = null;
                this.L$5 = null;
                this.I$0 = i8;
                this.I$1 = i4;
                this.I$2 = i2;
                this.I$3 = i10;
                this.I$4 = i9;
                this.label = 7;
                checkDisinvestmentRequests = portfolioDetailViewModel7.checkDisinvestmentRequests(str3, this);
                if (checkDisinvestmentRequests != coroutine_suspended) {
                }
                break;
            case 7:
                int i26 = this.I$3;
                int i27 = this.I$2;
                int i28 = this.I$1;
                int i29 = this.I$0;
                Object obj9 = this.L$3;
                raise4 = (Raise) this.L$2;
                DefaultRaise defaultRaise16 = (DefaultRaise) this.L$1;
                PortfolioDetailViewModel portfolioDetailViewModel15 = (PortfolioDetailViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i11 = i26;
                    obj5 = obj9;
                    i8 = i29;
                    i4 = i28;
                    i2 = i27;
                    defaultRaise8 = defaultRaise16;
                    portfolioDetailViewModel7 = portfolioDetailViewModel15;
                    modelPortfolioEntity = null;
                    accountEntity3 = portfolioDetailViewModel7.mAccount;
                    if (accountEntity3 != null) {
                        break;
                    }
                    if (((accountEntity3 != null || (product2 = accountEntity3.getProduct()) == null) ? modelPortfolioEntity : DomainmodelExtensionsKt.toProductEntity(product2)) == ProductEntity.SIPPDiscretionaryV2FAD) {
                    }
                    portfolioDefinition4 = (PortfolioDefinition) obj5;
                    if (!(portfolioDefinition4 instanceof PortfolioEntity)) {
                    }
                    if (r5 != 0) {
                        portfolioRecommendationRepository = portfolioDetailViewModel7.portfolioRecommendationRepository;
                        datamanager2 = portfolioDetailViewModel7.dataManager;
                        PlatformEntity platformEntity2 = datamanager2.getPlatformEntity();
                        this.L$0 = defaultRaise8;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(raise4);
                        this.L$2 = obj5;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(portfolioDefinition4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(modelPortfolioId);
                        this.L$5 = portfolioDetailViewModel7;
                        this.I$0 = i8;
                        this.I$1 = i4;
                        this.I$2 = i2;
                        this.I$3 = i11;
                        this.I$4 = 0;
                        this.I$5 = 0;
                        this.label = 8;
                        modelPortfolio = portfolioRecommendationRepository.getModelPortfolio(modelPortfolioId, platformEntity2, this);
                        if (modelPortfolio != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    DefaultRaise defaultRaise102 = defaultRaise8;
                    portfolioDetailViewModel7.mModelPortfolio = modelPortfolioEntity;
                    defaultRaise102.complete();
                    left = new Either.Right((PortfolioDefinition) obj5);
                } catch (RaiseCancellationException e5) {
                    e = e5;
                    defaultRaise4 = defaultRaise16;
                    defaultRaise4.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                    PortfolioDetailViewModel portfolioDetailViewModel10222 = this.this$0;
                    if (!(left instanceof Either.Right)) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th5) {
                    th = th5;
                    defaultRaise2 = defaultRaise16;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                PortfolioDetailViewModel portfolioDetailViewModel102222 = this.this$0;
                if (!(left instanceof Either.Right)) {
                }
                return Unit.INSTANCE;
            case 8:
                portfolioDetailViewModel8 = (PortfolioDetailViewModel) this.L$5;
                obj5 = this.L$2;
                DefaultRaise defaultRaise17 = (DefaultRaise) this.L$0;
                ResultKt.throwOnFailure(obj);
                defaultRaise8 = defaultRaise17;
                modelPortfolioEntity = null;
                modelPortfolio = obj;
                either3 = (Either) modelPortfolio;
                if (!(either3 instanceof Either.Right)) {
                }
                modelPortfolioEntity = modelPortfolioEntity2;
                portfolioDetailViewModel7 = portfolioDetailViewModel8;
                DefaultRaise defaultRaise1022 = defaultRaise8;
                portfolioDetailViewModel7.mModelPortfolio = modelPortfolioEntity;
                defaultRaise1022.complete();
                left = new Either.Right((PortfolioDefinition) obj5);
                PortfolioDetailViewModel portfolioDetailViewModel1022222 = this.this$0;
                if (!(left instanceof Either.Right)) {
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$13$lambda$8$lambda$7(PortfolioDetailViewModel portfolioDetailViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C557@29399L24,557@29348L76:PortfolioDetailViewModel.kt#6p8zil");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(206093037, i, -1, "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel.fetchPortfolio.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioDetailViewModel.kt:557)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 486915813, "CC(remember):PortfolioDetailViewModel.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(portfolioDetailViewModel);
            PortfolioDetailViewModel$fetchPortfolio$1$1$1$5$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PortfolioDetailViewModel$fetchPortfolio$1$1$1$5$1$1(portfolioDetailViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SippFADInfoContentKt.SippFADInfoContent(null, true, (Function0) ((KFunction) rememberedValue), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
