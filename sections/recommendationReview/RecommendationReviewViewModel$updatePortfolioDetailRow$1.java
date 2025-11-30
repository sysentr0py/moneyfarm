package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel", f = "RecommendationReviewViewModel.kt", i = {0, 1, 2}, l = {768, 769, 771}, m = "updatePortfolioDetailRow", n = {"portfolioLevelEntity", "portfolioLevelEntity", "portfolioLevelEntity"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$updatePortfolioDetailRow$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$updatePortfolioDetailRow$1(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$updatePortfolioDetailRow$1> continuation) {
        super(continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updatePortfolioDetailRow;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updatePortfolioDetailRow = this.this$0.updatePortfolioDetailRow(null, this);
        return updatePortfolioDetailRow;
    }
}
