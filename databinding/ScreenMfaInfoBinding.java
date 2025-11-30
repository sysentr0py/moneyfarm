package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;

/* loaded from: classes9.dex */
public final class ScreenMfaInfoBinding implements ViewBinding {
    public final ButtonSimple mfaInfoCtaSecondary;
    public final HeaderIconMarkdown mfaInfoHeader;
    private final LinearLayout rootView;

    private ScreenMfaInfoBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, HeaderIconMarkdown headerIconMarkdown) {
        this.rootView = linearLayout;
        this.mfaInfoCtaSecondary = buttonSimple;
        this.mfaInfoHeader = headerIconMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenMfaInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_info, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaInfoBinding bind(View view) {
        int i = R.id.mfaInfoCtaSecondary;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.mfaInfoHeader;
            HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
            if (headerIconMarkdown != null) {
                return new ScreenMfaInfoBinding((LinearLayout) view, buttonSimple, headerIconMarkdown);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
