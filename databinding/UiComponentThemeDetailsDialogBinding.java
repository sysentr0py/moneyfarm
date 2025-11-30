package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FadingToolbar;

/* loaded from: classes9.dex */
public final class UiComponentThemeDetailsDialogBinding implements ViewBinding {
    public final View bottomSeparator;
    public final ButtonSimple ctaAddRemoveTheme;
    public final FadingToolbar fadingToolbar;
    public final ViewPager2 pager;
    public final TabLayout pagerIndicator;
    private final ConstraintLayout rootView;
    public final ConstraintLayout storyMainContainer;
    public final TextView textViewIndicatorLabel;

    private UiComponentThemeDetailsDialogBinding(ConstraintLayout constraintLayout, View view, ButtonSimple buttonSimple, FadingToolbar fadingToolbar, ViewPager2 viewPager2, TabLayout tabLayout, ConstraintLayout constraintLayout2, TextView textView) {
        this.rootView = constraintLayout;
        this.bottomSeparator = view;
        this.ctaAddRemoveTheme = buttonSimple;
        this.fadingToolbar = fadingToolbar;
        this.pager = viewPager2;
        this.pagerIndicator = tabLayout;
        this.storyMainContainer = constraintLayout2;
        this.textViewIndicatorLabel = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentThemeDetailsDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentThemeDetailsDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_theme_details_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentThemeDetailsDialogBinding bind(View view) {
        int i = R.id.bottomSeparator;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.ctaAddRemoveTheme;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.fadingToolbar;
                FadingToolbar fadingToolbar = (FadingToolbar) ViewBindings.findChildViewById(view, i);
                if (fadingToolbar != null) {
                    i = R.id.pager;
                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                    if (viewPager2 != null) {
                        i = R.id.pagerIndicator;
                        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                        if (tabLayout != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = R.id.textViewIndicatorLabel;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                return new UiComponentThemeDetailsDialogBinding(constraintLayout, findChildViewById, buttonSimple, fadingToolbar, viewPager2, tabLayout, constraintLayout, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
