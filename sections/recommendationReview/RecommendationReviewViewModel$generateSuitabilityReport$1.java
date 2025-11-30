package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$generateSuitabilityReport$1", f = "RecommendationReviewViewModel.kt", i = {}, l = {1146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$generateSuitabilityReport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$generateSuitabilityReport$1(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$generateSuitabilityReport$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendationReviewViewModel$generateSuitabilityReport$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$generateSuitabilityReport$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$generateSuitabilityReport$1$1", f = "RecommendationReviewViewModel.kt", i = {0}, l = {1149}, m = "invokeSuspend", n = {"state"}, s = {"L$0"})
    /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$generateSuitabilityReport$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RecommendationReviewViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recommendationReviewViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            PortfolioRecommendationRepository portfolioRecommendationRepository;
            MutableStateFlow mutableStateFlow2;
            MutableStateFlow mutableStateFlow3;
            RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0.mSuitabilityReportFlow;
                mutableStateFlow.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                portfolioRecommendationRepository = this.this$0.recommendationRepository;
                String recommendationId = recommendationReviewState.getPortfolioRecommendations().getRecommendationId();
                String selectedModelPortfolioId = recommendationReviewState.getSelectedModelPortfolioId();
                if (selectedModelPortfolioId == null) {
                    selectedModelPortfolioId = "";
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                this.label = 1;
                obj = portfolioRecommendationRepository.postRecommendationExAnteSuitabilityReportGenerate(recommendationId, selectedModelPortfolioId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Either either = (Either) obj;
            RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
            if (either.isLeft()) {
                mutableStateFlow3 = recommendationReviewViewModel.mSuitabilityReportFlow;
                mutableStateFlow3.tryEmit(SuitabilityReportState.Error.INSTANCE);
            }
            RecommendationReviewViewModel recommendationReviewViewModel2 = this.this$0;
            if (either.isRight()) {
                PortfolioRecommendationsExAnteSuitabilityReportEntity portfolioRecommendationsExAnteSuitabilityReportEntity = (PortfolioRecommendationsExAnteSuitabilityReportEntity) ((Either.Right) either).getValue();
                mutableStateFlow2 = recommendationReviewViewModel2.mSuitabilityReportFlow;
                mutableStateFlow2.tryEmit(new SuitabilityReportState.Success(portfolioRecommendationsExAnteSuitabilityReportEntity));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object onRecommendationReviewState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            onRecommendationReviewState = this.this$0.onRecommendationReviewState(new AnonymousClass1(this.this$0, null), this);
            if (onRecommendationReviewState == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
