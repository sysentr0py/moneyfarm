package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartContributionImpactBinding implements ViewBinding {
    public final LineChart chart;
    public final TextView date;
    public final ImageView infoCta;
    public final ConstraintLayout mainContent;
    public final BlurTextView netContributions;
    public final ImageView netContributionsLegendIcon;
    public final TextView netContributionsLegendLabel;
    public final TextView performanceMw;
    public final Barrier performanceMwBarrier;
    public final ImageView performanceMwLegendIcon;
    public final TextView performanceMwLegendLabel;
    public final TextView performanceTw;
    public final ImageView performanceTwLegendIcon;
    public final TextView performanceTwLegendLabel;
    public final ComposeView quickActionsContainer;
    private final CardView rootView;
    public final EntryPortfolioDetailLinearChartTimeFramesBinding timeFrames;

    private EntryPortfolioDetailLinearChartContributionImpactBinding(CardView cardView, LineChart lineChart, TextView textView, ImageView imageView, ConstraintLayout constraintLayout, BlurTextView blurTextView, ImageView imageView2, TextView textView2, TextView textView3, Barrier barrier, ImageView imageView3, TextView textView4, TextView textView5, ImageView imageView4, TextView textView6, ComposeView composeView, EntryPortfolioDetailLinearChartTimeFramesBinding entryPortfolioDetailLinearChartTimeFramesBinding) {
        this.rootView = cardView;
        this.chart = lineChart;
        this.date = textView;
        this.infoCta = imageView;
        this.mainContent = constraintLayout;
        this.netContributions = blurTextView;
        this.netContributionsLegendIcon = imageView2;
        this.netContributionsLegendLabel = textView2;
        this.performanceMw = textView3;
        this.performanceMwBarrier = barrier;
        this.performanceMwLegendIcon = imageView3;
        this.performanceMwLegendLabel = textView4;
        this.performanceTw = textView5;
        this.performanceTwLegendIcon = imageView4;
        this.performanceTwLegendLabel = textView6;
        this.quickActionsContainer = composeView;
        this.timeFrames = entryPortfolioDetailLinearChartTimeFramesBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartContributionImpactBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartContributionImpactBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart_contribution_impact, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartContributionImpactBinding bind(View view) {
        View findChildViewById;
        int i = R.id.chart;
        LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
        if (lineChart != null) {
            i = R.id.date;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.info_cta;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.main_content;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.net_contributions;
                        BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
                        if (blurTextView != null) {
                            i = R.id.net_contributions_legend_icon;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.net_contributions_legend_label;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.performance_mw;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.performance_mw_barrier;
                                        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i);
                                        if (barrier != null) {
                                            i = R.id.performance_mw_legend_icon;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView3 != null) {
                                                i = R.id.performance_mw_legend_label;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.performance_tw;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView5 != null) {
                                                        i = R.id.performance_tw_legend_icon;
                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView4 != null) {
                                                            i = R.id.performance_tw_legend_label;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView6 != null) {
                                                                i = R.id.quick_actions_container;
                                                                ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                                                                if (composeView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.time_frames))) != null) {
                                                                    return new EntryPortfolioDetailLinearChartContributionImpactBinding((CardView) view, lineChart, textView, imageView, constraintLayout, blurTextView, imageView2, textView2, textView3, barrier, imageView3, textView4, textView5, imageView4, textView6, composeView, EntryPortfolioDetailLinearChartTimeFramesBinding.bind(findChildViewById));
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
