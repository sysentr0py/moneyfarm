package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updateRiskLevel$2", f = "RecommendationReviewViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1}, l = {434, 419}, m = "invokeSuspend", n = {"state", "availablePortfolioModels$delegate", g.h, "portfolioModels", "$i$a$-let-RecommendationReviewViewModel$updateRiskLevel$2$1", "selectedRiskLevel", "state", "availablePortfolioModels$delegate"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$updateRiskLevel$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecommendationReviewPortfolioModelEntity $portfolioLevelEntity;
    int I$0;
    int I$1;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$updateRiskLevel$2(RecommendationReviewViewModel recommendationReviewViewModel, RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity, Continuation<? super RecommendationReviewViewModel$updateRiskLevel$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
        this.$portfolioLevelEntity = recommendationReviewPortfolioModelEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$updateRiskLevel$2 recommendationReviewViewModel$updateRiskLevel$2 = new RecommendationReviewViewModel$updateRiskLevel$2(this.this$0, this.$portfolioLevelEntity, continuation);
        recommendationReviewViewModel$updateRiskLevel$2.L$0 = obj;
        return recommendationReviewViewModel$updateRiskLevel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$updateRiskLevel$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e4, code lost:
    
        if (r4.emit(r2, r13) != r1) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Lazy lazy;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        RecommendationReviewUiState.RiskLevel riskLevel;
        ArrayList arrayList;
        int selectedLevel;
        Lazy lazy2;
        final RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            lazy = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updateRiskLevel$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    List invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = RecommendationReviewViewModel$updateRiskLevel$2.invokeSuspend$lambda$0(RecommendationReviewState.this);
                    return invokeSuspend$lambda$0;
                }
            });
            mutableStateFlow = this.this$0.uiStateRiskLevelFlow;
            RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity = this.$portfolioLevelEntity;
            if (recommendationReviewPortfolioModelEntity == null) {
                mutableStateFlow2 = mutableStateFlow;
                riskLevel = null;
                this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lazy);
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
            } else {
                RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
                if (recommendationReviewState.getSelectedInvestmentStyle() == InvestmentStyleEntity.Cash) {
                    arrayList = CollectionsKt.emptyList();
                    selectedLevel = -1;
                } else {
                    List<PortfolioRecommendationsEntity.AvailablePortfolio> invokeSuspend$lambda$1 = invokeSuspend$lambda$1(lazy);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(invokeSuspend$lambda$1, 10));
                    Iterator<T> it = invokeSuspend$lambda$1.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(recommendationReviewViewModel.toStubModel((PortfolioRecommendationsEntity.AvailablePortfolio) it.next(), recommendationReviewState.getSelectedInvestmentAllocation()));
                    }
                    arrayList = arrayList2;
                    selectedLevel = recommendationReviewState.getSelectedLevel();
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lazy);
                this.L$2 = SpillingKt.nullOutSpilledVariable(recommendationReviewPortfolioModelEntity);
                this.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$4 = mutableStateFlow;
                this.I$0 = 0;
                this.I$1 = selectedLevel;
                this.label = 1;
                Object riskLevelViewHolderModel = recommendationReviewViewModel.getRiskLevelViewHolderModel(arrayList, selectedLevel, recommendationReviewPortfolioModelEntity, this);
                if (riskLevelViewHolderModel != coroutine_suspended) {
                    lazy2 = lazy;
                    obj = riskLevelViewHolderModel;
                }
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            mutableStateFlow = (MutableStateFlow) this.L$4;
            lazy2 = (Lazy) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        MutableStateFlow mutableStateFlow3 = mutableStateFlow;
        riskLevel = (RecommendationReviewUiState.RiskLevel) obj;
        lazy = lazy2;
        mutableStateFlow2 = mutableStateFlow3;
        this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
        this.L$1 = SpillingKt.nullOutSpilledVariable(lazy);
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$0(RecommendationReviewState recommendationReviewState) {
        return recommendationReviewState.getPortfolioRecommendations().getAvailablePortfolios();
    }

    private static final List<PortfolioRecommendationsEntity.AvailablePortfolio> invokeSuspend$lambda$1(Lazy<? extends List<PortfolioRecommendationsEntity.AvailablePortfolio>> lazy) {
        return lazy.getValue();
    }
}
