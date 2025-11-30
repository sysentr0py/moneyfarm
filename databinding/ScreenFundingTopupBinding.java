package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderSimpleMarkdown;

/* loaded from: classes9.dex */
public final class ScreenFundingTopupBinding implements ViewBinding {
    public final ButtonSimple btnContinue;
    public final HeaderSimpleMarkdown header;
    private final LinearLayout rootView;

    private ScreenFundingTopupBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, HeaderSimpleMarkdown headerSimpleMarkdown) {
        this.rootView = linearLayout;
        this.btnContinue = buttonSimple;
        this.header = headerSimpleMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenFundingTopupBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenFundingTopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_funding_topup, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenFundingTopupBinding bind(View view) {
        int i = R.id.btnContinue;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.header;
            HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
            if (headerSimpleMarkdown != null) {
                return new ScreenFundingTopupBinding((LinearLayout) view, buttonSimple, headerSimpleMarkdown);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
