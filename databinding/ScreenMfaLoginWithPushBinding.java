package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIconMarkdown;

/* loaded from: classes9.dex */
public final class ScreenMfaLoginWithPushBinding implements ViewBinding {
    public final HeaderIconMarkdown mfaHeader;
    public final LinkSimple mfaHelp;
    public final ScrollView mfaLoginScrollContainer;
    public final LinearLayout mfaLoginScrollContent;
    public final ButtonSimple mfaLoginWithOtherMethod;
    public final NotificationView mfaNotification;
    private final LinearLayout rootView;

    private ScreenMfaLoginWithPushBinding(LinearLayout linearLayout, HeaderIconMarkdown headerIconMarkdown, LinkSimple linkSimple, ScrollView scrollView, LinearLayout linearLayout2, ButtonSimple buttonSimple, NotificationView notificationView) {
        this.rootView = linearLayout;
        this.mfaHeader = headerIconMarkdown;
        this.mfaHelp = linkSimple;
        this.mfaLoginScrollContainer = scrollView;
        this.mfaLoginScrollContent = linearLayout2;
        this.mfaLoginWithOtherMethod = buttonSimple;
        this.mfaNotification = notificationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenMfaLoginWithPushBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaLoginWithPushBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_login_with_push, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaLoginWithPushBinding bind(View view) {
        int i = R.id.mfaHeader;
        HeaderIconMarkdown headerIconMarkdown = (HeaderIconMarkdown) ViewBindings.findChildViewById(view, i);
        if (headerIconMarkdown != null) {
            i = R.id.mfaHelp;
            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple != null) {
                i = R.id.mfaLoginScrollContainer;
                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                if (scrollView != null) {
                    i = R.id.mfaLoginScrollContent;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.mfaLoginWithOtherMethod;
                        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                        if (buttonSimple != null) {
                            i = R.id.mfaNotification;
                            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                            if (notificationView != null) {
                                return new ScreenMfaLoginWithPushBinding((LinearLayout) view, headerIconMarkdown, linkSimple, scrollView, linearLayout, buttonSimple, notificationView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
