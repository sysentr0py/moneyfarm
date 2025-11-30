package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.PieChart;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class EntryPortfolioAssetAllocationNewBinding implements ViewBinding {
    public final LinearLayout assetsContainer;
    public final PieChart compositionChart;
    public final MarkdownView description;
    private final LinearLayout rootView;
    public final TextView title;

    private EntryPortfolioAssetAllocationNewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, PieChart pieChart, MarkdownView markdownView, TextView textView) {
        this.rootView = linearLayout;
        this.assetsContainer = linearLayout2;
        this.compositionChart = pieChart;
        this.description = markdownView;
        this.title = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioAssetAllocationNewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioAssetAllocationNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_asset_allocation_new, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioAssetAllocationNewBinding bind(View view) {
        int i = R.id.assetsContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.compositionChart;
            PieChart pieChart = (PieChart) ViewBindings.findChildViewById(view, i);
            if (pieChart != null) {
                i = R.id.description;
                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView != null) {
                    i = R.id.title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new EntryPortfolioAssetAllocationNewBinding((LinearLayout) view, linearLayout, pieChart, markdownView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
