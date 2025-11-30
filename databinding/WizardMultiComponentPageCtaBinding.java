package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class WizardMultiComponentPageCtaBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final ButtonSimple uiComponentBtn;

    private WizardMultiComponentPageCtaBinding(RelativeLayout relativeLayout, ButtonSimple buttonSimple) {
        this.rootView = relativeLayout;
        this.uiComponentBtn = buttonSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static WizardMultiComponentPageCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WizardMultiComponentPageCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wizard_multi_component_page_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WizardMultiComponentPageCtaBinding bind(View view) {
        int i = R.id.uiComponentBtn;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            return new WizardMultiComponentPageCtaBinding((RelativeLayout) view, buttonSimple);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
