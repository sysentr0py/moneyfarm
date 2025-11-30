package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSection;

/* loaded from: classes9.dex */
public final class UiComponentTradeDetailsSectionBinding implements ViewBinding {
    public final HeaderSection headerLabel;
    public final RecyclerView recyclerViewEntries;
    private final ConstraintLayout rootView;

    private UiComponentTradeDetailsSectionBinding(ConstraintLayout constraintLayout, HeaderSection headerSection, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.headerLabel = headerSection;
        this.recyclerViewEntries = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentTradeDetailsSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentTradeDetailsSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_trade_details_section, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentTradeDetailsSectionBinding bind(View view) {
        int i = R.id.headerLabel;
        HeaderSection headerSection = (HeaderSection) ViewBindings.findChildViewById(view, i);
        if (headerSection != null) {
            i = R.id.recyclerViewEntries;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                return new UiComponentTradeDetailsSectionBinding((ConstraintLayout) view, headerSection, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
