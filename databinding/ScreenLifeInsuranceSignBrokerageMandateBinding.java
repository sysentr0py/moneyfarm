package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.OTPInputGroup;

/* loaded from: classes9.dex */
public final class ScreenLifeInsuranceSignBrokerageMandateBinding implements ViewBinding {
    public final LinearLayout container;
    public final ButtonSimple cta;
    public final MarkdownView markdown;
    public final NotificationView notification;
    public final OTPInputGroup otpGroup;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;
    public final TextView title;

    private ScreenLifeInsuranceSignBrokerageMandateBinding(NestedScrollView nestedScrollView, LinearLayout linearLayout, ButtonSimple buttonSimple, MarkdownView markdownView, NotificationView notificationView, OTPInputGroup oTPInputGroup, NestedScrollView nestedScrollView2, TextView textView) {
        this.rootView = nestedScrollView;
        this.container = linearLayout;
        this.cta = buttonSimple;
        this.markdown = markdownView;
        this.notification = notificationView;
        this.otpGroup = oTPInputGroup;
        this.scrollView = nestedScrollView2;
        this.title = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsuranceSignBrokerageMandateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsuranceSignBrokerageMandateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_sign_brokerage_mandate, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsuranceSignBrokerageMandateBinding bind(View view) {
        int i = R.id.container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.cta;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.markdown;
                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView != null) {
                    i = R.id.notification;
                    NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                    if (notificationView != null) {
                        i = R.id.otp_group;
                        OTPInputGroup oTPInputGroup = (OTPInputGroup) ViewBindings.findChildViewById(view, i);
                        if (oTPInputGroup != null) {
                            NestedScrollView nestedScrollView = (NestedScrollView) view;
                            i = R.id.title;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                return new ScreenLifeInsuranceSignBrokerageMandateBinding(nestedScrollView, linearLayout, buttonSimple, markdownView, notificationView, oTPInputGroup, nestedScrollView, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
