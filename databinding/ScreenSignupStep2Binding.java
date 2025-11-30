package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputSecure;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class ScreenSignupStep2Binding implements ViewBinding {
    private final LinearLayout rootView;
    public final ButtonSimple signupStep2CTA;
    public final HeaderSimple signupStep2Header;
    public final InfoBar signupStep2InfoBar;
    public final CellFormItemInputSecure signupStep2Password;
    public final ScreenSignupCredentialsValidationFeedbackBinding signupStep2PasswordLengthValidationFeedback;
    public final ScreenSignupCredentialsValidationFeedbackBinding signupStep2PasswordLettersValidationFeedback;
    public final ScreenSignupCredentialsValidationFeedbackBinding signupStep2PasswordOtherCharsValidationFeedback;
    public final NotificationView signupStep2ReferralCode;
    public final ScrollView signupStep2ScrollContainer;
    public final LinearLayout signupStep2ScrollContent;
    public final CellFormItemSelectionDetailed signupStep2Terms;

    private ScreenSignupStep2Binding(LinearLayout linearLayout, ButtonSimple buttonSimple, HeaderSimple headerSimple, InfoBar infoBar, CellFormItemInputSecure cellFormItemInputSecure, ScreenSignupCredentialsValidationFeedbackBinding screenSignupCredentialsValidationFeedbackBinding, ScreenSignupCredentialsValidationFeedbackBinding screenSignupCredentialsValidationFeedbackBinding2, ScreenSignupCredentialsValidationFeedbackBinding screenSignupCredentialsValidationFeedbackBinding3, NotificationView notificationView, ScrollView scrollView, LinearLayout linearLayout2, CellFormItemSelectionDetailed cellFormItemSelectionDetailed) {
        this.rootView = linearLayout;
        this.signupStep2CTA = buttonSimple;
        this.signupStep2Header = headerSimple;
        this.signupStep2InfoBar = infoBar;
        this.signupStep2Password = cellFormItemInputSecure;
        this.signupStep2PasswordLengthValidationFeedback = screenSignupCredentialsValidationFeedbackBinding;
        this.signupStep2PasswordLettersValidationFeedback = screenSignupCredentialsValidationFeedbackBinding2;
        this.signupStep2PasswordOtherCharsValidationFeedback = screenSignupCredentialsValidationFeedbackBinding3;
        this.signupStep2ReferralCode = notificationView;
        this.signupStep2ScrollContainer = scrollView;
        this.signupStep2ScrollContent = linearLayout2;
        this.signupStep2Terms = cellFormItemSelectionDetailed;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSignupStep2Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSignupStep2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_signup_step2, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSignupStep2Binding bind(View view) {
        View findChildViewById;
        int i = R.id.signupStep2CTA;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.signupStep2Header;
            HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
            if (headerSimple != null) {
                i = R.id.signupStep2InfoBar;
                InfoBar infoBar = (InfoBar) ViewBindings.findChildViewById(view, i);
                if (infoBar != null) {
                    i = R.id.signupStep2Password;
                    CellFormItemInputSecure cellFormItemInputSecure = (CellFormItemInputSecure) ViewBindings.findChildViewById(view, i);
                    if (cellFormItemInputSecure != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.signupStep2PasswordLengthValidationFeedback))) != null) {
                        ScreenSignupCredentialsValidationFeedbackBinding bind = ScreenSignupCredentialsValidationFeedbackBinding.bind(findChildViewById);
                        i = R.id.signupStep2PasswordLettersValidationFeedback;
                        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById2 != null) {
                            ScreenSignupCredentialsValidationFeedbackBinding bind2 = ScreenSignupCredentialsValidationFeedbackBinding.bind(findChildViewById2);
                            i = R.id.signupStep2PasswordOtherCharsValidationFeedback;
                            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById3 != null) {
                                ScreenSignupCredentialsValidationFeedbackBinding bind3 = ScreenSignupCredentialsValidationFeedbackBinding.bind(findChildViewById3);
                                i = R.id.signupStep2ReferralCode;
                                NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                                if (notificationView != null) {
                                    i = R.id.signupStep2ScrollContainer;
                                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                    if (scrollView != null) {
                                        i = R.id.signupStep2ScrollContent;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.signupStep2Terms;
                                            CellFormItemSelectionDetailed cellFormItemSelectionDetailed = (CellFormItemSelectionDetailed) ViewBindings.findChildViewById(view, i);
                                            if (cellFormItemSelectionDetailed != null) {
                                                return new ScreenSignupStep2Binding((LinearLayout) view, buttonSimple, headerSimple, infoBar, cellFormItemInputSecure, bind, bind2, bind3, notificationView, scrollView, linearLayout, cellFormItemSelectionDetailed);
                                            }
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
