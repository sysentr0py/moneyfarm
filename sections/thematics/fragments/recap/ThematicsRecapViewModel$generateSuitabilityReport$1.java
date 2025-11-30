package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import com.pdfview.subsamplincscaleimageview.SubsamplingScaleImageView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsRecapViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel$generateSuitabilityReport$1", f = "ThematicsRecapViewModel.kt", i = {}, l = {SubsamplingScaleImageView.ORIENTATION_180}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ThematicsRecapViewModel$generateSuitabilityReport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModelPortfolioEntity $portfolioModelModelPortfolioEntity;
    final /* synthetic */ PortfolioRecommendationsEntity $recommendation;
    int label;
    final /* synthetic */ ThematicsRecapViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapViewModel$generateSuitabilityReport$1(ThematicsRecapViewModel thematicsRecapViewModel, PortfolioRecommendationsEntity portfolioRecommendationsEntity, ModelPortfolioEntity modelPortfolioEntity, Continuation<? super ThematicsRecapViewModel$generateSuitabilityReport$1> continuation) {
        super(2, continuation);
        this.this$0 = thematicsRecapViewModel;
        this.$recommendation = portfolioRecommendationsEntity;
        this.$portfolioModelModelPortfolioEntity = modelPortfolioEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsRecapViewModel$generateSuitabilityReport$1(this.this$0, this.$recommendation, this.$portfolioModelModelPortfolioEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicsRecapViewModel$generateSuitabilityReport$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0.mSuitabilityReportFlow;
            mutableStateFlow.tryEmit(SuitabilityReportState.Loading.INSTANCE);
            portfolioRecommendationRepository = this.this$0.recommendationRepository;
            this.label = 1;
            obj = portfolioRecommendationRepository.postRecommendationExAnteSuitabilityReportGenerate(this.$recommendation.getRecommendationId(), this.$portfolioModelModelPortfolioEntity.getId(), this);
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
        ThematicsRecapViewModel thematicsRecapViewModel = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow3 = thematicsRecapViewModel.mSuitabilityReportFlow;
            mutableStateFlow3.tryEmit(SuitabilityReportState.Error.INSTANCE);
        }
        ThematicsRecapViewModel thematicsRecapViewModel2 = this.this$0;
        if (either.isRight()) {
            PortfolioRecommendationsExAnteSuitabilityReportEntity portfolioRecommendationsExAnteSuitabilityReportEntity = (PortfolioRecommendationsExAnteSuitabilityReportEntity) ((Either.Right) either).getValue();
            mutableStateFlow2 = thematicsRecapViewModel2.mSuitabilityReportFlow;
            mutableStateFlow2.tryEmit(new SuitabilityReportState.Success(portfolioRecommendationsExAnteSuitabilityReportEntity));
        }
        return Unit.INSTANCE;
    }
}
