package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.tab.TabView;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailBranchSelectorBinding implements ViewBinding {
    private final TabView rootView;

    private EntryLifeInsuranceBranchDetailBranchSelectorBinding(TabView tabView) {
        this.rootView = tabView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TabView getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailBranchSelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailBranchSelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_branch_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailBranchSelectorBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryLifeInsuranceBranchDetailBranchSelectorBinding((TabView) view);
    }
}
