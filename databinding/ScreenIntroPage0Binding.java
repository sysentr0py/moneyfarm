package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenIntroPage0Binding implements ViewBinding {
    public final ButtonSimple btnSignIn;
    public final ButtonSimple btnSignUp;
    public final LottieAnimationView iconBottom;
    public final LottieAnimationView iconTop;
    public final ImageView introLogo;
    public final ImageView introLogoClaim;
    private final LinearLayout rootView;

    private ScreenIntroPage0Binding(LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, ImageView imageView, ImageView imageView2) {
        this.rootView = linearLayout;
        this.btnSignIn = buttonSimple;
        this.btnSignUp = buttonSimple2;
        this.iconBottom = lottieAnimationView;
        this.iconTop = lottieAnimationView2;
        this.introLogo = imageView;
        this.introLogoClaim = imageView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenIntroPage0Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenIntroPage0Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_intro_page_0, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenIntroPage0Binding bind(View view) {
        int i = R.id.btnSignIn;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.btnSignUp;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                i = R.id.iconBottom;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null) {
                    i = R.id.iconTop;
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                    if (lottieAnimationView2 != null) {
                        i = R.id.introLogo;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.introLogoClaim;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                return new ScreenIntroPage0Binding((LinearLayout) view, buttonSimple, buttonSimple2, lottieAnimationView, lottieAnimationView2, imageView, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
