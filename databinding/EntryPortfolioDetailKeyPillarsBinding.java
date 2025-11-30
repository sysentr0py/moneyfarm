package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.FeatureList;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailKeyPillarsBinding implements ViewBinding {
    public final LinkSimple cta;
    public final TextView description;
    public final FeatureList features;
    private final LinearLayout rootView;

    private EntryPortfolioDetailKeyPillarsBinding(LinearLayout linearLayout, LinkSimple linkSimple, TextView textView, FeatureList featureList) {
        this.rootView = linearLayout;
        this.cta = linkSimple;
        this.description = textView;
        this.features = featureList;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailKeyPillarsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailKeyPillarsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_key_pillars, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailKeyPillarsBinding bind(View view) {
        int i = R.id.cta;
        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
        if (linkSimple != null) {
            i = R.id.description;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.features;
                FeatureList featureList = (FeatureList) ViewBindings.findChildViewById(view, i);
                if (featureList != null) {
                    return new EntryPortfolioDetailKeyPillarsBinding((LinearLayout) view, linkSimple, textView, featureList);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
