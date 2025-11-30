package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.InputSecureField;

/* loaded from: classes9.dex */
public final class UiComponentsHorizontalInputSecureAndButtonBinding implements ViewBinding {
    public final ButtonSimple buttonSimple;
    public final InputSecureField inputSecureField;
    private final LinearLayout rootView;

    private UiComponentsHorizontalInputSecureAndButtonBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, InputSecureField inputSecureField) {
        this.rootView = linearLayout;
        this.buttonSimple = buttonSimple;
        this.inputSecureField = inputSecureField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentsHorizontalInputSecureAndButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentsHorizontalInputSecureAndButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_components_horizontal_input_secure_and_button, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentsHorizontalInputSecureAndButtonBinding bind(View view) {
        int i = R.id.buttonSimple;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.inputSecureField;
            InputSecureField inputSecureField = (InputSecureField) ViewBindings.findChildViewById(view, i);
            if (inputSecureField != null) {
                return new UiComponentsHorizontalInputSecureAndButtonBinding((LinearLayout) view, buttonSimple, inputSecureField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
