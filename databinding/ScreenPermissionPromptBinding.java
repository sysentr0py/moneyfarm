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
public final class ScreenPermissionPromptBinding implements ViewBinding {
    public final ButtonSimple promptCTAContinue;
    public final ButtonSimple promptCTASkip;
    public final HeaderIconMarkdown promptHeader;
    private final LinearLayout rootView;

    private ScreenPermissionPromptBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, HeaderIconMarkdown headerIconMarkdown) {
        this.rootView = linearLayout;
        this.promptCTAContinue = buttonSimple;
        this.promptCTASkip = buttonSimple2;
        this.promptHeader = headerIconMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPermissionPromptBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPermissionPromptBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_permission_prompt, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPermissionPromptBinding bind(View view) {
        int i = R.id.promptCTAContinue;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.promptCTASkip;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                i = R.id.promptHeader;
                HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
                if (headerIconMarkdown != null) {
                    return new ScreenPermissionPromptBinding((LinearLayout) view, buttonSimple, buttonSimple2, headerIconMarkdown);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
