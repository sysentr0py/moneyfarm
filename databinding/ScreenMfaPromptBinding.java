package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;

/* loaded from: classes9.dex */
public final class ScreenMfaPromptBinding implements ViewBinding {
    public final ButtonSimple mfaPromptCTASkip;
    public final HeaderIconMarkdown mfaPromptHeader;
    public final ScrollView mfaPromptScrollContainer;
    private final LinearLayout rootView;

    private ScreenMfaPromptBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, HeaderIconMarkdown headerIconMarkdown, ScrollView scrollView) {
        this.rootView = linearLayout;
        this.mfaPromptCTASkip = buttonSimple;
        this.mfaPromptHeader = headerIconMarkdown;
        this.mfaPromptScrollContainer = scrollView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenMfaPromptBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaPromptBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_prompt, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaPromptBinding bind(View view) {
        int i = R.id.mfaPromptCTASkip;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.mfaPromptHeader;
            HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
            if (headerIconMarkdown != null) {
                i = R.id.mfaPromptScrollContainer;
                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                if (scrollView != null) {
                    return new ScreenMfaPromptBinding((LinearLayout) view, buttonSimple, headerIconMarkdown, scrollView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
