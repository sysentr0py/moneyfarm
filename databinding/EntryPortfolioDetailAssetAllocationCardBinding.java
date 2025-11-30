package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailAssetAllocationCardBinding implements ViewBinding {
    public final EntryPortfolioAssetAllocationBinding portfolioAssetAllocation;
    private final CardView rootView;

    private EntryPortfolioDetailAssetAllocationCardBinding(CardView cardView, EntryPortfolioAssetAllocationBinding entryPortfolioAssetAllocationBinding) {
        this.rootView = cardView;
        this.portfolioAssetAllocation = entryPortfolioAssetAllocationBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailAssetAllocationCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailAssetAllocationCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_asset_allocation_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailAssetAllocationCardBinding bind(View view) {
        int i = R.id.portfolio_asset_allocation;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            return new EntryPortfolioDetailAssetAllocationCardBinding((CardView) view, EntryPortfolioAssetAllocationBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
