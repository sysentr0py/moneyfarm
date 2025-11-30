package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenThematicsSuccessScreenBinding implements ViewBinding {
    public final MarkdownView headerSubtitle;
    public final TextView headerTitle;
    public final ButtonSimple navigate;
    private final ConstraintLayout rootView;
    public final ImageView successIllustration;

    private ScreenThematicsSuccessScreenBinding(ConstraintLayout constraintLayout, MarkdownView markdownView, TextView textView, ButtonSimple buttonSimple, ImageView imageView) {
        this.rootView = constraintLayout;
        this.headerSubtitle = markdownView;
        this.headerTitle = textView;
        this.navigate = buttonSimple;
        this.successIllustration = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsSuccessScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsSuccessScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_success_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsSuccessScreenBinding bind(View view) {
        int i = R.id.headerSubtitle;
        MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
        if (markdownView != null) {
            i = R.id.headerTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.navigate;
                ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                if (buttonSimple != null) {
                    i = R.id.successIllustration;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        return new ScreenThematicsSuccessScreenBinding((ConstraintLayout) view, markdownView, textView, buttonSimple, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
