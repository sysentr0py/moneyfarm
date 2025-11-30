package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textfield.TextInputEditText;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class UiFeeedbackBottomsheetBinding implements ViewBinding {
    public final LinearLayout feedbackAttachment;
    public final TextInputEditText feedbackBody;
    public final AppCompatImageView feedbackScreenshot;
    public final ButtonSimple feedbackSubmit;
    public final TextView feedbackTitle;
    private final LinearLayout rootView;

    private UiFeeedbackBottomsheetBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextInputEditText textInputEditText, AppCompatImageView appCompatImageView, ButtonSimple buttonSimple, TextView textView) {
        this.rootView = linearLayout;
        this.feedbackAttachment = linearLayout2;
        this.feedbackBody = textInputEditText;
        this.feedbackScreenshot = appCompatImageView;
        this.feedbackSubmit = buttonSimple;
        this.feedbackTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiFeeedbackBottomsheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiFeeedbackBottomsheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_feeedback_bottomsheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiFeeedbackBottomsheetBinding bind(View view) {
        int i = R.id.feedback_attachment;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.feedback_body;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i);
            if (textInputEditText != null) {
                i = R.id.feedback_screenshot;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView != null) {
                    i = R.id.feedback_submit;
                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                    if (buttonSimple != null) {
                        i = R.id.feedback_title;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new UiFeeedbackBottomsheetBinding((LinearLayout) view, linearLayout, textInputEditText, appCompatImageView, buttonSimple, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
