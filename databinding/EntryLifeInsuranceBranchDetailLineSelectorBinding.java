package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.MfChipGroup;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailLineSelectorBinding implements ViewBinding {
    private final MfChipGroup rootView;

    private EntryLifeInsuranceBranchDetailLineSelectorBinding(MfChipGroup mfChipGroup) {
        this.rootView = mfChipGroup;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MfChipGroup getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailLineSelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailLineSelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_line_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailLineSelectorBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryLifeInsuranceBranchDetailLineSelectorBinding((MfChipGroup) view);
    }
}
