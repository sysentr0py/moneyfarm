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
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputSecure;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.SelectionIconView;

/* loaded from: classes9.dex */
public final class ScreenSignupCredentialsBinding implements ViewBinding {
    public final SelectionIconView btnPlatform;
    public final ButtonSimple button;
    public final CellFormItemInputText email;
    public final TextView login;
    public final CellFormItemInputSecure password;
    public final ScreenSignupCredentialsValidationFeedbackBinding passwordLengthValidationFeedback;
    public final ScreenSignupCredentialsValidationFeedbackBinding passwordLettersValidationFeedback;
    public final ScreenSignupCredentialsValidationFeedbackBinding passwordOtherCharsValidationFeedback;
    private final LinearLayout rootView;
    public final ScrollView signUpPlatformScrollContainer;
    public final LinearLayout signUpPlatformScrollContent;
    public final CellFormItemSelectionDetailed terms;
    public final NotificationView viewReferralCode;

    private ScreenSignupCredentialsBinding(LinearLayout linearLayout, SelectionIconView selectionIconView, ButtonSimple buttonSimple, CellFormItemInputText cellFormItemInputText, TextView textView, CellFormItemInputSecure cellFormItemInputSecure, ScreenSignupCredentialsValidationFeedbackBinding screenSignupCredentialsValidationFeedbackBinding, ScreenSignupCredentialsValidationFeedbackBinding screenSignupCredentialsValidationFeedbackBinding2, ScreenSignupCredentialsValidationFeedbackBinding screenSignupCredentialsValidationFeedbackBinding3, ScrollView scrollView, LinearLayout linearLayout2, CellFormItemSelectionDetailed cellFormItemSelectionDetailed, NotificationView notificationView) {
        this.rootView = linearLayout;
        this.btnPlatform = selectionIconView;
        this.button = buttonSimple;
        this.email = cellFormItemInputText;
        this.login = textView;
        this.password = cellFormItemInputSecure;
        this.passwordLengthValidationFeedback = screenSignupCredentialsValidationFeedbackBinding;
        this.passwordLettersValidationFeedback = screenSignupCredentialsValidationFeedbackBinding2;
        this.passwordOtherCharsValidationFeedback = screenSignupCredentialsValidationFeedbackBinding3;
        this.signUpPlatformScrollContainer = scrollView;
        this.signUpPlatformScrollContent = linearLayout2;
        this.terms = cellFormItemSelectionDetailed;
        this.viewReferralCode = notificationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSignupCredentialsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSignupCredentialsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_signup_credentials, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSignupCredentialsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.btnPlatform;
        SelectionIconView selectionIconView = (SelectionIconView) ViewBindings.findChildViewById(view, i);
        if (selectionIconView != null) {
            i = R.id.button;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.email;
                CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
                if (cellFormItemInputText != null) {
                    i = R.id.login;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.password;
                        CellFormItemInputSecure cellFormItemInputSecure = (CellFormItemInputSecure) ViewBindings.findChildViewById(view, i);
                        if (cellFormItemInputSecure != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.passwordLengthValidationFeedback))) != null) {
                            ScreenSignupCredentialsValidationFeedbackBinding bind = ScreenSignupCredentialsValidationFeedbackBinding.bind(findChildViewById);
                            i = R.id.passwordLettersValidationFeedback;
                            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById2 != null) {
                                ScreenSignupCredentialsValidationFeedbackBinding bind2 = ScreenSignupCredentialsValidationFeedbackBinding.bind(findChildViewById2);
                                i = R.id.passwordOtherCharsValidationFeedback;
                                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById3 != null) {
                                    ScreenSignupCredentialsValidationFeedbackBinding bind3 = ScreenSignupCredentialsValidationFeedbackBinding.bind(findChildViewById3);
                                    i = R.id.signUpPlatformScrollContainer;
                                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                    if (scrollView != null) {
                                        i = R.id.signUpPlatformScrollContent;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.terms;
                                            CellFormItemSelectionDetailed cellFormItemSelectionDetailed = (CellFormItemSelectionDetailed) ViewBindings.findChildViewById(view, i);
                                            if (cellFormItemSelectionDetailed != null) {
                                                i = R.id.viewReferralCode;
                                                NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                                                if (notificationView != null) {
                                                    return new ScreenSignupCredentialsBinding((LinearLayout) view, selectionIconView, buttonSimple, cellFormItemInputText, textView, cellFormItemInputSecure, bind, bind2, bind3, scrollView, linearLayout, cellFormItemSelectionDetailed, notificationView);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
