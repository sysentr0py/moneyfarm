package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;

/* loaded from: classes9.dex */
public final class ScreenGsProductReviewBinding implements ViewBinding {
    public final CellSelectionDetailed complexProductRiskCheck;
    public final ComposeView headerView;
    public final LinkSimple pageLinkCta;
    public final ButtonSimple productReviewBuyCta;
    public final LinearLayout productReviewDetails;
    public final CellSelectionDetailed productReviewTimeHorizonCheck;
    public final View productReviewTopDivider;
    private final LinearLayout rootView;

    private ScreenGsProductReviewBinding(LinearLayout linearLayout, CellSelectionDetailed cellSelectionDetailed, ComposeView composeView, LinkSimple linkSimple, ButtonSimple buttonSimple, LinearLayout linearLayout2, CellSelectionDetailed cellSelectionDetailed2, View view) {
        this.rootView = linearLayout;
        this.complexProductRiskCheck = cellSelectionDetailed;
        this.headerView = composeView;
        this.pageLinkCta = linkSimple;
        this.productReviewBuyCta = buttonSimple;
        this.productReviewDetails = linearLayout2;
        this.productReviewTimeHorizonCheck = cellSelectionDetailed2;
        this.productReviewTopDivider = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenGsProductReviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenGsProductReviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_gs_product_review, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenGsProductReviewBinding bind(View view) {
        View findChildViewById;
        int i = R.id.complex_product_risk_check;
        CellSelectionDetailed cellSelectionDetailed = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
        if (cellSelectionDetailed != null) {
            i = R.id.header_view;
            ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
            if (composeView != null) {
                i = R.id.page_link_cta;
                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                if (linkSimple != null) {
                    i = R.id.product_review_buy_cta;
                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                    if (buttonSimple != null) {
                        i = R.id.product_review_details;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.product_review_time_horizon_check;
                            CellSelectionDetailed cellSelectionDetailed2 = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
                            if (cellSelectionDetailed2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.product_review_top_divider))) != null) {
                                return new ScreenGsProductReviewBinding((LinearLayout) view, cellSelectionDetailed, composeView, linkSimple, buttonSimple, linearLayout, cellSelectionDetailed2, findChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
