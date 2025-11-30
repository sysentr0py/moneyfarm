package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellSelectionDetailedCardSliceWithLogo;

/* loaded from: classes9.dex */
public final class UiComponentSearchItemBinding implements ViewBinding {
    private final CellSelectionDetailedCardSliceWithLogo rootView;
    public final CellSelectionDetailedCardSliceWithLogo searchItem;

    private UiComponentSearchItemBinding(CellSelectionDetailedCardSliceWithLogo cellSelectionDetailedCardSliceWithLogo, CellSelectionDetailedCardSliceWithLogo cellSelectionDetailedCardSliceWithLogo2) {
        this.rootView = cellSelectionDetailedCardSliceWithLogo;
        this.searchItem = cellSelectionDetailedCardSliceWithLogo2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CellSelectionDetailedCardSliceWithLogo getRoot() {
        return this.rootView;
    }

    public static UiComponentSearchItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSearchItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_search_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSearchItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CellSelectionDetailedCardSliceWithLogo cellSelectionDetailedCardSliceWithLogo = (CellSelectionDetailedCardSliceWithLogo) view;
        return new UiComponentSearchItemBinding(cellSelectionDetailedCardSliceWithLogo, cellSelectionDetailedCardSliceWithLogo);
    }
}
