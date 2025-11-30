package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PotentialOfPacViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacViewModel", f = "PotentialOfPacViewModel.kt", i = {}, l = {130}, m = "getExpectedPACChart", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PotentialOfPacViewModel$getExpectedPACChart$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PotentialOfPacViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PotentialOfPacViewModel$getExpectedPACChart$1(PotentialOfPacViewModel potentialOfPacViewModel, Continuation<? super PotentialOfPacViewModel$getExpectedPACChart$1> continuation) {
        super(continuation);
        this.this$0 = potentialOfPacViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object expectedPACChart;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        expectedPACChart = this.this$0.getExpectedPACChart(this);
        return expectedPACChart;
    }
}
