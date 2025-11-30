package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView;

/* loaded from: classes9.dex */
public final class ScreenThematicsRecapBreakdownDetailStepBinding implements ViewBinding {
    public final PortfolioDetailedAssetBreakdownView breakdownDetails;
    public final HeaderSimple breakdownDetailsTitle;
    private final NestedScrollView rootView;

    private ScreenThematicsRecapBreakdownDetailStepBinding(NestedScrollView nestedScrollView, PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView, HeaderSimple headerSimple) {
        this.rootView = nestedScrollView;
        this.breakdownDetails = portfolioDetailedAssetBreakdownView;
        this.breakdownDetailsTitle = headerSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsRecapBreakdownDetailStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsRecapBreakdownDetailStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_recap_breakdown_detail_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsRecapBreakdownDetailStepBinding bind(View view) {
        int i = R.id.breakdownDetails;
        PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView = (PortfolioDetailedAssetBreakdownView) ViewBindings.findChildViewById(view, i);
        if (portfolioDetailedAssetBreakdownView != null) {
            i = R.id.breakdownDetailsTitle;
            HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
            if (headerSimple != null) {
                return new ScreenThematicsRecapBreakdownDetailStepBinding((NestedScrollView) view, portfolioDetailedAssetBreakdownView, headerSimple);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
