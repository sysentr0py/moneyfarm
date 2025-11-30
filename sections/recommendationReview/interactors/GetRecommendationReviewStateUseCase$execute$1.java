package com.moneyfarm.sections.recommendationReview.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetRecommendationReviewStateUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase", f = "GetRecommendationReviewStateUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {41, 42, 46, 47, ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE, ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT, 83}, m = "execute", n = {"input", "raise$iv$iv$iv", "$this$execute_u24lambda_u2413", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecommendationReviewStateUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u2413", SentryBaseEvent.JsonKeys.USER, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecommendationReviewStateUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u2413", SentryBaseEvent.JsonKeys.USER, "portfolio", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecommendationReviewStateUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u2413", SentryBaseEvent.JsonKeys.USER, "account", "portfolio", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecommendationReviewStateUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u2413", SentryBaseEvent.JsonKeys.USER, "account", "paymentsOrders", "portfolio", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecommendationReviewStateUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u2413", SentryBaseEvent.JsonKeys.USER, "account", "paymentsOrders", "investmentsOrder", "selectedPortfolioProfile", "portfolio", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecommendationReviewStateUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u2413", SentryBaseEvent.JsonKeys.USER, "account", "paymentsOrders", "investmentsOrder", "selectedPortfolioProfile", "modelPortfolioSatellites", "portfolio", "themesSorting", "availableSatellites", "deprecatedSatellites", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GetRecommendationReviewStateUseCase$execute$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class GetRecommendationReviewStateUseCase$execute$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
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
    final /* synthetic */ GetRecommendationReviewStateUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRecommendationReviewStateUseCase$execute$1(GetRecommendationReviewStateUseCase getRecommendationReviewStateUseCase, Continuation<? super GetRecommendationReviewStateUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = getRecommendationReviewStateUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((String) null, (Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewState>>) this);
    }
}
