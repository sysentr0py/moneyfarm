package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$fetchRecommendations$2", f = "RecommendationReviewViewModel.kt", i = {0, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5}, l = {229, 231, 239, 241, 247, 249}, m = "invokeSuspend", n = {"state", "state", "state", OnfidoLauncher.KEY_RESULT, "state", OnfidoLauncher.KEY_RESULT, "state", OnfidoLauncher.KEY_RESULT, "suitableLevel", "state", OnfidoLauncher.KEY_RESULT, "suitableLevel"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$fetchRecommendations$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$fetchRecommendations$2(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$fetchRecommendations$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$fetchRecommendations$2 recommendationReviewViewModel$fetchRecommendations$2 = new RecommendationReviewViewModel$fetchRecommendations$2(this.this$0, continuation);
        recommendationReviewViewModel$fetchRecommendations$2.L$0 = obj;
        return recommendationReviewViewModel$fetchRecommendations$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$fetchRecommendations$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0108, code lost:
    
        if (r1 == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0125, code lost:
    
        if (r1 == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b2, code lost:
    
        if (r4.emit(new com.moneyfarm.domain.entities.LiveDataResult.Failure((com.moneyfarm.domain.entities.error.MfErrorEntity) ((arrow.core.Either.Left) r3).getValue()), r17) == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d3, code lost:
    
        if (r6.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 2, null), r17) == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r3 == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004f, code lost:
    
        if (r3.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(true, null, 2, null), r17) == r2) goto L33;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000e. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        Object askPortfolioRecommendations$default;
        Either either;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        int suitableLevel;
        Object updateAsUnsuitableRecommendation;
        Object fetchModelPortfolio;
        RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._uiStateLoadingFlow;
                this.L$0 = recommendationReviewState;
                this.label = 1;
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                portfolioRecommendationRepository = this.this$0.recommendationRepository;
                String portfolioId = recommendationReviewState.getPortfolioId();
                InvestmentAllocationEntity selectedInvestmentAllocation = recommendationReviewState.getSelectedInvestmentAllocation();
                InvestmentStyleEntity selectedInvestmentStyle = recommendationReviewState.getSelectedInvestmentStyle();
                this.L$0 = recommendationReviewState;
                this.label = 2;
                askPortfolioRecommendations$default = PortfolioRecommendationRepository.askPortfolioRecommendations$default(portfolioRecommendationRepository, portfolioId, recommendationReviewState.getSelectedTimeHorizonYears(), selectedInvestmentStyle, selectedInvestmentAllocation, recommendationReviewState.getSelectedThemes(), null, null, this, 96, null);
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                askPortfolioRecommendations$default = obj;
                either = (Either) askPortfolioRecommendations$default;
                if (either instanceof Either.Left) {
                    mutableStateFlow3 = this.this$0._uiStateLoadingFlow;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                    this.label = 3;
                    break;
                } else if (either instanceof Either.Right) {
                    mutableStateFlow2 = this.this$0._uiStateLoadingFlow;
                    this.L$0 = recommendationReviewState;
                    this.L$1 = either;
                    this.label = 4;
                    break;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return coroutine_suspended;
            case 3:
            case 5:
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 4:
                either = (Either) this.L$1;
                ResultKt.throwOnFailure(obj);
                recommendationReviewState.changePortfolioRecommendations((PortfolioRecommendationsEntity) ((Either.Right) either).getValue());
                suitableLevel = this.this$0.getSuitableLevel(recommendationReviewState);
                if (suitableLevel == -1) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                    this.I$0 = suitableLevel;
                    this.label = 6;
                    updateAsUnsuitableRecommendation = this.this$0.updateAsUnsuitableRecommendation(this);
                    break;
                } else {
                    recommendationReviewState.changeSelectedPortfolioLevel(suitableLevel);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                    this.I$0 = suitableLevel;
                    this.label = 5;
                    fetchModelPortfolio = this.this$0.fetchModelPortfolio(this);
                    break;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
