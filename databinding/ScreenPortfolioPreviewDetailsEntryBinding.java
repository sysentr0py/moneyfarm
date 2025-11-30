package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.TagView;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewDetailsEntryBinding implements ViewBinding {
    public final TagView detailsEntryTag;
    public final TextView detailsEntryText;
    public final TextView detailsEntryTitle;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewDetailsEntryBinding(LinearLayout linearLayout, TagView tagView, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.detailsEntryTag = tagView;
        this.detailsEntryText = textView;
        this.detailsEntryTitle = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewDetailsEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewDetailsEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_details_entry, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewDetailsEntryBinding bind(View view) {
        int i = R.id.detailsEntryTag;
        TagView tagView = (TagView) ViewBindings.findChildViewById(view, i);
        if (tagView != null) {
            i = R.id.detailsEntryText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.detailsEntryTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new ScreenPortfolioPreviewDetailsEntryBinding((LinearLayout) view, tagView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
