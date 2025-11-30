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
public final class UiComponentPortfolioAssetBreakdownViewBinding implements ViewBinding {
    public final CardView compositionBreakdownContentCard;
    public final AssetBreakdownCardBinding compositionBreakdownPieChartContainer;
    private final LinearLayout rootView;

    private UiComponentPortfolioAssetBreakdownViewBinding(LinearLayout linearLayout, CardView cardView, AssetBreakdownCardBinding assetBreakdownCardBinding) {
        this.rootView = linearLayout;
        this.compositionBreakdownContentCard = cardView;
        this.compositionBreakdownPieChartContainer = assetBreakdownCardBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPortfolioAssetBreakdownViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPortfolioAssetBreakdownViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_portfolio_asset_breakdown_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPortfolioAssetBreakdownViewBinding bind(View view) {
        View findChildViewById;
        int i = R.id.compositionBreakdownContentCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.compositionBreakdownPieChartContainer))) != null) {
            return new UiComponentPortfolioAssetBreakdownViewBinding((LinearLayout) view, cardView, AssetBreakdownCardBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
