package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView;

/* loaded from: classes9.dex */
public final class EntryThematicsRecapAssetBreakdownBinding implements ViewBinding {
    private final PortfolioAssetBreakdownView rootView;

    private EntryThematicsRecapAssetBreakdownBinding(PortfolioAssetBreakdownView portfolioAssetBreakdownView) {
        this.rootView = portfolioAssetBreakdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public PortfolioAssetBreakdownView getRoot() {
        return this.rootView;
    }

    public static EntryThematicsRecapAssetBreakdownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryThematicsRecapAssetBreakdownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_thematics_recap_asset_breakdown, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryThematicsRecapAssetBreakdownBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryThematicsRecapAssetBreakdownBinding((PortfolioAssetBreakdownView) view);
    }
}
