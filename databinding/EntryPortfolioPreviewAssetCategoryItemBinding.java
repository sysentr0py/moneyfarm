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
public final class EntryPortfolioPreviewAssetCategoryItemBinding implements ViewBinding {
    public final View animationBg;
    public final View assetCategoryItemColorBar;
    public final TextView assetCategoryItemLabel;
    public final TextView assetCategoryItemValue;
    public final LinearLayout mainContainer;
    private final CardView rootView;

    private EntryPortfolioPreviewAssetCategoryItemBinding(CardView cardView, View view, View view2, TextView textView, TextView textView2, LinearLayout linearLayout) {
        this.rootView = cardView;
        this.animationBg = view;
        this.assetCategoryItemColorBar = view2;
        this.assetCategoryItemLabel = textView;
        this.assetCategoryItemValue = textView2;
        this.mainContainer = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioPreviewAssetCategoryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioPreviewAssetCategoryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_preview_asset_category_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioPreviewAssetCategoryItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.animationBg;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.assetCategoryItemColorBar))) != null) {
            i = R.id.assetCategoryItemLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.assetCategoryItemValue;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.mainContainer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        return new EntryPortfolioPreviewAssetCategoryItemBinding((CardView) view, findChildViewById2, findChildViewById, textView, textView2, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
