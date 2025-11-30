package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.PageView;

/* loaded from: classes9.dex */
public final class EntryGsProductSelectionHeaderBinding implements ViewBinding {
    public final PageView pageHeader;
    private final LinearLayout rootView;

    private EntryGsProductSelectionHeaderBinding(LinearLayout linearLayout, PageView pageView) {
        this.rootView = linearLayout;
        this.pageHeader = pageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsProductSelectionHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsProductSelectionHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_product_selection_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsProductSelectionHeaderBinding bind(View view) {
        int i = R.id.page_header;
        PageView pageView = (PageView) ViewBindings.findChildViewById(view, i);
        if (pageView != null) {
            return new EntryGsProductSelectionHeaderBinding((LinearLayout) view, pageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
