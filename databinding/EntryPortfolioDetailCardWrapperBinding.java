package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.HeaderSection;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailCardWrapperBinding implements ViewBinding {
    public final LinearLayout content;
    public final HeaderSection decorationHeader;
    public final LinkSimple decoratorCta;
    public final LinearLayout entryPortfolioCardWrapper;
    private final LinearLayout rootView;

    private EntryPortfolioDetailCardWrapperBinding(LinearLayout linearLayout, LinearLayout linearLayout2, HeaderSection headerSection, LinkSimple linkSimple, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.content = linearLayout2;
        this.decorationHeader = headerSection;
        this.decoratorCta = linkSimple;
        this.entryPortfolioCardWrapper = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailCardWrapperBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailCardWrapperBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_card_wrapper, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailCardWrapperBinding bind(View view) {
        int i = R.id.content;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.decorationHeader;
            HeaderSection headerSection = (HeaderSection) ViewBindings.findChildViewById(view, i);
            if (headerSection != null) {
                i = R.id.decoratorCta;
                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                if (linkSimple != null) {
                    LinearLayout linearLayout2 = (LinearLayout) view;
                    return new EntryPortfolioDetailCardWrapperBinding(linearLayout2, linearLayout, headerSection, linkSimple, linearLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
