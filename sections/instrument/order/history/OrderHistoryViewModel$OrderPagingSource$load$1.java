package com.moneyfarm.sections.instrument.order.history;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel;
import io.sentry.protocol.Message;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OrderHistoryViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.history.OrderHistoryViewModel$OrderPagingSource", f = "OrderHistoryViewModel.kt", i = {0, 0}, l = {176}, m = "load", n = {Message.JsonKeys.PARAMS, "nextPageNumber"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class OrderHistoryViewModel$OrderPagingSource$load$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OrderHistoryViewModel.OrderPagingSource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderHistoryViewModel$OrderPagingSource$load$1(OrderHistoryViewModel.OrderPagingSource orderPagingSource, Continuation<? super OrderHistoryViewModel$OrderPagingSource$load$1> continuation) {
        super(continuation);
        this.this$0 = orderPagingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.load(null, this);
    }
}
