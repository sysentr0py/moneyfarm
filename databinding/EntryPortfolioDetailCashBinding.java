package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailCashBinding implements ViewBinding {
    public final CellSelectionDetailedCardSlice availableCash;
    private final CellSelectionDetailedCardSlice rootView;

    private EntryPortfolioDetailCashBinding(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2) {
        this.rootView = cellSelectionDetailedCardSlice;
        this.availableCash = cellSelectionDetailedCardSlice2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CellSelectionDetailedCardSlice getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailCashBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailCashBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_cash, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailCashBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = (CellSelectionDetailedCardSlice) view;
        return new EntryPortfolioDetailCashBinding(cellSelectionDetailedCardSlice, cellSelectionDetailedCardSlice);
    }
}
