package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview", f = "VMPortfolioRecommendationPreview.kt", i = {0, 0}, l = {331}, m = "getRecommendations$onSuccess", n = {"this$0", "onRetry"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$getRecommendations$onSuccess$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VMPortfolioRecommendationPreview$getRecommendations$onSuccess$1(Continuation<? super VMPortfolioRecommendationPreview$getRecommendations$onSuccess$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object recommendations$onSuccess;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        recommendations$onSuccess = VMPortfolioRecommendationPreview.getRecommendations$onSuccess(null, null, this);
        return recommendations$onSuccess;
    }
}
