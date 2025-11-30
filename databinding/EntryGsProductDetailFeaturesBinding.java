package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.FeatureList;

/* loaded from: classes9.dex */
public final class EntryGsProductDetailFeaturesBinding implements ViewBinding {
    public final FeatureList features;
    public final TextView productDetailBannersTitle;
    private final LinearLayout rootView;

    private EntryGsProductDetailFeaturesBinding(LinearLayout linearLayout, FeatureList featureList, TextView textView) {
        this.rootView = linearLayout;
        this.features = featureList;
        this.productDetailBannersTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsProductDetailFeaturesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsProductDetailFeaturesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_product_detail_features, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsProductDetailFeaturesBinding bind(View view) {
        int i = R.id.features;
        FeatureList featureList = (FeatureList) ViewBindings.findChildViewById(view, i);
        if (featureList != null) {
            i = R.id.product_detail_banners_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new EntryGsProductDetailFeaturesBinding((LinearLayout) view, featureList, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
