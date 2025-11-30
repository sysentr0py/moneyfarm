package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.InputTextField;

/* loaded from: classes9.dex */
public final class UiComponentsHorizontalInputTextAndButtonBinding implements ViewBinding {
    public final ButtonSimple buttonSimple;
    public final InputTextField inputTextField;
    private final LinearLayout rootView;

    private UiComponentsHorizontalInputTextAndButtonBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, InputTextField inputTextField) {
        this.rootView = linearLayout;
        this.buttonSimple = buttonSimple;
        this.inputTextField = inputTextField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentsHorizontalInputTextAndButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentsHorizontalInputTextAndButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_components_horizontal_input_text_and_button, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentsHorizontalInputTextAndButtonBinding bind(View view) {
        int i = R.id.buttonSimple;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.inputTextField;
            InputTextField inputTextField = (InputTextField) ViewBindings.findChildViewById(view, i);
            if (inputTextField != null) {
                return new UiComponentsHorizontalInputTextAndButtonBinding((LinearLayout) view, buttonSimple, inputTextField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
