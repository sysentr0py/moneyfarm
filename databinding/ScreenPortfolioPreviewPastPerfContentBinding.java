package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewPastPerfContentBinding implements ViewBinding {
    public final EntryPortfolioPreviewCardHeaderBinding pastPerformanceAllTime;
    public final EntryPortfolioPreviewCardHeaderBinding pastPerformanceAvgAnnual;
    public final EntryPortfolioPreviewCardHeaderBinding pastPerformanceBestYear;
    public final LineChart pastPerformanceChart;
    public final EntryPortfolioPreviewCardHeaderBinding pastPerformanceWorstYear;
    public final TextView pastPerformanceYear;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewPastPerfContentBinding(LinearLayout linearLayout, EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding, EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding2, EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding3, LineChart lineChart, EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding4, TextView textView) {
        this.rootView = linearLayout;
        this.pastPerformanceAllTime = entryPortfolioPreviewCardHeaderBinding;
        this.pastPerformanceAvgAnnual = entryPortfolioPreviewCardHeaderBinding2;
        this.pastPerformanceBestYear = entryPortfolioPreviewCardHeaderBinding3;
        this.pastPerformanceChart = lineChart;
        this.pastPerformanceWorstYear = entryPortfolioPreviewCardHeaderBinding4;
        this.pastPerformanceYear = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewPastPerfContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewPastPerfContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_past_perf_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewPastPerfContentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.pastPerformanceAllTime;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            EntryPortfolioPreviewCardHeaderBinding bind = EntryPortfolioPreviewCardHeaderBinding.bind(findChildViewById2);
            i = R.id.pastPerformanceAvgAnnual;
            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById3 != null) {
                EntryPortfolioPreviewCardHeaderBinding bind2 = EntryPortfolioPreviewCardHeaderBinding.bind(findChildViewById3);
                i = R.id.pastPerformanceBestYear;
                View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById4 != null) {
                    EntryPortfolioPreviewCardHeaderBinding bind3 = EntryPortfolioPreviewCardHeaderBinding.bind(findChildViewById4);
                    i = R.id.pastPerformanceChart;
                    LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
                    if (lineChart != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.pastPerformanceWorstYear))) != null) {
                        EntryPortfolioPreviewCardHeaderBinding bind4 = EntryPortfolioPreviewCardHeaderBinding.bind(findChildViewById);
                        i = R.id.pastPerformanceYear;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new ScreenPortfolioPreviewPastPerfContentBinding((LinearLayout) view, bind, bind2, bind3, lineChart, bind4, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
