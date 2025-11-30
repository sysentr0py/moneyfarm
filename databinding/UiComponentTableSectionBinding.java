package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentTableSectionBinding implements ViewBinding {
    private final MaterialCardView rootView;
    public final MaterialCardView uiComponentTableSection;
    public final LinearLayout uiComponentTableSectionEntries;
    public final TextView uiComponentTableSectionTitle;

    private UiComponentTableSectionBinding(MaterialCardView materialCardView, MaterialCardView materialCardView2, LinearLayout linearLayout, TextView textView) {
        this.rootView = materialCardView;
        this.uiComponentTableSection = materialCardView2;
        this.uiComponentTableSectionEntries = linearLayout;
        this.uiComponentTableSectionTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static UiComponentTableSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentTableSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_table_section, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentTableSectionBinding bind(View view) {
        MaterialCardView materialCardView = (MaterialCardView) view;
        int i = R.id.ui_component_table_section_entries;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.ui_component_table_section_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new UiComponentTableSectionBinding(materialCardView, materialCardView, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
