package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.portfolio.PortfolioDetailedPastPerformanceView;

/* loaded from: classes9.dex */
public final class ScreenThematicsRecapPastPerfDetailStepBinding implements ViewBinding {
    public final PortfolioDetailedPastPerformanceView pastPerfDetails;
    public final HeaderSimple pastPerfDetailsTitle;
    private final NestedScrollView rootView;

    private ScreenThematicsRecapPastPerfDetailStepBinding(NestedScrollView nestedScrollView, PortfolioDetailedPastPerformanceView portfolioDetailedPastPerformanceView, HeaderSimple headerSimple) {
        this.rootView = nestedScrollView;
        this.pastPerfDetails = portfolioDetailedPastPerformanceView;
        this.pastPerfDetailsTitle = headerSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsRecapPastPerfDetailStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsRecapPastPerfDetailStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_recap_past_perf_detail_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsRecapPastPerfDetailStepBinding bind(View view) {
        int i = R.id.pastPerfDetails;
        PortfolioDetailedPastPerformanceView portfolioDetailedPastPerformanceView = (PortfolioDetailedPastPerformanceView) ViewBindings.findChildViewById(view, i);
        if (portfolioDetailedPastPerformanceView != null) {
            i = R.id.pastPerfDetailsTitle;
            HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
            if (headerSimple != null) {
                return new ScreenThematicsRecapPastPerfDetailStepBinding((NestedScrollView) view, portfolioDetailedPastPerformanceView, headerSimple);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
