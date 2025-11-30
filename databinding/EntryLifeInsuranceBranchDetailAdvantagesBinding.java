package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailAdvantagesBinding implements ViewBinding {
    private final CellSelectionDetailedCardSlice rootView;

    private EntryLifeInsuranceBranchDetailAdvantagesBinding(CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice) {
        this.rootView = cellSelectionDetailedCardSlice;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CellSelectionDetailedCardSlice getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailAdvantagesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailAdvantagesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_advantages, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailAdvantagesBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryLifeInsuranceBranchDetailAdvantagesBinding((CellSelectionDetailedCardSlice) view);
    }
}
