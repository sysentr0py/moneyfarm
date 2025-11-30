package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenLifeInsurancePortfolioPreviewBinding implements ViewBinding {
    public final ButtonSimple cta;
    public final NotificationView errorNotification;
    public final InfoBar infoBar;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;

    private ScreenLifeInsurancePortfolioPreviewBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, NotificationView notificationView, InfoBar infoBar, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.cta = buttonSimple;
        this.errorNotification = notificationView;
        this.infoBar = infoBar;
        this.recyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsurancePortfolioPreviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsurancePortfolioPreviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_portfolio_preview, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsurancePortfolioPreviewBinding bind(View view) {
        int i = R.id.cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.errorNotification;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
            if (notificationView != null) {
                i = R.id.infoBar;
                InfoBar infoBar = (InfoBar) ViewBindings.findChildViewById(view, i);
                if (infoBar != null) {
                    i = R.id.recyclerView;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        return new ScreenLifeInsurancePortfolioPreviewBinding((LinearLayout) view, buttonSimple, notificationView, infoBar, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
