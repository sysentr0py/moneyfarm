package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$selectInvestmentStyle$1", f = "RecommendationReviewViewModel.kt", i = {}, l = {614}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$selectInvestmentStyle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ InvestmentStyleEntity $investmentStyle;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$selectInvestmentStyle$1(RecommendationReviewViewModel recommendationReviewViewModel, InvestmentStyleEntity investmentStyleEntity, Continuation<? super RecommendationReviewViewModel$selectInvestmentStyle$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
        this.$investmentStyle = investmentStyleEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendationReviewViewModel$selectInvestmentStyle$1(this.this$0, this.$investmentStyle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$selectInvestmentStyle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$selectInvestmentStyle$1$1", f = "RecommendationReviewViewModel.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6}, l = {627, 629, 631, 633, 647, 649, 662}, m = "invokeSuspend", n = {"state", "resetSelections", "state", "resetSelections", "state", "resetSelections", "state", "resetSelections", "state", "resetSelections", "level", "$i$a$-let-RecommendationReviewViewModel$selectInvestmentStyle$1$1$3", "state", "resetSelections", "level", "$i$a$-let-RecommendationReviewViewModel$selectInvestmentStyle$1$1$3", "state", "resetSelections"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "I$0", "I$1", "L$0", "Z$0", "I$0", "I$1", "L$0", "Z$0"})
    /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$selectInvestmentStyle$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
        final /* synthetic */ InvestmentStyleEntity $investmentStyle;
        int I$0;
        int I$1;
        /* synthetic */ Object L$0;
        boolean Z$0;
        int label;
        final /* synthetic */ RecommendationReviewViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecommendationReviewViewModel recommendationReviewViewModel, InvestmentStyleEntity investmentStyleEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recommendationReviewViewModel;
            this.$investmentStyle = investmentStyleEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$investmentStyle, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0169, code lost:
        
            if (r13 != r0) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0126, code lost:
        
            if (r13 == r0) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0138, code lost:
        
            if (r13 == r0) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c8, code lost:
        
            if (r13 == r0) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00b4, code lost:
        
            if (r13 == r0) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a0, code lost:
        
            if (r13 != r0) goto L33;
         */
        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:12:0x014f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object updateInvestmentAllocation;
            boolean z;
            Object updateInvestmentStyle;
            Object updateTimeHorizon;
            Object updatePortfolioCustomizationThemes;
            int suitableLevel;
            Object selectPortfolioLevelSync;
            Object updateAsUnsuitableRecommendation;
            Object fetchRecommendations;
            TimeHorizonEntity timeHorizon;
            RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    InvestmentStyleEntity selectedInvestmentStyle = recommendationReviewState.getSelectedInvestmentStyle();
                    InvestmentStyleEntity investmentStyleEntity = this.$investmentStyle;
                    boolean z2 = (selectedInvestmentStyle == InvestmentStyleEntity.Cash && investmentStyleEntity != InvestmentStyleEntity.Cash) || (selectedInvestmentStyle != InvestmentStyleEntity.Cash && investmentStyleEntity == InvestmentStyleEntity.Cash);
                    RecommendationReviewState.changePortfolioProfile$default(recommendationReviewState, this.this$0.getSelectedTimeHorizon(recommendationReviewState), this.$investmentStyle == InvestmentStyleEntity.Cash ? Boxing.boxInt(0) : null, this.$investmentStyle, null, null, 24, null);
                    this.L$0 = recommendationReviewState;
                    this.Z$0 = z2;
                    this.label = 1;
                    updateInvestmentAllocation = this.this$0.updateInvestmentAllocation(recommendationReviewState.getProduct(), this);
                    if (updateInvestmentAllocation != coroutine_suspended) {
                        z = z2;
                        this.L$0 = recommendationReviewState;
                        this.Z$0 = z;
                        this.label = 2;
                        updateInvestmentStyle = this.this$0.updateInvestmentStyle(this);
                        break;
                    }
                    return coroutine_suspended;
                case 1:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = recommendationReviewState;
                    this.Z$0 = z;
                    this.label = 2;
                    updateInvestmentStyle = this.this$0.updateInvestmentStyle(this);
                    break;
                case 2:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = recommendationReviewState;
                    this.Z$0 = z;
                    this.label = 3;
                    updateTimeHorizon = this.this$0.updateTimeHorizon(this);
                    break;
                case 3:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = recommendationReviewState;
                    this.Z$0 = z;
                    this.label = 4;
                    updatePortfolioCustomizationThemes = this.this$0.updatePortfolioCustomizationThemes(this);
                    break;
                case 4:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        if (recommendationReviewState.getSelectedInvestmentStyle() != InvestmentStyleEntity.Cash) {
                            suitableLevel = this.this$0.getSuitableLevel(recommendationReviewState);
                            RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
                            if (recommendationReviewState.getSelectedLevel() != suitableLevel) {
                                if (suitableLevel == -1) {
                                    this.L$0 = recommendationReviewState;
                                    this.Z$0 = z;
                                    this.I$0 = suitableLevel;
                                    this.I$1 = 0;
                                    this.label = 5;
                                    updateAsUnsuitableRecommendation = recommendationReviewViewModel.updateAsUnsuitableRecommendation(this);
                                    break;
                                } else {
                                    this.L$0 = recommendationReviewState;
                                    this.Z$0 = z;
                                    this.I$0 = suitableLevel;
                                    this.I$1 = 0;
                                    this.label = 6;
                                    selectPortfolioLevelSync = recommendationReviewViewModel.selectPortfolioLevelSync(recommendationReviewState, suitableLevel, this);
                                    break;
                                }
                            }
                            timeHorizon = recommendationReviewState.getRemotePortfolioProfile().getTimeHorizon();
                            RecommendationReviewViewModel recommendationReviewViewModel2 = this.this$0;
                            if (!Intrinsics.areEqual(recommendationReviewState.getSelectedTimeHorizon(), timeHorizon)) {
                                recommendationReviewViewModel2.selectPortfolioTimeHorizon(timeHorizon);
                                return Unit.INSTANCE;
                            }
                        } else if (!(recommendationReviewState.getSelectedTimeHorizon() instanceof TimeHorizonEntity.Short)) {
                            Iterator<T> it = recommendationReviewState.getSupportedTimeHorizonYears().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    if (((TimeHorizonEntity) next) instanceof TimeHorizonEntity.Short) {
                                        obj2 = next;
                                    }
                                }
                            }
                            TimeHorizonEntity timeHorizonEntity = (TimeHorizonEntity) obj2;
                            if (timeHorizonEntity != null) {
                                this.this$0.selectPortfolioTimeHorizon(timeHorizonEntity);
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                    this.Z$0 = z;
                    this.label = 7;
                    fetchRecommendations = this.this$0.fetchRecommendations(this);
                    break;
                case 5:
                case 6:
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    timeHorizon = recommendationReviewState.getRemotePortfolioProfile().getTimeHorizon();
                    RecommendationReviewViewModel recommendationReviewViewModel22 = this.this$0;
                    if (!Intrinsics.areEqual(recommendationReviewState.getSelectedTimeHorizon(), timeHorizon)) {
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                    this.Z$0 = z;
                    this.label = 7;
                    fetchRecommendations = this.this$0.fetchRecommendations(this);
                    break;
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
            onRecommendationReviewState = this.this$0.onRecommendationReviewState(new AnonymousClass1(this.this$0, this.$investmentStyle, null), this);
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
