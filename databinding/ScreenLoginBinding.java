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
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputSecure;
import com.moneyfarm.ui.CellFormItemInputText;

/* loaded from: classes9.dex */
public final class ScreenLoginBinding implements ViewBinding {
    public final ButtonSimple button;
    public final CellFormItemInputText emailField;
    public final ScrollView loginScrollContainer;
    public final LinearLayout loginScrollContent;
    public final CellFormItemInputSecure passwordField;
    public final LinkSimple passwordHelp;
    public final UiComponentProfileInfobarBinding ppInfoBar;
    private final LinearLayout rootView;
    public final TextView signUp;

    private ScreenLoginBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, CellFormItemInputText cellFormItemInputText, ScrollView scrollView, LinearLayout linearLayout2, CellFormItemInputSecure cellFormItemInputSecure, LinkSimple linkSimple, UiComponentProfileInfobarBinding uiComponentProfileInfobarBinding, TextView textView) {
        this.rootView = linearLayout;
        this.button = buttonSimple;
        this.emailField = cellFormItemInputText;
        this.loginScrollContainer = scrollView;
        this.loginScrollContent = linearLayout2;
        this.passwordField = cellFormItemInputSecure;
        this.passwordHelp = linkSimple;
        this.ppInfoBar = uiComponentProfileInfobarBinding;
        this.signUp = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenLoginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_login, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLoginBinding bind(View view) {
        View findChildViewById;
        int i = R.id.button;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.emailField;
            CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
            if (cellFormItemInputText != null) {
                i = R.id.loginScrollContainer;
                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                if (scrollView != null) {
                    i = R.id.loginScrollContent;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.passwordField;
                        CellFormItemInputSecure cellFormItemInputSecure = (CellFormItemInputSecure) ViewBindings.findChildViewById(view, i);
                        if (cellFormItemInputSecure != null) {
                            i = R.id.passwordHelp;
                            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                            if (linkSimple != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.pp_info_bar))) != null) {
                                UiComponentProfileInfobarBinding bind = UiComponentProfileInfobarBinding.bind(findChildViewById);
                                i = R.id.signUp;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    return new ScreenLoginBinding((LinearLayout) view, buttonSimple, cellFormItemInputText, scrollView, linearLayout, cellFormItemInputSecure, linkSimple, bind, textView);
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
