package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenPagerWrapperFragmentBinding implements ViewBinding {
    public final ButtonSimple btnContinue;
    public final ButtonSimple btnPrev;
    public final LinearLayout btnsContainer;
    public final FrameLayout fragmentContainer;
    public final FrameLayout progressContainer;
    private final LinearLayout rootView;
    public final LinearLayout screenPageWrapperContainer;

    private ScreenPagerWrapperFragmentBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, LinearLayout linearLayout2, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.btnContinue = buttonSimple;
        this.btnPrev = buttonSimple2;
        this.btnsContainer = linearLayout2;
        this.fragmentContainer = frameLayout;
        this.progressContainer = frameLayout2;
        this.screenPageWrapperContainer = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPagerWrapperFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPagerWrapperFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_pager_wrapper_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPagerWrapperFragmentBinding bind(View view) {
        int i = R.id.btnContinue;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.btnPrev;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                i = R.id.btnsContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.fragment_container;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.progressContainer;
                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout2 != null) {
                            LinearLayout linearLayout2 = (LinearLayout) view;
                            return new ScreenPagerWrapperFragmentBinding(linearLayout2, buttonSimple, buttonSimple2, linearLayout, frameLayout, frameLayout2, linearLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
