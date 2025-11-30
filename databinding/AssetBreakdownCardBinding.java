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
import com.github.mikephil.charting.charts.PieChart;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class AssetBreakdownCardBinding implements ViewBinding {
    public final LinearLayout assetsContainer;
    public final PieChart compositionChart;
    public final ImageView imageViewChevron;
    private final ConstraintLayout rootView;
    public final TextView title;

    private AssetBreakdownCardBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, PieChart pieChart, ImageView imageView, TextView textView) {
        this.rootView = constraintLayout;
        this.assetsContainer = linearLayout;
        this.compositionChart = pieChart;
        this.imageViewChevron = imageView;
        this.title = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static AssetBreakdownCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AssetBreakdownCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.asset_breakdown_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static AssetBreakdownCardBinding bind(View view) {
        int i = R.id.assetsContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.compositionChart;
            PieChart pieChart = (PieChart) ViewBindings.findChildViewById(view, i);
            if (pieChart != null) {
                i = R.id.imageViewChevron;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new AssetBreakdownCardBinding((ConstraintLayout) view, linearLayout, pieChart, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
