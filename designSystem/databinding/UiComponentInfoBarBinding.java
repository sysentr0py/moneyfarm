package com.moneyfarm.designSystem.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.designSystem.R;

/* loaded from: classes9.dex */
public final class UiComponentInfoBarBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final View uiComponentInfoBarBorderBottom;
    public final LinearLayout uiComponentInfoBarContainer;
    public final AppCompatImageView uiComponentInfoBarIcon;
    public final LinearLayout uiComponentInfoBarRoot;
    public final TextView uiComponentInfoBarText;

    private UiComponentInfoBarBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, AppCompatImageView appCompatImageView, LinearLayout linearLayout3, TextView textView) {
        this.rootView = linearLayout;
        this.uiComponentInfoBarBorderBottom = view;
        this.uiComponentInfoBarContainer = linearLayout2;
        this.uiComponentInfoBarIcon = appCompatImageView;
        this.uiComponentInfoBarRoot = linearLayout3;
        this.uiComponentInfoBarText = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentInfoBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentInfoBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_info_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentInfoBarBinding bind(View view) {
        int i = R.id.ui_component_info_bar_border_bottom;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.ui_component_info_bar_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.ui_component_info_bar_icon;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView != null) {
                    LinearLayout linearLayout2 = (LinearLayout) view;
                    i = R.id.ui_component_info_bar_text;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new UiComponentInfoBarBinding(linearLayout2, findChildViewById, linearLayout, appCompatImageView, linearLayout2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
