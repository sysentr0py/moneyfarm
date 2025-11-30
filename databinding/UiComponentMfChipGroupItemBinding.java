package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.chip.Chip;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentMfChipGroupItemBinding implements ViewBinding {
    private final Chip rootView;

    private UiComponentMfChipGroupItemBinding(Chip chip) {
        this.rootView = chip;
    }

    @Override // androidx.viewbinding.ViewBinding
    public Chip getRoot() {
        return this.rootView;
    }

    public static UiComponentMfChipGroupItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMfChipGroupItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_mf_chip_group_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMfChipGroupItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentMfChipGroupItemBinding((Chip) view);
    }
}
