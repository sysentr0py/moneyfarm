package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.ChevronView;
import com.moneyfarm.ui.TagView;

/* loaded from: classes9.dex */
public final class UiComponentSelectionViewBaseBinding implements ViewBinding {
    public final TagView badge;
    public final ChipGroup badgesGroup;
    public final TextView callToAction;
    public final FrameLayout contentWrapper;
    public final LinearLayout contentWrapperContainer;
    public final ImageView icon;
    private final FrameLayout rootView;
    public final FrameLayout selectionViewBG;
    public final ChevronView state;
    public final LinearLayout uiComponentSelectionViewContainer;

    private UiComponentSelectionViewBaseBinding(FrameLayout frameLayout, TagView tagView, ChipGroup chipGroup, TextView textView, FrameLayout frameLayout2, LinearLayout linearLayout, ImageView imageView, FrameLayout frameLayout3, ChevronView chevronView, LinearLayout linearLayout2) {
        this.rootView = frameLayout;
        this.badge = tagView;
        this.badgesGroup = chipGroup;
        this.callToAction = textView;
        this.contentWrapper = frameLayout2;
        this.contentWrapperContainer = linearLayout;
        this.icon = imageView;
        this.selectionViewBG = frameLayout3;
        this.state = chevronView;
        this.uiComponentSelectionViewContainer = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentSelectionViewBaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSelectionViewBaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_selection_view_base, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSelectionViewBaseBinding bind(View view) {
        int i = R.id.badge;
        TagView tagView = (TagView) ViewBindings.findChildViewById(view, i);
        if (tagView != null) {
            i = R.id.badgesGroup;
            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
            if (chipGroup != null) {
                i = R.id.callToAction;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.contentWrapper;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.contentWrapperContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                FrameLayout frameLayout2 = (FrameLayout) view;
                                i = R.id.state;
                                ChevronView chevronView = (ChevronView) ViewBindings.findChildViewById(view, i);
                                if (chevronView != null) {
                                    i = R.id.ui_component_selection_view_container;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        return new UiComponentSelectionViewBaseBinding(frameLayout2, tagView, chipGroup, textView, frameLayout, linearLayout, imageView, frameLayout2, chevronView, linearLayout2);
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
