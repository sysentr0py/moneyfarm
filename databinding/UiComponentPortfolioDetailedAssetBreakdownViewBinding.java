package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentPortfolioDetailedAssetBreakdownViewBinding implements ViewBinding {
    public final EntryPortfolioAssetAllocationNewBinding compositionBreakdownPieChartContainer;
    public final CardView compositionDetailedBreakdownContentCard;
    private final LinearLayout rootView;

    private UiComponentPortfolioDetailedAssetBreakdownViewBinding(LinearLayout linearLayout, EntryPortfolioAssetAllocationNewBinding entryPortfolioAssetAllocationNewBinding, CardView cardView) {
        this.rootView = linearLayout;
        this.compositionBreakdownPieChartContainer = entryPortfolioAssetAllocationNewBinding;
        this.compositionDetailedBreakdownContentCard = cardView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPortfolioDetailedAssetBreakdownViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPortfolioDetailedAssetBreakdownViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_portfolio_detailed_asset_breakdown_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPortfolioDetailedAssetBreakdownViewBinding bind(View view) {
        int i = R.id.compositionBreakdownPieChartContainer;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            EntryPortfolioAssetAllocationNewBinding bind = EntryPortfolioAssetAllocationNewBinding.bind(findChildViewById);
            int i2 = R.id.compositionDetailedBreakdownContentCard;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i2);
            if (cardView != null) {
                return new UiComponentPortfolioDetailedAssetBreakdownViewBinding((LinearLayout) view, bind, cardView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
