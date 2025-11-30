package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.salesforce.marketingcloud.push.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchLifeInsuranceStatus$1", f = "InvestmentsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {534, 537}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InvestmentsViewModel$fetchLifeInsuranceStatus$1$result$1", "$i$a$-let-InvestmentsViewModel$fetchLifeInsuranceStatus$1$result$1$lfEntity$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "lfEntity", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InvestmentsViewModel$fetchLifeInsuranceStatus$1$result$1"}, s = {"L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$fetchLifeInsuranceStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $applicationId;
    final /* synthetic */ String $lifeInsuranceId;
    final /* synthetic */ String $portfolioName;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchLifeInsuranceStatus$1(InvestmentsViewModel investmentsViewModel, String str, String str2, String str3, Continuation<? super InvestmentsViewModel$fetchLifeInsuranceStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$lifeInsuranceId = str;
        this.$applicationId = str2;
        this.$portfolioName = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$fetchLifeInsuranceStatus$1(this.this$0, this.$lifeInsuranceId, this.$applicationId, this.$portfolioName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$fetchLifeInsuranceStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(1:(1:(8:5|6|7|8|9|10|(4:11|(1:13)(1:47)|(6:17|(2:18|(2:20|(1:36)(1:25))(2:38|39))|26|(1:28)(1:34)|(1:30)(1:33)|(1:32))|40)|44)(2:60|61))(4:62|63|64|65))(4:86|87|88|(2:90|(2:92|76)(1:93))(9:94|67|(1:80)|71|72|73|74|(5:77|9|10|(4:11|(0)(0)|(7:15|17|(3:18|(0)(0)|36)|26|(0)(0)|(0)(0)|(0))|40)|44)|76))|66|67|(1:69)|80|71|72|73|74|(0)|76|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0127, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0110  */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v9, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v10, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final InvestmentsViewModel investmentsViewModel;
        final String str;
        DefaultRaise defaultRaise;
        int i;
        DefaultRaise defaultRaise2;
        int i2;
        int i3;
        int i4;
        LifeInsuranceEntity lifeInsuranceEntity;
        LifeInsuranceRepository lifeInsuranceRepository;
        Object lifeInsurance;
        int i5;
        int i6;
        DefaultRaise defaultRaise3;
        InvestmentsViewModel investmentsViewModel2;
        int i7;
        String str2;
        DefaultRaise defaultRaise4;
        LifeInsuranceApplicationBreadcrumbsUseCase lifeInsuranceApplicationBreadcrumbsUseCase;
        LiveDataResult.Success success;
        Object execute2;
        LifeInsuranceEntity lifeInsuranceEntity2;
        Raise raise;
        Either.Left left;
        DefaultRaise defaultRaise5;
        Throwable th;
        Either either;
        MutableStateFlow mutableStateFlow;
        InvestmentsViewModel investmentsViewModel3;
        String str3;
        String str4;
        Object value;
        LiveDataResult liveDataResult;
        LiveDataResult.Success success2;
        List list;
        Iterator it;
        Object obj2;
        LiveDataResult update;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = this.label;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            String str5 = this.$lifeInsuranceId;
            investmentsViewModel = this.this$0;
            str = this.$applicationId;
            i = 0;
            defaultRaise = new DefaultRaise(false);
            try {
                try {
                    defaultRaise2 = defaultRaise;
                } catch (Throwable th2) {
                    th = th2;
                    defaultRaise5 = defaultRaise;
                    defaultRaise5.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            } catch (RaiseCancellationException e) {
                e = e;
                success = null;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                either = left;
                mutableStateFlow = this.this$0.mDashboardCardsFlow;
                investmentsViewModel3 = this.this$0;
                str3 = this.$applicationId;
                str4 = this.$portfolioName;
                do {
                    value = mutableStateFlow.getValue();
                    liveDataResult = (LiveDataResult) value;
                    if (!(liveDataResult instanceof LiveDataResult.Success)) {
                    }
                    if (success2 != null) {
                    }
                } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
                return Unit.INSTANCE;
            }
            if (str5 == null) {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                lifeInsuranceEntity = null;
                lifeInsuranceApplicationBreadcrumbsUseCase = investmentsViewModel.lifeInsuranceApplicationBreadcrumbsUseCase;
                if (lifeInsuranceEntity != null || (r15 = lifeInsuranceEntity.getStatus()) == null) {
                    LifeInsuranceEntity.Status status = LifeInsuranceEntity.Status.Draft;
                }
                LifeInsuranceApplicationBreadcrumbsUseCase.Input input = new LifeInsuranceApplicationBreadcrumbsUseCase.Input(status, new InvestmentsViewModel$fetchLifeInsuranceStatus$1$result$1$1(investmentsViewModel), new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchLifeInsuranceStatus$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$2$lambda$1;
                        invokeSuspend$lambda$2$lambda$1 = InvestmentsViewModel$fetchLifeInsuranceStatus$1.invokeSuspend$lambda$2$lambda$1(InvestmentsViewModel.this, str);
                        return invokeSuspend$lambda$2$lambda$1;
                    }
                });
                this.L$0 = defaultRaise;
                this.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(lifeInsuranceEntity);
                this.L$3 = defaultRaise2;
                this.L$4 = lifeInsuranceEntity;
                success = null;
                this.L$5 = null;
                this.I$0 = i;
                this.I$1 = i2;
                this.I$2 = i3;
                this.I$3 = i4;
                this.label = 2;
                execute2 = lifeInsuranceApplicationBreadcrumbsUseCase.execute2(input, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>>) this);
                if (execute2 != coroutine_suspended) {
                    lifeInsuranceEntity2 = lifeInsuranceEntity;
                    raise = defaultRaise2;
                    Pair pair = TuplesKt.to(lifeInsuranceEntity2, raise.bind((Either) execute2));
                    defaultRaise.complete();
                    left = new Either.Right(pair);
                    either = left;
                    mutableStateFlow = this.this$0.mDashboardCardsFlow;
                    investmentsViewModel3 = this.this$0;
                    str3 = this.$applicationId;
                    str4 = this.$portfolioName;
                    do {
                        value = mutableStateFlow.getValue();
                        liveDataResult = (LiveDataResult) value;
                        if (!(liveDataResult instanceof LiveDataResult.Success)) {
                        }
                        if (success2 != null) {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                }
                            }
                            if (!(obj2 instanceof PortfolioApplicationRow)) {
                            }
                            if (r5 == 0) {
                            }
                            if (update != null) {
                            }
                        }
                    } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            lifeInsuranceRepository = investmentsViewModel.lifeInsuranceRepository;
            this.L$0 = investmentsViewModel;
            this.L$1 = str;
            this.L$2 = defaultRaise;
            this.L$3 = defaultRaise2;
            this.L$4 = SpillingKt.nullOutSpilledVariable(str5);
            this.L$5 = defaultRaise2;
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.I$3 = 0;
            this.I$4 = 0;
            this.label = 1;
            lifeInsurance = lifeInsuranceRepository.getLifeInsurance(str5, this);
            if (lifeInsurance == coroutine_suspended) {
                return coroutine_suspended;
            }
            i5 = 0;
            i6 = 0;
            defaultRaise3 = defaultRaise2;
            investmentsViewModel2 = investmentsViewModel;
            i7 = 0;
            str2 = str;
            defaultRaise4 = defaultRaise3;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lifeInsuranceEntity2 = (LifeInsuranceEntity) this.L$4;
                raise = (Raise) this.L$3;
                defaultRaise5 = (DefaultRaise) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    execute2 = obj;
                    defaultRaise = defaultRaise5;
                    success = null;
                    Pair pair2 = TuplesKt.to(lifeInsuranceEntity2, raise.bind((Either) execute2));
                    defaultRaise.complete();
                    left = new Either.Right(pair2);
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    defaultRaise = defaultRaise5;
                    success = null;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    either = left;
                    mutableStateFlow = this.this$0.mDashboardCardsFlow;
                    investmentsViewModel3 = this.this$0;
                    str3 = this.$applicationId;
                    str4 = this.$portfolioName;
                    do {
                        value = mutableStateFlow.getValue();
                        liveDataResult = (LiveDataResult) value;
                        if (!(liveDataResult instanceof LiveDataResult.Success)) {
                        }
                        if (success2 != null) {
                        }
                    } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise5.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                either = left;
                mutableStateFlow = this.this$0.mDashboardCardsFlow;
                investmentsViewModel3 = this.this$0;
                str3 = this.$applicationId;
                str4 = this.$portfolioName;
                do {
                    value = mutableStateFlow.getValue();
                    liveDataResult = (LiveDataResult) value;
                    success2 = !(liveDataResult instanceof LiveDataResult.Success) ? (LiveDataResult.Success) liveDataResult : success;
                    if (success2 != null && (list = (List) success2.getData()) != null) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = it.next();
                                AbsDashboardViewHolderModel absDashboardViewHolderModel = (AbsDashboardViewHolderModel) obj2;
                                if ((absDashboardViewHolderModel instanceof PortfolioApplicationRow) && Intrinsics.areEqual(((PortfolioApplicationRow) absDashboardViewHolderModel).getPortfolioApplicationId(), str3)) {
                                    break;
                                }
                            } else {
                                obj2 = success;
                                break;
                            }
                        }
                        ?? r5 = !(obj2 instanceof PortfolioApplicationRow) ? (PortfolioApplicationRow) obj2 : success;
                        update = r5 == 0 ? investmentsViewModel3.update((PortfolioApplicationRow) r5, str3, str4, (List<? extends AbsDashboardViewHolderModel>) list, (Either<? extends MfErrorEntity, ? extends Pair<LifeInsuranceEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>>) either) : success;
                        if (update != null) {
                            liveDataResult = update;
                        }
                    }
                } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
                return Unit.INSTANCE;
            }
            int i9 = this.I$3;
            i5 = this.I$2;
            int i10 = this.I$1;
            int i11 = this.I$0;
            ?? r8 = (Raise) this.L$5;
            ?? r9 = (Raise) this.L$3;
            DefaultRaise defaultRaise6 = (DefaultRaise) this.L$2;
            String str6 = (String) this.L$1;
            InvestmentsViewModel investmentsViewModel4 = (InvestmentsViewModel) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                i7 = i10;
                defaultRaise = defaultRaise6;
                defaultRaise3 = r8;
                investmentsViewModel2 = investmentsViewModel4;
                str2 = str6;
                defaultRaise4 = r9;
                i6 = i11;
                i = i9;
                lifeInsurance = obj;
            } catch (RaiseCancellationException e3) {
                e = e3;
                defaultRaise = defaultRaise6;
                success = null;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                either = left;
                mutableStateFlow = this.this$0.mDashboardCardsFlow;
                investmentsViewModel3 = this.this$0;
                str3 = this.$applicationId;
                str4 = this.$portfolioName;
                do {
                    value = mutableStateFlow.getValue();
                    liveDataResult = (LiveDataResult) value;
                    if (!(liveDataResult instanceof LiveDataResult.Success)) {
                    }
                    if (success2 != null) {
                    }
                } while (!mutableStateFlow.compareAndSet(value, liveDataResult));
                return Unit.INSTANCE;
            } catch (Throwable th4) {
                th = th4;
                defaultRaise5 = defaultRaise6;
                defaultRaise5.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        }
        lifeInsuranceEntity = (LifeInsuranceEntity) defaultRaise3.bind((Either) lifeInsurance);
        i4 = i;
        i = i6;
        i3 = i5;
        i2 = i7;
        defaultRaise2 = defaultRaise4;
        str = str2;
        investmentsViewModel = investmentsViewModel2;
        lifeInsuranceApplicationBreadcrumbsUseCase = investmentsViewModel.lifeInsuranceApplicationBreadcrumbsUseCase;
        if (lifeInsuranceEntity != null) {
        }
        LifeInsuranceEntity.Status status2 = LifeInsuranceEntity.Status.Draft;
        LifeInsuranceApplicationBreadcrumbsUseCase.Input input2 = new LifeInsuranceApplicationBreadcrumbsUseCase.Input(status2, new InvestmentsViewModel$fetchLifeInsuranceStatus$1$result$1$1(investmentsViewModel), new Function0() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchLifeInsuranceStatus$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$lambda$2$lambda$1;
                invokeSuspend$lambda$2$lambda$1 = InvestmentsViewModel$fetchLifeInsuranceStatus$1.invokeSuspend$lambda$2$lambda$1(InvestmentsViewModel.this, str);
                return invokeSuspend$lambda$2$lambda$1;
            }
        });
        this.L$0 = defaultRaise;
        this.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
        this.L$2 = SpillingKt.nullOutSpilledVariable(lifeInsuranceEntity);
        this.L$3 = defaultRaise2;
        this.L$4 = lifeInsuranceEntity;
        success = null;
        this.L$5 = null;
        this.I$0 = i;
        this.I$1 = i2;
        this.I$2 = i3;
        this.I$3 = i4;
        this.label = 2;
        execute2 = lifeInsuranceApplicationBreadcrumbsUseCase.execute2(input2, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>>) this);
        if (execute2 != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1(InvestmentsViewModel investmentsViewModel, String str) {
        Trackers trackers;
        LiveEvent mAppRouterNavigationLiveEvent;
        trackers = investmentsViewModel.trackers;
        trackers.trackEvent(new TrackableEvent.InsuranceApplicationSelected());
        mAppRouterNavigationLiveEvent = investmentsViewModel.getMAppRouterNavigationLiveEvent();
        mAppRouterNavigationLiveEvent.postValue(new AppRoute.RouteToLifeInsurancePortfolioApplication(str));
        return Unit.INSTANCE;
    }
}
