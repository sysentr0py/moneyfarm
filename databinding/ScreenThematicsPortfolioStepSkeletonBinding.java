package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenThematicsPortfolioStepSkeletonBinding implements ViewBinding {
    public final UiComponentPortfolioSelectorSkeletonBinding card1;
    private final FrameLayout rootView;

    private ScreenThematicsPortfolioStepSkeletonBinding(FrameLayout frameLayout, UiComponentPortfolioSelectorSkeletonBinding uiComponentPortfolioSelectorSkeletonBinding) {
        this.rootView = frameLayout;
        this.card1 = uiComponentPortfolioSelectorSkeletonBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsPortfolioStepSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsPortfolioStepSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_portfolio_step_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsPortfolioStepSkeletonBinding bind(View view) {
        int i = R.id.card1;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            return new ScreenThematicsPortfolioStepSkeletonBinding((FrameLayout) view, UiComponentPortfolioSelectorSkeletonBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
