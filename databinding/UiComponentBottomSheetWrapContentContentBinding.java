package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentBottomSheetWrapContentContentBinding implements ViewBinding {
    public final LottieAnimationView animatedIcon;
    public final ImageView animatedIconCircle;
    public final LinearLayout buttonsContainer;
    public final FrameLayout customContentContainer;
    public final View dividerAnimatedIconTitle;
    public final View dividerTitleText;
    public final TextView header;
    public final ImageView icon;
    public final MarkdownView markdownView;
    private final NestedScrollView rootView;

    private UiComponentBottomSheetWrapContentContentBinding(NestedScrollView nestedScrollView, LottieAnimationView lottieAnimationView, ImageView imageView, LinearLayout linearLayout, FrameLayout frameLayout, View view, View view2, TextView textView, ImageView imageView2, MarkdownView markdownView) {
        this.rootView = nestedScrollView;
        this.animatedIcon = lottieAnimationView;
        this.animatedIconCircle = imageView;
        this.buttonsContainer = linearLayout;
        this.customContentContainer = frameLayout;
        this.dividerAnimatedIconTitle = view;
        this.dividerTitleText = view2;
        this.header = textView;
        this.icon = imageView2;
        this.markdownView = markdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static UiComponentBottomSheetWrapContentContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentBottomSheetWrapContentContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_bottom_sheet_wrap_content_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentBottomSheetWrapContentContentBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.animatedIcon;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null) {
            i = R.id.animatedIconCircle;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.buttonsContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.customContentContainer;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerAnimatedIconTitle))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.dividerTitleText))) != null) {
                        i = R.id.header;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.icon;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.markdownView;
                                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                                if (markdownView != null) {
                                    return new UiComponentBottomSheetWrapContentContentBinding((NestedScrollView) view, lottieAnimationView, imageView, linearLayout, frameLayout, findChildViewById, findChildViewById2, textView, imageView2, markdownView);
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
