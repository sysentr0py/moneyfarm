package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel", f = "InstrumentDetailsViewModel.kt", i = {0, 1, 1, 1}, l = {1940, 1941}, m = "findXoPortfolio", n = {"product", "product", g.h, "$i$a$-let-InstrumentDetailsViewModel$findXoPortfolio$2"}, s = {"L$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$findXoPortfolio$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$findXoPortfolio$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$findXoPortfolio$1> continuation) {
        super(continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object findXoPortfolio;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        findXoPortfolio = this.this$0.findXoPortfolio(null, this);
        return findXoPortfolio;
    }
}
