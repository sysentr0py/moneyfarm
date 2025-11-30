package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.BarChartView;

/* loaded from: classes9.dex */
public final class UiComponentPortfolioComponentsBreakdownViewBinding implements ViewBinding {
    public final BarChartView compositionBreakdownBarChart;
    public final LinearLayout compositionBreakdownBarChartSummary;
    public final TextView compositionBreakdownTitle;
    private final LinearLayout rootView;

    private UiComponentPortfolioComponentsBreakdownViewBinding(LinearLayout linearLayout, BarChartView barChartView, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.compositionBreakdownBarChart = barChartView;
        this.compositionBreakdownBarChartSummary = linearLayout2;
        this.compositionBreakdownTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPortfolioComponentsBreakdownViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPortfolioComponentsBreakdownViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_portfolio_components_breakdown_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPortfolioComponentsBreakdownViewBinding bind(View view) {
        int i = R.id.compositionBreakdownBarChart;
        BarChartView barChartView = (BarChartView) ViewBindings.findChildViewById(view, i);
        if (barChartView != null) {
            i = R.id.compositionBreakdownBarChartSummary;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.compositionBreakdownTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new UiComponentPortfolioComponentsBreakdownViewBinding((LinearLayout) view, barChartView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
