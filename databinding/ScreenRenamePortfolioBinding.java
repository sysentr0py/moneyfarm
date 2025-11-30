package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.InputTextField;

/* loaded from: classes9.dex */
public final class ScreenRenamePortfolioBinding implements ViewBinding {
    public final ButtonSimple btnContinue;
    public final HeaderSection header;
    public final InputTextField portfolioName;
    private final LinearLayout rootView;

    private ScreenRenamePortfolioBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, HeaderSection headerSection, InputTextField inputTextField) {
        this.rootView = linearLayout;
        this.btnContinue = buttonSimple;
        this.header = headerSection;
        this.portfolioName = inputTextField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenRenamePortfolioBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenRenamePortfolioBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_rename_portfolio, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenRenamePortfolioBinding bind(View view) {
        int i = R.id.btnContinue;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.header;
            HeaderSection headerSection = (HeaderSection) ViewBindings.findChildViewById(view, i);
            if (headerSection != null) {
                i = R.id.portfolioName;
                InputTextField inputTextField = (InputTextField) ViewBindings.findChildViewById(view, i);
                if (inputTextField != null) {
                    return new ScreenRenamePortfolioBinding((LinearLayout) view, buttonSimple, headerSection, inputTextField);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
