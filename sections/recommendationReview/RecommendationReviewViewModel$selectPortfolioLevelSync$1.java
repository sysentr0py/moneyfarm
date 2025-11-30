package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel", f = "RecommendationReviewViewModel.kt", i = {0, 0, 1, 1}, l = {676, 677}, m = "selectPortfolioLevelSync", n = {"state", "level", "state", "level"}, s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$selectPortfolioLevelSync$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$selectPortfolioLevelSync$1(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$selectPortfolioLevelSync$1> continuation) {
        super(continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object selectPortfolioLevelSync;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        selectPortfolioLevelSync = this.this$0.selectPortfolioLevelSync(null, 0, this);
        return selectPortfolioLevelSync;
    }
}
