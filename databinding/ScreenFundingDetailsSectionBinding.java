package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenFundingDetailsSectionBinding implements ViewBinding {
    public final ButtonSimple fundingDetailsSectionCta;
    public final ComposeView fundingDetailsSectionEmpty;
    public final LinearLayout fundingDetailsSectionFloatingContainer;
    public final RecyclerView fundingDetailsSectionList;
    public final SwipeRefreshLayout refresh;
    private final ConstraintLayout rootView;

    private ScreenFundingDetailsSectionBinding(ConstraintLayout constraintLayout, ButtonSimple buttonSimple, ComposeView composeView, LinearLayout linearLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        this.rootView = constraintLayout;
        this.fundingDetailsSectionCta = buttonSimple;
        this.fundingDetailsSectionEmpty = composeView;
        this.fundingDetailsSectionFloatingContainer = linearLayout;
        this.fundingDetailsSectionList = recyclerView;
        this.refresh = swipeRefreshLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenFundingDetailsSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenFundingDetailsSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_funding_details_section, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenFundingDetailsSectionBinding bind(View view) {
        int i = R.id.fundingDetailsSectionCta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.fundingDetailsSectionEmpty;
            ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
            if (composeView != null) {
                i = R.id.fundingDetailsSectionFloatingContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.fundingDetailsSectionList;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.refresh;
                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(view, i);
                        if (swipeRefreshLayout != null) {
                            return new ScreenFundingDetailsSectionBinding((ConstraintLayout) view, buttonSimple, composeView, linearLayout, recyclerView, swipeRefreshLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
