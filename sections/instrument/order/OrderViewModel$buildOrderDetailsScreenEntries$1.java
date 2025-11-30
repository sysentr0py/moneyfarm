package com.moneyfarm.sections.instrument.order;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OrderViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.OrderViewModel", f = "OrderViewModel.kt", i = {0, 0, 0}, l = {553}, m = "buildOrderDetailsScreenEntries", n = {"order", SentryBaseEvent.JsonKeys.USER, "$i$a$-let-OrderViewModel$buildOrderDetailsScreenEntries$2"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class OrderViewModel$buildOrderDetailsScreenEntries$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OrderViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderViewModel$buildOrderDetailsScreenEntries$1(OrderViewModel orderViewModel, Continuation<? super OrderViewModel$buildOrderDetailsScreenEntries$1> continuation) {
        super(continuation);
        this.this$0 = orderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.buildOrderDetailsScreenEntries(null, this);
    }
}
