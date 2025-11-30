package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentLizardPageHeaderBinding implements ViewBinding {
    public final LottieAnimationView illustration;
    public final MarkdownView markdownView;
    private final View rootView;
    public final TextView title;

    private UiComponentLizardPageHeaderBinding(View view, LottieAnimationView lottieAnimationView, MarkdownView markdownView, TextView textView) {
        this.rootView = view;
        this.illustration = lottieAnimationView;
        this.markdownView = markdownView;
        this.title = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static UiComponentLizardPageHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ui_component_lizard_page_header, viewGroup);
        return bind(viewGroup);
    }

    public static UiComponentLizardPageHeaderBinding bind(View view) {
        int i = R.id.illustration;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null) {
            i = R.id.markdownView;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                i = R.id.title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new UiComponentLizardPageHeaderBinding(view, lottieAnimationView, markdownView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
