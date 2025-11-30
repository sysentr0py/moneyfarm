package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderSimpleMarkdown;

/* loaded from: classes9.dex */
public final class ScreenMfaPhoneNumberBinding implements ViewBinding {
    public final HeaderSimpleMarkdown mfaHeader;
    public final InfoBar mfaInfoBar;
    public final MarkdownView mfaNotification;
    public final FrameLayout mfaPhoneNumberContainer;
    public final ScrollView mfaPhoneNumberScrollContainer;
    public final LinearLayout mfaPhoneNumberScrollContent;
    public final ButtonSimple mfaPhoneNumberSkip;
    private final LinearLayout rootView;

    private ScreenMfaPhoneNumberBinding(LinearLayout linearLayout, HeaderSimpleMarkdown headerSimpleMarkdown, InfoBar infoBar, MarkdownView markdownView, FrameLayout frameLayout, ScrollView scrollView, LinearLayout linearLayout2, ButtonSimple buttonSimple) {
        this.rootView = linearLayout;
        this.mfaHeader = headerSimpleMarkdown;
        this.mfaInfoBar = infoBar;
        this.mfaNotification = markdownView;
        this.mfaPhoneNumberContainer = frameLayout;
        this.mfaPhoneNumberScrollContainer = scrollView;
        this.mfaPhoneNumberScrollContent = linearLayout2;
        this.mfaPhoneNumberSkip = buttonSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenMfaPhoneNumberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaPhoneNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_phone_number, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaPhoneNumberBinding bind(View view) {
        int i = R.id.mfaHeader;
        HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
        if (headerSimpleMarkdown != null) {
            i = R.id.mfaInfoBar;
            InfoBar infoBar = (InfoBar) ViewBindings.findChildViewById(view, i);
            if (infoBar != null) {
                i = R.id.mfaNotification;
                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView != null) {
                    i = R.id.mfaPhoneNumberContainer;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.mfaPhoneNumberScrollContainer;
                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                        if (scrollView != null) {
                            i = R.id.mfaPhoneNumberScrollContent;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.mfaPhoneNumberSkip;
                                ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                if (buttonSimple != null) {
                                    return new ScreenMfaPhoneNumberBinding((LinearLayout) view, headerSimpleMarkdown, infoBar, markdownView, frameLayout, scrollView, linearLayout, buttonSimple);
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
