package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenDashboardBinding implements ViewBinding {
    public final FrameLayout childContent;
    public final ImageView moneyfarmIcon;
    public final BottomNavigationView navigation;
    private final LinearLayout rootView;
    public final LinearLayout toolbarIconWrapper;
    public final ComposeView userPackage;

    private ScreenDashboardBinding(LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, BottomNavigationView bottomNavigationView, LinearLayout linearLayout2, ComposeView composeView) {
        this.rootView = linearLayout;
        this.childContent = frameLayout;
        this.moneyfarmIcon = imageView;
        this.navigation = bottomNavigationView;
        this.toolbarIconWrapper = linearLayout2;
        this.userPackage = composeView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenDashboardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenDashboardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_dashboard, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenDashboardBinding bind(View view) {
        int i = R.id.child_content;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.moneyfarm_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.navigation;
                BottomNavigationView bottomNavigationView = (BottomNavigationView) ViewBindings.findChildViewById(view, i);
                if (bottomNavigationView != null) {
                    i = R.id.toolbarIconWrapper;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.user_package;
                        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                        if (composeView != null) {
                            return new ScreenDashboardBinding((LinearLayout) view, frameLayout, imageView, bottomNavigationView, linearLayout, composeView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
