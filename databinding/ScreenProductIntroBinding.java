package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.StickyCTAs;

/* loaded from: classes9.dex */
public final class ScreenProductIntroBinding implements ViewBinding {
    public final TextView headingEsgTitle;
    public final LinearLayout headingEsgWrapper;
    public final ImageView headingPicture;
    public final MarkdownView headingText;
    public final TextView headingTitle;
    public final LinearLayout productHeading;
    public final LinearLayout productInfoContainer;
    public final LinearLayout productIntroContainer;
    public final InfoBar productIntroInfoBar;
    public final NotificationView productIntroNotification;
    public final NestedScrollView productIntroScrollContainer;
    private final LinearLayout rootView;
    public final StickyCTAs stickyCTAs;

    private ScreenProductIntroBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ImageView imageView, MarkdownView markdownView, TextView textView2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, InfoBar infoBar, NotificationView notificationView, NestedScrollView nestedScrollView, StickyCTAs stickyCTAs) {
        this.rootView = linearLayout;
        this.headingEsgTitle = textView;
        this.headingEsgWrapper = linearLayout2;
        this.headingPicture = imageView;
        this.headingText = markdownView;
        this.headingTitle = textView2;
        this.productHeading = linearLayout3;
        this.productInfoContainer = linearLayout4;
        this.productIntroContainer = linearLayout5;
        this.productIntroInfoBar = infoBar;
        this.productIntroNotification = notificationView;
        this.productIntroScrollContainer = nestedScrollView;
        this.stickyCTAs = stickyCTAs;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenProductIntroBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenProductIntroBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_product_intro, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenProductIntroBinding bind(View view) {
        int i = R.id.headingEsgTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.headingEsgWrapper;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.headingPicture;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.headingText;
                    MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                    if (markdownView != null) {
                        i = R.id.headingTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.productHeading;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.productInfoContainer;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout3 != null) {
                                    LinearLayout linearLayout4 = (LinearLayout) view;
                                    i = R.id.productIntroInfoBar;
                                    InfoBar infoBar = (InfoBar) ViewBindings.findChildViewById(view, i);
                                    if (infoBar != null) {
                                        i = R.id.productIntroNotification;
                                        NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                                        if (notificationView != null) {
                                            i = R.id.productIntroScrollContainer;
                                            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                            if (nestedScrollView != null) {
                                                i = R.id.stickyCTAs;
                                                StickyCTAs stickyCTAs = (StickyCTAs) ViewBindings.findChildViewById(view, i);
                                                if (stickyCTAs != null) {
                                                    return new ScreenProductIntroBinding(linearLayout4, textView, linearLayout, imageView, markdownView, textView2, linearLayout2, linearLayout3, linearLayout4, infoBar, notificationView, nestedScrollView, stickyCTAs);
                                                }
                                            }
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
