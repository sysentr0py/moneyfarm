package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.moneyfarm.ui.common.ContentCard;

/* loaded from: classes9.dex */
public final class ScreenActionPanelPaymentOrderDetailBinding implements ViewBinding {
    public final ContentCard card;
    public final ButtonSimple ctaCancel;
    public final ButtonSimple ctaConfirm;
    public final ButtonSimple ctaGotoDashboard;
    public final TextView footer;
    public final HeaderIconMarkdown header;
    private final LinearLayout rootView;

    private ScreenActionPanelPaymentOrderDetailBinding(LinearLayout linearLayout, ContentCard contentCard, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, ButtonSimple buttonSimple3, TextView textView, HeaderIconMarkdown headerIconMarkdown) {
        this.rootView = linearLayout;
        this.card = contentCard;
        this.ctaCancel = buttonSimple;
        this.ctaConfirm = buttonSimple2;
        this.ctaGotoDashboard = buttonSimple3;
        this.footer = textView;
        this.header = headerIconMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenActionPanelPaymentOrderDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenActionPanelPaymentOrderDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_action_panel_payment_order_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenActionPanelPaymentOrderDetailBinding bind(View view) {
        int i = R.id.card;
        ContentCard contentCard = (ContentCard) ViewBindings.findChildViewById(view, i);
        if (contentCard != null) {
            i = R.id.ctaCancel;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.ctaConfirm;
                ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                if (buttonSimple2 != null) {
                    i = R.id.ctaGotoDashboard;
                    ButtonSimple buttonSimple3 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                    if (buttonSimple3 != null) {
                        i = R.id.footer;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.header;
                            HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
                            if (headerIconMarkdown != null) {
                                return new ScreenActionPanelPaymentOrderDetailBinding((LinearLayout) view, contentCard, buttonSimple, buttonSimple2, buttonSimple3, textView, headerIconMarkdown);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
