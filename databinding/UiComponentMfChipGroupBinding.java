package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentMfChipGroupBinding implements ViewBinding {
    public final ChipGroup chipGroup;
    private final View rootView;

    private UiComponentMfChipGroupBinding(View view, ChipGroup chipGroup) {
        this.rootView = view;
        this.chipGroup = chipGroup;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static UiComponentMfChipGroupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ui_component_mf_chip_group, viewGroup);
        return bind(viewGroup);
    }

    public static UiComponentMfChipGroupBinding bind(View view) {
        int i = R.id.chipGroup;
        ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
        if (chipGroup != null) {
            return new UiComponentMfChipGroupBinding(view, chipGroup);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
