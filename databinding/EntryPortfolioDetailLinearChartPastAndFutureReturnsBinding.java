package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.BarChart;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding implements ViewBinding {
    public final LinearLayout annualizedEntries;
    public final TextView annualizedTitle;
    public final BarChart chart;
    public final TextView date;
    public final ImageView infoCta;
    public final ConstraintLayout mainContent;
    public final ImageView negativeQuartersLegendIcon;
    public final TextView negativeQuartersLegendLabel;
    public final ImageView positiveQuartersLegendIcon;
    public final TextView positiveQuartersLegendLabel;
    public final TextView quarterlyTitle;
    public final ComposeView quickActionsContainer;
    private final CardView rootView;

    private EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding(CardView cardView, LinearLayout linearLayout, TextView textView, BarChart barChart, TextView textView2, ImageView imageView, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView3, ImageView imageView3, TextView textView4, TextView textView5, ComposeView composeView) {
        this.rootView = cardView;
        this.annualizedEntries = linearLayout;
        this.annualizedTitle = textView;
        this.chart = barChart;
        this.date = textView2;
        this.infoCta = imageView;
        this.mainContent = constraintLayout;
        this.negativeQuartersLegendIcon = imageView2;
        this.negativeQuartersLegendLabel = textView3;
        this.positiveQuartersLegendIcon = imageView3;
        this.positiveQuartersLegendLabel = textView4;
        this.quarterlyTitle = textView5;
        this.quickActionsContainer = composeView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart_past_and_future_returns, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding bind(View view) {
        int i = R.id.annualized_entries;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.annualized_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.chart;
                BarChart barChart = (BarChart) ViewBindings.findChildViewById(view, i);
                if (barChart != null) {
                    i = R.id.date;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.info_cta;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.main_content;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                i = R.id.negative_quarters_legend_icon;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    i = R.id.negative_quarters_legend_label;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.positive_quarters_legend_icon;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView3 != null) {
                                            i = R.id.positive_quarters_legend_label;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.quarterly_title;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.quick_actions_container;
                                                    ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                                                    if (composeView != null) {
                                                        return new EntryPortfolioDetailLinearChartPastAndFutureReturnsBinding((CardView) view, linearLayout, textView, barChart, textView2, imageView, constraintLayout, imageView2, textView3, imageView3, textView4, textView5, composeView);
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
