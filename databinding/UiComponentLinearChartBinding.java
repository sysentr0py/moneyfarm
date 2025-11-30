package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.tab.TabView;

/* loaded from: classes9.dex */
public final class UiComponentLinearChartBinding implements ViewBinding {
    public final LineChart chart;
    public final ConstraintLayout chartLayout;
    public final ConstraintLayout dataLayout;
    public final TextView date1;
    public final TextView date2;
    public final TextView date3;
    public final View guideline;
    public final ConstraintLayout linearChart;
    public final BlurTextView marketValue;
    public final TextView marketValueLabel;
    public final ImageView marketValueLegend;
    public final BlurTextView netContribution;
    public final TextView netContributionLabel;
    public final ImageView netContributionLegend;
    public final LinearLayout noDataLayout;
    public final View nodataGuideline;
    public final BlurTextView performancePriceValue;
    public final TextView performanceType;
    public final ImageView performanceTypeDashedLine;
    public final BlurTextView performanceValue;
    private final ConstraintLayout rootView;
    public final TextView selectedDate;
    public final TextView subtitleNoData;
    public final LinearLayout timeFilter;
    public final TabView timeFrame;
    public final TextView titleNoData;

    private UiComponentLinearChartBinding(ConstraintLayout constraintLayout, LineChart lineChart, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, TextView textView3, View view, ConstraintLayout constraintLayout4, BlurTextView blurTextView, TextView textView4, ImageView imageView, BlurTextView blurTextView2, TextView textView5, ImageView imageView2, LinearLayout linearLayout, View view2, BlurTextView blurTextView3, TextView textView6, ImageView imageView3, BlurTextView blurTextView4, TextView textView7, TextView textView8, LinearLayout linearLayout2, TabView tabView, TextView textView9) {
        this.rootView = constraintLayout;
        this.chart = lineChart;
        this.chartLayout = constraintLayout2;
        this.dataLayout = constraintLayout3;
        this.date1 = textView;
        this.date2 = textView2;
        this.date3 = textView3;
        this.guideline = view;
        this.linearChart = constraintLayout4;
        this.marketValue = blurTextView;
        this.marketValueLabel = textView4;
        this.marketValueLegend = imageView;
        this.netContribution = blurTextView2;
        this.netContributionLabel = textView5;
        this.netContributionLegend = imageView2;
        this.noDataLayout = linearLayout;
        this.nodataGuideline = view2;
        this.performancePriceValue = blurTextView3;
        this.performanceType = textView6;
        this.performanceTypeDashedLine = imageView3;
        this.performanceValue = blurTextView4;
        this.selectedDate = textView7;
        this.subtitleNoData = textView8;
        this.timeFilter = linearLayout2;
        this.timeFrame = tabView;
        this.titleNoData = textView9;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentLinearChartBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentLinearChartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_linear_chart, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentLinearChartBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.chart;
        LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
        if (lineChart != null) {
            i = R.id.chartLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.dataLayout;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.date1;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.date2;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.date3;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.guideline))) != null) {
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) view;
                                i = R.id.marketValue;
                                BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
                                if (blurTextView != null) {
                                    i = R.id.marketValueLabel;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView4 != null) {
                                        i = R.id.marketValueLegend;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView != null) {
                                            i = R.id.netContribution;
                                            BlurTextView blurTextView2 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                                            if (blurTextView2 != null) {
                                                i = R.id.netContributionLabel;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.netContributionLegend;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView2 != null) {
                                                        i = R.id.noDataLayout;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.nodataGuideline))) != null) {
                                                            i = R.id.performancePriceValue;
                                                            BlurTextView blurTextView3 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                                                            if (blurTextView3 != null) {
                                                                i = R.id.performanceType;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.performanceTypeDashedLine;
                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                    if (imageView3 != null) {
                                                                        i = R.id.performanceValue;
                                                                        BlurTextView blurTextView4 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                                                                        if (blurTextView4 != null) {
                                                                            i = R.id.selectedDate;
                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView7 != null) {
                                                                                i = R.id.subtitleNoData;
                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView8 != null) {
                                                                                    i = R.id.timeFilter;
                                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (linearLayout2 != null) {
                                                                                        i = R.id.timeFrame;
                                                                                        TabView tabView = (TabView) ViewBindings.findChildViewById(view, i);
                                                                                        if (tabView != null) {
                                                                                            i = R.id.titleNoData;
                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView9 != null) {
                                                                                                return new UiComponentLinearChartBinding(constraintLayout3, lineChart, constraintLayout, constraintLayout2, textView, textView2, textView3, findChildViewById, constraintLayout3, blurTextView, textView4, imageView, blurTextView2, textView5, imageView2, linearLayout, findChildViewById2, blurTextView3, textView6, imageView3, blurTextView4, textView7, textView8, linearLayout2, tabView, textView9);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
