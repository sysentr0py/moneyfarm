package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.segment.SegmentView;

/* loaded from: classes9.dex */
public final class ScreenGsProductSelectionBinding implements ViewBinding {
    public final RecyclerView productSelectionContent;
    public final SegmentView productSelectionSwitcher;
    private final LinearLayout rootView;

    private ScreenGsProductSelectionBinding(LinearLayout linearLayout, RecyclerView recyclerView, SegmentView segmentView) {
        this.rootView = linearLayout;
        this.productSelectionContent = recyclerView;
        this.productSelectionSwitcher = segmentView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenGsProductSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenGsProductSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_gs_product_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenGsProductSelectionBinding bind(View view) {
        int i = R.id.productSelectionContent;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.productSelectionSwitcher;
            SegmentView segmentView = (SegmentView) ViewBindings.findChildViewById(view, i);
            if (segmentView != null) {
                return new ScreenGsProductSelectionBinding((LinearLayout) view, recyclerView, segmentView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
