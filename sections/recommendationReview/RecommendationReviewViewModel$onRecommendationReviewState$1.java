package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel", f = "RecommendationReviewViewModel.kt", i = {0, 0, 0}, l = {213}, m = "onRecommendationReviewState", n = {"block", g.h, "$i$a$-let-RecommendationReviewViewModel$onRecommendationReviewState$2"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$onRecommendationReviewState$1<R> extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$onRecommendationReviewState$1(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$onRecommendationReviewState$1> continuation) {
        super(continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object onRecommendationReviewState;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        onRecommendationReviewState = this.this$0.onRecommendationReviewState(null, this);
        return onRecommendationReviewState;
    }
}
