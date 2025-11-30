package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;

/* loaded from: classes9.dex */
public final class ScreenTransferOutMoneyResultBinding implements ViewBinding {
    public final ButtonSimple doneButton;
    public final HeaderIcon header;
    private final LinearLayout rootView;

    private ScreenTransferOutMoneyResultBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, HeaderIcon headerIcon) {
        this.rootView = linearLayout;
        this.doneButton = buttonSimple;
        this.header = headerIcon;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenTransferOutMoneyResultBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenTransferOutMoneyResultBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_transfer_out_money_result, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenTransferOutMoneyResultBinding bind(View view) {
        int i = R.id.doneButton;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.header;
            HeaderIcon headerIcon = (HeaderIcon) ViewBindings.findChildViewById(view, i);
            if (headerIcon != null) {
                return new ScreenTransferOutMoneyResultBinding((LinearLayout) view, buttonSimple, headerIcon);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
