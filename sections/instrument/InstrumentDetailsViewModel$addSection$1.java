package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel", f = "InstrumentDetailsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {300, 304, 306, 310, 314, 327}, m = "addSection", n = {"portfolioSpecs", "instrumentDetails", "portfolio", "investmentStrategy", "portfolioType", "sections", SentryBaseEvent.JsonKeys.USER, "certificateMetaData", "$this$addSection_u24lambda_u2431", "$i$a$-with-InstrumentDetailsViewModel$addSection$state$1", "portfolioSpecs", "instrumentDetails", "portfolio", "investmentStrategy", "portfolioType", "sections", SentryBaseEvent.JsonKeys.USER, "certificateMetaData", "$this$addSection_u24lambda_u2431", "header", "$i$a$-with-InstrumentDetailsViewModel$addSection$state$1", "portfolioSpecs", "instrumentDetails", "portfolio", "investmentStrategy", "portfolioType", "sections", SentryBaseEvent.JsonKeys.USER, "certificateMetaData", "$this$addSection_u24lambda_u2431", "header", g.h, "$i$a$-with-InstrumentDetailsViewModel$addSection$state$1", "$i$a$-let-InstrumentDetailsViewModel$addSection$state$1$5", "portfolioSpecs", "instrumentDetails", "portfolio", "investmentStrategy", "portfolioType", "sections", SentryBaseEvent.JsonKeys.USER, "certificateMetaData", "$this$addSection_u24lambda_u2431", "header", "hdr", "prt", "$i$a$-with-InstrumentDetailsViewModel$addSection$state$1", "$i$a$-let-InstrumentDetailsViewModel$addSection$state$1$potentialOfPAC$1", "$i$a$-let-InstrumentDetailsViewModel$addSection$state$1$potentialOfPAC$1$1", "portfolioSpecs", "instrumentDetails", "portfolio", "investmentStrategy", "portfolioType", "sections", SentryBaseEvent.JsonKeys.USER, "certificateMetaData", "$this$addSection_u24lambda_u2431", "header", "potentialOfPAC", "$i$a$-with-InstrumentDetailsViewModel$addSection$state$1", "portfolioSpecs", "instrumentDetails", "portfolio", "investmentStrategy", "portfolioType", "sections", SentryBaseEvent.JsonKeys.USER, "certificateMetaData", "$this$addSection_u24lambda_u2431", "header", "potentialOfPAC", "$i$a$-with-InstrumentDetailsViewModel$addSection$state$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
/* loaded from: classes10.dex */
public final class InstrumentDetailsViewModel$addSection$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstrumentDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsViewModel$addSection$1(InstrumentDetailsViewModel instrumentDetailsViewModel, Continuation<? super InstrumentDetailsViewModel$addSection$1> continuation) {
        super(continuation);
        this.this$0 = instrumentDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object addSection;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        addSection = this.this$0.addSection(null, null, this);
        return addSection;
    }
}
