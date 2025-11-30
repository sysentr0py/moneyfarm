package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.SelectionIconView;

/* loaded from: classes9.dex */
public final class ScreenSignupBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final FragmentContainerView signupNavHostFragment;
    public final SelectionIconView signupToolbarPlatform;

    private ScreenSignupBinding(LinearLayout linearLayout, FragmentContainerView fragmentContainerView, SelectionIconView selectionIconView) {
        this.rootView = linearLayout;
        this.signupNavHostFragment = fragmentContainerView;
        this.signupToolbarPlatform = selectionIconView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSignupBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSignupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_signup, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSignupBinding bind(View view) {
        int i = R.id.signupNavHostFragment;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(view, i);
        if (fragmentContainerView != null) {
            i = R.id.signupToolbarPlatform;
            SelectionIconView selectionIconView = (SelectionIconView) ViewBindings.findChildViewById(view, i);
            if (selectionIconView != null) {
                return new ScreenSignupBinding((LinearLayout) view, fragmentContainerView, selectionIconView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
