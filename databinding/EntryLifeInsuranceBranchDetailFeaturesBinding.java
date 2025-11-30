package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.FeatureList;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailFeaturesBinding implements ViewBinding {
    public final FeatureList features;
    public final MarkdownView infoFooterMarkdown;
    private final LinearLayout rootView;

    private EntryLifeInsuranceBranchDetailFeaturesBinding(LinearLayout linearLayout, FeatureList featureList, MarkdownView markdownView) {
        this.rootView = linearLayout;
        this.features = featureList;
        this.infoFooterMarkdown = markdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailFeaturesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailFeaturesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_features, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailFeaturesBinding bind(View view) {
        int i = R.id.features;
        FeatureList featureList = (FeatureList) ViewBindings.findChildViewById(view, i);
        if (featureList != null) {
            i = R.id.info_footer_markdown;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                return new EntryLifeInsuranceBranchDetailFeaturesBinding((LinearLayout) view, featureList, markdownView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
