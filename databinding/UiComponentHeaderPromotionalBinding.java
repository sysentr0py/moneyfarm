package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentHeaderPromotionalBinding implements ViewBinding {
    public final LottieAnimationView animatedIcon;
    public final View dividerIconTitle;
    public final ImageView icon;
    public final MarkdownView markdown;
    private final LinearLayout rootView;
    public final TextView title;
    public final View titleDivider;
    public final LinearLayout uiComponentHeaderPromotional;

    private UiComponentHeaderPromotionalBinding(LinearLayout linearLayout, LottieAnimationView lottieAnimationView, View view, ImageView imageView, MarkdownView markdownView, TextView textView, View view2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.animatedIcon = lottieAnimationView;
        this.dividerIconTitle = view;
        this.icon = imageView;
        this.markdown = markdownView;
        this.title = textView;
        this.titleDivider = view2;
        this.uiComponentHeaderPromotional = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentHeaderPromotionalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentHeaderPromotionalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_header_promotional, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentHeaderPromotionalBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.animatedIcon;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerIconTitle))) != null) {
            i = R.id.icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.markdown;
                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView != null) {
                    i = R.id.title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.titleDivider))) != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new UiComponentHeaderPromotionalBinding(linearLayout, lottieAnimationView, findChildViewById, imageView, markdownView, textView, findChildViewById2, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
