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
public final class EntryGsProductDetailHeaderBinding implements ViewBinding {
    public final PageView pageHeader;
    private final LinearLayout rootView;

    private EntryGsProductDetailHeaderBinding(LinearLayout linearLayout, PageView pageView) {
        this.rootView = linearLayout;
        this.pageHeader = pageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsProductDetailHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsProductDetailHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_product_detail_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsProductDetailHeaderBinding bind(View view) {
        int i = R.id.page_header;
        PageView pageView = (PageView) ViewBindings.findChildViewById(view, i);
        if (pageView != null) {
            return new EntryGsProductDetailHeaderBinding((LinearLayout) view, pageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
