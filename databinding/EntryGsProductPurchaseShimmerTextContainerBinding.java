package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class EntryGsProductPurchaseShimmerTextContainerBinding implements ViewBinding {
    public final ShimmerLayout productPurchaseTotalTextShimmer;
    private final ShimmerLayout rootView;
    public final TextView text;

    private EntryGsProductPurchaseShimmerTextContainerBinding(ShimmerLayout shimmerLayout, ShimmerLayout shimmerLayout2, TextView textView) {
        this.rootView = shimmerLayout;
        this.productPurchaseTotalTextShimmer = shimmerLayout2;
        this.text = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ShimmerLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsProductPurchaseShimmerTextContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsProductPurchaseShimmerTextContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_product_purchase_shimmer_text_container, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsProductPurchaseShimmerTextContainerBinding bind(View view) {
        ShimmerLayout shimmerLayout = (ShimmerLayout) view;
        int i = R.id.text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            return new EntryGsProductPurchaseShimmerTextContainerBinding(shimmerLayout, shimmerLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
