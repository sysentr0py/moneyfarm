package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.SelectionDetailedView;

/* loaded from: classes9.dex */
public final class EntryBillingItemInvoiceBinding implements ViewBinding {
    public final SelectionDetailedView billingContent;
    public final LinearLayout billingDiscrepancies;
    private final RelativeLayout rootView;

    private EntryBillingItemInvoiceBinding(RelativeLayout relativeLayout, SelectionDetailedView selectionDetailedView, LinearLayout linearLayout) {
        this.rootView = relativeLayout;
        this.billingContent = selectionDetailedView;
        this.billingDiscrepancies = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static EntryBillingItemInvoiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryBillingItemInvoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_billing_item_invoice, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryBillingItemInvoiceBinding bind(View view) {
        int i = R.id.billingContent;
        SelectionDetailedView selectionDetailedView = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
        if (selectionDetailedView != null) {
            i = R.id.billingDiscrepancies;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                return new EntryBillingItemInvoiceBinding((RelativeLayout) view, selectionDetailedView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
