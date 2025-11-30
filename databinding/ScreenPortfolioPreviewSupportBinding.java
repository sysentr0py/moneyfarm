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
public final class ScreenPortfolioPreviewSupportBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final ComposeView supportContainer;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding supportHeader;

    private ScreenPortfolioPreviewSupportBinding(LinearLayout linearLayout, ComposeView composeView, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding) {
        this.rootView = linearLayout;
        this.supportContainer = composeView;
        this.supportHeader = screenPortfolioPreviewCollapsableHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewSupportBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewSupportBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_support, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewSupportBinding bind(View view) {
        View findChildViewById;
        int i = R.id.supportContainer;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.supportHeader))) != null) {
            return new ScreenPortfolioPreviewSupportBinding((LinearLayout) view, composeView, ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
