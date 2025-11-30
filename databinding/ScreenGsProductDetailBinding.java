package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ui.StickyCTAs;

/* loaded from: classes9.dex */
public final class ScreenGsProductDetailBinding implements ViewBinding {
    public final InfoBar productDetailBar;
    public final StickyCTAs productDetailBuyCtaContainer;
    public final RecyclerView productDetailList;
    private final ConstraintLayout rootView;

    private ScreenGsProductDetailBinding(ConstraintLayout constraintLayout, InfoBar infoBar, StickyCTAs stickyCTAs, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.productDetailBar = infoBar;
        this.productDetailBuyCtaContainer = stickyCTAs;
        this.productDetailList = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenGsProductDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenGsProductDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_gs_product_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenGsProductDetailBinding bind(View view) {
        int i = R.id.product_detail_bar;
        InfoBar infoBar = (InfoBar) ViewBindings.findChildViewById(view, i);
        if (infoBar != null) {
            i = R.id.product_detail_buy_cta_container;
            StickyCTAs stickyCTAs = (StickyCTAs) ViewBindings.findChildViewById(view, i);
            if (stickyCTAs != null) {
                i = R.id.product_detail_list;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    return new ScreenGsProductDetailBinding((ConstraintLayout) view, infoBar, stickyCTAs, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
