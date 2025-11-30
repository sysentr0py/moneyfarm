package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$submitReview$1", f = "RecommendationReviewViewModel.kt", i = {}, l = {949}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$submitReview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$submitReview$1(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$submitReview$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendationReviewViewModel$submitReview$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$submitReview$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$submitReview$1$1", f = "RecommendationReviewViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {956, 962}, m = "invokeSuspend", n = {"state", "portfolioModelId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecommendationReviewViewModel$submitReview$1$1$1", "state", "portfolioModelId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-RecommendationReviewViewModel$submitReview$1$1$1"}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3"})
    /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$submitReview$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0180  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0192  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0149  */
        /* JADX WARN: Type inference failed for: r0v38, types: [arrow.core.raise.Raise] */
        /* JADX WARN: Type inference failed for: r10v8, types: [arrow.core.raise.Raise] */
        /* JADX WARN: Type inference failed for: r11v8, types: [arrow.core.raise.Raise] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String selectedModelPortfolioId;
            MutableLiveData mutableLiveData;
            MutableLiveData mutableLiveData2;
            RecommendationReviewViewModel recommendationReviewViewModel;
            DefaultRaise defaultRaise;
            int i;
            DefaultRaise defaultRaise2;
            int i2;
            int i3;
            int i4;
            PortfolioRecommendationRepository portfolioRecommendationRepository;
            String str;
            Object postRecommendationExAnteSuitabilityReportAccept;
            int i5;
            DefaultRaise defaultRaise3;
            String str2;
            int i6;
            RecommendationReviewViewModel recommendationReviewViewModel2;
            DefaultRaise defaultRaise4;
            PortfolioRecommendationsExAnteSuitabilityReportEntity report;
            DefaultRaise defaultRaise5;
            MutableLiveData mutableLiveData3;
            PortfolioRecommendationRepository portfolioRecommendationRepository2;
            Object changePortfolioModel;
            Either left;
            LiveDataResult failure;
            RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                selectedModelPortfolioId = recommendationReviewState.getSelectedModelPortfolioId();
                if (selectedModelPortfolioId == null) {
                    return Unit.INSTANCE;
                }
                mutableLiveData = this.this$0.mReviewSubmitLiveData;
                mutableLiveData.setValue(new LiveDataResult.Loading(true, null, 2, null));
                mutableLiveData2 = this.this$0.mReviewSubmitLiveData;
                recommendationReviewViewModel = this.this$0;
                i = 0;
                defaultRaise = new DefaultRaise(false);
                try {
                    defaultRaise2 = defaultRaise;
                } catch (RaiseCancellationException e) {
                    e = e;
                    mutableLiveData3 = mutableLiveData2;
                    defaultRaise5 = defaultRaise;
                    defaultRaise5.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise5));
                    if (left instanceof Either.Right) {
                    }
                    mutableLiveData3.setValue(failure);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    defaultRaise5 = defaultRaise;
                    defaultRaise5.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                if (recommendationReviewViewModel.isReportEnabled()) {
                    portfolioRecommendationRepository = recommendationReviewViewModel.recommendationRepository;
                    String recommendationId = recommendationReviewState.getPortfolioRecommendations().getRecommendationId();
                    SuitabilityReportState value = recommendationReviewViewModel.getSuitabilityReportFlow().getValue();
                    SuitabilityReportState.Success success = value instanceof SuitabilityReportState.Success ? (SuitabilityReportState.Success) value : null;
                    if (success == null || (report = success.getReport()) == null || (str = report.getDocumentId()) == null) {
                        str = "";
                    }
                    this.L$0 = recommendationReviewState;
                    this.L$1 = selectedModelPortfolioId;
                    this.L$2 = recommendationReviewViewModel;
                    this.L$3 = defaultRaise;
                    this.L$4 = defaultRaise2;
                    this.L$5 = defaultRaise2;
                    this.L$6 = mutableLiveData2;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.label = 1;
                    postRecommendationExAnteSuitabilityReportAccept = portfolioRecommendationRepository.postRecommendationExAnteSuitabilityReportAccept(recommendationId, str, this);
                    if (postRecommendationExAnteSuitabilityReportAccept == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = 0;
                    i5 = 0;
                    defaultRaise3 = defaultRaise2;
                    str2 = selectedModelPortfolioId;
                    i6 = 0;
                    recommendationReviewViewModel2 = recommendationReviewViewModel;
                    defaultRaise4 = defaultRaise3;
                } else {
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    portfolioRecommendationRepository2 = recommendationReviewViewModel.recommendationRepository;
                    String portfolioId = recommendationReviewState.getPortfolioId();
                    String recommendationId2 = recommendationReviewState.getPortfolioRecommendations().getRecommendationId();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(selectedModelPortfolioId);
                    this.L$2 = defaultRaise;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                    this.L$4 = defaultRaise2;
                    this.L$5 = mutableLiveData2;
                    this.L$6 = null;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.I$2 = i3;
                    this.I$3 = i4;
                    this.label = 2;
                    changePortfolioModel = portfolioRecommendationRepository2.changePortfolioModel(portfolioId, recommendationId2, selectedModelPortfolioId, this);
                    if (changePortfolioModel != coroutine_suspended) {
                        mutableLiveData3 = mutableLiveData2;
                        defaultRaise5 = defaultRaise;
                        Success success2 = (Success) defaultRaise2.bind((Either) changePortfolioModel);
                        defaultRaise5.complete();
                        left = new Either.Right(success2);
                        if (left instanceof Either.Right) {
                        }
                        mutableLiveData3.setValue(failure);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableLiveData3 = (MutableLiveData) this.L$5;
                    ?? r0 = (Raise) this.L$4;
                    defaultRaise5 = (DefaultRaise) this.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        defaultRaise2 = r0;
                        changePortfolioModel = obj;
                        Success success22 = (Success) defaultRaise2.bind((Either) changePortfolioModel);
                        defaultRaise5.complete();
                        left = new Either.Right(success22);
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise5.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise5));
                        if (left instanceof Either.Right) {
                        }
                        mutableLiveData3.setValue(failure);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise5.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    if (left instanceof Either.Right) {
                        failure = new LiveDataResult.Success(Unit.INSTANCE);
                    } else if (left instanceof Either.Left) {
                        failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) left).getValue());
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    mutableLiveData3.setValue(failure);
                    return Unit.INSTANCE;
                }
                int i8 = this.I$3;
                int i9 = this.I$2;
                int i10 = this.I$1;
                int i11 = this.I$0;
                MutableLiveData mutableLiveData4 = (MutableLiveData) this.L$6;
                ?? r10 = (Raise) this.L$5;
                ?? r11 = (Raise) this.L$4;
                DefaultRaise defaultRaise6 = (DefaultRaise) this.L$3;
                RecommendationReviewViewModel recommendationReviewViewModel3 = (RecommendationReviewViewModel) this.L$2;
                String str3 = (String) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    i6 = i10;
                    defaultRaise = defaultRaise6;
                    defaultRaise3 = r10;
                    str2 = str3;
                    recommendationReviewViewModel2 = recommendationReviewViewModel3;
                    defaultRaise4 = r11;
                    i5 = i11;
                    i = i8;
                    mutableLiveData2 = mutableLiveData4;
                    i3 = i9;
                    postRecommendationExAnteSuitabilityReportAccept = obj;
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    mutableLiveData3 = mutableLiveData4;
                    defaultRaise5 = defaultRaise6;
                    defaultRaise5.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise5));
                    if (left instanceof Either.Right) {
                    }
                    mutableLiveData3.setValue(failure);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise5 = defaultRaise6;
                    defaultRaise5.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
            defaultRaise3.bind((Either) postRecommendationExAnteSuitabilityReportAccept);
            int i12 = i5;
            i4 = i;
            i = i12;
            i2 = i6;
            defaultRaise2 = defaultRaise4;
            recommendationReviewViewModel = recommendationReviewViewModel2;
            selectedModelPortfolioId = str2;
            portfolioRecommendationRepository2 = recommendationReviewViewModel.recommendationRepository;
            String portfolioId2 = recommendationReviewState.getPortfolioId();
            String recommendationId22 = recommendationReviewState.getPortfolioRecommendations().getRecommendationId();
            this.L$0 = SpillingKt.nullOutSpilledVariable(recommendationReviewState);
            this.L$1 = SpillingKt.nullOutSpilledVariable(selectedModelPortfolioId);
            this.L$2 = defaultRaise;
            this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
            this.L$4 = defaultRaise2;
            this.L$5 = mutableLiveData2;
            this.L$6 = null;
            this.I$0 = i;
            this.I$1 = i2;
            this.I$2 = i3;
            this.I$3 = i4;
            this.label = 2;
            changePortfolioModel = portfolioRecommendationRepository2.changePortfolioModel(portfolioId2, recommendationId22, selectedModelPortfolioId, this);
            if (changePortfolioModel != coroutine_suspended) {
            }
            return coroutine_suspended;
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
