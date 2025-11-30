package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.InputNumericField;

/* loaded from: classes9.dex */
public final class ScreenThematicsAmountStepBinding implements ViewBinding {
    public final NotificationView alert;
    public final TextView amountHint;
    public final TextView amountLabel;
    public final HeaderSimpleMarkdown header;
    public final InputNumericField inputAmount;
    public final ButtonSimple navigate;
    private final ConstraintLayout rootView;

    private ScreenThematicsAmountStepBinding(ConstraintLayout constraintLayout, NotificationView notificationView, TextView textView, TextView textView2, HeaderSimpleMarkdown headerSimpleMarkdown, InputNumericField inputNumericField, ButtonSimple buttonSimple) {
        this.rootView = constraintLayout;
        this.alert = notificationView;
        this.amountHint = textView;
        this.amountLabel = textView2;
        this.header = headerSimpleMarkdown;
        this.inputAmount = inputNumericField;
        this.navigate = buttonSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsAmountStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsAmountStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_amount_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsAmountStepBinding bind(View view) {
        int i = R.id.alert;
        NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
        if (notificationView != null) {
            i = R.id.amountHint;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.amountLabel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.header;
                    HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
                    if (headerSimpleMarkdown != null) {
                        i = R.id.inputAmount;
                        InputNumericField inputNumericField = (InputNumericField) ViewBindings.findChildViewById(view, i);
                        if (inputNumericField != null) {
                            i = R.id.navigate;
                            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                            if (buttonSimple != null) {
                                return new ScreenThematicsAmountStepBinding((ConstraintLayout) view, notificationView, textView, textView2, headerSimpleMarkdown, inputNumericField, buttonSimple);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
