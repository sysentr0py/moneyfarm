package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioOverviewAssetAllocationBinding implements ViewBinding {
    public final EntryPortfolioAssetAllocationNewBinding assetAllocationOverview;
    public final LinearLayout assetAllocationOverviewContribution;
    public final TextView assetAllocationOverviewTitle;
    private final LinearLayout rootView;

    private ScreenPortfolioOverviewAssetAllocationBinding(LinearLayout linearLayout, EntryPortfolioAssetAllocationNewBinding entryPortfolioAssetAllocationNewBinding, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.assetAllocationOverview = entryPortfolioAssetAllocationNewBinding;
        this.assetAllocationOverviewContribution = linearLayout2;
        this.assetAllocationOverviewTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioOverviewAssetAllocationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioOverviewAssetAllocationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_overview_asset_allocation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioOverviewAssetAllocationBinding bind(View view) {
        int i = R.id.assetAllocationOverview;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            EntryPortfolioAssetAllocationNewBinding bind = EntryPortfolioAssetAllocationNewBinding.bind(findChildViewById);
            int i2 = R.id.assetAllocationOverviewContribution;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.assetAllocationOverviewTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    return new ScreenPortfolioOverviewAssetAllocationBinding((LinearLayout) view, bind, linearLayout, textView);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
