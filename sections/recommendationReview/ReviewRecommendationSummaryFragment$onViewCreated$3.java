package com.moneyfarm.sections.recommendationReview;

import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.EntrySuitabilityReportConfirmationCardBinding;
import com.moneyfarm.databinding.ScreenReviewRecommendationSummaryBinding;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: ReviewRecommendationSummaryFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3", f = "ReviewRecommendationSummaryFragment.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class ReviewRecommendationSummaryFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReviewRecommendationSummaryFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewRecommendationSummaryFragment$onViewCreated$3(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment, Continuation<? super ReviewRecommendationSummaryFragment$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = reviewRecommendationSummaryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewRecommendationSummaryFragment$onViewCreated$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReviewRecommendationSummaryFragment$onViewCreated$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReviewRecommendationSummaryFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3$1", f = "ReviewRecommendationSummaryFragment.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ReviewRecommendationSummaryFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = reviewRecommendationSummaryFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ReviewRecommendationSummaryFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C02981<T> implements FlowCollector {
            final /* synthetic */ ReviewRecommendationSummaryFragment this$0;

            C02981(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment) {
                this.this$0 = reviewRecommendationSummaryFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((SuitabilityReportState) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(SuitabilityReportState suitabilityReportState, Continuation<? super Unit> continuation) {
                ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding;
                RecommendationReviewViewModel mReviewRecommendationViewModel;
                ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding2;
                RecommendationReviewViewModel mReviewRecommendationViewModel2;
                if (suitabilityReportState == null) {
                    mReviewRecommendationViewModel2 = this.this$0.getMReviewRecommendationViewModel();
                    mReviewRecommendationViewModel2.generateSuitabilityReport();
                    return Unit.INSTANCE;
                }
                screenReviewRecommendationSummaryBinding = this.this$0.binding;
                ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding3 = null;
                if (screenReviewRecommendationSummaryBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenReviewRecommendationSummaryBinding = null;
                }
                EntrySuitabilityReportConfirmationCardBinding suitabilityReportConfirmation = screenReviewRecommendationSummaryBinding.suitabilityReportConfirmation;
                Intrinsics.checkNotNullExpressionValue(suitabilityReportConfirmation, "suitabilityReportConfirmation");
                mReviewRecommendationViewModel = this.this$0.getMReviewRecommendationViewModel();
                C02991 c02991 = new C02991(mReviewRecommendationViewModel);
                final ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment = this.this$0;
                Function1<? super PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> function1 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit emit$lambda$1;
                        emit$lambda$1 = ReviewRecommendationSummaryFragment$onViewCreated$3.AnonymousClass1.C02981.emit$lambda$1(ReviewRecommendationSummaryFragment.this, (PortfolioRecommendationsExAnteSuitabilityReportEntity) obj);
                        return emit$lambda$1;
                    }
                };
                screenReviewRecommendationSummaryBinding2 = this.this$0.binding;
                if (screenReviewRecommendationSummaryBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    screenReviewRecommendationSummaryBinding3 = screenReviewRecommendationSummaryBinding2;
                }
                suitabilityReportState.applyToUi(suitabilityReportConfirmation, c02991, function1, new AnonymousClass3(screenReviewRecommendationSummaryBinding3.reviewRecommendationSummaryCta));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: ReviewRecommendationSummaryFragment.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class C02991 extends FunctionReferenceImpl implements Function0<Unit> {
                C02991(Object obj) {
                    super(0, obj, RecommendationReviewViewModel.class, "generateSuitabilityReport", "generateSuitabilityReport()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((RecommendationReviewViewModel) this.receiver).generateSuitabilityReport();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$1(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment, PortfolioRecommendationsExAnteSuitabilityReportEntity it) {
                RecommendationReviewViewModel mReviewRecommendationViewModel;
                ActivityResultLauncher<String> activityResultLauncher;
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity activity = reviewRecommendationSummaryFragment.getActivity();
                if (activity != null) {
                    if (!PermissionUtils.INSTANCE.canWriteExternalStorage(activity)) {
                        activityResultLauncher = reviewRecommendationSummaryFragment.requestPermissionLauncher;
                        PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(activity, activityResultLauncher);
                    } else {
                        mReviewRecommendationViewModel = reviewRecommendationSummaryFragment.getMReviewRecommendationViewModel();
                        mReviewRecommendationViewModel.getSuitabilityReportPdf(it.getDocumentId());
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: ReviewRecommendationSummaryFragment.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$3$1$1$3, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
                AnonymousClass3(Object obj) {
                    super(1, obj, ButtonSimple.class, "setEnabled", "setEnabled(Z)V", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    ((ButtonSimple) this.receiver).setEnabled(z);
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RecommendationReviewViewModel mReviewRecommendationViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mReviewRecommendationViewModel = this.this$0.getMReviewRecommendationViewModel();
                this.label = 1;
                if (mReviewRecommendationViewModel.getSuitabilityReportFlow().collect(new C02981(this.this$0), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.CREATED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
