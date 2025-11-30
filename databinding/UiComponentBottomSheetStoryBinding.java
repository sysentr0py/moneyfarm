package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class UiComponentBottomSheetStoryBinding implements ViewBinding {
    public final ShapeableImageView bottomSheetAsset;
    public final ShapeableImageView bottomSheetBG;
    public final FrameLayout overlayContainer;
    private final ConstraintLayout rootView;
    public final ButtonSimple storyCallToAction;
    public final ButtonSimple storyCallToActionSecondary;
    public final ImageView storyCloseButton;
    public final ConstraintLayout storyMainContainer;
    public final LinearLayout storyStateIndicator;
    public final LinearLayout storyWrapperContainer;
    public final NestedScrollView storyWrapperContainerNestedScrollView;
    public final View touchInterceptor;
    public final LinearLayout viewCtaContainer;

    private UiComponentBottomSheetStoryBinding(ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, ShapeableImageView shapeableImageView2, FrameLayout frameLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, ImageView imageView, ConstraintLayout constraintLayout2, LinearLayout linearLayout, LinearLayout linearLayout2, NestedScrollView nestedScrollView, View view, LinearLayout linearLayout3) {
        this.rootView = constraintLayout;
        this.bottomSheetAsset = shapeableImageView;
        this.bottomSheetBG = shapeableImageView2;
        this.overlayContainer = frameLayout;
        this.storyCallToAction = buttonSimple;
        this.storyCallToActionSecondary = buttonSimple2;
        this.storyCloseButton = imageView;
        this.storyMainContainer = constraintLayout2;
        this.storyStateIndicator = linearLayout;
        this.storyWrapperContainer = linearLayout2;
        this.storyWrapperContainerNestedScrollView = nestedScrollView;
        this.touchInterceptor = view;
        this.viewCtaContainer = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentBottomSheetStoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentBottomSheetStoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_bottom_sheet_story, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentBottomSheetStoryBinding bind(View view) {
        View findChildViewById;
        int i = R.id.bottomSheetAsset;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
        if (shapeableImageView != null) {
            i = R.id.bottomSheetBG;
            ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(view, i);
            if (shapeableImageView2 != null) {
                i = R.id.overlayContainer;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.storyCallToAction;
                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                    if (buttonSimple != null) {
                        i = R.id.storyCallToActionSecondary;
                        ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                        if (buttonSimple2 != null) {
                            i = R.id.storyCloseButton;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.storyMainContainer;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout != null) {
                                    i = R.id.storyStateIndicator;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.storyWrapperContainer;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.storyWrapperContainerNestedScrollView;
                                            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                                            if (nestedScrollView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.touchInterceptor))) != null) {
                                                i = R.id.viewCtaContainer;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null) {
                                                    return new UiComponentBottomSheetStoryBinding((ConstraintLayout) view, shapeableImageView, shapeableImageView2, frameLayout, buttonSimple, buttonSimple2, imageView, constraintLayout, linearLayout, linearLayout2, nestedScrollView, findChildViewById, linearLayout3);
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
