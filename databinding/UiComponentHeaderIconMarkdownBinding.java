package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentHeaderIconMarkdownBinding implements ViewBinding {
    public final View dividerIconTitle;
    public final LottieAnimationView icon;
    private final LinearLayout rootView;
    public final LinearLayout uiComponentHeaderIcon;

    private UiComponentHeaderIconMarkdownBinding(LinearLayout linearLayout, View view, LottieAnimationView lottieAnimationView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.dividerIconTitle = view;
        this.icon = lottieAnimationView;
        this.uiComponentHeaderIcon = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentHeaderIconMarkdownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentHeaderIconMarkdownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_header_icon_markdown, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentHeaderIconMarkdownBinding bind(View view) {
        int i = R.id.dividerIconTitle;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.icon;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
            if (lottieAnimationView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new UiComponentHeaderIconMarkdownBinding(linearLayout, findChildViewById, lottieAnimationView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
