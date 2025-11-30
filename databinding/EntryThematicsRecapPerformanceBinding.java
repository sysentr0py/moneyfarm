package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.portfolio.PortfolioExpectedReturnView;
import com.moneyfarm.ui.portfolio.PortfolioPastPerformanceView;

/* loaded from: classes9.dex */
public final class EntryThematicsRecapPerformanceBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final PortfolioExpectedReturnView thematicsRecapExpectations;
    public final PortfolioPastPerformanceView thematicsRecapPastPerformance;

    private EntryThematicsRecapPerformanceBinding(LinearLayout linearLayout, PortfolioExpectedReturnView portfolioExpectedReturnView, PortfolioPastPerformanceView portfolioPastPerformanceView) {
        this.rootView = linearLayout;
        this.thematicsRecapExpectations = portfolioExpectedReturnView;
        this.thematicsRecapPastPerformance = portfolioPastPerformanceView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryThematicsRecapPerformanceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryThematicsRecapPerformanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_thematics_recap_performance, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryThematicsRecapPerformanceBinding bind(View view) {
        int i = R.id.thematicsRecapExpectations;
        PortfolioExpectedReturnView portfolioExpectedReturnView = (PortfolioExpectedReturnView) ViewBindings.findChildViewById(view, i);
        if (portfolioExpectedReturnView != null) {
            i = R.id.thematicsRecapPastPerformance;
            PortfolioPastPerformanceView portfolioPastPerformanceView = (PortfolioPastPerformanceView) ViewBindings.findChildViewById(view, i);
            if (portfolioPastPerformanceView != null) {
                return new EntryThematicsRecapPerformanceBinding((LinearLayout) view, portfolioExpectedReturnView, portfolioPastPerformanceView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
