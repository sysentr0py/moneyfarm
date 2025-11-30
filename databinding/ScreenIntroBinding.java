package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.SelectionIconView;

/* loaded from: classes9.dex */
public final class ScreenIntroBinding implements ViewBinding {
    public final ButtonSimple btnInvest;
    public final CardView btnNext;
    public final SelectionIconView btnPlatform;
    public final ViewPager2 pager;
    public final TabLayout pagerIndicator;
    private final LinearLayout rootView;

    private ScreenIntroBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, CardView cardView, SelectionIconView selectionIconView, ViewPager2 viewPager2, TabLayout tabLayout) {
        this.rootView = linearLayout;
        this.btnInvest = buttonSimple;
        this.btnNext = cardView;
        this.btnPlatform = selectionIconView;
        this.pager = viewPager2;
        this.pagerIndicator = tabLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenIntroBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenIntroBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_intro, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenIntroBinding bind(View view) {
        int i = R.id.btnInvest;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.btnNext;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.btnPlatform;
                SelectionIconView selectionIconView = (SelectionIconView) ViewBindings.findChildViewById(view, i);
                if (selectionIconView != null) {
                    i = R.id.pager;
                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                    if (viewPager2 != null) {
                        i = R.id.pagerIndicator;
                        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                        if (tabLayout != null) {
                            return new ScreenIntroBinding((LinearLayout) view, buttonSimple, cardView, selectionIconView, viewPager2, tabLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
