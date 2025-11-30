package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.TagView;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartOverviewBinding implements ViewBinding {
    public final LineChart chart;
    public final TextView date;
    public final ConstraintLayout mainContent;
    public final BlurTextView marketValue;
    public final ImageView marketValueLegendIcon;
    public final TextView marketValueLegendLabel;
    public final BlurTextView netContributions;
    public final Barrier netContributionsBarrier;
    public final ImageView netContributionsLegendIcon;
    public final TextView netContributionsLegendLabel;
    public final TagView performance;
    public final ComposeView quickActionsContainer;
    private final LinearLayout rootView;
    public final BlurTextView secondaryValue;
    public final TextView secondaryValueLegendLabel;
    public final EntryPortfolioDetailLinearChartTimeFramesBinding timeFrames;
    public final ComposeView valueBreakdownContainer;

    private EntryPortfolioDetailLinearChartOverviewBinding(LinearLayout linearLayout, LineChart lineChart, TextView textView, ConstraintLayout constraintLayout, BlurTextView blurTextView, ImageView imageView, TextView textView2, BlurTextView blurTextView2, Barrier barrier, ImageView imageView2, TextView textView3, TagView tagView, ComposeView composeView, BlurTextView blurTextView3, TextView textView4, EntryPortfolioDetailLinearChartTimeFramesBinding entryPortfolioDetailLinearChartTimeFramesBinding, ComposeView composeView2) {
        this.rootView = linearLayout;
        this.chart = lineChart;
        this.date = textView;
        this.mainContent = constraintLayout;
        this.marketValue = blurTextView;
        this.marketValueLegendIcon = imageView;
        this.marketValueLegendLabel = textView2;
        this.netContributions = blurTextView2;
        this.netContributionsBarrier = barrier;
        this.netContributionsLegendIcon = imageView2;
        this.netContributionsLegendLabel = textView3;
        this.performance = tagView;
        this.quickActionsContainer = composeView;
        this.secondaryValue = blurTextView3;
        this.secondaryValueLegendLabel = textView4;
        this.timeFrames = entryPortfolioDetailLinearChartTimeFramesBinding;
        this.valueBreakdownContainer = composeView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartOverviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartOverviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart_overview, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartOverviewBinding bind(View view) {
        View findChildViewById;
        int i = R.id.chart;
        LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
        if (lineChart != null) {
            i = R.id.date;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.main_content;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.market_value;
                    BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
                    if (blurTextView != null) {
                        i = R.id.market_value_legend_icon;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.market_value_legend_label;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.net_contributions;
                                BlurTextView blurTextView2 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                                if (blurTextView2 != null) {
                                    i = R.id.net_contributions_barrier;
                                    Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i);
                                    if (barrier != null) {
                                        i = R.id.net_contributions_legend_icon;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            i = R.id.net_contributions_legend_label;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.performance;
                                                TagView tagView = (TagView) ViewBindings.findChildViewById(view, i);
                                                if (tagView != null) {
                                                    i = R.id.quick_actions_container;
                                                    ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                                                    if (composeView != null) {
                                                        i = R.id.secondary_value;
                                                        BlurTextView blurTextView3 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                                                        if (blurTextView3 != null) {
                                                            i = R.id.secondary_value_legend_label;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.time_frames))) != null) {
                                                                EntryPortfolioDetailLinearChartTimeFramesBinding bind = EntryPortfolioDetailLinearChartTimeFramesBinding.bind(findChildViewById);
                                                                i = R.id.value_breakdown_container;
                                                                ComposeView composeView2 = (ComposeView) ViewBindings.findChildViewById(view, i);
                                                                if (composeView2 != null) {
                                                                    return new EntryPortfolioDetailLinearChartOverviewBinding((LinearLayout) view, lineChart, textView, constraintLayout, blurTextView, imageView, textView2, blurTextView2, barrier, imageView2, textView3, tagView, composeView, blurTextView3, textView4, bind, composeView2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
