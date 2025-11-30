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
public final class ScreenPinPromptBinding implements ViewBinding {
    public final ButtonSimple pinPromptCTACreate;
    public final ButtonSimple pinPromptCTASkip;
    public final HeaderIconMarkdown pinPromptHeader;
    private final LinearLayout rootView;

    private ScreenPinPromptBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, HeaderIconMarkdown headerIconMarkdown) {
        this.rootView = linearLayout;
        this.pinPromptCTACreate = buttonSimple;
        this.pinPromptCTASkip = buttonSimple2;
        this.pinPromptHeader = headerIconMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPinPromptBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPinPromptBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_pin_prompt, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPinPromptBinding bind(View view) {
        int i = R.id.pinPromptCTACreate;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.pinPromptCTASkip;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                i = R.id.pinPromptHeader;
                HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
                if (headerIconMarkdown != null) {
                    return new ScreenPinPromptBinding((LinearLayout) view, buttonSimple, buttonSimple2, headerIconMarkdown);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
