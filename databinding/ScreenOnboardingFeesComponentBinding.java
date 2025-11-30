package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.CellNotification;
import com.moneyfarm.ui.FormItemView;

/* loaded from: classes9.dex */
public final class ScreenOnboardingFeesComponentBinding implements ViewBinding {
    public final LinkSimple btnPromo;
    public final LinearLayout feesContainer;
    public final FormItemView promo;
    public final CellNotification promoCurrent;
    private final LinearLayout rootView;

    private ScreenOnboardingFeesComponentBinding(LinearLayout linearLayout, LinkSimple linkSimple, LinearLayout linearLayout2, FormItemView formItemView, CellNotification cellNotification) {
        this.rootView = linearLayout;
        this.btnPromo = linkSimple;
        this.feesContainer = linearLayout2;
        this.promo = formItemView;
        this.promoCurrent = cellNotification;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenOnboardingFeesComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenOnboardingFeesComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_onboarding_fees_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenOnboardingFeesComponentBinding bind(View view) {
        int i = R.id.btnPromo;
        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
        if (linkSimple != null) {
            i = R.id.feesContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.promo;
                FormItemView formItemView = (FormItemView) ViewBindings.findChildViewById(view, i);
                if (formItemView != null) {
                    i = R.id.promoCurrent;
                    CellNotification cellNotification = (CellNotification) ViewBindings.findChildViewById(view, i);
                    if (cellNotification != null) {
                        return new ScreenOnboardingFeesComponentBinding((LinearLayout) view, linkSimple, linearLayout, formItemView, cellNotification);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
