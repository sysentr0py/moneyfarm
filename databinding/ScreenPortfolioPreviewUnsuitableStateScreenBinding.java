package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewUnsuitableStateScreenBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final ButtonSimple unsuitableStateBackButton;
    public final HeaderIconMarkdown unsuitableStateHeader;

    private ScreenPortfolioPreviewUnsuitableStateScreenBinding(ConstraintLayout constraintLayout, ButtonSimple buttonSimple, HeaderIconMarkdown headerIconMarkdown) {
        this.rootView = constraintLayout;
        this.unsuitableStateBackButton = buttonSimple;
        this.unsuitableStateHeader = headerIconMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewUnsuitableStateScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewUnsuitableStateScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_unsuitable_state_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewUnsuitableStateScreenBinding bind(View view) {
        int i = R.id.unsuitableStateBackButton;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.unsuitableStateHeader;
            HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
            if (headerIconMarkdown != null) {
                return new ScreenPortfolioPreviewUnsuitableStateScreenBinding((ConstraintLayout) view, buttonSimple, headerIconMarkdown);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
