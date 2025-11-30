package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiSmallLinearChartBinding implements ViewBinding {
    public final LineChart chart;
    private final LineChart rootView;

    private UiSmallLinearChartBinding(LineChart lineChart, LineChart lineChart2) {
        this.rootView = lineChart;
        this.chart = lineChart2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LineChart getRoot() {
        return this.rootView;
    }

    public static UiSmallLinearChartBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiSmallLinearChartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_small_linear_chart, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiSmallLinearChartBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LineChart lineChart = (LineChart) view;
        return new UiSmallLinearChartBinding(lineChart, lineChart);
    }
}
