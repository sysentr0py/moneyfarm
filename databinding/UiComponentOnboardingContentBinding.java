package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.Bubble;

/* loaded from: classes9.dex */
public final class UiComponentOnboardingContentBinding implements ViewBinding {
    public final Bubble onboardingContentBubble;
    public final View onboardingContentBulletConnector;
    public final LinearLayout onboardingContentContainer;
    private final LinearLayout rootView;

    private UiComponentOnboardingContentBinding(LinearLayout linearLayout, Bubble bubble, View view, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.onboardingContentBubble = bubble;
        this.onboardingContentBulletConnector = view;
        this.onboardingContentContainer = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentOnboardingContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentOnboardingContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_onboarding_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentOnboardingContentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.onboardingContentBubble;
        Bubble bubble = (Bubble) ViewBindings.findChildViewById(view, i);
        if (bubble != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.onboardingContentBulletConnector))) != null) {
            i = R.id.onboardingContentContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                return new UiComponentOnboardingContentBinding((LinearLayout) view, bubble, findChildViewById, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
