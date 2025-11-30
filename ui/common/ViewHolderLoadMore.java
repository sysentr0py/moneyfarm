package com.moneyfarm.ui.common;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import defpackage.TYPE_HEADER;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderLoadMore.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderLoadMore;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "mCircleView", "Lcom/moneyfarm/ui/common/ViewHolderLoadMore$CircleImageView;", "mProgress", "Landroidx/swiperefreshlayout/widget/CircularProgressDrawable;", "setupProgressView", "", "setLoading", "loading", "", "CircleImageView", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderLoadMore extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final CircleImageView mCircleView;
    private final CircularProgressDrawable mProgress;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderLoadMore(ViewGroup parent) {
        super(r0);
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinearLayout linearLayout = new LinearLayout(parent.getContext());
        linearLayout.setGravity(17);
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.mCircleView = new CircleImageView(context, DSExtensionsKt.tokenToColor(context2, R.color.SpaceSurfaceRegular));
        this.mProgress = new CircularProgressDrawable(this.itemView.getContext());
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
        setupProgressView();
    }

    private final void setupProgressView() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.LoadMoreProgressSize);
        this.mProgress.setStyle(1);
        this.mCircleView.setImageDrawable(this.mProgress);
        CircularProgressDrawable circularProgressDrawable = this.mProgress;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        isNotAttached.customize(circularProgressDrawable, context);
        CircleImageView circleImageView = this.mCircleView;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(dimensionPixelSize, dimensionPixelSize);
        marginLayoutParams.topMargin = viewGroup.getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin32);
        marginLayoutParams.bottomMargin = viewGroup.getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin24);
        Unit unit = Unit.INSTANCE;
        viewGroup.addView(circleImageView, marginLayoutParams);
        this.mProgress.start();
    }

    public final void setLoading(boolean loading) {
        if (loading) {
            this.mProgress.start();
        } else {
            this.mProgress.stop();
        }
    }

    /* compiled from: ViewHolderLoadMore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\fH\u0014J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderLoadMore$CircleImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", TypedValues.Custom.S_COLOR, "", "<init>", "(Landroid/content/Context;I)V", "mListener", "Landroid/view/animation/Animation$AnimationListener;", "mShadowRadius", "onAnimationStart", "", "onAnimationEnd", "setBackgroundColor", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class CircleImageView extends AppCompatImageView {
        private static final int SHADOW_ELEVATION = 4;
        private static final float SHADOW_RADIUS = 3.5f;
        private Animation.AnimationListener mListener;
        private int mShadowRadius;
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CircleImageView(Context context, int i) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            float f = getContext().getResources().getDisplayMetrics().density;
            this.mShadowRadius = (int) (SHADOW_RADIUS * f);
            ViewCompat.setElevation(this, 4 * f);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(i);
            setBackground(shapeDrawable);
        }

        @Override // android.view.View
        protected void onAnimationStart() {
            super.onAnimationStart();
            Animation.AnimationListener animationListener = this.mListener;
            if (animationListener != null) {
                animationListener.onAnimationStart(getAnimation());
            }
        }

        @Override // android.view.View
        protected void onAnimationEnd() {
            super.onAnimationEnd();
            Animation.AnimationListener animationListener = this.mListener;
            if (animationListener != null) {
                animationListener.onAnimationEnd(getAnimation());
            }
        }

        @Override // android.view.View
        public void setBackgroundColor(int color) {
            Paint paint;
            Drawable background = getBackground();
            ShapeDrawable shapeDrawable = background instanceof ShapeDrawable ? (ShapeDrawable) background : null;
            if (shapeDrawable == null || (paint = shapeDrawable.getPaint()) == null) {
                return;
            }
            paint.setColor(color);
        }
    }
}
