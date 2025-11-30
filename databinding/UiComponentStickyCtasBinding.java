package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class UiComponentStickyCtasBinding implements ViewBinding {
    public final ButtonSimple btnPrimary;
    public final ButtonSimple btnSecondary;
    private final ConstraintLayout rootView;
    public final ConstraintLayout stickyCTAsRoot;

    private UiComponentStickyCtasBinding(ConstraintLayout constraintLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.btnPrimary = buttonSimple;
        this.btnSecondary = buttonSimple2;
        this.stickyCTAsRoot = constraintLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentStickyCtasBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentStickyCtasBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_sticky_ctas, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentStickyCtasBinding bind(View view) {
        int i = R.id.btnPrimary;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.btnSecondary;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new UiComponentStickyCtasBinding(constraintLayout, buttonSimple, buttonSimple2, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
