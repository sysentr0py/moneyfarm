package com.moneyfarm.designSystem.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class UiComponentNotificationBinding implements ViewBinding {
    public final LinkSimple callToAction;
    public final LinkSimple callToActionBottom;
    public final LottieAnimationView icon;
    public final FrameLayout notificationBG;
    private final FrameLayout rootView;
    public final ImageView stateIcon;
    public final MarkdownView text;
    public final TextView title;
    public final LinearLayout uiComponentNotificationContainer;
    public final LinearLayout uiComponentNotificationContent;

    private UiComponentNotificationBinding(FrameLayout frameLayout, LinkSimple linkSimple, LinkSimple linkSimple2, LottieAnimationView lottieAnimationView, FrameLayout frameLayout2, ImageView imageView, MarkdownView markdownView, TextView textView, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = frameLayout;
        this.callToAction = linkSimple;
        this.callToActionBottom = linkSimple2;
        this.icon = lottieAnimationView;
        this.notificationBG = frameLayout2;
        this.stateIcon = imageView;
        this.text = markdownView;
        this.title = textView;
        this.uiComponentNotificationContainer = linearLayout;
        this.uiComponentNotificationContent = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentNotificationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentNotificationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_notification, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentNotificationBinding bind(View view) {
        int i = R.id.callToAction;
        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
        if (linkSimple != null) {
            i = R.id.callToActionBottom;
            LinkSimple linkSimple2 = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple2 != null) {
                i = R.id.icon;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    i = R.id.stateIcon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.text;
                        MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                        if (markdownView != null) {
                            i = R.id.title;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.ui_component_notification_container;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.ui_component_notification_content;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        return new UiComponentNotificationBinding(frameLayout, linkSimple, linkSimple2, lottieAnimationView, frameLayout, imageView, markdownView, textView, linearLayout, linearLayout2);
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
