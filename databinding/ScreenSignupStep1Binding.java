package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class ScreenSignupStep1Binding implements ViewBinding {
    private final LinearLayout rootView;
    public final ButtonSimple signupStep1CTA;
    public final CellFormItemInputText signupStep1Email;
    public final CellFormItemInputText signupStep1FirstName;
    public final HeaderSimple signupStep1Header;
    public final InfoBar signupStep1InfoBar;
    public final TextView signupStep1Login;
    public final NotificationView signupStep1ReferralCode;
    public final ScrollView signupStep1ScrollContainer;
    public final LinearLayout signupStep1ScrollContent;

    private ScreenSignupStep1Binding(LinearLayout linearLayout, ButtonSimple buttonSimple, CellFormItemInputText cellFormItemInputText, CellFormItemInputText cellFormItemInputText2, HeaderSimple headerSimple, InfoBar infoBar, TextView textView, NotificationView notificationView, ScrollView scrollView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.signupStep1CTA = buttonSimple;
        this.signupStep1Email = cellFormItemInputText;
        this.signupStep1FirstName = cellFormItemInputText2;
        this.signupStep1Header = headerSimple;
        this.signupStep1InfoBar = infoBar;
        this.signupStep1Login = textView;
        this.signupStep1ReferralCode = notificationView;
        this.signupStep1ScrollContainer = scrollView;
        this.signupStep1ScrollContent = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSignupStep1Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSignupStep1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_signup_step1, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSignupStep1Binding bind(View view) {
        int i = R.id.signupStep1CTA;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.signupStep1Email;
            CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
            if (cellFormItemInputText != null) {
                i = R.id.signupStep1FirstName;
                CellFormItemInputText cellFormItemInputText2 = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
                if (cellFormItemInputText2 != null) {
                    i = R.id.signupStep1Header;
                    HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                    if (headerSimple != null) {
                        i = R.id.signupStep1InfoBar;
                        InfoBar infoBar = (InfoBar) ViewBindings.findChildViewById(view, i);
                        if (infoBar != null) {
                            i = R.id.signupStep1Login;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.signupStep1ReferralCode;
                                NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                                if (notificationView != null) {
                                    i = R.id.signupStep1ScrollContainer;
                                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                    if (scrollView != null) {
                                        i = R.id.signupStep1ScrollContent;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            return new ScreenSignupStep1Binding((LinearLayout) view, buttonSimple, cellFormItemInputText, cellFormItemInputText2, headerSimple, infoBar, textView, notificationView, scrollView, linearLayout);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
