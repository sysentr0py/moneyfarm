package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryPortfolioPreviewAssetCategoryNewBinding implements ViewBinding {
    public final View assetCategoryColorBar;
    public final LinearLayout assetCategoryContainer;
    public final ImageView assetCategoryIcon;
    public final TextView assetCategoryLabel;
    public final TextView assetCategoryValue;
    private final CardView rootView;
    public final LinearLayout subComponentsList;

    private EntryPortfolioPreviewAssetCategoryNewBinding(CardView cardView, View view, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = cardView;
        this.assetCategoryColorBar = view;
        this.assetCategoryContainer = linearLayout;
        this.assetCategoryIcon = imageView;
        this.assetCategoryLabel = textView;
        this.assetCategoryValue = textView2;
        this.subComponentsList = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioPreviewAssetCategoryNewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioPreviewAssetCategoryNewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_preview_asset_category_new, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioPreviewAssetCategoryNewBinding bind(View view) {
        int i = R.id.assetCategoryColorBar;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.assetCategoryContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.assetCategoryIcon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.assetCategoryLabel;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.assetCategoryValue;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.subComponentsList;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                return new EntryPortfolioPreviewAssetCategoryNewBinding((CardView) view, findChildViewById, linearLayout, imageView, textView, textView2, linearLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
