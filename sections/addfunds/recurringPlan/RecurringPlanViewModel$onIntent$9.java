package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEffect;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanIntent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringPlanViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$onIntent$9", f = "RecurringPlanViewModel.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecurringPlanViewModel$onIntent$9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig $config;
    final /* synthetic */ int $dayOfMonth;
    final /* synthetic */ RecurringPlanIntent $intent;
    int label;
    final /* synthetic */ RecurringPlanViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanViewModel$onIntent$9(RecurringPlanViewModel recurringPlanViewModel, RecurringPlanIntent recurringPlanIntent, int i, AppRoute.RouteToUpdateRecurringPaymentOrder.OrderConfig orderConfig, Continuation<? super RecurringPlanViewModel$onIntent$9> continuation) {
        super(2, continuation);
        this.this$0 = recurringPlanViewModel;
        this.$intent = recurringPlanIntent;
        this.$dayOfMonth = i;
        this.$config = orderConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringPlanViewModel$onIntent$9(this.this$0, this.$intent, this.$dayOfMonth, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringPlanViewModel$onIntent$9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            channel = this.this$0._effects;
            this.label = 1;
            if (channel.send(new RecurringPlanEffect.AppNavigation(new AppRoute.RouteToUpdateRecurringPaymentOrder(((RecurringPlanIntent.AdjustPaymentAmount) this.$intent).getPortfolioId(), ((RecurringPlanIntent.AdjustPaymentAmount) this.$intent).getPortfolioName(), ((RecurringPlanIntent.AdjustPaymentAmount) this.$intent).getAmount(), this.$dayOfMonth, this.$config, new AppRoute.RouteToUpdateRecurringPaymentOrder.UpdateAmount(((RecurringPlanIntent.AdjustPaymentAmount) this.$intent).getRecurringAmount(), ((RecurringPlanIntent.AdjustPaymentAmount) this.$intent).getPaymentTotalAmount()))), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
