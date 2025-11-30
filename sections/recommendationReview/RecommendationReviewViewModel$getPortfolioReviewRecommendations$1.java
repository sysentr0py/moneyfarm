package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.pdfview.subsamplincscaleimageview.SubsamplingScaleImageView;
import io.sentry.protocol.Response;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$getPortfolioReviewRecommendations$1", f = "RecommendationReviewViewModel.kt", i = {2, 3, 4, 5, 6, 7, 8, 9, 10}, l = {171, 173, 174, 178, SubsamplingScaleImageView.ORIENTATION_180, 182, 184, 188, 190, 192, 194}, m = "invokeSuspend", n = {Response.TYPE, Response.TYPE, Response.TYPE, Response.TYPE, Response.TYPE, Response.TYPE, Response.TYPE, Response.TYPE, Response.TYPE}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$getPortfolioReviewRecommendations$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $portfolioId;
    Object L$0;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$getPortfolioReviewRecommendations$1(RecommendationReviewViewModel recommendationReviewViewModel, String str, Continuation<? super RecommendationReviewViewModel$getPortfolioReviewRecommendations$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
        this.$portfolioId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendationReviewViewModel$getPortfolioReviewRecommendations$1(this.this$0, this.$portfolioId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$getPortfolioReviewRecommendations$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0189, code lost:
    
        if (r9.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 2, null), r8) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x016a, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0154, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0127, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0108, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f6, code lost:
    
        if (com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel.updateRiskLevel$default(r8.this$0, null, r8, 1, null) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        if (r9.emit(new com.moneyfarm.domain.entities.LiveDataResult.Failure((com.moneyfarm.domain.entities.error.MfErrorEntity) ((arrow.core.Either.Left) r1).getValue()), r8) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e4, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0091, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007c, code lost:
    
        if (r9.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(true, null, 2, null), r8) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x01a8, code lost:
    
        if (r9 == r0) goto L52;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000a. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        GetRecommendationReviewStateUseCase getRecommendationReviewStateUseCase;
        Either either;
        Object updateTimeHorizon;
        MutableStateFlow mutableStateFlow2;
        Object updateInvestmentStyle;
        Object updateInvestmentAllocation;
        Object updatePortfolioCustomizationThemes;
        Object fetchThematicInvestmentThreshold;
        MutableStateFlow mutableStateFlow3;
        Object onRecommendationReviewState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._uiStateLoadingFlow;
                this.label = 1;
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                getRecommendationReviewStateUseCase = this.this$0.getPortfolioRecommendationUseCase;
                this.label = 2;
                obj = getRecommendationReviewStateUseCase.execute2(this.$portfolioId, (Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewState>>) this);
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                either = (Either) obj;
                if (either instanceof Either.Left) {
                    mutableStateFlow2 = this.this$0._uiStateLoadingFlow;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.label = 3;
                    break;
                } else {
                    if (!(either instanceof Either.Right)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.setMRecommendationsReviewState((RecommendationReviewState) ((Either.Right) either).getValue());
                    this.L$0 = either;
                    this.label = 4;
                    updateTimeHorizon = this.this$0.updateTimeHorizon(this);
                    break;
                }
                return coroutine_suspended;
            case 3:
            case 11:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 4:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = either;
                this.label = 5;
                break;
            case 5:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = either;
                this.label = 6;
                updateInvestmentStyle = this.this$0.updateInvestmentStyle(this);
                break;
            case 6:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = either;
                this.label = 7;
                updateInvestmentAllocation = this.this$0.updateInvestmentAllocation(((RecommendationReviewState) ((Either.Right) either).getValue()).getProduct(), this);
                break;
            case 7:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                RecommendationReviewViewModel.selectThemes$default(this.this$0, ((RecommendationReviewState) ((Either.Right) either).getValue()).getRemotePortfolioProfile().getSelectedSatellites(), false, 2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 8;
                updatePortfolioCustomizationThemes = this.this$0.updatePortfolioCustomizationThemes(this);
                break;
            case 8:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 9;
                fetchThematicInvestmentThreshold = this.this$0.fetchThematicInvestmentThreshold(this);
                break;
            case 9:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow3 = this.this$0._uiStateLoadingFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 10;
                break;
            case 10:
                either = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.label = 11;
                onRecommendationReviewState = this.this$0.onRecommendationReviewState(new AnonymousClass1(this.this$0, null), this);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$getPortfolioReviewRecommendations$1$1", f = "RecommendationReviewViewModel.kt", i = {0, 1}, l = {198, 202}, m = "invokeSuspend", n = {"state", "state"}, s = {"L$0", "L$0"})
    /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$getPortfolioReviewRecommendations$1$1, reason: invalid class name */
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

        /* JADX WARN: Code restructure failed: missing block: B:13:0x006e, code lost:
        
            if (r7 == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0070, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
            if (r7 == r1) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int suitableLevel;
            int suitableLevel2;
            Object updateAsUnsuitableRecommendation;
            Object updatePortfolioHeader;
            RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (recommendationReviewState.getSelectedInvestmentStyle() == InvestmentStyleEntity.Cash) {
                    this.this$0.selectPortfolioLevel(recommendationReviewState.getSelectedLevel());
                } else {
                    suitableLevel = this.this$0.getSuitableLevel(recommendationReviewState);
                    if (suitableLevel == -1) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                        this.label = 1;
                        updateAsUnsuitableRecommendation = this.this$0.updateAsUnsuitableRecommendation(this);
                    } else {
                        RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
                        suitableLevel2 = recommendationReviewViewModel.getSuitableLevel(recommendationReviewState);
                        recommendationReviewViewModel.selectPortfolioLevel(suitableLevel2);
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
            this.label = 2;
            updatePortfolioHeader = this.this$0.updatePortfolioHeader(this);
        }
    }
}
