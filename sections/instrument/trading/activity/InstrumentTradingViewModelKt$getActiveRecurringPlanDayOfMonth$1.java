package com.moneyfarm.sections.instrument.trading.activity;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentTradingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModelKt", f = "InstrumentTradingViewModel.kt", i = {0, 0}, l = {1554}, m = "getActiveRecurringPlanDayOfMonth", n = {"$this$getActiveRecurringPlanDayOfMonth", "portfolioId"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1(Continuation<? super InstrumentTradingViewModelKt$getActiveRecurringPlanDayOfMonth$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object activeRecurringPlanDayOfMonth;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        activeRecurringPlanDayOfMonth = InstrumentTradingViewModelKt.getActiveRecurringPlanDayOfMonth(null, null, this);
        return activeRecurringPlanDayOfMonth;
    }
}
