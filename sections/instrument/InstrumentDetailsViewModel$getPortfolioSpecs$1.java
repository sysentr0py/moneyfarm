package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel", f = "InstrumentDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1818, 1824}, m = "getPortfolioSpecs", n = {"raise$iv$iv$iv", "$this$getPortfolioSpecs_u24lambda_u24166", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsViewModel$getPortfolioSpecs$2", "raise$iv$iv$iv", "$this$getPortfolioSpecs_u24lambda_u24166", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-InstrumentDetailsViewModel$getPortfolioSpecs$2"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$getPortfolioSpecs$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$getPortfolioSpecs$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$getPortfolioSpecs$1> continuation) {
        super(continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object portfolioSpecs;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        portfolioSpecs = this.this$0.getPortfolioSpecs(this);
        return portfolioSpecs;
    }
}
