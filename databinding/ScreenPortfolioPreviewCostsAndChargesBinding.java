package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewCostsAndChargesBinding implements ViewBinding {
    public final ComposeView costsAndChargesContent;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding costsAndChargesHeader;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewCostsAndChargesBinding(LinearLayout linearLayout, ComposeView composeView, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding) {
        this.rootView = linearLayout;
        this.costsAndChargesContent = composeView;
        this.costsAndChargesHeader = screenPortfolioPreviewCollapsableHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewCostsAndChargesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewCostsAndChargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_costs_and_charges, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewCostsAndChargesBinding bind(View view) {
        View findChildViewById;
        int i = R.id.costsAndChargesContent;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.costsAndChargesHeader))) != null) {
            return new ScreenPortfolioPreviewCostsAndChargesBinding((LinearLayout) view, composeView, ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
