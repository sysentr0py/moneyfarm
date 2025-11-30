package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.portfolio.PortfolioDetailedExpectedReturnView;

/* loaded from: classes9.dex */
public final class ScreenThematicsRecapExpectedDetailStepBinding implements ViewBinding {
    public final PortfolioDetailedExpectedReturnView expectedDetails;
    public final HeaderSimple expectedDetailsTitle;
    private final NestedScrollView rootView;

    private ScreenThematicsRecapExpectedDetailStepBinding(NestedScrollView nestedScrollView, PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView, HeaderSimple headerSimple) {
        this.rootView = nestedScrollView;
        this.expectedDetails = portfolioDetailedExpectedReturnView;
        this.expectedDetailsTitle = headerSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsRecapExpectedDetailStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsRecapExpectedDetailStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_recap_expected_detail_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsRecapExpectedDetailStepBinding bind(View view) {
        int i = R.id.expectedDetails;
        PortfolioDetailedExpectedReturnView portfolioDetailedExpectedReturnView = (PortfolioDetailedExpectedReturnView) ViewBindings.findChildViewById(view, i);
        if (portfolioDetailedExpectedReturnView != null) {
            i = R.id.expectedDetailsTitle;
            HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
            if (headerSimple != null) {
                return new ScreenThematicsRecapExpectedDetailStepBinding((NestedScrollView) view, portfolioDetailedExpectedReturnView, headerSimple);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
