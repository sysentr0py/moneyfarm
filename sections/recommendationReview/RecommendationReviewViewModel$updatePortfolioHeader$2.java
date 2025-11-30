package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updatePortfolioHeader$2", f = "RecommendationReviewViewModel.kt", i = {0, 0, 0, 0}, l = {278}, m = "invokeSuspend", n = {"state", "riskLevelText", "timeHorizonText", "investmentAllocationText"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$updatePortfolioHeader$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$updatePortfolioHeader$2(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$updatePortfolioHeader$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$updatePortfolioHeader$2 recommendationReviewViewModel$updatePortfolioHeader$2 = new RecommendationReviewViewModel$updatePortfolioHeader$2(this.this$0, continuation);
        recommendationReviewViewModel$updatePortfolioHeader$2.L$0 = obj;
        return recommendationReviewViewModel$updatePortfolioHeader$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$updatePortfolioHeader$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String riskLevelLabel;
        String label;
        boolean isInvestmentAllocationEnabled;
        String str;
        String str2;
        String label2;
        MutableStateFlow mutableStateFlow;
        String label3;
        Set set;
        RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (recommendationReviewState.getRemotePortfolioProfile().getInvestmentStyle() == InvestmentStyleEntity.Cash) {
                str = null;
                str2 = null;
                label2 = null;
            } else {
                riskLevelLabel = this.this$0.riskLevelLabel(recommendationReviewState.getRemotePortfolioProfile().getLevel(), recommendationReviewState.getMaxPortfolioLevel());
                label = this.this$0.label(recommendationReviewState.getRemotePortfolioProfile().getTimeHorizon());
                isInvestmentAllocationEnabled = this.this$0.isInvestmentAllocationEnabled();
                str = riskLevelLabel;
                str2 = label;
                label2 = isInvestmentAllocationEnabled ? this.this$0.label(recommendationReviewState.getRemotePortfolioProfile().getInvestmentAllocation()) : null;
            }
            mutableStateFlow = this.this$0.uiStateCurrentPortfolioSettingsFlow;
            label3 = this.this$0.label(recommendationReviewState.getRemotePortfolioProfile().getInvestmentStyle());
            List<String> selectedSatellites = recommendationReviewState.getRemotePortfolioProfile().getSelectedSatellites();
            final RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
            String joinToString$default = CollectionsKt.joinToString$default(selectedSatellites, null, null, null, 0, null, new Function1() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updatePortfolioHeader$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    CharSequence invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = RecommendationReviewViewModel$updatePortfolioHeader$2.invokeSuspend$lambda$0(RecommendationReviewViewModel.this, (String) obj2);
                    return invokeSuspend$lambda$0;
                }
            }, 31, null);
            String portfolioSuitabilityReason = recommendationReviewState.getPortfolioSuitabilityReason();
            set = this.this$0.suitableStates;
            this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(label2);
            this.label = 1;
            if (mutableStateFlow.emit(new RecommendationReviewUiState.CurrentPortfolioSettings(str, str2, label3, label2, joinToString$default, portfolioSuitabilityReason, set.contains(recommendationReviewState.getPortfolioSuitabilityType()), this.this$0.getPortfolioDataForUnlock(recommendationReviewState)), this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(RecommendationReviewViewModel recommendationReviewViewModel, String str) {
        String themeLabel;
        themeLabel = recommendationReviewViewModel.themeLabel(str);
        return themeLabel;
    }
}
