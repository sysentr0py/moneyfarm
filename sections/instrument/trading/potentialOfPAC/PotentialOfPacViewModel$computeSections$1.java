package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PotentialOfPacViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacViewModel", f = "PotentialOfPacViewModel.kt", i = {0, 0, 0}, l = {b.o}, m = "computeSections", n = {"sections", "$this$computeSections_u24lambda_u242", "$i$a$-with-PotentialOfPacViewModel$computeSections$data$1"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PotentialOfPacViewModel$computeSections$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PotentialOfPacViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PotentialOfPacViewModel$computeSections$1(PotentialOfPacViewModel potentialOfPacViewModel, Continuation<? super PotentialOfPacViewModel$computeSections$1> continuation) {
        super(continuation);
        this.this$0 = potentialOfPacViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object computeSections;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        computeSections = this.this$0.computeSections(this);
        return computeSections;
    }
}
