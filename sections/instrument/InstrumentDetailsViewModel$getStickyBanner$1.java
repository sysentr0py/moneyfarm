package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel", f = "InstrumentDetailsViewModel.kt", i = {0, 0, 0, 0}, l = {366}, m = "getStickyBanner", n = {"detailedInstrumentEntity", "entity", "$i$a$-let-InstrumentDetailsViewModel$getStickyBanner$2", "isGbUser"}, s = {"L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$getStickyBanner$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$getStickyBanner$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$getStickyBanner$1> continuation) {
        super(continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object stickyBanner;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        stickyBanner = this.this$0.getStickyBanner(null, this);
        return stickyBanner;
    }
}
