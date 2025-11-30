package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.tab.TabView;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailLinearChartTimeFramesBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final ImageButton timeFramesCustomDates;
    public final TabView timeFramesTabs;

    private EntryPortfolioDetailLinearChartTimeFramesBinding(ConstraintLayout constraintLayout, ImageButton imageButton, TabView tabView) {
        this.rootView = constraintLayout;
        this.timeFramesCustomDates = imageButton;
        this.timeFramesTabs = tabView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailLinearChartTimeFramesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailLinearChartTimeFramesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_linear_chart_time_frames, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailLinearChartTimeFramesBinding bind(View view) {
        int i = R.id.time_frames_custom_dates;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.time_frames_tabs;
            TabView tabView = (TabView) ViewBindings.findChildViewById(view, i);
            if (tabView != null) {
                return new EntryPortfolioDetailLinearChartTimeFramesBinding((ConstraintLayout) view, imageButton, tabView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
