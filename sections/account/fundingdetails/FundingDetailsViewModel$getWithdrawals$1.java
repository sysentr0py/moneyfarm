package com.moneyfarm.sections.account.fundingdetails;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$getWithdrawals$1", f = "FundingDetailsViewModel.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {391, 400, TypedValues.CycleType.TYPE_CURVE_FIT, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 404}, m = "invokeSuspend", n = {"ctaRoute", "ctaRoute", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-FundingDetailsViewModel$getWithdrawals$1$1", "ctaRoute", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "platform", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-FundingDetailsViewModel$getWithdrawals$1$1", "ctaRoute", "this_$iv", OnfidoLauncher.KEY_RESULT, "newState", "$i$f$fold", "$i$a$-fold-FundingDetailsViewModel$getWithdrawals$1$3", "ctaRoute", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-FundingDetailsViewModel$getWithdrawals$1$2"}, s = {"L$0", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$getWithdrawals$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$getWithdrawals$1(FundingDetailsViewModel fundingDetailsViewModel, Continuation<? super FundingDetailsViewModel$getWithdrawals$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsViewModel$getWithdrawals$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$getWithdrawals$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(1:(1:(1:(1:(1:(3:8|9|10)(2:12|13))(5:14|15|(1:17)|9|10))(8:18|19|20|21|22|23|(4:25|(1:27)(1:32)|28|(5:30|15|(0)|9|10))(2:33|(1:35)(2:37|38))|31))(8:45|46|47|48|49|50|(4:52|22|23|(0)(0))|31))(1:64))(1:73)|65|66|67|(4:69|49|50|(0))|31|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0243, code lost:
    
        if (r0.emit(r5, r16) == r2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015e, code lost:
    
        r6 = r7;
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00d0, code lost:
    
        if (r9.emit(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState.Withdrawals(kotlin.collections.CollectionsKt.emptyList(), true, r0), r16) == r2) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013a  */
    /* JADX WARN: Type inference failed for: r0v43, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r10v12, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r11v7, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r9v14, types: [com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AppRoute.RouteToWithdrawalRequest routeToWithdrawalRequest;
        MutableStateFlow mutableStateFlow;
        AppRoute.RouteToWithdrawalRequest routeToWithdrawalRequest2;
        FundingDetailsViewModel fundingDetailsViewModel;
        DefaultRaise defaultRaise;
        AppRoute.RouteToWithdrawalRequest routeToWithdrawalRequest3;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        UserDataSource userDataSource;
        Object user;
        AppRoute.RouteToWithdrawalRequest routeToWithdrawalRequest4;
        int i;
        int i2;
        int i3;
        int i4;
        FundingDetailsViewModel fundingDetailsViewModel2;
        DefaultRaise defaultRaise4;
        PaymentRepository paymentRepository;
        Object withdrawals;
        Either.Left left;
        MutableStateFlow mutableStateFlow2;
        Comparator comparator;
        FundingDetailsState.Withdrawals withdrawals2;
        MutableStateFlow mutableStateFlow3;
        FundingDetailsViewModel fundingDetailsViewModel3;
        FundingDetailsState fundingDetailsState;
        Trackers trackers;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                routeToWithdrawalRequest = new AppRoute.RouteToWithdrawalRequest();
                mutableStateFlow = this.this$0._state;
                this.L$0 = routeToWithdrawalRequest;
                this.label = 1;
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = this.I$3;
                        int i7 = this.I$2;
                        int i8 = this.I$1;
                        int i9 = this.I$0;
                        ?? r10 = (Raise) this.L$4;
                        ?? r11 = (Raise) this.L$3;
                        DefaultRaise defaultRaise5 = (DefaultRaise) this.L$2;
                        FundingDetailsViewModel fundingDetailsViewModel4 = (FundingDetailsViewModel) this.L$1;
                        routeToWithdrawalRequest4 = (AppRoute.RouteToWithdrawalRequest) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i4 = i9;
                            defaultRaise = defaultRaise5;
                            fundingDetailsViewModel2 = fundingDetailsViewModel4;
                            defaultRaise4 = r10;
                            defaultRaise3 = r11;
                            i3 = i8;
                            i2 = i7;
                            i = i6;
                            user = obj;
                            try {
                                PlatformEntity platform = ((UserEntity) defaultRaise4.bind((Either) user)).getPlatform();
                                paymentRepository = fundingDetailsViewModel2.paymentRepository;
                                this.L$0 = routeToWithdrawalRequest4;
                                this.L$1 = defaultRaise;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                                this.L$3 = defaultRaise3;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(platform);
                                this.I$0 = i4;
                                this.I$1 = i3;
                                this.I$2 = i2;
                                this.I$3 = i;
                                this.label = 3;
                                withdrawals = paymentRepository.getWithdrawals(platform, this);
                            } catch (RaiseCancellationException e) {
                                e = e;
                                defaultRaise2 = defaultRaise;
                                routeToWithdrawalRequest3 = routeToWithdrawalRequest4;
                                defaultRaise2.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                FundingDetailsViewModel fundingDetailsViewModel5 = this.this$0;
                                if (!(left instanceof Either.Right)) {
                                }
                                return coroutine_suspended;
                            }
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise2 = defaultRaise5;
                            routeToWithdrawalRequest3 = routeToWithdrawalRequest4;
                            defaultRaise2.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                            FundingDetailsViewModel fundingDetailsViewModel52 = this.this$0;
                            if (!(left instanceof Either.Right)) {
                            }
                            return coroutine_suspended;
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise2 = defaultRaise5;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        if (withdrawals != coroutine_suspended) {
                            defaultRaise2 = defaultRaise;
                            routeToWithdrawalRequest3 = routeToWithdrawalRequest4;
                            List list = (List) defaultRaise3.bind((Either) withdrawals);
                            defaultRaise2.complete();
                            left = new Either.Right(list);
                            FundingDetailsViewModel fundingDetailsViewModel522 = this.this$0;
                            if (!(left instanceof Either.Right)) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i5 != 3) {
                        if (i5 != 4) {
                            if (i5 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        fundingDetailsState = (FundingDetailsState) this.L$4;
                        fundingDetailsViewModel3 = (FundingDetailsViewModel) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        if (fundingDetailsState instanceof FundingDetailsState.Withdrawals) {
                            trackers = fundingDetailsViewModel3.trackers;
                            Trackers.trackScreen$default(trackers, TrackableScreen.FundingDetailsWithdrawals, null, null, null, 8, null);
                        }
                        return Unit.INSTANCE;
                    }
                    ?? r0 = (Raise) this.L$3;
                    defaultRaise2 = (DefaultRaise) this.L$1;
                    routeToWithdrawalRequest3 = (AppRoute.RouteToWithdrawalRequest) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        defaultRaise3 = r0;
                        withdrawals = obj;
                        List list2 = (List) defaultRaise3.bind((Either) withdrawals);
                        defaultRaise2.complete();
                        left = new Either.Right(list2);
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        FundingDetailsViewModel fundingDetailsViewModel5222 = this.this$0;
                        if (!(left instanceof Either.Right)) {
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    FundingDetailsViewModel fundingDetailsViewModel52222 = this.this$0;
                    if (!(left instanceof Either.Right)) {
                        List list3 = (List) ((Either.Right) left).getValue();
                        if (!list3.isEmpty()) {
                            comparator = FundingDetailsViewModel.WITHDRAWALS_ORDER;
                            withdrawals2 = new FundingDetailsState.Withdrawals(CollectionsKt.reversed(CollectionsKt.sortedWith(list3, comparator)), false, routeToWithdrawalRequest3);
                        } else {
                            withdrawals2 = new FundingDetailsState.Empty(HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01"), MfSSmithersKey.INSTANCE.m17623getWithdrawalsPlaceholderEmptyTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m17622getWithdrawalsPlaceholderEmptyMarkdownJxLJQgU(), MfSSmithersKey.INSTANCE.m17621getWithdrawalsPlaceholderEmptyCtaJxLJQgU(), routeToWithdrawalRequest3, null);
                        }
                        mutableStateFlow3 = fundingDetailsViewModel52222._state;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeToWithdrawalRequest3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(left);
                        this.L$2 = fundingDetailsViewModel52222;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(list3);
                        this.L$4 = withdrawals2;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 4;
                        if (mutableStateFlow3.emit(withdrawals2, this) != coroutine_suspended) {
                            fundingDetailsViewModel3 = fundingDetailsViewModel52222;
                            fundingDetailsState = withdrawals2;
                            if (fundingDetailsState instanceof FundingDetailsState.Withdrawals) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else if (left instanceof Either.Left) {
                        MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) left).getValue();
                        mutableStateFlow2 = fundingDetailsViewModel52222._state;
                        FundingDetailsState.Error error = new FundingDetailsState.Error(FundingDetailsIntent.GetWithdrawals.INSTANCE);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(routeToWithdrawalRequest3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(left);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 5;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return coroutine_suspended;
                }
                routeToWithdrawalRequest = (AppRoute.RouteToWithdrawalRequest) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            defaultRaise3 = defaultRaise;
            userDataSource = fundingDetailsViewModel.userDataSource;
            this.L$0 = routeToWithdrawalRequest2;
            this.L$1 = fundingDetailsViewModel;
            this.L$2 = defaultRaise;
            this.L$3 = defaultRaise3;
            this.L$4 = defaultRaise3;
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.I$3 = 0;
            this.label = 2;
            user = userDataSource.getUser(this);
            if (user != coroutine_suspended) {
                routeToWithdrawalRequest4 = routeToWithdrawalRequest2;
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                fundingDetailsViewModel2 = fundingDetailsViewModel;
                defaultRaise4 = defaultRaise3;
                PlatformEntity platform2 = ((UserEntity) defaultRaise4.bind((Either) user)).getPlatform();
                paymentRepository = fundingDetailsViewModel2.paymentRepository;
                this.L$0 = routeToWithdrawalRequest4;
                this.L$1 = defaultRaise;
                this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                this.L$3 = defaultRaise3;
                this.L$4 = SpillingKt.nullOutSpilledVariable(platform2);
                this.I$0 = i4;
                this.I$1 = i3;
                this.I$2 = i2;
                this.I$3 = i;
                this.label = 3;
                withdrawals = paymentRepository.getWithdrawals(platform2, this);
                if (withdrawals != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            defaultRaise2 = defaultRaise;
            defaultRaise2.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        routeToWithdrawalRequest2 = routeToWithdrawalRequest;
        fundingDetailsViewModel = this.this$0;
        defaultRaise = new DefaultRaise(false);
    }
}
