package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainViewModel;
import com.salesforce.marketingcloud.push.g;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateRecurringPaymentOrderMainViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainViewModel$updateOrder$1", f = "UpdateRecurringPaymentOrderMainViewModel.kt", i = {0, 1, 2}, l = {57, 59, LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {g.h, g.h, "success"}, s = {"L$0", "L$0", "Z$0"})
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderMainViewModel$updateOrder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ UpdateRecurringPaymentOrderMainViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateRecurringPaymentOrderMainViewModel$updateOrder$1(UpdateRecurringPaymentOrderMainViewModel updateRecurringPaymentOrderMainViewModel, Continuation<? super UpdateRecurringPaymentOrderMainViewModel$updateOrder$1> continuation) {
        super(2, continuation);
        this.this$0 = updateRecurringPaymentOrderMainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateRecurringPaymentOrderMainViewModel$updateOrder$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateRecurringPaymentOrderMainViewModel$updateOrder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x010f, code lost:
    
        if (r1.send(com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainSideEffect.Result.m18274boximpl(com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainSideEffect.Result.m18275constructorimpl(r14)), r13) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        if (r14 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ea, code lost:
    
        if (r14 == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder;
        PaymentRepository paymentRepository;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder2;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder3;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder4;
        Datamanager datamanager;
        PaymentRepository paymentRepository2;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder5;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder6;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder7;
        boolean booleanValue;
        Channel channel;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._isBusyFlow;
            if (((Boolean) mutableStateFlow.getValue()).booleanValue()) {
                return Unit.INSTANCE;
            }
            mutableStateFlow2 = this.this$0._isBusyFlow;
            mutableStateFlow2.setValue(Boxing.boxBoolean(true));
            routeToUpdateRecurringPaymentOrder = this.this$0.route;
            AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig orderConfig = routeToUpdateRecurringPaymentOrder.getOrderConfig();
            if (orderConfig instanceof AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit) {
                UpdateRecurringPaymentOrderMainViewModel.Companion companion = UpdateRecurringPaymentOrderMainViewModel.INSTANCE;
                datamanager = this.this$0.datamanager;
                paymentRepository2 = this.this$0.paymentRepository;
                routeToUpdateRecurringPaymentOrder5 = this.this$0.route;
                String portfolioId = routeToUpdateRecurringPaymentOrder5.getPortfolioId();
                routeToUpdateRecurringPaymentOrder6 = this.this$0.route;
                BigDecimal newAmount = routeToUpdateRecurringPaymentOrder6.getNewAmount();
                routeToUpdateRecurringPaymentOrder7 = this.this$0.route;
                this.L$0 = SpillingKt.nullOutSpilledVariable(orderConfig);
                this.label = 1;
                obj = companion.updatePaymentOrder(datamanager, paymentRepository2, portfolioId, newAmount, routeToUpdateRecurringPaymentOrder7.getDayOfMonth(), (AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.DirectDebit) orderConfig, this);
            } else {
                if (!(orderConfig instanceof AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.Investment)) {
                    throw new NoWhenBranchMatchedException();
                }
                UpdateRecurringPaymentOrderMainViewModel.Companion companion2 = UpdateRecurringPaymentOrderMainViewModel.INSTANCE;
                paymentRepository = this.this$0.paymentRepository;
                routeToUpdateRecurringPaymentOrder2 = this.this$0.route;
                String portfolioId2 = routeToUpdateRecurringPaymentOrder2.getPortfolioId();
                routeToUpdateRecurringPaymentOrder3 = this.this$0.route;
                BigDecimal newAmount2 = routeToUpdateRecurringPaymentOrder3.getNewAmount();
                routeToUpdateRecurringPaymentOrder4 = this.this$0.route;
                this.L$0 = SpillingKt.nullOutSpilledVariable(orderConfig);
                this.label = 2;
                obj = companion2.m18281updateInvestmentOrderjX019a0(paymentRepository, portfolioId2, newAmount2, routeToUpdateRecurringPaymentOrder4.getDayOfMonth(), ((AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig.Investment) orderConfig).m17988unboximpl(), this);
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            booleanValue = ((Boolean) obj).booleanValue();
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                mutableStateFlow3 = this.this$0._isBusyFlow;
                mutableStateFlow3.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            booleanValue = ((Boolean) obj).booleanValue();
        }
        channel = this.this$0.sideEffectChannel;
        this.L$0 = null;
        this.Z$0 = booleanValue;
        this.label = 3;
    }
}
