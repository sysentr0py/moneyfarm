package com.moneyfarm.sections.recommendationReview.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity;
import com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetPortfolioModelUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase", f = "GetPortfolioModelUseCase.kt", i = {0, 1, 1, 1, 1, 1}, l = {31, 32}, m = "execute", n = {"input", "input", "$this$flatMap$iv", "modelPortfolio", "$i$f$flatMap", "$i$a$-flatMap-GetPortfolioModelUseCase$execute$2"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class GetPortfolioModelUseCase$execute$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetPortfolioModelUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPortfolioModelUseCase$execute$1(GetPortfolioModelUseCase getPortfolioModelUseCase, Continuation<? super GetPortfolioModelUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = getPortfolioModelUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((GetPortfolioModelUseCase.Input) null, (Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewPortfolioModelEntity>>) this);
    }
}
