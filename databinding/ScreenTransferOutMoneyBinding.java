package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class ScreenTransferOutMoneyBinding implements ViewBinding {
    public final CellFormItemInputAmount amountInputValue;
    public final NotificationView availableAlert;
    public final TextView availableAmount;
    public final HeaderSimple header;
    private final LinearLayout rootView;
    public final ButtonSimple transferButton;

    private ScreenTransferOutMoneyBinding(LinearLayout linearLayout, CellFormItemInputAmount cellFormItemInputAmount, NotificationView notificationView, TextView textView, HeaderSimple headerSimple, ButtonSimple buttonSimple) {
        this.rootView = linearLayout;
        this.amountInputValue = cellFormItemInputAmount;
        this.availableAlert = notificationView;
        this.availableAmount = textView;
        this.header = headerSimple;
        this.transferButton = buttonSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenTransferOutMoneyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenTransferOutMoneyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_transfer_out_money, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenTransferOutMoneyBinding bind(View view) {
        int i = R.id.amountInputValue;
        CellFormItemInputAmount cellFormItemInputAmount = (CellFormItemInputAmount) ViewBindings.findChildViewById(view, i);
        if (cellFormItemInputAmount != null) {
            i = R.id.availableAlert;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
            if (notificationView != null) {
                i = R.id.availableAmount;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.header;
                    HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                    if (headerSimple != null) {
                        i = R.id.transferButton;
                        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                        if (buttonSimple != null) {
                            return new ScreenTransferOutMoneyBinding((LinearLayout) view, cellFormItemInputAmount, notificationView, textView, headerSimple, buttonSimple);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
