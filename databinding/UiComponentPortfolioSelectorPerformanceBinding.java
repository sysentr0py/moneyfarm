package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.PerformanceInfobox;
import com.moneyfarm.ui.PerformanceInfoboxThemes;

/* loaded from: classes9.dex */
public final class UiComponentPortfolioSelectorPerformanceBinding implements ViewBinding {
    public final ImageView blurImage;
    public final TextView blurTextView;
    public final Guideline guideline;
    public final ImageView lockImageView;
    public final PerformanceInfoboxThemes performanceAfter;
    public final PerformanceInfobox performanceBefore;
    private final ConstraintLayout rootView;

    private UiComponentPortfolioSelectorPerformanceBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, Guideline guideline, ImageView imageView2, PerformanceInfoboxThemes performanceInfoboxThemes, PerformanceInfobox performanceInfobox) {
        this.rootView = constraintLayout;
        this.blurImage = imageView;
        this.blurTextView = textView;
        this.guideline = guideline;
        this.lockImageView = imageView2;
        this.performanceAfter = performanceInfoboxThemes;
        this.performanceBefore = performanceInfobox;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPortfolioSelectorPerformanceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPortfolioSelectorPerformanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_portfolio_selector_performance, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPortfolioSelectorPerformanceBinding bind(View view) {
        int i = R.id.blurImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.blurTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.guideline;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                if (guideline != null) {
                    i = R.id.lockImageView;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.performanceAfter;
                        PerformanceInfoboxThemes performanceInfoboxThemes = (PerformanceInfoboxThemes) ViewBindings.findChildViewById(view, i);
                        if (performanceInfoboxThemes != null) {
                            i = R.id.performanceBefore;
                            PerformanceInfobox performanceInfobox = (PerformanceInfobox) ViewBindings.findChildViewById(view, i);
                            if (performanceInfobox != null) {
                                return new UiComponentPortfolioSelectorPerformanceBinding((ConstraintLayout) view, imageView, textView, guideline, imageView2, performanceInfoboxThemes, performanceInfobox);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
