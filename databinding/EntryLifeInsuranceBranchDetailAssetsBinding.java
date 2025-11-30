package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailAssetsBinding implements ViewBinding {
    private final PortfolioAssetBreakdownView rootView;

    private EntryLifeInsuranceBranchDetailAssetsBinding(PortfolioAssetBreakdownView portfolioAssetBreakdownView) {
        this.rootView = portfolioAssetBreakdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public PortfolioAssetBreakdownView getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailAssetsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailAssetsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_assets, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailAssetsBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryLifeInsuranceBranchDetailAssetsBinding((PortfolioAssetBreakdownView) view);
    }
}
