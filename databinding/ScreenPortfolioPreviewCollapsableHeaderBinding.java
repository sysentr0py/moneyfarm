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

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewCollapsableHeaderBinding implements ViewBinding {
    public final TextView portfolioPreviewCollapsableHeader;
    public final LinkSimple portfolioPreviewCollapsableHeaderCTA;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewCollapsableHeaderBinding(LinearLayout linearLayout, TextView textView, LinkSimple linkSimple) {
        this.rootView = linearLayout;
        this.portfolioPreviewCollapsableHeader = textView;
        this.portfolioPreviewCollapsableHeaderCTA = linkSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewCollapsableHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewCollapsableHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_collapsable_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewCollapsableHeaderBinding bind(View view) {
        int i = R.id.portfolioPreviewCollapsableHeader;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.portfolioPreviewCollapsableHeaderCTA;
            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple != null) {
                return new ScreenPortfolioPreviewCollapsableHeaderBinding((LinearLayout) view, textView, linkSimple);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
