package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.moneyfarm.ui.OnBoardingContent;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class ScreenProductIntroConfirmationBinding implements ViewBinding {
    public final OnBoardingContent productIntroConfirmationApplication;
    public final LinearLayout productIntroConfirmationApplicationError;
    public final LinkSimple productIntroConfirmationApplicationErrorCta;
    public final ImageView productIntroConfirmationApplicationErrorIcon;
    public final TextView productIntroConfirmationApplicationErrorText;
    public final TextView productIntroConfirmationApplicationErrorTitle;
    public final ShimmerLayout productIntroConfirmationApplicationSkeleton;
    public final View productIntroConfirmationApplicationSkeletonBullet1;
    public final View productIntroConfirmationApplicationSkeletonBullet2;
    public final View productIntroConfirmationApplicationSkeletonText1;
    public final View productIntroConfirmationApplicationSkeletonText2;
    public final ButtonSimple productIntroConfirmationCta;
    public final HeaderIconMarkdown productIntroConfirmationHeader;
    public final LinearLayout productIntroContainer;
    private final LinearLayout rootView;

    private ScreenProductIntroConfirmationBinding(LinearLayout linearLayout, OnBoardingContent onBoardingContent, LinearLayout linearLayout2, LinkSimple linkSimple, ImageView imageView, TextView textView, TextView textView2, ShimmerLayout shimmerLayout, View view, View view2, View view3, View view4, ButtonSimple buttonSimple, HeaderIconMarkdown headerIconMarkdown, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.productIntroConfirmationApplication = onBoardingContent;
        this.productIntroConfirmationApplicationError = linearLayout2;
        this.productIntroConfirmationApplicationErrorCta = linkSimple;
        this.productIntroConfirmationApplicationErrorIcon = imageView;
        this.productIntroConfirmationApplicationErrorText = textView;
        this.productIntroConfirmationApplicationErrorTitle = textView2;
        this.productIntroConfirmationApplicationSkeleton = shimmerLayout;
        this.productIntroConfirmationApplicationSkeletonBullet1 = view;
        this.productIntroConfirmationApplicationSkeletonBullet2 = view2;
        this.productIntroConfirmationApplicationSkeletonText1 = view3;
        this.productIntroConfirmationApplicationSkeletonText2 = view4;
        this.productIntroConfirmationCta = buttonSimple;
        this.productIntroConfirmationHeader = headerIconMarkdown;
        this.productIntroContainer = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenProductIntroConfirmationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenProductIntroConfirmationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_product_intro_confirmation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenProductIntroConfirmationBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.product_intro_confirmation_application;
        OnBoardingContent onBoardingContent = (OnBoardingContent) ViewBindings.findChildViewById(view, i);
        if (onBoardingContent != null) {
            i = R.id.product_intro_confirmation_application_error;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.product_intro_confirmation_application_error_cta;
                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                if (linkSimple != null) {
                    i = R.id.product_intro_confirmation_application_error_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.product_intro_confirmation_application_error_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.product_intro_confirmation_application_error_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.product_intro_confirmation_application_skeleton;
                                ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                                if (shimmerLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.product_intro_confirmation_application_skeleton_bullet1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.product_intro_confirmation_application_skeleton_bullet2))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.product_intro_confirmation_application_skeleton_text1))) != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.product_intro_confirmation_application_skeleton_text2))) != null) {
                                    i = R.id.product_intro_confirmation_cta;
                                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                    if (buttonSimple != null) {
                                        i = R.id.product_intro_confirmation_header;
                                        HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
                                        if (headerIconMarkdown != null) {
                                            LinearLayout linearLayout2 = (LinearLayout) view;
                                            return new ScreenProductIntroConfirmationBinding(linearLayout2, onBoardingContent, linearLayout, linkSimple, imageView, textView, textView2, shimmerLayout, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4, buttonSimple, headerIconMarkdown, linearLayout2);
                                        }
                                    }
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
