package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.ScreenFormPage;

/* loaded from: classes9.dex */
public final class UiComponentScreenFormPageActivityBinding implements ViewBinding {
    public final ButtonSimple btnConfirm;
    public final ScreenFormPage page;
    private final LinearLayout rootView;

    private UiComponentScreenFormPageActivityBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ScreenFormPage screenFormPage) {
        this.rootView = linearLayout;
        this.btnConfirm = buttonSimple;
        this.page = screenFormPage;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentScreenFormPageActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentScreenFormPageActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_screen_form_page_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentScreenFormPageActivityBinding bind(View view) {
        int i = R.id.btnConfirm;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.page;
            ScreenFormPage screenFormPage = (ScreenFormPage) ViewBindings.findChildViewById(view, i);
            if (screenFormPage != null) {
                return new UiComponentScreenFormPageActivityBinding((LinearLayout) view, buttonSimple, screenFormPage);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
