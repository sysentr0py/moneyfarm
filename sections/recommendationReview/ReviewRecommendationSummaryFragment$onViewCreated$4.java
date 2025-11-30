package com.moneyfarm.sections.recommendationReview;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.ScreenReviewRecommendationSummaryBinding;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportPdfState;
import defpackage.isNotAttached;
import java.io.File;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: ReviewRecommendationSummaryFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$4", f = "ReviewRecommendationSummaryFragment.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class ReviewRecommendationSummaryFragment$onViewCreated$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReviewRecommendationSummaryFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewRecommendationSummaryFragment$onViewCreated$4(ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment, Continuation<? super ReviewRecommendationSummaryFragment$onViewCreated$4> continuation) {
        super(2, continuation);
        this.this$0 = reviewRecommendationSummaryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReviewRecommendationSummaryFragment$onViewCreated$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReviewRecommendationSummaryFragment$onViewCreated$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReviewRecommendationSummaryFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$4$1", f = "ReviewRecommendationSummaryFragment.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment$onViewCreated$4$1, reason: invalid class name */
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RecommendationReviewViewModel mReviewRecommendationViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mReviewRecommendationViewModel = this.this$0.getMReviewRecommendationViewModel();
                StateFlow<SuitabilityReportPdfState> suitabilityReportPdfFlow = mReviewRecommendationViewModel.getSuitabilityReportPdfFlow();
                final ReviewRecommendationSummaryFragment reviewRecommendationSummaryFragment = this.this$0;
                this.label = 1;
                if (suitabilityReportPdfFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationSummaryFragment.onViewCreated.4.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SuitabilityReportPdfState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SuitabilityReportPdfState suitabilityReportPdfState, Continuation<? super Unit> continuation) {
                        RecommendationReviewViewModel mReviewRecommendationViewModel2;
                        ScreenReviewRecommendationSummaryBinding screenReviewRecommendationSummaryBinding;
                        if (suitabilityReportPdfState != null) {
                            if (suitabilityReportPdfState instanceof SuitabilityReportPdfState.Loading) {
                                ReviewRecommendationSummaryFragment.this.setLoading(true);
                            } else if (suitabilityReportPdfState instanceof SuitabilityReportPdfState.Error) {
                                ReviewRecommendationSummaryFragment.this.setLoading(false);
                                MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
                                screenReviewRecommendationSummaryBinding = ReviewRecommendationSummaryFragment.this.binding;
                                if (screenReviewRecommendationSummaryBinding == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    screenReviewRecommendationSummaryBinding = null;
                                }
                                companion.showError(screenReviewRecommendationSummaryBinding.getRoot().getContext(), MfError.INSTANCE.get());
                            } else {
                                if (!(suitabilityReportPdfState instanceof SuitabilityReportPdfState.Success)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ReviewRecommendationSummaryFragment.this.setLoading(false);
                                FragmentActivity activity = ReviewRecommendationSummaryFragment.this.getActivity();
                                if (activity == null) {
                                    return Unit.INSTANCE;
                                }
                                FragmentActivity fragmentActivity = activity;
                                SuitabilityReportPdfState.Success success = (SuitabilityReportPdfState.Success) suitabilityReportPdfState;
                                File publicDownloadsDirFile = CommonUtils.INSTANCE.getPublicDownloadsDirFile(fragmentActivity, success.getFileName());
                                Uri fileProviderUri = isNotAttached.getFileProviderUri(fragmentActivity, publicDownloadsDirFile);
                                CommonUtils.INSTANCE.writeFile(publicDownloadsDirFile, success.getResponse().byteStream());
                                if (publicDownloadsDirFile.exists()) {
                                    CommonUtils.INSTANCE.startActivityPDF(fragmentActivity, fileProviderUri);
                                }
                                mReviewRecommendationViewModel2 = ReviewRecommendationSummaryFragment.this.getMReviewRecommendationViewModel();
                                mReviewRecommendationViewModel2.resetSuitabilityReportPdfState();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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
