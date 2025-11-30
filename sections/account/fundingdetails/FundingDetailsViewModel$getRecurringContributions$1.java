package com.moneyfarm.sections.account.fundingdetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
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
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$getRecurringContributions$1", f = "FundingDetailsViewModel.kt", i = {0, 1, 2, 2, 3, 3, 3}, l = {169, 176, 178, 197}, m = "invokeSuspend", n = {"ctaRoute", "ctaRoute", "ctaRoute", OnfidoLauncher.KEY_RESULT, "ctaRoute", OnfidoLauncher.KEY_RESULT, "newState"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$getRecurringContributions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$getRecurringContributions$1(FundingDetailsViewModel fundingDetailsViewModel, Continuation<? super FundingDetailsViewModel$getRecurringContributions$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsViewModel$getRecurringContributions$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$getRecurringContributions$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b5, code lost:
    
        if (r2.emit(new com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState.Error(com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent.GetRecurringContributions.INSTANCE), r12) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        if (r13 == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x012b  */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        AppRoute.RouteToAddMoneyCallback routeToAddMoneyCallback;
        PaymentRepository paymentRepository;
        FundingDetailsState.RecurringContributions recurringContributions;
        MutableStateFlow mutableStateFlow2;
        FundingDetailsState fundingDetailsState;
        MutableStateFlow mutableStateFlow3;
        Trackers trackers;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppRoute.RouteToAddMoneyCallback routeToAddMoneyCallback2 = new AppRoute.RouteToAddMoneyCallback("?frequency=monthly");
            mutableStateFlow = this.this$0._state;
            this.L$0 = routeToAddMoneyCallback2;
            this.label = 1;
            if (mutableStateFlow.emit(new FundingDetailsState.RecurringContributions(CollectionsKt.emptyList(), true, routeToAddMoneyCallback2), this) != coroutine_suspended) {
                routeToAddMoneyCallback = routeToAddMoneyCallback2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fundingDetailsState = (FundingDetailsState) this.L$2;
                ResultKt.throwOnFailure(obj);
                if (fundingDetailsState instanceof FundingDetailsState.RecurringContributions) {
                    trackers = this.this$0.trackers;
                    Trackers.trackScreen$default(trackers, TrackableScreen.FundingDetailsRecurringContributions, null, null, null, 8, null);
                }
                return Unit.INSTANCE;
            }
            routeToAddMoneyCallback = (AppRoute.RouteToAddMoneyCallback) this.L$0;
            ResultKt.throwOnFailure(obj);
            Either either = (Either) obj;
            if (either instanceof Either.Left) {
                mutableStateFlow3 = this.this$0._state;
                this.L$0 = SpillingKt.nullOutSpilledVariable(routeToAddMoneyCallback);
                this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 3;
            } else {
                if (!(either instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                Either.Right right = (Either.Right) either;
                if (((List) right.getValue()).isEmpty()) {
                    recurringContributions = new FundingDetailsState.Empty(HugeIcons.INSTANCE.getIcon("calendar-03"), MfSSmithersKey.INSTANCE.m16842getRecurringContributionsPlaceholderEmptyTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m16841getRecurringContributionsPlaceholderEmptyMarkdownJxLJQgU(), MfSSmithersKey.INSTANCE.m16840getRecurringContributionsPlaceholderEmptyCtaJxLJQgU(), routeToAddMoneyCallback, null);
                } else {
                    recurringContributions = new FundingDetailsState.RecurringContributions((List) right.getValue(), false, routeToAddMoneyCallback);
                }
                mutableStateFlow2 = this.this$0._state;
                this.L$0 = SpillingKt.nullOutSpilledVariable(routeToAddMoneyCallback);
                this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                this.L$2 = recurringContributions;
                this.label = 4;
                if (mutableStateFlow2.emit(recurringContributions, this) != coroutine_suspended) {
                    fundingDetailsState = recurringContributions;
                    if (fundingDetailsState instanceof FundingDetailsState.RecurringContributions) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        routeToAddMoneyCallback = (AppRoute.RouteToAddMoneyCallback) this.L$0;
        ResultKt.throwOnFailure(obj);
        paymentRepository = this.this$0.paymentRepository;
        this.L$0 = routeToAddMoneyCallback;
        this.label = 2;
        obj = paymentRepository.getRecurringPayments(this);
    }
}
