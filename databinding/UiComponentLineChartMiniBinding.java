package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentLineChartMiniBinding implements ViewBinding {
    public final LineChart chart;
    public final View chartBottomBorder;
    public final TextView dateEnd;
    public final TextView dateStart;
    private final ConstraintLayout rootView;

    private UiComponentLineChartMiniBinding(ConstraintLayout constraintLayout, LineChart lineChart, View view, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.chart = lineChart;
        this.chartBottomBorder = view;
        this.dateEnd = textView;
        this.dateStart = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentLineChartMiniBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentLineChartMiniBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_line_chart_mini, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentLineChartMiniBinding bind(View view) {
        View findChildViewById;
        int i = R.id.chart;
        LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
        if (lineChart != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.chartBottomBorder))) != null) {
            i = R.id.dateEnd;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.dateStart;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new UiComponentLineChartMiniBinding((ConstraintLayout) view, lineChart, findChildViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
