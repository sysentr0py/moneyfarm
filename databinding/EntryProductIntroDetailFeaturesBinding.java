package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.FeatureList;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailFeaturesBinding implements ViewBinding {
    public final FeatureList featureList;
    public final EntryProductIntroDetailSectionHeaderBinding header;
    private final LinearLayout rootView;

    private EntryProductIntroDetailFeaturesBinding(LinearLayout linearLayout, FeatureList featureList, EntryProductIntroDetailSectionHeaderBinding entryProductIntroDetailSectionHeaderBinding) {
        this.rootView = linearLayout;
        this.featureList = featureList;
        this.header = entryProductIntroDetailSectionHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailFeaturesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailFeaturesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_features, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailFeaturesBinding bind(View view) {
        View findChildViewById;
        int i = R.id.feature_list;
        FeatureList featureList = (FeatureList) ViewBindings.findChildViewById(view, i);
        if (featureList != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.header))) != null) {
            return new EntryProductIntroDetailFeaturesBinding((LinearLayout) view, featureList, EntryProductIntroDetailSectionHeaderBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
