package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity;
import com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$fetchModelPortfolio$2", f = "RecommendationReviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$fetchModelPortfolio$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$fetchModelPortfolio$2(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$fetchModelPortfolio$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$fetchModelPortfolio$2 recommendationReviewViewModel$fetchModelPortfolio$2 = new RecommendationReviewViewModel$fetchModelPortfolio$2(this.this$0, continuation);
        recommendationReviewViewModel$fetchModelPortfolio$2.L$0 = obj;
        return recommendationReviewViewModel$fetchModelPortfolio$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$fetchModelPortfolio$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String selectedModelPortfolioId = recommendationReviewState.getSelectedModelPortfolioId();
        if (selectedModelPortfolioId == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), null, null, new AnonymousClass1(this.this$0, selectedModelPortfolioId, (recommendationReviewState.getProduct() == ProductEntity.SIPPDiscretionary && recommendationReviewState.getRemainingYears() == 0) ? 20 : this.this$0.getSelectedTimeHorizon(recommendationReviewState).getDefaultYear(), null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$fetchModelPortfolio$2$1", f = "RecommendationReviewViewModel.kt", i = {2, 2, 2}, l = {786, 789, 805, 787}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-also-RecommendationReviewViewModel$fetchModelPortfolio$2$1$1"}, s = {"L$0", "L$2", "I$0"})
    /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$fetchModelPortfolio$2$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $portfolioModelId;
        final /* synthetic */ int $selectedYear;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ RecommendationReviewViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecommendationReviewViewModel recommendationReviewViewModel, String str, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recommendationReviewViewModel;
            this.$portfolioModelId = str;
            this.$selectedYear = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$portfolioModelId, this.$selectedYear, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0134, code lost:
        
            if (r1.emit(r3, r14) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00bc, code lost:
        
            if (r4 == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x005c, code lost:
        
            if (r1.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(true, null, 2, null), r14) == r0) goto L49;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            MutableStateFlow mutableStateFlow2;
            GetPortfolioModelUseCase getPortfolioModelUseCase;
            Datamanager datamanager;
            Object execute2;
            int monthlyContributions;
            int marketValue;
            Set deprecatedSatellites;
            Object updatePortfolioDetailRow;
            LiveDataResult liveDataResult;
            LiveDataResult failure;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._uiStateLoadingFlow;
                this.label = 1;
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                mutableStateFlow2 = (MutableStateFlow) this.L$0;
                ResultKt.throwOnFailure(obj);
                execute2 = obj;
                Either either = (Either) execute2;
                if (either instanceof Either.Left) {
                    failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 4;
                } else {
                    if (either instanceof Either.Right) {
                        LiveDataResult loading = new LiveDataResult.Loading(false, null, 2, null);
                        RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
                        deprecatedSatellites = recommendationReviewViewModel.deprecatedSatellites();
                        if (deprecatedSatellites != null) {
                            String[] strArr = (String[]) deprecatedSatellites.toArray(new String[0]);
                            recommendationReviewViewModel.onRemoveTheme((String[]) Arrays.copyOf(strArr, strArr.length));
                        }
                        RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity = (RecommendationReviewPortfolioModelEntity) ((Either.Right) either).getValue();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = loading;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loading);
                        this.L$3 = mutableStateFlow2;
                        this.I$0 = 0;
                        this.label = 3;
                        updatePortfolioDetailRow = recommendationReviewViewModel.updatePortfolioDetailRow(recommendationReviewPortfolioModelEntity, this);
                        if (updatePortfolioDetailRow != coroutine_suspended) {
                            liveDataResult = loading;
                            failure = liveDataResult;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                        }
                        return coroutine_suspended;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                mutableStateFlow2 = (MutableStateFlow) this.L$3;
                liveDataResult = (LiveDataResult.Loading) this.L$1;
                ResultKt.throwOnFailure(obj);
                failure = liveDataResult;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 4;
            }
            mutableStateFlow2 = this.this$0._uiStateLoadingFlow;
            getPortfolioModelUseCase = this.this$0.getPortfolioLevelUseCase;
            String str = this.$portfolioModelId;
            int i2 = this.$selectedYear;
            datamanager = this.this$0.datamanager;
            PlatformEntity platformEntity = datamanager.getPlatformEntity();
            RecommendationReviewState mRecommendationsReviewState = this.this$0.getMRecommendationsReviewState();
            Integer boxInt = (mRecommendationsReviewState == null || (marketValue = (int) mRecommendationsReviewState.getMarketValue()) == 0) ? null : Boxing.boxInt(marketValue);
            RecommendationReviewState mRecommendationsReviewState2 = this.this$0.getMRecommendationsReviewState();
            Integer boxInt2 = (mRecommendationsReviewState2 == null || (monthlyContributions = (int) mRecommendationsReviewState2.getMonthlyContributions()) == 0) ? null : Boxing.boxInt(monthlyContributions);
            this.L$0 = mutableStateFlow2;
            this.label = 2;
            execute2 = getPortfolioModelUseCase.execute2(new GetPortfolioModelUseCase.Input(str, i2, platformEntity, boxInt, boxInt2), (Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewPortfolioModelEntity>>) this);
        }
    }
}
