package com.moneyfarm.sections.recurringOrder;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsEffect;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: RecurringOrderDetailsMain.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsEffect;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1", f = "RecurringOrderDetailsMain.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1 extends SuspendLambda implements Function2<RecurringOrderDetailsEffect, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1(Context context, Continuation<? super RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1 recurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1 = new RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1(this.$context, continuation);
        recurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1.L$0 = obj;
        return recurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecurringOrderDetailsEffect recurringOrderDetailsEffect, Continuation<? super Unit> continuation) {
        return ((RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1) create(recurringOrderDetailsEffect, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecurringOrderDetailsEffect recurringOrderDetailsEffect = (RecurringOrderDetailsEffect) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!(recurringOrderDetailsEffect instanceof RecurringOrderDetailsEffect.OpenInstrumentTradingActivity)) {
            throw new NoWhenBranchMatchedException();
        }
        Trackers.INSTANCE.trackEvent(new TrackableEvent.ShareInvestingInitiateBuy());
        RecurringOrderDetailsEffect.OpenInstrumentTradingActivity openInstrumentTradingActivity = (RecurringOrderDetailsEffect.OpenInstrumentTradingActivity) recurringOrderDetailsEffect;
        InstrumentTradingActivity.Companion.launch$default(InstrumentTradingActivity.INSTANCE, this.$context, openInstrumentTradingActivity.getPortfolioProductId(), openInstrumentTradingActivity.getPortfolioId(), openInstrumentTradingActivity.getPortfolioName(), openInstrumentTradingActivity.getStockDetailUIModel(), InstrumentTradingFlowTypeUI.Buy, new TradingOrderTypeConfigUIState.Type.RecurringOrder(true), null, null, null, null, IConstantsKt.UPLOAD_IMAGE_MAX_SIZE, null);
        return Unit.INSTANCE;
    }
}
