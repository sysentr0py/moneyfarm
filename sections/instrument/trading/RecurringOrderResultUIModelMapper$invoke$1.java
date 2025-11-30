package com.moneyfarm.sections.instrument.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderResultUIModelMapper.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.RecurringOrderResultUIModelMapper", f = "RecurringOrderResultUIModelMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {33, 38}, m = "invoke", n = {"portfolioId", "stockDetailUIModel", "orderResult", "raise$iv$iv$iv", "$this$invoke_u24lambda_u241", "order", "isUpdate", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecurringOrderResultUIModelMapper$invoke$2", "orderTotalCost", "portfolioId", "stockDetailUIModel", "orderResult", "raise$iv$iv$iv", "$this$invoke_u24lambda_u241", "order", "recurringOrdersSummary", "isUpdate", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecurringOrderResultUIModelMapper$invoke$2", "orderTotalCost"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "I$1", "I$2", "I$3", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "I$2", "I$3", "D$0"})
/* loaded from: classes10.dex */
public final class RecurringOrderResultUIModelMapper$invoke$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecurringOrderResultUIModelMapper this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringOrderResultUIModelMapper$invoke$1(RecurringOrderResultUIModelMapper recurringOrderResultUIModelMapper, Continuation<? super RecurringOrderResultUIModelMapper$invoke$1> continuation) {
        super(continuation);
        this.this$0 = recurringOrderResultUIModelMapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(null, null, null, false, this);
    }
}
