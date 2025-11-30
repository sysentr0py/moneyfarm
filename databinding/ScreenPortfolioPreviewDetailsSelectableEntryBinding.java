package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.SelectionDetailedView;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewDetailsSelectableEntryBinding implements ViewBinding {
    public final SelectionDetailedView detailsEntrySelector;
    public final TextView detailsEntryTitle;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewDetailsSelectableEntryBinding(LinearLayout linearLayout, SelectionDetailedView selectionDetailedView, TextView textView) {
        this.rootView = linearLayout;
        this.detailsEntrySelector = selectionDetailedView;
        this.detailsEntryTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewDetailsSelectableEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewDetailsSelectableEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_details_selectable_entry, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewDetailsSelectableEntryBinding bind(View view) {
        int i = R.id.detailsEntrySelector;
        SelectionDetailedView selectionDetailedView = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
        if (selectionDetailedView != null) {
            i = R.id.detailsEntryTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new ScreenPortfolioPreviewDetailsSelectableEntryBinding((LinearLayout) view, selectionDetailedView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
