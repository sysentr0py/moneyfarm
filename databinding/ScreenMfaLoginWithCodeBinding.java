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
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimpleMarkdown;

/* loaded from: classes9.dex */
public final class ScreenMfaLoginWithCodeBinding implements ViewBinding {
    public final TextView mfaFeedback;
    public final CellFormItemInputText mfaField;
    public final HeaderSimpleMarkdown mfaHeader;
    public final MarkdownView mfaHelp;
    public final InfoBar mfaInfoBar;
    public final ScrollView mfaLoginScrollContainer;
    public final LinearLayout mfaLoginScrollContent;
    public final ButtonSimple mfaLoginWithOtherMethod;
    private final LinearLayout rootView;

    private ScreenMfaLoginWithCodeBinding(LinearLayout linearLayout, TextView textView, CellFormItemInputText cellFormItemInputText, HeaderSimpleMarkdown headerSimpleMarkdown, MarkdownView markdownView, InfoBar infoBar, ScrollView scrollView, LinearLayout linearLayout2, ButtonSimple buttonSimple) {
        this.rootView = linearLayout;
        this.mfaFeedback = textView;
        this.mfaField = cellFormItemInputText;
        this.mfaHeader = headerSimpleMarkdown;
        this.mfaHelp = markdownView;
        this.mfaInfoBar = infoBar;
        this.mfaLoginScrollContainer = scrollView;
        this.mfaLoginScrollContent = linearLayout2;
        this.mfaLoginWithOtherMethod = buttonSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenMfaLoginWithCodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaLoginWithCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_login_with_code, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaLoginWithCodeBinding bind(View view) {
        int i = R.id.mfaFeedback;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.mfaField;
            CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
            if (cellFormItemInputText != null) {
                i = R.id.mfaHeader;
                HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
                if (headerSimpleMarkdown != null) {
                    i = R.id.mfaHelp;
                    MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                    if (markdownView != null) {
                        i = R.id.mfaInfoBar;
                        InfoBar infoBar = (InfoBar) ViewBindings.findChildViewById(view, i);
                        if (infoBar != null) {
                            i = R.id.mfaLoginScrollContainer;
                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                            if (scrollView != null) {
                                i = R.id.mfaLoginScrollContent;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.mfaLoginWithOtherMethod;
                                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                    if (buttonSimple != null) {
                                        return new ScreenMfaLoginWithCodeBinding((LinearLayout) view, textView, cellFormItemInputText, headerSimpleMarkdown, markdownView, infoBar, scrollView, linearLayout, buttonSimple);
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
