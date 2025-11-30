package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.FormItemView;

/* loaded from: classes9.dex */
public final class UiComponentOtpInputGroupBinding implements ViewBinding {
    public final CellFormItemInputText otpInput;
    public final FormItemView passwordFieldWrapper;
    private final View rootView;

    private UiComponentOtpInputGroupBinding(View view, CellFormItemInputText cellFormItemInputText, FormItemView formItemView) {
        this.rootView = view;
        this.otpInput = cellFormItemInputText;
        this.passwordFieldWrapper = formItemView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static UiComponentOtpInputGroupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ui_component_otp_input_group, viewGroup);
        return bind(viewGroup);
    }

    public static UiComponentOtpInputGroupBinding bind(View view) {
        int i = R.id.otp_input;
        CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
        if (cellFormItemInputText != null) {
            i = R.id.password_field_wrapper;
            FormItemView formItemView = (FormItemView) ViewBindings.findChildViewById(view, i);
            if (formItemView != null) {
                return new UiComponentOtpInputGroupBinding(view, cellFormItemInputText, formItemView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
