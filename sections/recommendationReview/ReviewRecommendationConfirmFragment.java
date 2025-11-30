package com.moneyfarm.sections.recommendationReview;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgsLazy;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenReviewRecommendationConfirmBinding;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.navigation.views.AbsNavigationFlowFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: ReviewRecommendationConfirmFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationConfirmFragment;", "Lcom/moneyfarm/navigation/views/AbsNavigationFlowFragment;", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationRoute;", "<init>", "()V", "binding", "Lcom/moneyfarm/databinding/ScreenReviewRecommendationConfirmBinding;", "navArgs", "Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationConfirmFragmentArgs;", "getNavArgs", "()Lcom/moneyfarm/sections/recommendationReview/ReviewRecommendationConfirmFragmentArgs;", "navArgs$delegate", "Landroidx/navigation/NavArgsLazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ReviewRecommendationConfirmFragment extends AbsNavigationFlowFragment<ReviewRecommendationRoute> {
    public static final int $stable = 8;
    private ScreenReviewRecommendationConfirmBinding binding;

    /* renamed from: navArgs$delegate, reason: from kotlin metadata */
    private final NavArgsLazy navArgs;

    public ReviewRecommendationConfirmFragment() {
        final ReviewRecommendationConfirmFragment reviewRecommendationConfirmFragment = this;
        this.navArgs = new NavArgsLazy(Reflection.getOrCreateKotlinClass(ReviewRecommendationConfirmFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationConfirmFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ReviewRecommendationConfirmFragmentArgs getNavArgs() {
        return (ReviewRecommendationConfirmFragmentArgs) this.navArgs.getValue();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenReviewRecommendationConfirmBinding inflate = ScreenReviewRecommendationConfirmBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScreenReviewRecommendationConfirmBinding screenReviewRecommendationConfirmBinding = this.binding;
        if (screenReviewRecommendationConfirmBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenReviewRecommendationConfirmBinding = null;
        }
        HeaderIconMarkdown headerIconMarkdown = screenReviewRecommendationConfirmBinding.reviewRecommendationConfirmHeader;
        headerIconMarkdown.setIconSize(R.dimen.IconSize80, R.dimen.IconSize80);
        headerIconMarkdown.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin32), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin20));
        headerIconMarkdown.setAnimation(com.moneyfarm.designSystem.R.raw.ic_animated_confirmation, false, Integer.valueOf(GravityCompat.START), 200L, new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), com.moneyfarm.designSystem.R.color.InterfaceFeedbackPositiveStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), com.moneyfarm.designSystem.R.color.InterfaceFeedbackPositiveLightest), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), com.moneyfarm.designSystem.R.color.InterfaceFeedbackPositiveLightest));
        headerIconMarkdown.setTitle(getNavArgs().getTitle(), GravityCompat.START);
        HeaderBaseMarkdown.setMarkdown$default(headerIconMarkdown, getNavArgs().getMarkdown(), GravityCompat.START, null, 4, null);
        ScreenReviewRecommendationConfirmBinding screenReviewRecommendationConfirmBinding2 = this.binding;
        if (screenReviewRecommendationConfirmBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenReviewRecommendationConfirmBinding2 = null;
        }
        ButtonSimple buttonSimple = screenReviewRecommendationConfirmBinding2.reviewRecommendationConfirmCta;
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, getNavArgs().getCtaLabel(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.recommendationReview.ReviewRecommendationConfirmFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReviewRecommendationConfirmFragment.this.finishActivity();
            }
        });
    }
}
