package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderSimpleMarkdown;

/* loaded from: classes9.dex */
public final class ScreenThematicsConfirmStepBinding implements ViewBinding {
    public final HeaderSimpleMarkdown header;
    public final ButtonSimple navigate;
    private final ConstraintLayout rootView;

    private ScreenThematicsConfirmStepBinding(ConstraintLayout constraintLayout, HeaderSimpleMarkdown headerSimpleMarkdown, ButtonSimple buttonSimple) {
        this.rootView = constraintLayout;
        this.header = headerSimpleMarkdown;
        this.navigate = buttonSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsConfirmStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsConfirmStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_confirm_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsConfirmStepBinding bind(View view) {
        int i = R.id.header;
        HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
        if (headerSimpleMarkdown != null) {
            i = R.id.navigate;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                return new ScreenThematicsConfirmStepBinding((ConstraintLayout) view, headerSimpleMarkdown, buttonSimple);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
