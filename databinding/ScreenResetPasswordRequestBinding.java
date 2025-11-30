package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputText;

/* loaded from: classes9.dex */
public final class ScreenResetPasswordRequestBinding implements ViewBinding {
    public final ButtonSimple button;
    public final CellFormItemInputText email;
    private final LinearLayout rootView;

    private ScreenResetPasswordRequestBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, CellFormItemInputText cellFormItemInputText) {
        this.rootView = linearLayout;
        this.button = buttonSimple;
        this.email = cellFormItemInputText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenResetPasswordRequestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenResetPasswordRequestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_reset_password_request, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenResetPasswordRequestBinding bind(View view) {
        int i = R.id.button;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.email;
            CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
            if (cellFormItemInputText != null) {
                return new ScreenResetPasswordRequestBinding((LinearLayout) view, buttonSimple, cellFormItemInputText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
