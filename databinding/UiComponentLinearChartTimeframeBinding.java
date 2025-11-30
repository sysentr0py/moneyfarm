package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentLinearChartTimeframeBinding implements ViewBinding {
    private final CheckBox rootView;

    private UiComponentLinearChartTimeframeBinding(CheckBox checkBox) {
        this.rootView = checkBox;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CheckBox getRoot() {
        return this.rootView;
    }

    public static UiComponentLinearChartTimeframeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentLinearChartTimeframeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_linear_chart_timeframe, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentLinearChartTimeframeBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentLinearChartTimeframeBinding((CheckBox) view);
    }
}
