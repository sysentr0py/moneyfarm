package com.moneyfarm.sections.recurringOrder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderDetailsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsViewModel$Companion", f = "RecurringOrderDetailsViewModel.kt", i = {0, 0, 0}, l = {243}, m = "getRecurringTradingOrder", n = {"$this$getRecurringTradingOrder", "portfolioId", "instrumentId"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecurringOrderDetailsViewModel.Companion this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1(RecurringOrderDetailsViewModel.Companion companion, Continuation<? super RecurringOrderDetailsViewModel$Companion$getRecurringTradingOrder$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getRecurringTradingOrder(null, null, null, this);
    }
}
