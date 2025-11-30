package com.moneyfarm.ui.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.EntryAbsViewHolderSkeletonBinding;
import io.supercharge.shimmerlayout.ShimmerLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsViewHolderSkeleton.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0013\u001a\u00020\u0005H\u0004J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0004J\b\u0010\u0017\u001a\u00020\u0016H\u0004J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J!\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ui/common/AbsViewHolderSkeleton;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "contentView", "Landroid/view/View;", "skeletonLayoutRes", "", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;Ljava/lang/Integer;)V", "skeletonView", "shimmerLayoutContainer", "Lio/supercharge/shimmerlayout/ShimmerLayout;", "getShimmerLayoutContainer", "()Lio/supercharge/shimmerlayout/ShimmerLayout;", "shimmerLayoutContainer$delegate", "Lkotlin/Lazy;", "fadeOutAnimation", "Landroid/view/animation/AlphaAnimation;", "getContentView", "getSkeletonView", "showSkeleton", "", "hideSkeleton", "setSkeletonVisible", "visible", "", "createSkeletonView", "layoutRes", "(Landroid/view/ViewGroup;Ljava/lang/Integer;)Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsViewHolderSkeleton extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final View contentView;
    private final AlphaAnimation fadeOutAnimation;

    /* renamed from: shimmerLayoutContainer$delegate, reason: from kotlin metadata */
    private final Lazy shimmerLayoutContainer;
    private final View skeletonView;

    public /* synthetic */ AbsViewHolderSkeleton(ViewGroup viewGroup, View view, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, view, (i & 4) != 0 ? null : num);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsViewHolderSkeleton(ViewGroup parent, View contentView, Integer num) {
        super(EntryAbsViewHolderSkeletonBinding.inflate(LayoutInflater.from(contentView.getContext()), parent, false).getRoot());
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
        View createSkeletonView = createSkeletonView(parent, num);
        this.skeletonView = createSkeletonView;
        this.shimmerLayoutContainer = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ui.common.AbsViewHolderSkeleton$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ShimmerLayout shimmerLayoutContainer_delegate$lambda$1;
                shimmerLayoutContainer_delegate$lambda$1 = AbsViewHolderSkeleton.shimmerLayoutContainer_delegate$lambda$1(AbsViewHolderSkeleton.this);
                return shimmerLayoutContainer_delegate$lambda$1;
            }
        });
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        this.fadeOutAnimation = alphaAnimation;
        EntryAbsViewHolderSkeletonBinding bind = EntryAbsViewHolderSkeletonBinding.bind(this.itemView);
        bind.entryViewHolderSkeleton.addView(contentView);
        if (createSkeletonView != null) {
            bind.entryViewHolderSkeleton.addView(createSkeletonView);
            createSkeletonView.setVisibility(8);
        }
    }

    private final ShimmerLayout getShimmerLayoutContainer() {
        return (ShimmerLayout) this.shimmerLayoutContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShimmerLayout shimmerLayoutContainer_delegate$lambda$1(AbsViewHolderSkeleton absViewHolderSkeleton) {
        ShimmerLayout shimmerLayout = (ShimmerLayout) absViewHolderSkeleton.itemView.findViewById(R.id.skeleton_container_view);
        Intrinsics.checkNotNull(shimmerLayout);
        ViewUtilsKt.applyShimmerEffect(shimmerLayout);
        if (shimmerLayout != null) {
            return shimmerLayout;
        }
        throw new IllegalStateException("Your skeleton layout must container an instance of ShimmerLayout with id R.id.skeleton_container_view ");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final View getContentView() {
        return this.contentView;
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
            if (!visible) {
                getShimmerLayoutContainer().stopShimmerAnimation();
                this.contentView.setVisibility(0);
                this.skeletonView.setVisibility(8);
            } else {
                if (view.getVisibility() == 0) {
                    return;
                }
                this.skeletonView.setAlpha(1.0f);
                this.skeletonView.setVisibility(0);
                this.contentView.setVisibility(8);
                getShimmerLayoutContainer().startShimmerAnimation();
            }
        }
    }

    private final View createSkeletonView(ViewGroup parent, Integer layoutRes) {
        if (layoutRes == null) {
            return null;
        }
        layoutRes.intValue();
        return LayoutInflater.from(parent.getContext()).inflate(layoutRes.intValue(), parent, false);
    }
}
