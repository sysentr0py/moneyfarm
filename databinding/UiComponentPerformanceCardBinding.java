package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ExpectedPerformanceChart;
import com.moneyfarm.ui.PastPerformanceChart;

/* loaded from: classes9.dex */
public final class UiComponentPerformanceCardBinding implements ViewBinding {
    public final Barrier barrierChartsBottom;
    public final Barrier barrierChartsStart;
    public final Barrier barrierChartsTop;
    public final ExpectedPerformanceChart expectedPerformanceChart;
    public final ImageView imageViewChevron;
    public final PastPerformanceChart pastPerformanceChart;
    private final ConstraintLayout rootView;
    public final TextView textViewEmpty;
    public final TextView textViewFooter;
    public final TextView textViewLabel;
    public final TextView textViewTitle;
    public final TextView textViewValue;

    private UiComponentPerformanceCardBinding(ConstraintLayout constraintLayout, Barrier barrier, Barrier barrier2, Barrier barrier3, ExpectedPerformanceChart expectedPerformanceChart, ImageView imageView, PastPerformanceChart pastPerformanceChart, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = constraintLayout;
        this.barrierChartsBottom = barrier;
        this.barrierChartsStart = barrier2;
        this.barrierChartsTop = barrier3;
        this.expectedPerformanceChart = expectedPerformanceChart;
        this.imageViewChevron = imageView;
        this.pastPerformanceChart = pastPerformanceChart;
        this.textViewEmpty = textView;
        this.textViewFooter = textView2;
        this.textViewLabel = textView3;
        this.textViewTitle = textView4;
        this.textViewValue = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPerformanceCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPerformanceCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_performance_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPerformanceCardBinding bind(View view) {
        int i = R.id.barrierChartsBottom;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i);
        if (barrier != null) {
            i = R.id.barrierChartsStart;
            Barrier barrier2 = (Barrier) ViewBindings.findChildViewById(view, i);
            if (barrier2 != null) {
                i = R.id.barrierChartsTop;
                Barrier barrier3 = (Barrier) ViewBindings.findChildViewById(view, i);
                if (barrier3 != null) {
                    i = R.id.expectedPerformanceChart;
                    ExpectedPerformanceChart expectedPerformanceChart = (ExpectedPerformanceChart) ViewBindings.findChildViewById(view, i);
                    if (expectedPerformanceChart != null) {
                        i = R.id.imageViewChevron;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.pastPerformanceChart;
                            PastPerformanceChart pastPerformanceChart = (PastPerformanceChart) ViewBindings.findChildViewById(view, i);
                            if (pastPerformanceChart != null) {
                                i = R.id.textViewEmpty;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.textViewFooter;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.textViewLabel;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.textViewTitle;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.textViewValue;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    return new UiComponentPerformanceCardBinding((ConstraintLayout) view, barrier, barrier2, barrier3, expectedPerformanceChart, imageView, pastPerformanceChart, textView, textView2, textView3, textView4, textView5);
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
