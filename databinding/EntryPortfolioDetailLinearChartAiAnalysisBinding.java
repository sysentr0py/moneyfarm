package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartAiAnalysisBinding implements ViewBinding {
    public final ComposeView aiAnalysisComposeView;
    private final LinearLayout rootView;

    private EntryPortfolioDetailLinearChartAiAnalysisBinding(LinearLayout linearLayout, ComposeView composeView) {
        this.rootView = linearLayout;
        this.aiAnalysisComposeView = composeView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartAiAnalysisBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartAiAnalysisBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart_ai_analysis, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartAiAnalysisBinding bind(View view) {
        int i = R.id.ai_analysis_compose_view;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null) {
            return new EntryPortfolioDetailLinearChartAiAnalysisBinding((LinearLayout) view, composeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
