package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class ScreenApplyPromoBinding implements ViewBinding {
    public final TextView description;
    public final ShimmerLayout descriptionSkeleton;
    public final LottieAnimationView icon;
    public final ShimmerLayout iconSkeleton;
    public final ButtonSimple primaryCta;
    private final ConstraintLayout rootView;
    public final ButtonSimple secondaryCta;
    public final TextView title;
    public final ShimmerLayout titleSkeleton;
    public final Toolbar toolbar;

    private ScreenApplyPromoBinding(ConstraintLayout constraintLayout, TextView textView, ShimmerLayout shimmerLayout, LottieAnimationView lottieAnimationView, ShimmerLayout shimmerLayout2, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, TextView textView2, ShimmerLayout shimmerLayout3, Toolbar toolbar) {
        this.rootView = constraintLayout;
        this.description = textView;
        this.descriptionSkeleton = shimmerLayout;
        this.icon = lottieAnimationView;
        this.iconSkeleton = shimmerLayout2;
        this.primaryCta = buttonSimple;
        this.secondaryCta = buttonSimple2;
        this.title = textView2;
        this.titleSkeleton = shimmerLayout3;
        this.toolbar = toolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenApplyPromoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenApplyPromoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_apply_promo, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenApplyPromoBinding bind(View view) {
        int i = R.id.description;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.description_skeleton;
            ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
            if (shimmerLayout != null) {
                i = R.id.icon;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null) {
                    i = R.id.icon_skeleton;
                    ShimmerLayout shimmerLayout2 = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                    if (shimmerLayout2 != null) {
                        i = R.id.primaryCta;
                        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                        if (buttonSimple != null) {
                            i = R.id.secondaryCta;
                            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                            if (buttonSimple2 != null) {
                                i = R.id.title;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.title_skeleton;
                                    ShimmerLayout shimmerLayout3 = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                                    if (shimmerLayout3 != null) {
                                        i = R.id.toolbar;
                                        Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                                        if (toolbar != null) {
                                            return new ScreenApplyPromoBinding((ConstraintLayout) view, textView, shimmerLayout, lottieAnimationView, shimmerLayout2, buttonSimple, buttonSimple2, textView2, shimmerLayout3, toolbar);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
