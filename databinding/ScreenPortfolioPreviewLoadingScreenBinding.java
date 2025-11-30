package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.HeroComponent;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewLoadingScreenBinding implements ViewBinding {
    public final HeroComponent portfolioPreviewLoadingLayerHero;
    public final NotificationView portfolioPreviewLoadingLayerStep1;
    public final NotificationView portfolioPreviewLoadingLayerStep2;
    public final NotificationView portfolioPreviewLoadingLayerStep3;
    public final NotificationView portfolioPreviewLoadingLayerStep4;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewLoadingScreenBinding(LinearLayout linearLayout, HeroComponent heroComponent, NotificationView notificationView, NotificationView notificationView2, NotificationView notificationView3, NotificationView notificationView4) {
        this.rootView = linearLayout;
        this.portfolioPreviewLoadingLayerHero = heroComponent;
        this.portfolioPreviewLoadingLayerStep1 = notificationView;
        this.portfolioPreviewLoadingLayerStep2 = notificationView2;
        this.portfolioPreviewLoadingLayerStep3 = notificationView3;
        this.portfolioPreviewLoadingLayerStep4 = notificationView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewLoadingScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewLoadingScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_loading_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewLoadingScreenBinding bind(View view) {
        int i = R.id.portfolioPreviewLoadingLayerHero;
        HeroComponent heroComponent = (HeroComponent) ViewBindings.findChildViewById(view, i);
        if (heroComponent != null) {
            i = R.id.portfolioPreviewLoadingLayerStep1;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
            if (notificationView != null) {
                i = R.id.portfolioPreviewLoadingLayerStep2;
                NotificationView notificationView2 = (NotificationView) ViewBindings.findChildViewById(view, i);
                if (notificationView2 != null) {
                    i = R.id.portfolioPreviewLoadingLayerStep3;
                    NotificationView notificationView3 = (NotificationView) ViewBindings.findChildViewById(view, i);
                    if (notificationView3 != null) {
                        i = R.id.portfolioPreviewLoadingLayerStep4;
                        NotificationView notificationView4 = (NotificationView) ViewBindings.findChildViewById(view, i);
                        if (notificationView4 != null) {
                            return new ScreenPortfolioPreviewLoadingScreenBinding((LinearLayout) view, heroComponent, notificationView, notificationView2, notificationView3, notificationView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
