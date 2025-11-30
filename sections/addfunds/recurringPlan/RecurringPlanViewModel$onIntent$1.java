package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEffect;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanIntent;
import com.salesforce.marketingcloud.analytics.stats.b;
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
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel$onIntent$1", f = "RecurringPlanViewModel.kt", i = {}, l = {b.p}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecurringPlanViewModel$onIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecurringPlanIntent $intent;
    int label;
    final /* synthetic */ RecurringPlanViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanViewModel$onIntent$1(RecurringPlanViewModel recurringPlanViewModel, RecurringPlanIntent recurringPlanIntent, Continuation<? super RecurringPlanViewModel$onIntent$1> continuation) {
        super(2, continuation);
        this.this$0 = recurringPlanViewModel;
        this.$intent = recurringPlanIntent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringPlanViewModel$onIntent$1(this.this$0, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringPlanViewModel$onIntent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Trackers trackers;
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            trackers = this.this$0.trackers;
            trackers.trackEvent(new TrackableEvent.ShareInvestingSetUpRecurringOrder());
            channel = this.this$0._effects;
            String instrumentId = ((RecurringPlanIntent.OpenRecurringOrderPage) this.$intent).getInstrumentId();
            this.label = 1;
            if (channel.send(new RecurringPlanEffect.AppNavigation(new AppRoute.RouteToRecurringOrderDetails(((RecurringPlanIntent.OpenRecurringOrderPage) this.$intent).getPortfolioId(), instrumentId)), this) == coroutine_suspended) {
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
