package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryPortfolioPreviewAssetCategoryBinding implements ViewBinding {
    public final LinearLayout assetCategoryAssets;
    public final View assetCategoryColorBar;
    public final TextView assetCategoryDescription;
    public final TextView assetCategoryLabel;
    public final TextView assetCategoryValue;
    private final CardView rootView;

    private EntryPortfolioPreviewAssetCategoryBinding(CardView cardView, LinearLayout linearLayout, View view, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.assetCategoryAssets = linearLayout;
        this.assetCategoryColorBar = view;
        this.assetCategoryDescription = textView;
        this.assetCategoryLabel = textView2;
        this.assetCategoryValue = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioPreviewAssetCategoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioPreviewAssetCategoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_preview_asset_category, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioPreviewAssetCategoryBinding bind(View view) {
        View findChildViewById;
        int i = R.id.assetCategoryAssets;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.assetCategoryColorBar))) != null) {
            i = R.id.assetCategoryDescription;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.assetCategoryLabel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.assetCategoryValue;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        return new EntryPortfolioPreviewAssetCategoryBinding((CardView) view, linearLayout, findChildViewById, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
