package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.PieChart;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentPerformanceInfoboxThemesBinding implements ViewBinding {
    public final PieChart chart;
    public final CardView containerSurplus;
    public final TextView futureValue;
    public final TextView label;
    public final MarkdownView markdownSurplus;
    public final ConstraintLayout rootLayout;
    private final CardView rootView;

    private UiComponentPerformanceInfoboxThemesBinding(CardView cardView, PieChart pieChart, CardView cardView2, TextView textView, TextView textView2, MarkdownView markdownView, ConstraintLayout constraintLayout) {
        this.rootView = cardView;
        this.chart = pieChart;
        this.containerSurplus = cardView2;
        this.futureValue = textView;
        this.label = textView2;
        this.markdownSurplus = markdownView;
        this.rootLayout = constraintLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentPerformanceInfoboxThemesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPerformanceInfoboxThemesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_performance_infobox_themes, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPerformanceInfoboxThemesBinding bind(View view) {
        int i = R.id.chart;
        PieChart pieChart = (PieChart) ViewBindings.findChildViewById(view, i);
        if (pieChart != null) {
            i = R.id.containerSurplus;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.futureValue;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.label;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.markdownSurplus;
                        MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                        if (markdownView != null) {
                            i = R.id.rootLayout;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                return new UiComponentPerformanceInfoboxThemesBinding((CardView) view, pieChart, cardView, textView, textView2, markdownView, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
