package com.moneyfarm.sections.instrument.corporateactions;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenState;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateActionDetailsMainViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel$reload$1", f = "CorporateActionDetailsMainViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {97, 100, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 115}, m = "invokeSuspend", n = {"$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-CorporateActionDetailsMainViewModel$reload$1$1", "$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", "instrument", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-CorporateActionDetailsMainViewModel$reload$1$1", "$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", "instrument", "corporateAction", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-CorporateActionDetailsMainViewModel$reload$1$1", "$this$launch", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", "instrument", "corporateAction", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-CorporateActionDetailsMainViewModel$reload$1$1"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainViewModel$reload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ CorporateActionDetailsMainViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionDetailsMainViewModel$reload$1(CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, Continuation<? super CorporateActionDetailsMainViewModel$reload$1> continuation) {
        super(2, continuation);
        this.this$0 = corporateActionDetailsMainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CorporateActionDetailsMainViewModel$reload$1 corporateActionDetailsMainViewModel$reload$1 = new CorporateActionDetailsMainViewModel$reload$1(this.this$0, continuation);
        corporateActionDetailsMainViewModel$reload$1.L$0 = obj;
        return corporateActionDetailsMainViewModel$reload$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CorporateActionDetailsMainViewModel$reload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(1:2)|(1:(1:(1:(1:(19:8|9|10|11|(1:13)(2:51|(2:53|54))|14|(1:16)(1:50)|17|(3:19|(1:21)(1:45)|22)(2:46|(2:48|49))|23|24|25|26|(1:44)(1:30)|31|32|(1:34)(2:38|(1:40)(2:41|42))|35|36)(2:55|56))(17:57|58|59|60|(1:74)(1:66)|67|(1:69)(2:70|(2:72|73))|24|25|26|(1:28)|44|31|32|(0)(0)|35|36))(7:75|76|77|78|79|80|(3:82|(2:84|(1:86)(16:88|60|(1:62)|74|67|(0)(0)|24|25|26|(0)|44|31|32|(0)(0)|35|36))(2:89|(18:91|11|(0)(0)|14|(0)(0)|17|(0)(0)|23|24|25|26|(0)|44|31|32|(0)(0)|35|36))|87)(9:92|26|(0)|44|31|32|(0)(0)|35|36)))(4:103|104|105|106))(2:120|(2:122|123)(5:124|125|126|(1:128)|87))|107|108|(4:110|79|80|(0)(0))|87|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x033e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x033f, code lost:
    
        r2 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x028e A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02b1 A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02bc A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0319 A[Catch: all -> 0x0066, RaiseCancellationException -> 0x0069, TryCatch #6 {all -> 0x0066, blocks: (B:9:0x0036, B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:25:0x02ec, B:26:0x0305, B:28:0x0319, B:31:0x032b, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:58:0x005d, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02e4 A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TRY_LEAVE, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02a5 A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020f A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022d A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a7 A[Catch: all -> 0x0066, RaiseCancellationException -> 0x033b, TryCatch #4 {RaiseCancellationException -> 0x033b, blocks: (B:11:0x0288, B:13:0x028e, B:14:0x02a9, B:16:0x02b1, B:17:0x02b8, B:19:0x02bc, B:21:0x02c6, B:22:0x02dc, B:46:0x02e4, B:48:0x02f3, B:49:0x02f8, B:51:0x02a5, B:53:0x02f9, B:54:0x02fe, B:60:0x01eb, B:62:0x01f5, B:64:0x01fd, B:66:0x0205, B:67:0x020b, B:69:0x020f, B:70:0x022d, B:72:0x0236, B:73:0x023b, B:80:0x0197, B:82:0x01a7, B:84:0x01b1, B:89:0x023c), top: B:79:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ff  */
    /* JADX WARN: Type inference failed for: r11v6, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r15v8, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.flow.MutableStateFlow] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r7v10, types: [kotlinx.coroutines.flow.MutableStateFlow] */
    /* JADX WARN: Type inference failed for: r7v13, types: [kotlinx.coroutines.flow.MutableStateFlow] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, kotlinx.coroutines.flow.MutableStateFlow] */
    /* JADX WARN: Type inference failed for: r8v10, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        Either left;
        ?? r2;
        LiveDataResult failure;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        ?? r8;
        Deferred async$default;
        Object await;
        int i;
        int i2;
        DefaultRaise defaultRaise3;
        DefaultRaise defaultRaise4;
        DefaultRaise defaultRaise5;
        int i3;
        CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel;
        int i4;
        int i5;
        Deferred async$default2;
        Object await2;
        ?? r7;
        int i6;
        DetailedInstrumentEntity detailedInstrumentEntity;
        CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel2;
        DefaultRaise defaultRaise6;
        Raise raise;
        CorporateActionEntity corporateActionEntity;
        CorporateActionDetailsMainScreenState.ElectOptions electOptions;
        Instant instant;
        Instant instant2;
        InstrumentRepository instrumentRepository;
        Object calculateElectionOptions;
        CorporateActionEntity corporateActionEntity2;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        InstrumentRepository instrumentRepository2;
        UserDataSource userDataSource;
        Instant instant3;
        Object productPortfolioElectionOptions;
        Either.Right right;
        Triple triple;
        CorporateActionElectionOptionEntity corporateActionElectionOptionEntity;
        CorporateActionDetailsMainScreenState.Header mapToHeader;
        List mapToEntries;
        CorporateActionDetailsMainScreenState.ElectOptions electOptions2;
        boolean z;
        Either.Right right2;
        CorporateActionElectionOptionEntity takeDefaultOption;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = this.label;
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (RaiseCancellationException e) {
            e = e;
        }
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiStateFlow;
            if (mutableStateFlow.getValue() instanceof LiveDataResult.Loading) {
                return Unit.INSTANCE;
            }
            mutableStateFlow2 = this.this$0._uiStateFlow;
            mutableStateFlow2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            r8 = this.this$0._uiStateFlow;
            CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel3 = this.this$0;
            DefaultRaise defaultRaise7 = new DefaultRaise(false);
            try {
                DefaultRaise defaultRaise8 = defaultRaise7;
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CorporateActionDetailsMainViewModel$reload$1$1$instrument$1(corporateActionDetailsMainViewModel3, null), 3, null);
                this.L$0 = coroutineScope;
                this.L$1 = corporateActionDetailsMainViewModel3;
                this.L$2 = defaultRaise7;
                this.L$3 = defaultRaise8;
                this.L$4 = defaultRaise8;
                this.L$5 = r8;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                await = async$default.await(this);
                if (await != coroutine_suspended) {
                    i = 0;
                    i2 = 0;
                    defaultRaise3 = defaultRaise8;
                    defaultRaise4 = defaultRaise3;
                    defaultRaise5 = defaultRaise7;
                    i3 = 0;
                    corporateActionDetailsMainViewModel = corporateActionDetailsMainViewModel3;
                    i4 = 0;
                }
                return coroutine_suspended;
            } catch (RaiseCancellationException e2) {
                e = e2;
                coroutineScope = r8;
                defaultRaise2 = defaultRaise7;
                defaultRaise2.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                r2 = coroutineScope;
                if (!(left instanceof Either.Right)) {
                }
                r2.setValue(failure);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                defaultRaise = defaultRaise7;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        }
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    MutableStateFlow mutableStateFlow3 = (MutableStateFlow) this.L$5;
                    corporateActionEntity2 = (CorporateActionEntity) this.L$4;
                    detailedInstrumentEntity2 = (DetailedInstrumentEntity) this.L$3;
                    defaultRaise2 = (DefaultRaise) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    productPortfolioElectionOptions = obj;
                    r7 = mutableStateFlow3;
                    instant3 = null;
                    right = (Either) productPortfolioElectionOptions;
                    List list = (List) right.getOrNull();
                    instant = (list != null || (triple = (Triple) CollectionsKt.firstOrNull(list)) == null || (corporateActionElectionOptionEntity = (CorporateActionElectionOptionEntity) triple.getThird()) == null) ? instant3 : corporateActionElectionOptionEntity.getReplyDeadline();
                    if (!(right instanceof Either.Right)) {
                        right = new Either.Right(CorporateActionDetailsMainScreenState.ElectOptions.Multiple.m19097boximpl(CorporateActionDetailsMainScreenState.ElectOptions.Multiple.m19098constructorimpl(CorporateActionDetailsMainViewModel.INSTANCE.mapToUIModels((List) ((Either.Right) right).getValue()))));
                    } else if (!(right instanceof Either.Left)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    detailedInstrumentEntity = detailedInstrumentEntity2;
                    coroutineScope = r7;
                    corporateActionEntity = corporateActionEntity2;
                    electOptions = (CorporateActionDetailsMainScreenState.ElectOptions) right.getOrNull();
                    mapToHeader = CorporateActionDetailsMainViewModel.INSTANCE.mapToHeader(detailedInstrumentEntity);
                    mapToEntries = CorporateActionDetailsMainViewModel.INSTANCE.mapToEntries(corporateActionEntity, instant, electOptions);
                    String narrativeFileUrl = corporateActionEntity.getNarrativeFileUrl();
                    if (instant == null) {
                    }
                    electOptions2 = electOptions;
                    z = false;
                    CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState = new CorporateActionDetailsMainScreenState(mapToHeader, mapToEntries, electOptions2, narrativeFileUrl, z);
                    defaultRaise2.complete();
                    left = new Either.Right(corporateActionDetailsMainScreenState);
                    r2 = coroutineScope;
                    if (!(left instanceof Either.Right)) {
                    }
                    r2.setValue(failure);
                    return Unit.INSTANCE;
                }
                if (i7 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MutableStateFlow mutableStateFlow4 = (MutableStateFlow) this.L$6;
                corporateActionEntity2 = (CorporateActionEntity) this.L$5;
                detailedInstrumentEntity2 = (DetailedInstrumentEntity) this.L$4;
                defaultRaise2 = (DefaultRaise) this.L$2;
                corporateActionDetailsMainViewModel2 = (CorporateActionDetailsMainViewModel) this.L$1;
                ResultKt.throwOnFailure(obj);
                r7 = mutableStateFlow4;
                instant2 = null;
                calculateElectionOptions = obj;
                right2 = (Either) calculateElectionOptions;
                if (!(right2 instanceof Either.Right)) {
                    takeDefaultOption = CorporateActionDetailsMainViewModel.INSTANCE.takeDefaultOption((List) ((Either.Right) right2).getValue());
                    right2 = new Either.Right(takeDefaultOption);
                } else if (!(right2 instanceof Either.Left)) {
                    throw new NoWhenBranchMatchedException();
                }
                CorporateActionElectionOptionEntity corporateActionElectionOptionEntity2 = (CorporateActionElectionOptionEntity) right2.getOrNull();
                Instant replyDeadline = corporateActionElectionOptionEntity2 == null ? corporateActionElectionOptionEntity2.getReplyDeadline() : instant2;
                if (!(right2 instanceof Either.Right)) {
                    CorporateActionElectionOptionEntity corporateActionElectionOptionEntity3 = (CorporateActionElectionOptionEntity) ((Either.Right) right2).getValue();
                    right2 = new Either.Right(corporateActionElectionOptionEntity3 != null ? new CorporateActionDetailsMainScreenState.ElectOptions.Single(corporateActionDetailsMainViewModel2.getRoute().getPortfolioId(), CorporateActionDetailsMainViewModel.INSTANCE.mapToUIModel(corporateActionElectionOptionEntity3)) : instant2);
                } else if (!(right2 instanceof Either.Left)) {
                    throw new NoWhenBranchMatchedException();
                }
                right = right2;
                instant = replyDeadline;
                detailedInstrumentEntity = detailedInstrumentEntity2;
                coroutineScope = r7;
                corporateActionEntity = corporateActionEntity2;
                electOptions = (CorporateActionDetailsMainScreenState.ElectOptions) right.getOrNull();
                mapToHeader = CorporateActionDetailsMainViewModel.INSTANCE.mapToHeader(detailedInstrumentEntity);
                mapToEntries = CorporateActionDetailsMainViewModel.INSTANCE.mapToEntries(corporateActionEntity, instant, electOptions);
                String narrativeFileUrl2 = corporateActionEntity.getNarrativeFileUrl();
                if (instant == null && CorporateActionDetailsMainViewModel.INSTANCE.isExpired(instant)) {
                    electOptions2 = electOptions;
                    z = true;
                } else {
                    electOptions2 = electOptions;
                    z = false;
                }
                CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState2 = new CorporateActionDetailsMainScreenState(mapToHeader, mapToEntries, electOptions2, narrativeFileUrl2, z);
                defaultRaise2.complete();
                left = new Either.Right(corporateActionDetailsMainScreenState2);
                r2 = coroutineScope;
                if (!(left instanceof Either.Right)) {
                    failure = new LiveDataResult.Success((CorporateActionDetailsMainScreenState) ((Either.Right) left).getValue());
                } else if (left instanceof Either.Left) {
                    failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) left).getValue());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                r2.setValue(failure);
                return Unit.INSTANCE;
            }
            int i8 = this.I$3;
            int i9 = this.I$2;
            int i10 = this.I$1;
            int i11 = this.I$0;
            r7 = (MutableStateFlow) this.L$6;
            detailedInstrumentEntity = (DetailedInstrumentEntity) this.L$5;
            raise = (Raise) this.L$4;
            ?? r15 = (Raise) this.L$3;
            DefaultRaise defaultRaise9 = (DefaultRaise) this.L$2;
            CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel4 = (CorporateActionDetailsMainViewModel) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                i4 = i9;
                defaultRaise2 = defaultRaise9;
                defaultRaise6 = r15;
                i5 = i11;
                i6 = i10;
                corporateActionDetailsMainViewModel2 = corporateActionDetailsMainViewModel4;
                i3 = i8;
                await2 = obj;
                try {
                    corporateActionEntity = (CorporateActionEntity) raise.bind((Either) await2);
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    coroutineScope = r7;
                    defaultRaise2.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    r2 = coroutineScope;
                    if (!(left instanceof Either.Right)) {
                    }
                    r2.setValue(failure);
                    return Unit.INSTANCE;
                }
            } catch (RaiseCancellationException e4) {
                e = e4;
                coroutineScope = r7;
                defaultRaise2 = defaultRaise9;
                defaultRaise2.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                r2 = coroutineScope;
                if (!(left instanceof Either.Right)) {
                }
                r2.setValue(failure);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                defaultRaise = defaultRaise9;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            if (corporateActionEntity.getType() != CorporateActionEntity.Type.Voluntary) {
                if (corporateActionDetailsMainViewModel2.getRoute().getPortfolioId() != null) {
                    instant2 = null;
                    instrumentRepository = corporateActionDetailsMainViewModel2.instrumentRepository;
                    String instrumentId = corporateActionDetailsMainViewModel2.getRoute().getInstrumentId();
                    String corporateActionId = corporateActionDetailsMainViewModel2.getRoute().getCorporateActionId();
                    String portfolioId = corporateActionDetailsMainViewModel2.getRoute().getPortfolioId();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = corporateActionDetailsMainViewModel2;
                    this.L$2 = defaultRaise2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise6);
                    this.L$4 = detailedInstrumentEntity;
                    this.L$5 = corporateActionEntity;
                    this.L$6 = r7;
                    this.I$0 = i5;
                    this.I$1 = i6;
                    this.I$2 = i4;
                    this.I$3 = i3;
                    this.label = 4;
                    calculateElectionOptions = instrumentRepository.calculateElectionOptions(instrumentId, corporateActionId, portfolioId, this);
                    if (calculateElectionOptions != coroutine_suspended) {
                        corporateActionEntity2 = corporateActionEntity;
                        detailedInstrumentEntity2 = detailedInstrumentEntity;
                        right2 = (Either) calculateElectionOptions;
                        if (!(right2 instanceof Either.Right)) {
                        }
                        CorporateActionElectionOptionEntity corporateActionElectionOptionEntity22 = (CorporateActionElectionOptionEntity) right2.getOrNull();
                        if (corporateActionElectionOptionEntity22 == null) {
                        }
                        if (!(right2 instanceof Either.Right)) {
                        }
                        right = right2;
                        instant = replyDeadline;
                        detailedInstrumentEntity = detailedInstrumentEntity2;
                        coroutineScope = r7;
                        corporateActionEntity = corporateActionEntity2;
                        electOptions = (CorporateActionDetailsMainScreenState.ElectOptions) right.getOrNull();
                        mapToHeader = CorporateActionDetailsMainViewModel.INSTANCE.mapToHeader(detailedInstrumentEntity);
                        mapToEntries = CorporateActionDetailsMainViewModel.INSTANCE.mapToEntries(corporateActionEntity, instant, electOptions);
                        String narrativeFileUrl22 = corporateActionEntity.getNarrativeFileUrl();
                        if (instant == null) {
                        }
                        electOptions2 = electOptions;
                        z = false;
                        CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState22 = new CorporateActionDetailsMainScreenState(mapToHeader, mapToEntries, electOptions2, narrativeFileUrl22, z);
                        defaultRaise2.complete();
                        left = new Either.Right(corporateActionDetailsMainScreenState22);
                        r2 = coroutineScope;
                        if (!(left instanceof Either.Right)) {
                        }
                        r2.setValue(failure);
                        return Unit.INSTANCE;
                    }
                } else {
                    CorporateActionDetailsMainViewModel.Companion companion = CorporateActionDetailsMainViewModel.INSTANCE;
                    CorporateActionDetailsRoute.Main route = corporateActionDetailsMainViewModel2.getRoute();
                    instrumentRepository2 = corporateActionDetailsMainViewModel2.instrumentRepository;
                    userDataSource = corporateActionDetailsMainViewModel2.userDataSource;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = defaultRaise2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise6);
                    this.L$3 = detailedInstrumentEntity;
                    this.L$4 = corporateActionEntity;
                    this.L$5 = r7;
                    instant3 = null;
                    this.L$6 = null;
                    this.I$0 = i5;
                    this.I$1 = i6;
                    this.I$2 = i4;
                    this.I$3 = i3;
                    this.label = 3;
                    productPortfolioElectionOptions = companion.getProductPortfolioElectionOptions(route, instrumentRepository2, userDataSource, this);
                    if (productPortfolioElectionOptions != coroutine_suspended) {
                        corporateActionEntity2 = corporateActionEntity;
                        detailedInstrumentEntity2 = detailedInstrumentEntity;
                        right = (Either) productPortfolioElectionOptions;
                        List list2 = (List) right.getOrNull();
                        if (list2 != null) {
                        }
                        if (!(right instanceof Either.Right)) {
                        }
                        detailedInstrumentEntity = detailedInstrumentEntity2;
                        coroutineScope = r7;
                        corporateActionEntity = corporateActionEntity2;
                        electOptions = (CorporateActionDetailsMainScreenState.ElectOptions) right.getOrNull();
                        mapToHeader = CorporateActionDetailsMainViewModel.INSTANCE.mapToHeader(detailedInstrumentEntity);
                        mapToEntries = CorporateActionDetailsMainViewModel.INSTANCE.mapToEntries(corporateActionEntity, instant, electOptions);
                        String narrativeFileUrl222 = corporateActionEntity.getNarrativeFileUrl();
                        if (instant == null) {
                        }
                        electOptions2 = electOptions;
                        z = false;
                        CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState222 = new CorporateActionDetailsMainScreenState(mapToHeader, mapToEntries, electOptions2, narrativeFileUrl222, z);
                        defaultRaise2.complete();
                        left = new Either.Right(corporateActionDetailsMainScreenState222);
                        r2 = coroutineScope;
                        if (!(left instanceof Either.Right)) {
                        }
                        r2.setValue(failure);
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
            coroutineScope = r7;
            electOptions = null;
            instant = null;
            mapToHeader = CorporateActionDetailsMainViewModel.INSTANCE.mapToHeader(detailedInstrumentEntity);
            mapToEntries = CorporateActionDetailsMainViewModel.INSTANCE.mapToEntries(corporateActionEntity, instant, electOptions);
            String narrativeFileUrl2222 = corporateActionEntity.getNarrativeFileUrl();
            if (instant == null) {
            }
            electOptions2 = electOptions;
            z = false;
            CorporateActionDetailsMainScreenState corporateActionDetailsMainScreenState2222 = new CorporateActionDetailsMainScreenState(mapToHeader, mapToEntries, electOptions2, narrativeFileUrl2222, z);
            defaultRaise2.complete();
            left = new Either.Right(corporateActionDetailsMainScreenState2222);
            r2 = coroutineScope;
            if (!(left instanceof Either.Right)) {
            }
            r2.setValue(failure);
            return Unit.INSTANCE;
        }
        int i12 = this.I$3;
        int i13 = this.I$2;
        i = this.I$1;
        i2 = this.I$0;
        ?? r72 = (MutableStateFlow) this.L$5;
        ?? r82 = (Raise) this.L$4;
        ?? r11 = (Raise) this.L$3;
        defaultRaise5 = (DefaultRaise) this.L$2;
        CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel5 = (CorporateActionDetailsMainViewModel) this.L$1;
        try {
            try {
                ResultKt.throwOnFailure(obj);
                corporateActionDetailsMainViewModel = corporateActionDetailsMainViewModel5;
                i4 = i13;
                defaultRaise3 = r82;
                r8 = r72;
                defaultRaise4 = r11;
                i3 = i12;
                await = obj;
            } catch (RaiseCancellationException e5) {
                e = e5;
                coroutineScope = r72;
                defaultRaise2 = defaultRaise5;
                defaultRaise2.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                r2 = coroutineScope;
                if (!(left instanceof Either.Right)) {
                }
                r2.setValue(failure);
                return Unit.INSTANCE;
            }
        } catch (Throwable th4) {
            th = th4;
            defaultRaise = defaultRaise5;
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        DetailedInstrumentEntity detailedInstrumentEntity3 = (DetailedInstrumentEntity) defaultRaise3.bind((Either) await);
        DefaultRaise defaultRaise10 = defaultRaise4;
        int i14 = i;
        i5 = i2;
        async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CorporateActionDetailsMainViewModel$reload$1$1$corporateAction$1(corporateActionDetailsMainViewModel, null), 3, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = corporateActionDetailsMainViewModel;
        this.L$2 = defaultRaise5;
        this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise10);
        this.L$4 = defaultRaise10;
        this.L$5 = detailedInstrumentEntity3;
        this.L$6 = r8;
        this.I$0 = i5;
        this.I$1 = i14;
        this.I$2 = i4;
        this.I$3 = i3;
        this.label = 2;
        await2 = async$default2.await(this);
        if (await2 != coroutine_suspended) {
            r7 = r8;
            i6 = i14;
            detailedInstrumentEntity = detailedInstrumentEntity3;
            corporateActionDetailsMainViewModel2 = corporateActionDetailsMainViewModel;
            defaultRaise6 = defaultRaise10;
            defaultRaise2 = defaultRaise5;
            raise = defaultRaise6;
            corporateActionEntity = (CorporateActionEntity) raise.bind((Either) await2);
            if (corporateActionEntity.getType() != CorporateActionEntity.Type.Voluntary) {
            }
        }
        return coroutine_suspended;
    }
}
