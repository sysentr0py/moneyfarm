package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview", f = "VMPortfolioRecommendationPreview.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {377, TypedValues.CycleType.TYPE_VISIBILITY}, m = "getRecommendations$keepLoading", n = {"this$0", "step1Type", "step2Type", "step3Type", "failed", "step4Type", "onRetry", "this$0", "step1Type", "step2Type", "step3Type", "failed", "step4Type", "onRetry", "keepLoading"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$getRecommendations$keepLoading$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VMPortfolioRecommendationPreview$getRecommendations$keepLoading$1(Continuation<? super VMPortfolioRecommendationPreview$getRecommendations$keepLoading$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object recommendations$keepLoading;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        recommendations$keepLoading = VMPortfolioRecommendationPreview.getRecommendations$keepLoading(null, null, null, null, null, null, null, this);
        return recommendations$keepLoading;
    }
}
