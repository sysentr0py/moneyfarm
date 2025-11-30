package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.InputTextField;
import com.moneyfarm.ui.SelectionDetailedView;

/* loaded from: classes9.dex */
public final class UiComponentInputPhoneBinding implements ViewBinding {
    public final InputTextField number;
    public final SelectionDetailedView prefix;
    private final LinearLayout rootView;

    private UiComponentInputPhoneBinding(LinearLayout linearLayout, InputTextField inputTextField, SelectionDetailedView selectionDetailedView) {
        this.rootView = linearLayout;
        this.number = inputTextField;
        this.prefix = selectionDetailedView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentInputPhoneBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentInputPhoneBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_input_phone, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentInputPhoneBinding bind(View view) {
        int i = R.id.number;
        InputTextField inputTextField = (InputTextField) ViewBindings.findChildViewById(view, i);
        if (inputTextField != null) {
            i = R.id.prefix;
            SelectionDetailedView selectionDetailedView = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
            if (selectionDetailedView != null) {
                return new UiComponentInputPhoneBinding((LinearLayout) view, inputTextField, selectionDetailedView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
