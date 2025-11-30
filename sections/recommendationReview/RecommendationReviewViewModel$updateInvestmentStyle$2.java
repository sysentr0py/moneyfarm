package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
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
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$updateInvestmentStyle$2", f = "RecommendationReviewViewModel.kt", i = {0, 0, 0}, l = {366}, m = "invokeSuspend", n = {"state", "supportedStyles", "enabledStyles"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$updateInvestmentStyle$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.GiaDiscretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.IsaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.JisaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductEntity.PipDiscretionary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionary.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductEntity.GiaAdviceAndExecution.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductEntity.GiaAdvisory.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductEntity.GiaExecutionOnly.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProductEntity.IsaCash.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProductEntity.IsaExecutionOnly.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ProductEntity.Unknown.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$updateInvestmentStyle$2(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$updateInvestmentStyle$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$updateInvestmentStyle$2 recommendationReviewViewModel$updateInvestmentStyle$2 = new RecommendationReviewViewModel$updateInvestmentStyle$2(this.this$0, continuation);
        recommendationReviewViewModel$updateInvestmentStyle$2.L$0 = obj;
        return recommendationReviewViewModel$updateInvestmentStyle$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$updateInvestmentStyle$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0041. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Set createSetBuilder = SetsKt.createSetBuilder();
            createSetBuilder.add(InvestmentStyleEntity.Classic);
            Set set = createSetBuilder;
            InvestmentStyleEntity investmentStyleEntity = InvestmentStyleEntity.ESG;
            switch (WhenMappings.$EnumSwitchMapping$0[recommendationReviewState.getProduct().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    set.add(investmentStyleEntity);
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    InvestmentStyleEntity investmentStyleEntity2 = InvestmentStyleEntity.Cash;
                    if ((FeatureProviders.INSTANCE.isEnabled(new Feature.ReviewCashInvestmentStylePortfolio()) || recommendationReviewState.getRemotePortfolioProfile().getInvestmentStyle() == InvestmentStyleEntity.Cash) && recommendationReviewState.getProduct() != ProductEntity.SIPPDiscretionaryV2) {
                        set.add(investmentStyleEntity2);
                    }
                    Set build = SetsKt.build(createSetBuilder);
                    Set createSetBuilder2 = SetsKt.createSetBuilder();
                    createSetBuilder2.add(InvestmentStyleEntity.Classic);
                    createSetBuilder2.add(InvestmentStyleEntity.ESG);
                    Set set2 = createSetBuilder2;
                    InvestmentStyleEntity investmentStyleEntity3 = InvestmentStyleEntity.Cash;
                    if (recommendationReviewState.getSelectedInvestmentAllocation() == InvestmentAllocationEntity.Managed && recommendationReviewState.getProduct() != ProductEntity.SIPPDiscretionaryV2) {
                        set2.add(investmentStyleEntity3);
                    }
                    Set build2 = SetsKt.build(createSetBuilder2);
                    if (build.size() > 1) {
                        mutableStateFlow = this.this$0.uiStateInvestmentStyleFlow;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(build);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(build2);
                        this.label = 1;
                        if (mutableStateFlow.emit(new RecommendationReviewUiState.InvestmentStyle(build, build2, recommendationReviewState.getSelectedInvestmentStyle()), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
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
