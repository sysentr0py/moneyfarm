package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.Table;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailFeesBinding implements ViewBinding {
    public final ComposeView customContent;
    public final Table feesTable;
    public final TextView footer;
    public final TextView headingTitle;
    private final LinearLayout rootView;
    public final TextView title;

    private EntryLifeInsuranceBranchDetailFeesBinding(LinearLayout linearLayout, ComposeView composeView, Table table, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.customContent = composeView;
        this.feesTable = table;
        this.footer = textView;
        this.headingTitle = textView2;
        this.title = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailFeesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailFeesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_fees, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailFeesBinding bind(View view) {
        int i = R.id.custom_content;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null) {
            i = R.id.fees_table;
            Table table = (Table) ViewBindings.findChildViewById(view, i);
            if (table != null) {
                i = R.id.footer;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.heading_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            return new EntryLifeInsuranceBranchDetailFeesBinding((LinearLayout) view, composeView, table, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
