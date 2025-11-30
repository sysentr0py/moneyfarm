package com.moneyfarm.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.EntryAbsSkeletonBinding;
import io.sentry.Session;
import io.supercharge.shimmerlayout.ShimmerLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsViewFrameViewSkeleton.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B9\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001d\u001a\u00020\u0012H\u0004J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0004J\b\u0010\u001f\u001a\u00020 H\u0004J\b\u0010!\u001a\u00020 H\u0004J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0002J\u0019\u0010%\u001a\u0004\u0018\u00010\u00122\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010'R\u0013\u0010\u000b\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/moneyfarm/ui/common/AbsViewFrameViewSkeleton;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/viewbinding/ViewBinding;", "Landroid/widget/FrameLayout;", "skeletonLayoutRes", "", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "baseContentView", "<init>", "(Ljava/lang/Integer;Landroid/content/Context;Landroid/util/AttributeSet;ILandroidx/viewbinding/ViewBinding;)V", "getBaseContentView", "()Landroidx/viewbinding/ViewBinding;", "Landroidx/viewbinding/ViewBinding;", "skeletonView", "Landroid/view/View;", "entryAbsSkeletonBinding", "Lcom/moneyfarm/databinding/EntryAbsSkeletonBinding;", "shimmerLayoutContainer", "Lio/supercharge/shimmerlayout/ShimmerLayout;", "getShimmerLayoutContainer", "()Lio/supercharge/shimmerlayout/ShimmerLayout;", "shimmerLayoutContainer$delegate", "Lkotlin/Lazy;", "fadeOutAnimation", "Landroid/view/animation/AlphaAnimation;", "getContentView", "getSkeletonView", "showSkeleton", "", "hideSkeleton", "setSkeletonVisible", "visible", "", "createSkeletonView", "layoutRes", "(Ljava/lang/Integer;)Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsViewFrameViewSkeleton<T extends ViewBinding> extends FrameLayout {
    public static final int $stable = 8;
    private final T baseContentView;
    private final EntryAbsSkeletonBinding entryAbsSkeletonBinding;
    private final AlphaAnimation fadeOutAnimation;

    /* renamed from: shimmerLayoutContainer$delegate, reason: from kotlin metadata */
    private final Lazy shimmerLayoutContainer;
    private final View skeletonView;

    public /* synthetic */ AbsViewFrameViewSkeleton(Integer num, Context context, AttributeSet attributeSet, int i, ViewBinding viewBinding, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, context, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i, viewBinding);
    }

    public final T getBaseContentView() {
        return this.baseContentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsViewFrameViewSkeleton(Integer num, Context context, AttributeSet attributeSet, int i, T baseContentView) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseContentView, "baseContentView");
        this.baseContentView = baseContentView;
        View createSkeletonView = createSkeletonView(num);
        this.skeletonView = createSkeletonView;
        EntryAbsSkeletonBinding inflate = EntryAbsSkeletonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.entryAbsSkeletonBinding = inflate;
        this.shimmerLayoutContainer = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ui.common.AbsViewFrameViewSkeleton$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ShimmerLayout shimmerLayoutContainer_delegate$lambda$1;
                shimmerLayoutContainer_delegate$lambda$1 = AbsViewFrameViewSkeleton.shimmerLayoutContainer_delegate$lambda$1(AbsViewFrameViewSkeleton.this);
                return shimmerLayoutContainer_delegate$lambda$1;
            }
        });
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        this.fadeOutAnimation = alphaAnimation;
        inflate.entryAbsSkeleton.addView(baseContentView.getRoot());
        if (createSkeletonView != null) {
            inflate.entryAbsSkeleton.addView(createSkeletonView);
            createSkeletonView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShimmerLayout getShimmerLayoutContainer() {
        return (ShimmerLayout) this.shimmerLayoutContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShimmerLayout shimmerLayoutContainer_delegate$lambda$1(AbsViewFrameViewSkeleton absViewFrameViewSkeleton) {
        ShimmerLayout shimmerLayout = (ShimmerLayout) absViewFrameViewSkeleton.findViewById(R.id.skeleton_container_view);
        Intrinsics.checkNotNull(shimmerLayout);
        ViewUtilsKt.applyShimmerEffect(shimmerLayout);
        if (shimmerLayout != null) {
            return shimmerLayout;
        }
        throw new IllegalStateException("Your skeleton layout must container an instance of ShimmerLayout with id R.id.skeleton_container_view ");
    }

    protected final View getContentView() {
        View root = this.baseContentView.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    protected final View getSkeletonView() {
        return this.skeletonView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showSkeleton() {
        setSkeletonVisible(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void hideSkeleton() {
        setSkeletonVisible(false);
    }

    private final void setSkeletonVisible(boolean visible) {
        View view = this.skeletonView;
        if (view != null) {
            if (visible) {
                view.setAlpha(1.0f);
                this.skeletonView.setVisibility(0);
                this.baseContentView.getRoot().setVisibility(8);
                getShimmerLayoutContainer().startShimmerAnimation();
                return;
            }
            this.fadeOutAnimation.setAnimationListener(new Animation.AnimationListener(this) { // from class: com.moneyfarm.ui.common.AbsViewFrameViewSkeleton$setSkeletonVisible$1
                final /* synthetic */ AbsViewFrameViewSkeleton<T> this$0;

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.this$0 = this;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    this.this$0.getBaseContentView().getRoot().setVisibility(0);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    View view2;
                    ShimmerLayout shimmerLayoutContainer;
                    view2 = ((AbsViewFrameViewSkeleton) this.this$0).skeletonView;
                    view2.setVisibility(8);
                    shimmerLayoutContainer = this.this$0.getShimmerLayoutContainer();
                    shimmerLayoutContainer.stopShimmerAnimation();
                }
            });
            this.skeletonView.startAnimation(this.fadeOutAnimation);
        }
    }

    private final View createSkeletonView(Integer layoutRes) {
        if (layoutRes == null) {
            return null;
        }
        layoutRes.intValue();
        return LayoutInflater.from(getContext()).inflate(layoutRes.intValue(), (ViewGroup) this, false);
    }
}
