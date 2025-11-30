package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentTableSectionEntryLabelValueDescBinding implements ViewBinding {
    public final Barrier barrier;
    private final ConstraintLayout rootView;
    public final ConstraintLayout uiComponentTableSectionEntry;
    public final TextView uiComponentTableSectionEntryDesc;
    public final TextView uiComponentTableSectionEntryLabel;
    public final TextView uiComponentTableSectionEntryValue;

    private UiComponentTableSectionEntryLabelValueDescBinding(ConstraintLayout constraintLayout, Barrier barrier, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.barrier = barrier;
        this.uiComponentTableSectionEntry = constraintLayout2;
        this.uiComponentTableSectionEntryDesc = textView;
        this.uiComponentTableSectionEntryLabel = textView2;
        this.uiComponentTableSectionEntryValue = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentTableSectionEntryLabelValueDescBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentTableSectionEntryLabelValueDescBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_table_section_entry_label_value_desc, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentTableSectionEntryLabelValueDescBinding bind(View view) {
        int i = R.id.barrier;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i);
        if (barrier != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.ui_component_table_section_entry_desc;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.ui_component_table_section_entry_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.ui_component_table_section_entry_value;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        return new UiComponentTableSectionEntryLabelValueDescBinding(constraintLayout, barrier, constraintLayout, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
