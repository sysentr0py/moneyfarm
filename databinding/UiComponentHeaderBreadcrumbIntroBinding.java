package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentHeaderBreadcrumbIntroBinding implements ViewBinding {
    public final View captionDivider;
    public final View dividerIconTitle;
    public final LottieAnimationView icon;
    public final MarkdownView markdown;
    private final LinearLayout rootView;
    public final TextView stepCounter;
    public final TextView subtitle;
    public final TextView title;
    public final View titleDivider;
    public final LinearLayout uiComponentHeaderBreadcrumbIntro;
    public final LinearLayout uiHeaderBreadcrumbIntro;

    private UiComponentHeaderBreadcrumbIntroBinding(LinearLayout linearLayout, View view, View view2, LottieAnimationView lottieAnimationView, MarkdownView markdownView, TextView textView, TextView textView2, TextView textView3, View view3, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.captionDivider = view;
        this.dividerIconTitle = view2;
        this.icon = lottieAnimationView;
        this.markdown = markdownView;
        this.stepCounter = textView;
        this.subtitle = textView2;
        this.title = textView3;
        this.titleDivider = view3;
        this.uiComponentHeaderBreadcrumbIntro = linearLayout2;
        this.uiHeaderBreadcrumbIntro = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentHeaderBreadcrumbIntroBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentHeaderBreadcrumbIntroBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_header_breadcrumb_intro, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentHeaderBreadcrumbIntroBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.captionDivider;
        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerIconTitle))) != null) {
            i = R.id.icon;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
            if (lottieAnimationView != null) {
                i = R.id.markdown;
                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView != null) {
                    i = R.id.stepCounter;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.subtitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.titleDivider))) != null) {
                                LinearLayout linearLayout = (LinearLayout) view;
                                i = R.id.ui_header_breadcrumb_intro;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null) {
                                    return new UiComponentHeaderBreadcrumbIntroBinding(linearLayout, findChildViewById3, findChildViewById, lottieAnimationView, markdownView, textView, textView2, textView3, findChildViewById2, linearLayout, linearLayout2);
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
