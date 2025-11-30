package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenIntroPage1Binding implements ViewBinding {
    public final LottieAnimationView icon;
    public final ViewPager2 innerPager;
    private final RelativeLayout rootView;

    private ScreenIntroPage1Binding(RelativeLayout relativeLayout, LottieAnimationView lottieAnimationView, ViewPager2 viewPager2) {
        this.rootView = relativeLayout;
        this.icon = lottieAnimationView;
        this.innerPager = viewPager2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ScreenIntroPage1Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenIntroPage1Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_intro_page_1, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenIntroPage1Binding bind(View view) {
        int i = R.id.icon;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null) {
            i = R.id.innerPager;
            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
            if (viewPager2 != null) {
                return new ScreenIntroPage1Binding((RelativeLayout) view, lottieAnimationView, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
