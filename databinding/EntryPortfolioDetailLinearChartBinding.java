package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.MfChipGroup;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartBinding implements ViewBinding {
    public final EntryPortfolioDetailLinearChartAiAnalysisBinding aiAnalysis;
    public final EntryPortfolioDetailLinearChartBenchmarkComparisonBinding benchmarkComparison;
    public final MfChipGroup chips;
    public final EntryPortfolioDetailLinearChartContributionImpactBinding contributionImpact;
    public final EntryPortfolioDetailLinearChartOverviewBinding overview;
    public final EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding pastAndFutureReturns;
    private final LinearLayout rootView;
    public final TextView title;

    private EntryPortfolioDetailLinearChartBinding(LinearLayout linearLayout, EntryPortfolioDetailLinearChartAiAnalysisBinding entryPortfolioDetailLinearChartAiAnalysisBinding, EntryPortfolioDetailLinearChartBenchmarkComparisonBinding entryPortfolioDetailLinearChartBenchmarkComparisonBinding, MfChipGroup mfChipGroup, EntryPortfolioDetailLinearChartContributionImpactBinding entryPortfolioDetailLinearChartContributionImpactBinding, EntryPortfolioDetailLinearChartOverviewBinding entryPortfolioDetailLinearChartOverviewBinding, EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding entryPortfolioDetailLinearChartPastAndFutureReturnsBinding, TextView textView) {
        this.rootView = linearLayout;
        this.aiAnalysis = entryPortfolioDetailLinearChartAiAnalysisBinding;
        this.benchmarkComparison = entryPortfolioDetailLinearChartBenchmarkComparisonBinding;
        this.chips = mfChipGroup;
        this.contributionImpact = entryPortfolioDetailLinearChartContributionImpactBinding;
        this.overview = entryPortfolioDetailLinearChartOverviewBinding;
        this.pastAndFutureReturns = entryPortfolioDetailLinearChartPastAndFutureReturnsBinding;
        this.title = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartBinding bind(View view) {
        View findChildViewById;
        int i = R.id.ai_analysis;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            EntryPortfolioDetailLinearChartAiAnalysisBinding bind = EntryPortfolioDetailLinearChartAiAnalysisBinding.bind(findChildViewById2);
            i = R.id.benchmark_comparison;
            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById3 != null) {
                EntryPortfolioDetailLinearChartBenchmarkComparisonBinding bind2 = EntryPortfolioDetailLinearChartBenchmarkComparisonBinding.bind(findChildViewById3);
                i = R.id.chips;
                MfChipGroup mfChipGroup = (MfChipGroup) ViewBindings.findChildViewById(view, i);
                if (mfChipGroup != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.contribution_impact))) != null) {
                    EntryPortfolioDetailLinearChartContributionImpactBinding bind3 = EntryPortfolioDetailLinearChartContributionImpactBinding.bind(findChildViewById);
                    i = R.id.overview;
                    View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById4 != null) {
                        EntryPortfolioDetailLinearChartOverviewBinding bind4 = EntryPortfolioDetailLinearChartOverviewBinding.bind(findChildViewById4);
                        i = R.id.past_and_future_returns;
                        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById5 != null) {
                            EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding bind5 = EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding.bind(findChildViewById5);
                            i = R.id.title;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                return new EntryPortfolioDetailLinearChartBinding((LinearLayout) view, bind, bind2, mfChipGroup, bind3, bind4, bind5, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
