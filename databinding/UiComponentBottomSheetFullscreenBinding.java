package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentBottomSheetFullscreenBinding implements ViewBinding {
    public final View bottomSheetHandler;
    public final FrameLayout customViewContainer;
    public final NestedScrollView nestedScrollViewRoot;
    private final LinearLayout rootView;
    public final FrameLayout unscrollableRoot;

    private UiComponentBottomSheetFullscreenBinding(LinearLayout linearLayout, View view, FrameLayout frameLayout, NestedScrollView nestedScrollView, FrameLayout frameLayout2) {
        this.rootView = linearLayout;
        this.bottomSheetHandler = view;
        this.customViewContainer = frameLayout;
        this.nestedScrollViewRoot = nestedScrollView;
        this.unscrollableRoot = frameLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentBottomSheetFullscreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentBottomSheetFullscreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_bottom_sheet_fullscreen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentBottomSheetFullscreenBinding bind(View view) {
        int i = R.id.bottomSheetHandler;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.customViewContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.nestedScrollViewRoot;
                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                if (nestedScrollView != null) {
                    i = R.id.unscrollableRoot;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout2 != null) {
                        return new UiComponentBottomSheetFullscreenBinding((LinearLayout) view, findChildViewById, frameLayout, nestedScrollView, frameLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
