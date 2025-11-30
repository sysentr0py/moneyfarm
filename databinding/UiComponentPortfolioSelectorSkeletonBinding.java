package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class UiComponentPortfolioSelectorSkeletonBinding implements ViewBinding {
    public final View cta;
    public final View performance1;
    public final View performance2;
    public final View portfolioInfo;
    public final View portfolioName;
    private final CardView rootView;
    public final ShimmerLayout skeletonContainerView;

    private UiComponentPortfolioSelectorSkeletonBinding(CardView cardView, View view, View view2, View view3, View view4, View view5, ShimmerLayout shimmerLayout) {
        this.rootView = cardView;
        this.cta = view;
        this.performance1 = view2;
        this.performance2 = view3;
        this.portfolioInfo = view4;
        this.portfolioName = view5;
        this.skeletonContainerView = shimmerLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentPortfolioSelectorSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPortfolioSelectorSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_portfolio_selector_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPortfolioSelectorSkeletonBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.cta;
        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById5 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.performance1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.performance2))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.portfolioInfo))) != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.portfolioName))) != null) {
            i = R.id.skeleton_container_view;
            ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
            if (shimmerLayout != null) {
                return new UiComponentPortfolioSelectorSkeletonBinding((CardView) view, findChildViewById5, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4, shimmerLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
