package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryInvestmentsProductSignpostBinding implements ViewBinding {
    public final LinearLayout productSignpostList;
    private final LinearLayout rootView;

    private EntryInvestmentsProductSignpostBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.productSignpostList = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsProductSignpostBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsProductSignpostBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_product_signpost, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsProductSignpostBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new EntryInvestmentsProductSignpostBinding(linearLayout, linearLayout);
    }
}
