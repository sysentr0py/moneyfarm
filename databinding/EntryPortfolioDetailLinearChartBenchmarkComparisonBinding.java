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
import com.moneyfarm.ds.components.LinkSimple;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartBenchmarkComparisonBinding implements ViewBinding {
    public final TextView benchmarkValue;
    public final ImageView benchmarkValueLegendIcon;
    public final TextView benchmarkValueLegendLabel;
    public final ShimmerLayout benchmarkValueLegendSkeleton;
    public final ShimmerLayout benchmarkValueSkeleton;
    public final BarChart chart;
    public final ShimmerLayout chartSkeleton;
    public final TextView date;
    public final ShimmerLayout dateSkeleton;
    public final ImageView infoCta;
    public final ConstraintLayout mainContent;
    public final TextView performanceGrossValue;
    public final ImageView performanceGrossValueLegendIcon;
    public final TextView performanceGrossValueLegendLabel;
    public final ShimmerLayout performanceGrossValueSkeleton;
    public final LinearLayout placeholder;
    public final LinkSimple placeholderCta;
    public final ImageView placeholderIcon;
    public final TextView placeholderText;
    public final TextView placeholderTitle;
    public final ComposeView quickActionsContainer;
    private final CardView rootView;

    private EntryPortfolioDetailLinearChartBenchmarkComparisonBinding(CardView cardView, TextView textView, ImageView imageView, TextView textView2, ShimmerLayout shimmerLayout, ShimmerLayout shimmerLayout2, BarChart barChart, ShimmerLayout shimmerLayout3, TextView textView3, ShimmerLayout shimmerLayout4, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView4, ImageView imageView3, TextView textView5, ShimmerLayout shimmerLayout5, LinearLayout linearLayout, LinkSimple linkSimple, ImageView imageView4, TextView textView6, TextView textView7, ComposeView composeView) {
        this.rootView = cardView;
        this.benchmarkValue = textView;
        this.benchmarkValueLegendIcon = imageView;
        this.benchmarkValueLegendLabel = textView2;
        this.benchmarkValueLegendSkeleton = shimmerLayout;
        this.benchmarkValueSkeleton = shimmerLayout2;
        this.chart = barChart;
        this.chartSkeleton = shimmerLayout3;
        this.date = textView3;
        this.dateSkeleton = shimmerLayout4;
        this.infoCta = imageView2;
        this.mainContent = constraintLayout;
        this.performanceGrossValue = textView4;
        this.performanceGrossValueLegendIcon = imageView3;
        this.performanceGrossValueLegendLabel = textView5;
        this.performanceGrossValueSkeleton = shimmerLayout5;
        this.placeholder = linearLayout;
        this.placeholderCta = linkSimple;
        this.placeholderIcon = imageView4;
        this.placeholderText = textView6;
        this.placeholderTitle = textView7;
        this.quickActionsContainer = composeView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartBenchmarkComparisonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartBenchmarkComparisonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart_benchmark_comparison, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartBenchmarkComparisonBinding bind(View view) {
        int i = R.id.benchmark_value;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.benchmark_value_legend_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.benchmark_value_legend_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.benchmark_value_legend_skeleton;
                    ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                    if (shimmerLayout != null) {
                        i = R.id.benchmark_value_skeleton;
                        ShimmerLayout shimmerLayout2 = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                        if (shimmerLayout2 != null) {
                            i = R.id.chart;
                            BarChart barChart = (BarChart) ViewBindings.findChildViewById(view, i);
                            if (barChart != null) {
                                i = R.id.chart_skeleton;
                                ShimmerLayout shimmerLayout3 = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                                if (shimmerLayout3 != null) {
                                    i = R.id.date;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.date_skeleton;
                                        ShimmerLayout shimmerLayout4 = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                                        if (shimmerLayout4 != null) {
                                            i = R.id.info_cta;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.main_content;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                if (constraintLayout != null) {
                                                    i = R.id.performance_gross_value;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        i = R.id.performance_gross_value_legend_icon;
                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView3 != null) {
                                                            i = R.id.performance_gross_value_legend_label;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView5 != null) {
                                                                i = R.id.performance_gross_value_skeleton;
                                                                ShimmerLayout shimmerLayout5 = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                                                                if (shimmerLayout5 != null) {
                                                                    i = R.id.placeholder;
                                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout != null) {
                                                                        i = R.id.placeholder_cta;
                                                                        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                                                                        if (linkSimple != null) {
                                                                            i = R.id.placeholder_icon;
                                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                            if (imageView4 != null) {
                                                                                i = R.id.placeholder_text;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.placeholder_title;
                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView7 != null) {
                                                                                        i = R.id.quick_actions_container;
                                                                                        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                                                                                        if (composeView != null) {
                                                                                            return new EntryPortfolioDetailLinearChartBenchmarkComparisonBinding((CardView) view, textView, imageView, textView2, shimmerLayout, shimmerLayout2, barChart, shimmerLayout3, textView3, shimmerLayout4, imageView2, constraintLayout, textView4, imageView3, textView5, shimmerLayout5, linearLayout, linkSimple, imageView4, textView6, textView7, composeView);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
