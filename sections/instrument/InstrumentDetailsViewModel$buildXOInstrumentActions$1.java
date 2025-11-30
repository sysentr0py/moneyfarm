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
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel", f = "InstrumentDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {1441, 1442, 1450, 1485}, m = "buildXOInstrumentActions", n = {"portfolio", "instrumentDetails", g.h, "blockTrading", "$i$a$-let-InstrumentDetailsViewModel$buildXOInstrumentActions$2", "portfolio", "instrumentDetails", g.h, "blockTrading", "$i$a$-let-InstrumentDetailsViewModel$buildXOInstrumentActions$2", "shouldShowEtnAlertUseCase", "portfolio", "instrumentDetails", g.h, "defaultFlowButtons", "blockTrading", "$i$a$-let-InstrumentDetailsViewModel$buildXOInstrumentActions$2", "shouldShowEtnAlertUseCase", "portfolio", "instrumentDetails", "createXOPortfolio", "resumeLabelKey", "blockTrading"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$buildXOInstrumentActions$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$buildXOInstrumentActions$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$buildXOInstrumentActions$1> continuation) {
        super(continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object buildXOInstrumentActions;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        buildXOInstrumentActions = this.this$0.buildXOInstrumentActions(null, null, false, this);
        return buildXOInstrumentActions;
    }
}
