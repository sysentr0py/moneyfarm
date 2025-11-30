package com.moneyfarm.sections.thematics.fragments.portfolioSelector;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioComponentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.thematics.ThematicUtilsKt;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.AdditionalInformationUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.MonthlyContributionsUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.PortfolioAdditionalInformation;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.UIPortfolio;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.SentryBaseEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioSelectorViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$fetchPortfolios$1", f = "PortfolioSelectorViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {93, 94, 98, b.l, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 125}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2412", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioSelectorViewModel$fetchPortfolios$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2412", SentryBaseEvent.JsonKeys.USER, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioSelectorViewModel$fetchPortfolios$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2412", SentryBaseEvent.JsonKeys.USER, "accounts", "threshold", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioSelectorViewModel$fetchPortfolios$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2412", SentryBaseEvent.JsonKeys.USER, "accounts", "threshold", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", OnfidoLauncher.KEY_RESULT, "portfolio", "account", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioSelectorViewModel$fetchPortfolios$1$1", "$i$f$map", "$i$f$mapTo", "$i$a$-map-PortfolioSelectorViewModel$fetchPortfolios$1$1$1", "eligible", "$i$a$-let-PortfolioSelectorViewModel$fetchPortfolios$1$1$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2412", SentryBaseEvent.JsonKeys.USER, "accounts", "threshold", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", OnfidoLauncher.KEY_RESULT, "portfolio", "account", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioSelectorViewModel$fetchPortfolios$1$1", "$i$f$map", "$i$f$mapTo", "$i$a$-map-PortfolioSelectorViewModel$fetchPortfolios$1$1$1", "eligible", "$i$a$-let-PortfolioSelectorViewModel$fetchPortfolios$1$1$1$1", "monthlyContributions", "isAboveThreshold", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u2412", SentryBaseEvent.JsonKeys.USER, "accounts", "threshold", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", OnfidoLauncher.KEY_RESULT, "portfolio", "account", NotificationCompat.CATEGORY_RECOMMENDATION, "modelPortfolioIdNotNull", "modelPortfolioId", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-PortfolioSelectorViewModel$fetchPortfolios$1$1", "$i$f$map", "$i$f$mapTo", "$i$a$-map-PortfolioSelectorViewModel$fetchPortfolios$1$1$1", "eligible", "$i$a$-let-PortfolioSelectorViewModel$fetchPortfolios$1$1$1$1", "monthlyContributions", "isAboveThreshold", "$i$a$-let-PortfolioSelectorViewModel$fetchPortfolios$1$1$1$1$1"}, s = {"L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$4", "L$5", "L$7", "I$0", "I$1", "I$2", "I$3", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "Z$0", "I$7", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "Z$0", "I$7", "D$0", "I$8", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$19", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "Z$0", "I$7", "D$0", "I$8", "I$9"})
/* loaded from: classes11.dex */
public final class PortfolioSelectorViewModel$fetchPortfolios$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ List<String> $satellites;
    final /* synthetic */ PortfolioConstraintAmountRange $thematicThreshold;
    double D$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    int I$9;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$19;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    final /* synthetic */ PortfolioSelectorViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioSelectorViewModel$fetchPortfolios$1(PortfolioSelectorViewModel portfolioSelectorViewModel, PortfolioConstraintAmountRange portfolioConstraintAmountRange, String str, List<String> list, Continuation<? super PortfolioSelectorViewModel$fetchPortfolios$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioSelectorViewModel;
        this.$thematicThreshold = portfolioConstraintAmountRange;
        this.$portfolioId = str;
        this.$satellites = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioSelectorViewModel$fetchPortfolios$1(this.this$0, this.$thematicThreshold, this.$portfolioId, this.$satellites, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioSelectorViewModel$fetchPortfolios$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x099c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x066c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0547 A[Catch: all -> 0x08dc, RaiseCancellationException -> 0x08e3, TryCatch #19 {RaiseCancellationException -> 0x08e3, all -> 0x08dc, blocks: (B:63:0x04e7, B:66:0x0511, B:69:0x0540, B:72:0x054b, B:140:0x0547, B:68:0x053c), top: B:62:0x04e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x052f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0788 A[Catch: all -> 0x0887, RaiseCancellationException -> 0x088c, TryCatch #21 {RaiseCancellationException -> 0x088c, all -> 0x0887, blocks: (B:11:0x0753, B:12:0x0782, B:14:0x0788, B:16:0x079e, B:21:0x07a8, B:22:0x07b6, B:24:0x07bc, B:26:0x07ca, B:27:0x07d8, B:30:0x07e0, B:34:0x07f1, B:35:0x0809, B:37:0x080f, B:41:0x0820, B:44:0x08bb, B:174:0x0877, B:175:0x087c, B:177:0x0881, B:178:0x0886), top: B:10:0x0753 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0376 A[Catch: all -> 0x097c, RaiseCancellationException -> 0x0985, TRY_LEAVE, TryCatch #29 {RaiseCancellationException -> 0x0985, all -> 0x097c, blocks: (B:241:0x036b, B:243:0x0376, B:248:0x0971, B:249:0x097b, B:259:0x0336, B:271:0x0308), top: B:270:0x0308 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0971 A[Catch: all -> 0x097c, RaiseCancellationException -> 0x0985, TRY_ENTER, TryCatch #29 {RaiseCancellationException -> 0x0985, all -> 0x097c, blocks: (B:241:0x036b, B:243:0x0376, B:248:0x0971, B:249:0x097b, B:259:0x0336, B:271:0x0308), top: B:270:0x0308 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x07bc A[Catch: all -> 0x0887, RaiseCancellationException -> 0x088c, LOOP:1: B:22:0x07b6->B:24:0x07bc, LOOP_END, TryCatch #21 {RaiseCancellationException -> 0x088c, all -> 0x0887, blocks: (B:11:0x0753, B:12:0x0782, B:14:0x0788, B:16:0x079e, B:21:0x07a8, B:22:0x07b6, B:24:0x07bc, B:26:0x07ca, B:27:0x07d8, B:30:0x07e0, B:34:0x07f1, B:35:0x0809, B:37:0x080f, B:41:0x0820, B:44:0x08bb, B:174:0x0877, B:175:0x087c, B:177:0x0881, B:178:0x0886), top: B:10:0x0753 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x07e0 A[Catch: all -> 0x0887, RaiseCancellationException -> 0x088c, TRY_ENTER, TryCatch #21 {RaiseCancellationException -> 0x088c, all -> 0x0887, blocks: (B:11:0x0753, B:12:0x0782, B:14:0x0788, B:16:0x079e, B:21:0x07a8, B:22:0x07b6, B:24:0x07bc, B:26:0x07ca, B:27:0x07d8, B:30:0x07e0, B:34:0x07f1, B:35:0x0809, B:37:0x080f, B:41:0x0820, B:44:0x08bb, B:174:0x0877, B:175:0x087c, B:177:0x0881, B:178:0x0886), top: B:10:0x0753 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x041a A[Catch: all -> 0x0957, RaiseCancellationException -> 0x095c, TryCatch #22 {RaiseCancellationException -> 0x095c, all -> 0x0957, blocks: (B:50:0x0414, B:52:0x041a, B:54:0x043e), top: B:49:0x0414 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x053c A[Catch: all -> 0x08dc, RaiseCancellationException -> 0x08e3, TRY_ENTER, TryCatch #19 {RaiseCancellationException -> 0x08e3, all -> 0x08dc, blocks: (B:63:0x04e7, B:66:0x0511, B:69:0x0540, B:72:0x054b, B:140:0x0547, B:68:0x053c), top: B:62:0x04e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x063a A[Catch: all -> 0x0664, RaiseCancellationException -> 0x0668, TRY_ENTER, TryCatch #32 {RaiseCancellationException -> 0x0668, all -> 0x0664, blocks: (B:47:0x090b, B:85:0x063a, B:87:0x0656, B:92:0x0676), top: B:46:0x090b }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0676 A[Catch: all -> 0x0664, RaiseCancellationException -> 0x0668, TRY_ENTER, TRY_LEAVE, TryCatch #32 {RaiseCancellationException -> 0x0668, all -> 0x0664, blocks: (B:47:0x090b, B:85:0x063a, B:87:0x0656, B:92:0x0676), top: B:46:0x090b }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0681 A[Catch: all -> 0x08ca, RaiseCancellationException -> 0x08d1, TRY_ENTER, TRY_LEAVE, TryCatch #20 {RaiseCancellationException -> 0x08d1, all -> 0x08ca, blocks: (B:82:0x0622, B:83:0x0634, B:90:0x0672, B:95:0x0681), top: B:81:0x0622 }] */
    /* JADX WARN: Type inference failed for: r1v180, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v192, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v43, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v74, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0895 -> B:36:0x08bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x08fb -> B:38:0x090b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x072a -> B:10:0x0753). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        double d;
        MutableStateFlow mutableStateFlow;
        PortfolioSelectorViewModel portfolioSelectorViewModel;
        PortfolioConstraintAmountRange portfolioConstraintAmountRange;
        String str;
        List<String> list;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        UserDataSource userDataSource;
        Object user;
        Raise raise;
        int i;
        int i2;
        int i3;
        int i4;
        UserDataSource userDataSource2;
        Object accounts;
        PortfolioSelectorViewModel portfolioSelectorViewModel2;
        List<String> list2;
        UserEntity userEntity;
        int i5;
        String str2;
        Raise raise2;
        List list3;
        UserDataSource userDataSource3;
        Object portfolios;
        PortfolioSelectorViewModel portfolioSelectorViewModel3;
        String str3;
        List<String> list4;
        Raise raise3;
        DefaultRaise defaultRaise3;
        List filterPortfolios;
        ArrayList arrayList;
        int i6;
        Object obj2;
        Collection collection;
        Raise raise4;
        int i7;
        int i8;
        int i9;
        Object obj3;
        Iterator it;
        int i10;
        List list5;
        int i11;
        DefaultRaise defaultRaise4;
        Object obj4;
        int i12;
        PortfolioEntity portfolioEntity;
        Object obj5;
        Object obj6;
        List list6;
        int i13;
        ArrayList arrayList2;
        int i14;
        ArrayList arrayList3;
        int i15;
        Raise raise5;
        boolean z;
        Object obj7;
        int i16;
        Iterator it2;
        Object obj8;
        DefaultRaise defaultRaise5;
        int i17;
        List<String> list7;
        Collection collection2;
        UserEntity userEntity2;
        int i18;
        AccountEntity accountEntity;
        Raise raise6;
        int i19;
        List list8;
        AccountEntity accountEntity2;
        boolean z2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Raise raise7;
        Iterator it3;
        Raise raise8;
        String str4;
        int i25;
        int i26;
        int i27;
        Object obj9;
        DefaultRaise defaultRaise6;
        Object obj10;
        Object obj11;
        int i28;
        ArrayList arrayList4;
        Object obj12;
        Object obj13;
        double d2;
        PortfolioEntity portfolioEntity2;
        DefaultRaise defaultRaise7;
        Either.Right right;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        DefaultRaise defaultRaise8;
        PortfolioRecommendationsEntity portfolioRecommendationsEntity;
        Iterator it4;
        int i29;
        int i30;
        Object obj14;
        String modelPortfolioId;
        int i31;
        int i32;
        List<String> list9;
        PortfolioEntity portfolioEntity3;
        Iterator it5;
        DefaultRaise defaultRaise9;
        AccountEntity accountEntity3;
        int i33;
        AdditionalInformationUseCase additionalInformationUseCase;
        PortfolioEntity portfolioEntity4;
        double d3;
        int i34;
        AccountEntity accountEntity4;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        Object execute2;
        PortfolioRecommendationsEntity portfolioRecommendationsEntity2;
        int i40;
        double d4;
        int i41;
        int i42;
        Object obj15;
        List list10;
        Object obj16;
        PortfolioConstraintAmountRange portfolioConstraintAmountRange2;
        Raise raise9;
        PortfolioSelectorViewModel portfolioSelectorViewModel4;
        AccountEntity accountEntity5;
        int i43;
        int i44;
        PortfolioEntity portfolioEntity5;
        int i45;
        boolean isSuitable;
        DefaultRaise defaultRaise10;
        double doubleValue;
        int i46;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        Number boxDouble;
        int i47;
        int i48;
        int i49;
        int i50;
        int i51;
        boolean z3;
        int i52;
        Iterator it6;
        int i53;
        AccountEntity accountEntity6;
        int i54;
        ArrayList arrayList5;
        Object obj17;
        UIPortfolio createFakePortfolio;
        MonthlyContributionsUseCase monthlyContributionsUseCase;
        UIPortfolio createFakePortfolio2;
        PortfolioAdditionalInformation portfolioAdditionalInformation;
        ModelPortfolioEntity modelPortfolio;
        double marketValue;
        double netContribution;
        ArrayList arrayList6;
        Iterator it7;
        List list11;
        Object obj18;
        double d5;
        Iterator it8;
        UIPortfolio uIPortfolio;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0.mPortfolios;
                mutableStateFlow.setValue(new LiveDataResult.Loading(false, null, 3, null));
                portfolioSelectorViewModel = this.this$0;
                portfolioConstraintAmountRange = this.$thematicThreshold;
                str = this.$portfolioId;
                list = this.$satellites;
                defaultRaise = new DefaultRaise(false);
                try {
                    defaultRaise2 = defaultRaise;
                    userDataSource = portfolioSelectorViewModel.userDataSource;
                    this.L$0 = portfolioSelectorViewModel;
                    this.L$1 = portfolioConstraintAmountRange;
                    this.L$2 = str;
                    this.L$3 = list;
                    this.L$4 = defaultRaise;
                    this.L$5 = defaultRaise2;
                    this.L$6 = defaultRaise2;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.label = 1;
                    user = userDataSource.getUser(this);
                } catch (RaiseCancellationException e) {
                    e = e;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel5 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                if (user == coroutine_suspended) {
                    return coroutine_suspended;
                }
                raise = defaultRaise2;
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                UserEntity userEntity3 = (UserEntity) defaultRaise2.bind((Either) user);
                userDataSource2 = portfolioSelectorViewModel.userDataSource;
                this.L$0 = portfolioSelectorViewModel;
                this.L$1 = portfolioConstraintAmountRange;
                this.L$2 = str;
                this.L$3 = list;
                this.L$4 = defaultRaise;
                this.L$5 = raise;
                this.L$6 = raise;
                this.L$7 = userEntity3;
                this.I$0 = i2;
                this.I$1 = i;
                this.I$2 = i3;
                this.I$3 = i4;
                this.label = 2;
                accounts = userDataSource2.getAccounts(this);
                if (accounts != coroutine_suspended) {
                    return coroutine_suspended;
                }
                portfolioSelectorViewModel2 = portfolioSelectorViewModel;
                list2 = list;
                userEntity = userEntity3;
                i5 = i4;
                str2 = str;
                raise2 = raise;
                list3 = (List) raise.bind((Either) accounts);
                if (portfolioConstraintAmountRange != null) {
                    raise2.raise(MfErrorEntity.EmptyError.INSTANCE);
                    throw new KotlinNothingValueException();
                }
                userDataSource3 = portfolioSelectorViewModel2.userDataSource;
                PortfolioTypeEntity portfolioTypeEntity = PortfolioTypeEntity.ISA;
                PortfolioTypeEntity[] portfolioTypeEntityArr = {PortfolioTypeEntity.GIA};
                this.L$0 = portfolioSelectorViewModel2;
                this.L$1 = str2;
                this.L$2 = list2;
                this.L$3 = defaultRaise;
                this.L$4 = raise2;
                this.L$5 = raise2;
                this.L$6 = userEntity;
                this.L$7 = list3;
                this.L$8 = portfolioConstraintAmountRange;
                this.I$0 = i2;
                this.I$1 = i;
                this.I$2 = i3;
                this.I$3 = i5;
                this.label = 3;
                portfolios = userDataSource3.getPortfolios(portfolioTypeEntity, portfolioTypeEntityArr, this);
                coroutine_suspended = coroutine_suspended;
                if (portfolios == coroutine_suspended) {
                    return coroutine_suspended;
                }
                portfolioSelectorViewModel3 = portfolioSelectorViewModel2;
                str3 = str2;
                list4 = list2;
                raise3 = raise2;
                try {
                    Iterable iterable = (Iterable) raise2.bind((Either) portfolios);
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj19 : iterable) {
                        defaultRaise3 = defaultRaise;
                        try {
                            int i55 = i;
                            if (obj19 instanceof PortfolioEntity) {
                                arrayList7.add(obj19);
                            }
                            defaultRaise = defaultRaise3;
                            i = i55;
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise = defaultRaise3;
                            defaultRaise.complete();
                            right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                            PortfolioSelectorViewModel portfolioSelectorViewModel52 = this.this$0;
                            if (right instanceof Either.Right) {
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise = defaultRaise3;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    defaultRaise3 = defaultRaise;
                    int i56 = i;
                    ArrayList arrayList8 = arrayList7;
                    filterPortfolios = portfolioSelectorViewModel3.filterPortfolios(list3, arrayList8, str3);
                    List list12 = filterPortfolios;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
                    i6 = i3;
                    obj2 = coroutine_suspended;
                    collection = arrayList8;
                    raise4 = raise3;
                    i7 = 0;
                    i8 = 0;
                    i9 = i5;
                    obj3 = list12;
                    it = list12.iterator();
                    i10 = i56;
                    list5 = list3;
                    i11 = i2;
                    defaultRaise4 = defaultRaise3;
                    obj4 = obj3;
                } catch (RaiseCancellationException e3) {
                    e = e3;
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                } catch (RaiseCancellationException e4) {
                    e = e4;
                    defaultRaise7 = defaultRaise4;
                    defaultRaise = defaultRaise7;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel522 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th = th4;
                    defaultRaise7 = defaultRaise4;
                    defaultRaise = defaultRaise7;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                if (!it.hasNext()) {
                    Object next = it.next();
                    Pair pair = (Pair) next;
                    int i57 = i7;
                    PortfolioEntity portfolioEntity6 = (PortfolioEntity) pair.component1();
                    int i58 = i8;
                    AccountEntity accountEntity7 = (AccountEntity) pair.component2();
                    int i59 = i9;
                    boolean isPortfolioEligibleToThemes = portfolioSelectorViewModel3.isPortfolioEligibleToThemes(portfolioEntity6);
                    if (isPortfolioEligibleToThemes) {
                        monthlyContributionsUseCase = portfolioSelectorViewModel3.monthlyContributionsUseCase;
                        String id = portfolioEntity6.getId();
                        this.L$0 = portfolioSelectorViewModel3;
                        this.L$1 = list4;
                        this.L$2 = defaultRaise4;
                        this.L$3 = raise4;
                        this.L$4 = arrayList;
                        this.L$5 = userEntity;
                        DefaultRaise defaultRaise11 = defaultRaise4;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(list5);
                        this.L$7 = portfolioConstraintAmountRange;
                        this.L$8 = SpillingKt.nullOutSpilledVariable(obj3);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(obj4);
                        this.L$10 = arrayList;
                        this.L$11 = it;
                        this.L$12 = SpillingKt.nullOutSpilledVariable(next);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(collection);
                        this.L$14 = portfolioEntity6;
                        this.L$15 = accountEntity7;
                        this.L$16 = raise4;
                        this.L$17 = null;
                        this.L$18 = null;
                        this.L$19 = null;
                        this.I$0 = i11;
                        this.I$1 = i10;
                        this.I$2 = i6;
                        this.I$3 = i59;
                        Iterator it9 = it;
                        this.I$4 = i58;
                        this.I$5 = i57;
                        this.I$6 = 0;
                        this.Z$0 = isPortfolioEligibleToThemes;
                        this.I$7 = 0;
                        this.label = 4;
                        Object execute22 = monthlyContributionsUseCase.execute2(id, (Continuation<? super Either<? extends MfErrorEntity, Double>>) this);
                        Object obj20 = obj2;
                        if (execute22 == obj20) {
                            return obj20;
                        }
                        i17 = i59;
                        raise5 = raise4;
                        obj8 = obj20;
                        i18 = i6;
                        collection2 = collection;
                        i15 = i57;
                        i13 = 0;
                        userEntity2 = userEntity;
                        raise6 = raise5;
                        list6 = list5;
                        obj7 = next;
                        defaultRaise5 = defaultRaise11;
                        obj5 = obj4;
                        obj = execute22;
                        i12 = i10;
                        i14 = i11;
                        list7 = list4;
                        i19 = i58;
                        z = isPortfolioEligibleToThemes;
                        i16 = 0;
                        portfolioEntity = portfolioEntity6;
                        accountEntity = accountEntity7;
                        arrayList3 = arrayList;
                        it2 = it9;
                        obj6 = obj3;
                        arrayList2 = arrayList3;
                        try {
                            try {
                                doubleValue = ((Number) raise5.bind((Either) obj)).doubleValue();
                                i46 = new BigDecimal(String.valueOf(ThematicUtilsKt.getPortfolioValue(portfolioEntity))).compareTo(portfolioConstraintAmountRange.getMin()) < 0 ? 1 : 0;
                                portfolioRecommendationRepository = portfolioSelectorViewModel3.portfolioRecommendationRepository;
                                String id2 = portfolioEntity.getId();
                                int timeHorizonYears = portfolioEntity.getTimeHorizonYears();
                                InvestmentStyleEntity investmentStyle = portfolioEntity.getRecommendation().getInvestmentStyle();
                                InvestmentAllocationEntity investmentAllocation = portfolioEntity.getRecommendation().getInvestmentAllocation();
                                if (i46 == 0) {
                                    try {
                                        boxDouble = Boxing.boxDouble(d);
                                    } catch (RaiseCancellationException e5) {
                                        e = e5;
                                        defaultRaise = defaultRaise5;
                                        defaultRaise.complete();
                                        right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                        PortfolioSelectorViewModel portfolioSelectorViewModel5222 = this.this$0;
                                        if (right instanceof Either.Right) {
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        defaultRaise = defaultRaise5;
                                        defaultRaise.complete();
                                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                    }
                                } else {
                                    boxDouble = portfolioConstraintAmountRange.getMin();
                                }
                                Number number = boxDouble;
                                Double boxDouble2 = i46 == 0 ? null : Boxing.boxDouble(doubleValue);
                                this.L$0 = portfolioSelectorViewModel3;
                                this.L$1 = list7;
                                this.L$2 = defaultRaise5;
                                this.L$3 = raise6;
                                this.L$4 = arrayList3;
                                this.L$5 = userEntity2;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(list6);
                                this.L$7 = portfolioConstraintAmountRange;
                                this.L$8 = SpillingKt.nullOutSpilledVariable(obj6);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(obj5);
                                this.L$10 = arrayList2;
                                this.L$11 = it2;
                                this.L$12 = SpillingKt.nullOutSpilledVariable(obj7);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(collection2);
                                this.L$14 = portfolioEntity;
                                this.L$15 = accountEntity;
                                this.L$16 = raise6;
                                this.I$0 = i14;
                                this.I$1 = i12;
                                i47 = i18;
                                this.I$2 = i47;
                                this.I$3 = r9;
                                i48 = i14;
                                i49 = i19;
                                this.I$4 = i49;
                                i50 = i15;
                                this.I$5 = i50;
                                i51 = i16;
                                this.I$6 = i51;
                                z3 = z;
                                this.Z$0 = z3;
                                i52 = i13;
                                this.I$7 = i52;
                                it6 = it2;
                                this.D$0 = doubleValue;
                                this.I$8 = i46;
                                this.label = 5;
                                i53 = i46;
                                str4 = null;
                                accountEntity6 = accountEntity;
                                i54 = i12;
                                i23 = r9;
                                arrayList5 = arrayList2;
                                obj10 = portfolioRecommendationRepository.askPortfolioRecommendations(id2, timeHorizonYears, investmentStyle, investmentAllocation, list7, number, boxDouble2, this);
                                obj17 = obj8;
                            } catch (RaiseCancellationException e6) {
                                e = e6;
                                defaultRaise = defaultRaise10;
                                defaultRaise.complete();
                                right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                PortfolioSelectorViewModel portfolioSelectorViewModel52222 = this.this$0;
                                if (right instanceof Either.Right) {
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th6) {
                                th = th6;
                                defaultRaise = defaultRaise10;
                                defaultRaise.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            defaultRaise10 = defaultRaise5;
                            int i60 = i17;
                        } catch (RaiseCancellationException e7) {
                            e = e7;
                            defaultRaise10 = defaultRaise5;
                        } catch (Throwable th7) {
                            th = th7;
                            defaultRaise10 = defaultRaise5;
                        }
                        if (obj10 != obj17) {
                            return obj17;
                        }
                        i22 = i49;
                        z2 = z3;
                        i21 = i50;
                        i20 = i51;
                        raise7 = raise6;
                        portfolioEntity2 = portfolioEntity;
                        obj13 = obj6;
                        it3 = it6;
                        i28 = i54;
                        i27 = i47;
                        i24 = i48;
                        defaultRaise6 = defaultRaise10;
                        raise8 = raise7;
                        i25 = i53;
                        obj9 = obj7;
                        arrayList4 = arrayList5;
                        obj12 = obj5;
                        list8 = list6;
                        obj11 = obj17;
                        accountEntity2 = accountEntity6;
                        d2 = doubleValue;
                        i26 = i52;
                        try {
                            portfolioRecommendationsEntity = (PortfolioRecommendationsEntity) raise7.bind((Either) obj10);
                            it4 = portfolioRecommendationsEntity.getAvailablePortfolios().iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    i29 = i27;
                                    i30 = i28;
                                    obj14 = str4;
                                } else {
                                    obj14 = it4.next();
                                    Iterator it10 = it4;
                                    PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio = (PortfolioRecommendationsEntity.AvailablePortfolio) obj14;
                                    i29 = i27;
                                    i30 = i28;
                                    if (availablePortfolio.getRiskLevel() == portfolioEntity2.getRecommendation().getRiskLevel()) {
                                        isSuitable = portfolioSelectorViewModel3.isSuitable(availablePortfolio);
                                        if (isSuitable) {
                                        }
                                    }
                                    it4 = it10;
                                    i27 = i29;
                                    i28 = i30;
                                }
                            }
                            PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio2 = (PortfolioRecommendationsEntity.AvailablePortfolio) obj14;
                            modelPortfolioId = availablePortfolio2 == null ? availablePortfolio2.getModelPortfolioId() : str4;
                        } catch (RaiseCancellationException e8) {
                            e = e8;
                            defaultRaise8 = defaultRaise6;
                        } catch (Throwable th8) {
                            th = th8;
                            defaultRaise8 = defaultRaise6;
                        }
                        if (modelPortfolioId == null) {
                            try {
                                additionalInformationUseCase = portfolioSelectorViewModel3.additionalInformationUseCase;
                                AdditionalInformationUseCase.Input input = new AdditionalInformationUseCase.Input(portfolioEntity2, modelPortfolioId, userEntity2.getPlatform(), portfolioConstraintAmountRange.getMin().doubleValue(), d2);
                                portfolioEntity4 = portfolioEntity2;
                                d3 = d2;
                                this.L$0 = portfolioSelectorViewModel3;
                                this.L$1 = list7;
                                this.L$2 = defaultRaise6;
                                this.L$3 = raise8;
                                this.L$4 = arrayList3;
                                this.L$5 = userEntity2;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(list8);
                                this.L$7 = portfolioConstraintAmountRange;
                                this.L$8 = SpillingKt.nullOutSpilledVariable(obj13);
                                this.L$9 = SpillingKt.nullOutSpilledVariable(obj12);
                                this.L$10 = arrayList4;
                                this.L$11 = it3;
                                this.L$12 = SpillingKt.nullOutSpilledVariable(obj9);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(collection2);
                                this.L$14 = portfolioEntity4;
                                this.L$15 = accountEntity2;
                                this.L$16 = portfolioRecommendationsEntity;
                                this.L$17 = SpillingKt.nullOutSpilledVariable(modelPortfolioId);
                                this.L$18 = raise8;
                                this.L$19 = SpillingKt.nullOutSpilledVariable(modelPortfolioId);
                                this.I$0 = i24;
                                i34 = i30;
                                this.I$1 = i34;
                                accountEntity4 = accountEntity2;
                                i35 = i29;
                                this.I$2 = i35;
                                i36 = i23;
                                this.I$3 = i36;
                                i37 = i22;
                                this.I$4 = i37;
                                i38 = i21;
                                this.I$5 = i38;
                                this.I$6 = i20;
                                this.Z$0 = z2;
                                this.I$7 = i26;
                                i39 = i24;
                                this.D$0 = d3;
                                this.I$8 = i25;
                                this.I$9 = 0;
                                this.label = 6;
                                execute2 = additionalInformationUseCase.execute2(input, (Continuation<? super Either<? extends MfErrorEntity, PortfolioAdditionalInformation>>) this);
                                coroutine_suspended = obj11;
                            } catch (RaiseCancellationException e9) {
                                e = e9;
                                defaultRaise = defaultRaise8;
                                defaultRaise.complete();
                                right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                PortfolioSelectorViewModel portfolioSelectorViewModel522222 = this.this$0;
                                if (right instanceof Either.Right) {
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th9) {
                                th = th9;
                                defaultRaise = defaultRaise8;
                                defaultRaise.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            defaultRaise8 = defaultRaise6;
                            if (execute2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            portfolioRecommendationsEntity2 = portfolioRecommendationsEntity;
                            i40 = i38;
                            d4 = d3;
                            list9 = list7;
                            it5 = it3;
                            defaultRaise9 = defaultRaise8;
                            i41 = i36;
                            i42 = i39;
                            obj15 = obj12;
                            list10 = list8;
                            obj16 = obj13;
                            obj = execute2;
                            portfolioConstraintAmountRange2 = portfolioConstraintAmountRange;
                            raise9 = raise8;
                            portfolioSelectorViewModel4 = portfolioSelectorViewModel3;
                            accountEntity5 = accountEntity4;
                            i43 = i35;
                            i44 = i34;
                            portfolioEntity5 = portfolioEntity4;
                            i45 = i37;
                            try {
                                portfolioAdditionalInformation = (PortfolioAdditionalInformation) raise9.bind((Either) obj);
                                modelPortfolio = portfolioAdditionalInformation.getModelPortfolio();
                                marketValue = portfolioAdditionalInformation.getMarketValue();
                                netContribution = portfolioAdditionalInformation.getNetContribution();
                                List<PortfolioComponentEntity> components = portfolioAdditionalInformation.getModelPortfolio().getComponents();
                                arrayList6 = new ArrayList();
                                it7 = components.iterator();
                                while (it7.hasNext()) {
                                    Iterator it11 = it7;
                                    Object next2 = it11.next();
                                    List list13 = list10;
                                    Object obj21 = obj16;
                                    if (((PortfolioComponentEntity) next2).getType() == PortfolioComponentEntity.ComponentType.Satellite) {
                                        arrayList6.add(next2);
                                    }
                                    it7 = it11;
                                    list10 = list13;
                                    obj16 = obj21;
                                }
                                list11 = list10;
                                obj18 = obj16;
                                d5 = d;
                                while (arrayList6.iterator().hasNext()) {
                                    d5 += ((PortfolioComponentEntity) r1.next()).getWeight();
                                }
                                it8 = portfolioAdditionalInformation.getPerformanceBefore().getMean().iterator();
                            } catch (RaiseCancellationException e10) {
                                e = e10;
                                defaultRaise = defaultRaise9;
                                defaultRaise.complete();
                                right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                PortfolioSelectorViewModel portfolioSelectorViewModel5222222 = this.this$0;
                                if (right instanceof Either.Right) {
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th10) {
                                th = th10;
                                defaultRaise = defaultRaise9;
                                defaultRaise.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            while (it8.hasNext()) {
                                Object next3 = it8.next();
                                Iterator it12 = it8;
                                if (((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) next3).getYear() == 10) {
                                    double doubleValue2 = ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) next3).getExpectedValue().doubleValue();
                                    Iterator it13 = portfolioAdditionalInformation.getPerformanceAfter().getMean().iterator();
                                    while (it13.hasNext()) {
                                        Object next4 = it13.next();
                                        Iterator it14 = it13;
                                        if (((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) next4).getYear() != 10) {
                                            it13 = it14;
                                        } else {
                                            uIPortfolio = portfolioSelectorViewModel4.getUIPortfolio(portfolioEntity5, accountEntity5, modelPortfolio, portfolioRecommendationsEntity2, new UIPortfolio.UIPerformance(marketValue, netContribution, d4, d5, doubleValue2, ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) next4).getExpectedValue().doubleValue()), true, true, portfolioAdditionalInformation.getPerformanceAfter(), portfolioConstraintAmountRange2);
                                            if (uIPortfolio == null) {
                                                try {
                                                    obj12 = obj15;
                                                    i31 = i45;
                                                    i10 = i44;
                                                    portfolioSelectorViewModel3 = portfolioSelectorViewModel4;
                                                    portfolioEntity3 = portfolioEntity5;
                                                    accountEntity3 = accountEntity5;
                                                    i11 = i42;
                                                    i33 = i40;
                                                    i32 = i41;
                                                    userEntity = userEntity2;
                                                    obj3 = obj18;
                                                    i6 = i43;
                                                    portfolioConstraintAmountRange = portfolioConstraintAmountRange2;
                                                    list8 = list11;
                                                    createFakePortfolio2 = portfolioSelectorViewModel3.createFakePortfolio(portfolioEntity3, accountEntity3, portfolioConstraintAmountRange);
                                                    arrayList.add(createFakePortfolio);
                                                    obj2 = coroutine_suspended;
                                                    arrayList = arrayList4;
                                                    raise4 = raise8;
                                                    i9 = i32;
                                                    i7 = i57;
                                                    obj4 = obj12;
                                                    list4 = list9;
                                                    collection = collection2;
                                                    it = it5;
                                                } catch (RaiseCancellationException e11) {
                                                    e = e11;
                                                    defaultRaise = defaultRaise4;
                                                    defaultRaise.complete();
                                                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                                    PortfolioSelectorViewModel portfolioSelectorViewModel52222222 = this.this$0;
                                                    if (right instanceof Either.Right) {
                                                    }
                                                    return Unit.INSTANCE;
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    defaultRaise = defaultRaise4;
                                                    defaultRaise.complete();
                                                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                                }
                                                i57 = i33;
                                                list5 = list8;
                                                defaultRaise4 = defaultRaise9;
                                                createFakePortfolio = createFakePortfolio2;
                                                arrayList = arrayList3;
                                                i8 = i31;
                                                if (!it.hasNext()) {
                                                    defaultRaise7 = defaultRaise4;
                                                    List sortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$fetchPortfolios$1$$ExternalSyntheticLambda0
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj22) {
                                                            Comparable invokeSuspend$lambda$12$lambda$9;
                                                            invokeSuspend$lambda$12$lambda$9 = PortfolioSelectorViewModel$fetchPortfolios$1.invokeSuspend$lambda$12$lambda$9((UIPortfolio) obj22);
                                                            return invokeSuspend$lambda$12$lambda$9;
                                                        }
                                                    }, new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$fetchPortfolios$1$$ExternalSyntheticLambda1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj22) {
                                                            Comparable invokeSuspend$lambda$12$lambda$10;
                                                            invokeSuspend$lambda$12$lambda$10 = PortfolioSelectorViewModel$fetchPortfolios$1.invokeSuspend$lambda$12$lambda$10((UIPortfolio) obj22);
                                                            return invokeSuspend$lambda$12$lambda$10;
                                                        }
                                                    }, new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.portfolioSelector.PortfolioSelectorViewModel$fetchPortfolios$1$$ExternalSyntheticLambda2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj22) {
                                                            Comparable invokeSuspend$lambda$12$lambda$11;
                                                            invokeSuspend$lambda$12$lambda$11 = PortfolioSelectorViewModel$fetchPortfolios$1.invokeSuspend$lambda$12$lambda$11((UIPortfolio) obj22);
                                                            return invokeSuspend$lambda$12$lambda$11;
                                                        }
                                                    }));
                                                    defaultRaise7.complete();
                                                    right = new Either.Right(sortedWith);
                                                    PortfolioSelectorViewModel portfolioSelectorViewModel522222222 = this.this$0;
                                                    if (right instanceof Either.Right) {
                                                        List list14 = (List) ((Either.Right) right).getValue();
                                                        ArrayList arrayList9 = new ArrayList();
                                                        arrayList9.addAll(list14);
                                                        mutableStateFlow3 = portfolioSelectorViewModel522222222.mPortfolios;
                                                        mutableStateFlow3.setValue(new LiveDataResult.Success(arrayList9));
                                                    } else {
                                                        if (!(right instanceof Either.Left)) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) right).getValue();
                                                        mutableStateFlow2 = portfolioSelectorViewModel522222222.mPortfolios;
                                                        mutableStateFlow2.setValue(new LiveDataResult.Failure(mfErrorEntity));
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            } else {
                                                int i61 = i45;
                                                createFakePortfolio = uIPortfolio;
                                                arrayList = arrayList3;
                                                i8 = i61;
                                                i57 = i40;
                                                obj12 = obj15;
                                                i32 = i41;
                                                userEntity = userEntity2;
                                                i10 = i44;
                                                portfolioSelectorViewModel3 = portfolioSelectorViewModel4;
                                                i11 = i42;
                                                defaultRaise4 = defaultRaise9;
                                                list5 = list11;
                                                obj3 = obj18;
                                                i6 = i43;
                                                portfolioConstraintAmountRange = portfolioConstraintAmountRange2;
                                                arrayList.add(createFakePortfolio);
                                                obj2 = coroutine_suspended;
                                                arrayList = arrayList4;
                                                raise4 = raise8;
                                                i9 = i32;
                                                i7 = i57;
                                                obj4 = obj12;
                                                list4 = list9;
                                                collection = collection2;
                                                it = it5;
                                                if (!it.hasNext()) {
                                                }
                                            }
                                        }
                                    }
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                                it8 = it12;
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        DefaultRaise defaultRaise12 = defaultRaise6;
                        coroutine_suspended = obj11;
                        i31 = i22;
                        i32 = i23;
                        obj3 = obj13;
                        list9 = list7;
                        portfolioEntity3 = portfolioEntity2;
                        it5 = it3;
                        userEntity = userEntity2;
                        defaultRaise9 = defaultRaise12;
                        accountEntity3 = accountEntity2;
                        i33 = i21;
                        i11 = i24;
                        i6 = i29;
                        i10 = i30;
                        createFakePortfolio2 = portfolioSelectorViewModel3.createFakePortfolio(portfolioEntity3, accountEntity3, portfolioConstraintAmountRange);
                        i57 = i33;
                        list5 = list8;
                        defaultRaise4 = defaultRaise9;
                        createFakePortfolio = createFakePortfolio2;
                        arrayList = arrayList3;
                        i8 = i31;
                        arrayList.add(createFakePortfolio);
                        obj2 = coroutine_suspended;
                        arrayList = arrayList4;
                        raise4 = raise8;
                        i9 = i32;
                        i7 = i57;
                        obj4 = obj12;
                        list4 = list9;
                        collection = collection2;
                        it = it5;
                        if (!it.hasNext()) {
                        }
                    } else {
                        DefaultRaise defaultRaise13 = defaultRaise4;
                        Raise raise10 = raise4;
                        coroutine_suspended = obj2;
                        Iterator it15 = it;
                        createFakePortfolio = portfolioSelectorViewModel3.createFakePortfolio(portfolioEntity6, accountEntity7, portfolioConstraintAmountRange);
                        obj12 = obj4;
                        list9 = list4;
                        collection2 = collection;
                        it5 = it15;
                        i8 = i58;
                        i32 = i59;
                        raise8 = raise10;
                        defaultRaise4 = defaultRaise13;
                        arrayList4 = arrayList;
                        arrayList.add(createFakePortfolio);
                        obj2 = coroutine_suspended;
                        arrayList = arrayList4;
                        raise4 = raise8;
                        i9 = i32;
                        i7 = i57;
                        obj4 = obj12;
                        list4 = list9;
                        collection = collection2;
                        it = it5;
                        if (!it.hasNext()) {
                        }
                    }
                }
            case 1:
                d = 0.0d;
                int i62 = this.I$3;
                int i63 = this.I$2;
                i = this.I$1;
                i2 = this.I$0;
                defaultRaise2 = (Raise) this.L$6;
                raise = (Raise) this.L$5;
                DefaultRaise defaultRaise14 = (DefaultRaise) this.L$4;
                list = (List) this.L$3;
                str = (String) this.L$2;
                portfolioConstraintAmountRange = (PortfolioConstraintAmountRange) this.L$1;
                portfolioSelectorViewModel = (PortfolioSelectorViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i3 = i63;
                    defaultRaise = defaultRaise14;
                    i4 = i62;
                    user = obj;
                    UserEntity userEntity32 = (UserEntity) defaultRaise2.bind((Either) user);
                    userDataSource2 = portfolioSelectorViewModel.userDataSource;
                    this.L$0 = portfolioSelectorViewModel;
                    this.L$1 = portfolioConstraintAmountRange;
                    this.L$2 = str;
                    this.L$3 = list;
                    this.L$4 = defaultRaise;
                    this.L$5 = raise;
                    this.L$6 = raise;
                    this.L$7 = userEntity32;
                    this.I$0 = i2;
                    this.I$1 = i;
                    this.I$2 = i3;
                    this.I$3 = i4;
                    this.label = 2;
                    accounts = userDataSource2.getAccounts(this);
                    if (accounts != coroutine_suspended) {
                    }
                } catch (RaiseCancellationException e12) {
                    e = e12;
                    defaultRaise = defaultRaise14;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel5222222222 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th12) {
                    th = th12;
                    defaultRaise = defaultRaise14;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 2:
                d = 0.0d;
                i5 = this.I$3;
                int i64 = this.I$2;
                i = this.I$1;
                i2 = this.I$0;
                UserEntity userEntity4 = (UserEntity) this.L$7;
                raise = (Raise) this.L$6;
                Raise raise11 = (Raise) this.L$5;
                DefaultRaise defaultRaise15 = (DefaultRaise) this.L$4;
                List<String> list15 = (List) this.L$3;
                String str5 = (String) this.L$2;
                PortfolioConstraintAmountRange portfolioConstraintAmountRange3 = (PortfolioConstraintAmountRange) this.L$1;
                PortfolioSelectorViewModel portfolioSelectorViewModel6 = (PortfolioSelectorViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    portfolioSelectorViewModel2 = portfolioSelectorViewModel6;
                    str2 = str5;
                    portfolioConstraintAmountRange = portfolioConstraintAmountRange3;
                    list2 = list15;
                    raise2 = raise11;
                    i3 = i64;
                    defaultRaise = defaultRaise15;
                    userEntity = userEntity4;
                    accounts = obj;
                    list3 = (List) raise.bind((Either) accounts);
                    if (portfolioConstraintAmountRange != null) {
                    }
                } catch (RaiseCancellationException e13) {
                    e = e13;
                    defaultRaise = defaultRaise15;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel52222222222 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th13) {
                    th = th13;
                    defaultRaise = defaultRaise15;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 3:
                d = 0.0d;
                i5 = this.I$3;
                int i65 = this.I$2;
                i = this.I$1;
                i2 = this.I$0;
                PortfolioConstraintAmountRange portfolioConstraintAmountRange4 = (PortfolioConstraintAmountRange) this.L$8;
                list3 = (List) this.L$7;
                UserEntity userEntity5 = (UserEntity) this.L$6;
                Raise raise12 = (Raise) this.L$5;
                Raise raise13 = (Raise) this.L$4;
                DefaultRaise defaultRaise16 = (DefaultRaise) this.L$3;
                List<String> list16 = (List) this.L$2;
                String str6 = (String) this.L$1;
                PortfolioSelectorViewModel portfolioSelectorViewModel7 = (PortfolioSelectorViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    portfolioSelectorViewModel3 = portfolioSelectorViewModel7;
                    str3 = str6;
                    list4 = list16;
                    raise3 = raise13;
                    raise2 = raise12;
                    userEntity = userEntity5;
                    i3 = i65;
                    defaultRaise = defaultRaise16;
                    portfolioConstraintAmountRange = portfolioConstraintAmountRange4;
                    portfolios = obj;
                    Iterable iterable2 = (Iterable) raise2.bind((Either) portfolios);
                    ArrayList arrayList72 = new ArrayList();
                    while (r4.hasNext()) {
                    }
                    defaultRaise3 = defaultRaise;
                    int i562 = i;
                    ArrayList arrayList82 = arrayList72;
                    filterPortfolios = portfolioSelectorViewModel3.filterPortfolios(list3, arrayList82, str3);
                    List list122 = filterPortfolios;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list122, 10));
                    i6 = i3;
                    obj2 = coroutine_suspended;
                    collection = arrayList82;
                    raise4 = raise3;
                    i7 = 0;
                    i8 = 0;
                    i9 = i5;
                    obj3 = list122;
                    it = list122.iterator();
                    i10 = i562;
                    list5 = list3;
                    i11 = i2;
                    defaultRaise4 = defaultRaise3;
                    obj4 = obj3;
                    if (!it.hasNext()) {
                    }
                } catch (RaiseCancellationException e14) {
                    e = e14;
                    defaultRaise = defaultRaise16;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel522222222222 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th14) {
                    th = th14;
                    defaultRaise = defaultRaise16;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 4:
                d = 0.0d;
                int i66 = this.I$7;
                boolean z4 = this.Z$0;
                int i67 = this.I$6;
                int i68 = this.I$5;
                int i69 = this.I$4;
                int i70 = this.I$3;
                int i71 = this.I$2;
                i12 = this.I$1;
                int i72 = this.I$0;
                Raise raise14 = (Raise) this.L$16;
                AccountEntity accountEntity8 = (AccountEntity) this.L$15;
                portfolioEntity = (PortfolioEntity) this.L$14;
                Collection collection3 = (List) this.L$13;
                Object obj22 = this.L$12;
                Iterator it16 = (Iterator) this.L$11;
                ?? r1 = (Collection) this.L$10;
                obj5 = (Iterable) this.L$9;
                obj6 = (Iterable) this.L$8;
                PortfolioConstraintAmountRange portfolioConstraintAmountRange5 = (PortfolioConstraintAmountRange) this.L$7;
                list6 = (List) this.L$6;
                UserEntity userEntity6 = (UserEntity) this.L$5;
                ?? r12 = (Collection) this.L$4;
                Raise raise15 = (Raise) this.L$3;
                DefaultRaise defaultRaise17 = (DefaultRaise) this.L$2;
                List<String> list17 = (List) this.L$1;
                PortfolioSelectorViewModel portfolioSelectorViewModel8 = (PortfolioSelectorViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i13 = i66;
                    arrayList2 = r1;
                    portfolioSelectorViewModel3 = portfolioSelectorViewModel8;
                    i14 = i72;
                    arrayList3 = r12;
                    i15 = i68;
                    raise5 = raise14;
                    portfolioConstraintAmountRange = portfolioConstraintAmountRange5;
                    z = z4;
                    obj7 = obj22;
                    i16 = i67;
                    it2 = it16;
                    obj8 = coroutine_suspended;
                    defaultRaise5 = defaultRaise17;
                    i17 = i70;
                    list7 = list17;
                    collection2 = collection3;
                    userEntity2 = userEntity6;
                    i18 = i71;
                    accountEntity = accountEntity8;
                    raise6 = raise15;
                    i19 = i69;
                    doubleValue = ((Number) raise5.bind((Either) obj)).doubleValue();
                    if (new BigDecimal(String.valueOf(ThematicUtilsKt.getPortfolioValue(portfolioEntity))).compareTo(portfolioConstraintAmountRange.getMin()) < 0) {
                    }
                    portfolioRecommendationRepository = portfolioSelectorViewModel3.portfolioRecommendationRepository;
                    String id22 = portfolioEntity.getId();
                    int timeHorizonYears2 = portfolioEntity.getTimeHorizonYears();
                    InvestmentStyleEntity investmentStyle2 = portfolioEntity.getRecommendation().getInvestmentStyle();
                    InvestmentAllocationEntity investmentAllocation2 = portfolioEntity.getRecommendation().getInvestmentAllocation();
                    if (i46 == 0) {
                    }
                    Number number2 = boxDouble;
                    Double boxDouble22 = i46 == 0 ? null : Boxing.boxDouble(doubleValue);
                    this.L$0 = portfolioSelectorViewModel3;
                    this.L$1 = list7;
                    this.L$2 = defaultRaise5;
                    this.L$3 = raise6;
                    this.L$4 = arrayList3;
                    this.L$5 = userEntity2;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(list6);
                    this.L$7 = portfolioConstraintAmountRange;
                    this.L$8 = SpillingKt.nullOutSpilledVariable(obj6);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(obj5);
                    this.L$10 = arrayList2;
                    this.L$11 = it2;
                    this.L$12 = SpillingKt.nullOutSpilledVariable(obj7);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(collection2);
                    this.L$14 = portfolioEntity;
                    this.L$15 = accountEntity;
                    this.L$16 = raise6;
                    this.I$0 = i14;
                    this.I$1 = i12;
                    i47 = i18;
                    this.I$2 = i47;
                    defaultRaise10 = defaultRaise5;
                    int i602 = i17;
                    this.I$3 = i602;
                    i48 = i14;
                    i49 = i19;
                    this.I$4 = i49;
                    i50 = i15;
                    this.I$5 = i50;
                    i51 = i16;
                    this.I$6 = i51;
                    z3 = z;
                    this.Z$0 = z3;
                    i52 = i13;
                    this.I$7 = i52;
                    it6 = it2;
                    this.D$0 = doubleValue;
                    this.I$8 = i46;
                    this.label = 5;
                    i53 = i46;
                    str4 = null;
                    accountEntity6 = accountEntity;
                    i54 = i12;
                    i23 = i602;
                    arrayList5 = arrayList2;
                    obj10 = portfolioRecommendationRepository.askPortfolioRecommendations(id22, timeHorizonYears2, investmentStyle2, investmentAllocation2, list7, number2, boxDouble22, this);
                    obj17 = obj8;
                    if (obj10 != obj17) {
                    }
                } catch (RaiseCancellationException e15) {
                    e = e15;
                    defaultRaise = defaultRaise17;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel5222222222222 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th15) {
                    th = th15;
                    defaultRaise = defaultRaise17;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 5:
                d = 0.0d;
                int i73 = this.I$8;
                double d6 = this.D$0;
                int i74 = this.I$7;
                boolean z5 = this.Z$0;
                int i75 = this.I$6;
                int i76 = this.I$5;
                int i77 = this.I$4;
                int i78 = this.I$3;
                int i79 = this.I$2;
                int i80 = this.I$1;
                int i81 = this.I$0;
                Raise raise16 = (Raise) this.L$16;
                AccountEntity accountEntity9 = (AccountEntity) this.L$15;
                PortfolioEntity portfolioEntity7 = (PortfolioEntity) this.L$14;
                Collection collection4 = (List) this.L$13;
                Object obj23 = this.L$12;
                Iterator it17 = (Iterator) this.L$11;
                ?? r13 = (Collection) this.L$10;
                Object obj24 = (Iterable) this.L$9;
                Object obj25 = (Iterable) this.L$8;
                PortfolioConstraintAmountRange portfolioConstraintAmountRange6 = (PortfolioConstraintAmountRange) this.L$7;
                list8 = (List) this.L$6;
                UserEntity userEntity7 = (UserEntity) this.L$5;
                ?? r14 = (Collection) this.L$4;
                Raise raise17 = (Raise) this.L$3;
                DefaultRaise defaultRaise18 = (DefaultRaise) this.L$2;
                List<String> list18 = (List) this.L$1;
                PortfolioSelectorViewModel portfolioSelectorViewModel9 = (PortfolioSelectorViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    portfolioSelectorViewModel3 = portfolioSelectorViewModel9;
                    accountEntity2 = accountEntity9;
                    z2 = z5;
                    i20 = i75;
                    i21 = i76;
                    i22 = i77;
                    i23 = i78;
                    i24 = i81;
                    raise7 = raise16;
                    it3 = it17;
                    userEntity2 = userEntity7;
                    arrayList3 = r14;
                    raise8 = raise17;
                    list7 = list18;
                    str4 = null;
                    i25 = i73;
                    collection2 = collection4;
                    i26 = i74;
                    i27 = i79;
                    obj9 = obj23;
                    portfolioConstraintAmountRange = portfolioConstraintAmountRange6;
                    defaultRaise6 = defaultRaise18;
                    obj10 = obj;
                    obj11 = coroutine_suspended;
                    i28 = i80;
                    arrayList4 = r13;
                    obj12 = obj24;
                    obj13 = obj25;
                    d2 = d6;
                    portfolioEntity2 = portfolioEntity7;
                    portfolioRecommendationsEntity = (PortfolioRecommendationsEntity) raise7.bind((Either) obj10);
                    it4 = portfolioRecommendationsEntity.getAvailablePortfolios().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                        }
                        it4 = it10;
                        i27 = i29;
                        i28 = i30;
                    }
                    PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio22 = (PortfolioRecommendationsEntity.AvailablePortfolio) obj14;
                    if (availablePortfolio22 == null) {
                    }
                    if (modelPortfolioId == null) {
                    }
                } catch (RaiseCancellationException e16) {
                    e = e16;
                    defaultRaise = defaultRaise18;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel52222222222222 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th16) {
                    th = th16;
                    defaultRaise = defaultRaise18;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 6:
                double d7 = this.D$0;
                i40 = this.I$5;
                int i82 = this.I$4;
                int i83 = this.I$3;
                int i84 = this.I$2;
                d = 0.0d;
                int i85 = this.I$1;
                int i86 = this.I$0;
                Raise raise18 = (Raise) this.L$18;
                PortfolioRecommendationsEntity portfolioRecommendationsEntity3 = (PortfolioRecommendationsEntity) this.L$16;
                AccountEntity accountEntity10 = (AccountEntity) this.L$15;
                PortfolioEntity portfolioEntity8 = (PortfolioEntity) this.L$14;
                Collection collection5 = (List) this.L$13;
                Iterator it18 = (Iterator) this.L$11;
                ?? r15 = (Collection) this.L$10;
                Object obj26 = (Iterable) this.L$9;
                Object obj27 = (Iterable) this.L$8;
                PortfolioConstraintAmountRange portfolioConstraintAmountRange7 = (PortfolioConstraintAmountRange) this.L$7;
                List list19 = (List) this.L$6;
                UserEntity userEntity8 = (UserEntity) this.L$5;
                ?? r16 = (Collection) this.L$4;
                Raise raise19 = (Raise) this.L$3;
                defaultRaise7 = (DefaultRaise) this.L$2;
                list9 = (List) this.L$1;
                PortfolioSelectorViewModel portfolioSelectorViewModel10 = (PortfolioSelectorViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    collection2 = collection5;
                    d4 = d7;
                    i42 = i86;
                    it5 = it18;
                    obj16 = obj27;
                    list10 = list19;
                    userEntity2 = userEntity8;
                    defaultRaise9 = defaultRaise7;
                    i43 = i84;
                    portfolioConstraintAmountRange2 = portfolioConstraintAmountRange7;
                    i41 = i83;
                    portfolioRecommendationsEntity2 = portfolioRecommendationsEntity3;
                    arrayList4 = r15;
                    i45 = i82;
                    portfolioEntity5 = portfolioEntity8;
                    obj15 = obj26;
                    portfolioSelectorViewModel4 = portfolioSelectorViewModel10;
                    raise9 = raise18;
                    accountEntity5 = accountEntity10;
                    raise8 = raise19;
                    i44 = i85;
                    arrayList3 = r16;
                    portfolioAdditionalInformation = (PortfolioAdditionalInformation) raise9.bind((Either) obj);
                    modelPortfolio = portfolioAdditionalInformation.getModelPortfolio();
                    marketValue = portfolioAdditionalInformation.getMarketValue();
                    netContribution = portfolioAdditionalInformation.getNetContribution();
                    List<PortfolioComponentEntity> components2 = portfolioAdditionalInformation.getModelPortfolio().getComponents();
                    arrayList6 = new ArrayList();
                    it7 = components2.iterator();
                    while (it7.hasNext()) {
                    }
                    list11 = list10;
                    obj18 = obj16;
                    d5 = d;
                    while (arrayList6.iterator().hasNext()) {
                    }
                    it8 = portfolioAdditionalInformation.getPerformanceBefore().getMean().iterator();
                    while (it8.hasNext()) {
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                } catch (RaiseCancellationException e17) {
                    e = e17;
                    defaultRaise = defaultRaise7;
                    defaultRaise.complete();
                    right = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    PortfolioSelectorViewModel portfolioSelectorViewModel522222222222222 = this.this$0;
                    if (right instanceof Either.Right) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th17) {
                    th = th17;
                    defaultRaise = defaultRaise7;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable invokeSuspend$lambda$12$lambda$9(UIPortfolio uIPortfolio) {
        return Boolean.valueOf(!uIPortfolio.isEligibleForThemes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable invokeSuspend$lambda$12$lambda$10(UIPortfolio uIPortfolio) {
        return Integer.valueOf(uIPortfolio.getProductType().getOrder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable invokeSuspend$lambda$12$lambda$11(UIPortfolio uIPortfolio) {
        return uIPortfolio.getName();
    }
}
