package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class UiComponentFeesAccordionBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final LinearLayout wizardFeesComponentAccordionCollapsableArea;
    public final TextView wizardFeesComponentAccordionFooter;
    public final LinkSimple wizardFeesComponentAccordionShowMore;
    public final TextView wizardFeesComponentAccordionSubtitle;
    public final LinearLayout wizardFeesComponentAccordionTables;
    public final TextView wizardFeesComponentAccordionTitle;

    private UiComponentFeesAccordionBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, LinkSimple linkSimple, TextView textView2, LinearLayout linearLayout3, TextView textView3) {
        this.rootView = linearLayout;
        this.wizardFeesComponentAccordionCollapsableArea = linearLayout2;
        this.wizardFeesComponentAccordionFooter = textView;
        this.wizardFeesComponentAccordionShowMore = linkSimple;
        this.wizardFeesComponentAccordionSubtitle = textView2;
        this.wizardFeesComponentAccordionTables = linearLayout3;
        this.wizardFeesComponentAccordionTitle = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentFeesAccordionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentFeesAccordionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_fees_accordion, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentFeesAccordionBinding bind(View view) {
        int i = R.id.wizard_fees_component_accordion_collapsable_area;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.wizard_fees_component_accordion_footer;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.wizard_fees_component_accordion_show_more;
                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                if (linkSimple != null) {
                    i = R.id.wizard_fees_component_accordion_subtitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.wizard_fees_component_accordion_tables;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.wizard_fees_component_accordion_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new UiComponentFeesAccordionBinding((LinearLayout) view, linearLayout, textView, linkSimple, textView2, linearLayout2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
