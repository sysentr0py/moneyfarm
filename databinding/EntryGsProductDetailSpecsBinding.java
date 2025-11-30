package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.Table;
import com.moneyfarm.ui.tab.TabView;

/* loaded from: classes9.dex */
public final class EntryGsProductDetailSpecsBinding implements ViewBinding {
    public final TabView productDetailSpecsSelector;
    public final Table productDetailSpecsTable;
    public final TextView productDetailSpecsTitle;
    private final LinearLayout rootView;

    private EntryGsProductDetailSpecsBinding(LinearLayout linearLayout, TabView tabView, Table table, TextView textView) {
        this.rootView = linearLayout;
        this.productDetailSpecsSelector = tabView;
        this.productDetailSpecsTable = table;
        this.productDetailSpecsTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsProductDetailSpecsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsProductDetailSpecsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_product_detail_specs, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsProductDetailSpecsBinding bind(View view) {
        int i = R.id.product_detail_specs_selector;
        TabView tabView = (TabView) ViewBindings.findChildViewById(view, i);
        if (tabView != null) {
            i = R.id.product_detail_specs_table;
            Table table = (Table) ViewBindings.findChildViewById(view, i);
            if (table != null) {
                i = R.id.product_detail_specs_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new EntryGsProductDetailSpecsBinding((LinearLayout) view, tabView, table, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
