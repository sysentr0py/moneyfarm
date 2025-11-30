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
import com.moneyfarm.R;
import com.moneyfarm.ds.components.ChevronView;

/* loaded from: classes9.dex */
public final class UiComponentSelectionViewWithCtaBinding implements ViewBinding {
    public final LinearLayout CTAContainer;
    public final ImageView CTAIcon;
    public final TextView CTAText;
    public final FrameLayout contentWrapper;
    public final ImageView icon;
    private final FrameLayout rootView;
    public final FrameLayout selectionViewBG;
    public final ChevronView state;

    private UiComponentSelectionViewWithCtaBinding(FrameLayout frameLayout, LinearLayout linearLayout, ImageView imageView, TextView textView, FrameLayout frameLayout2, ImageView imageView2, FrameLayout frameLayout3, ChevronView chevronView) {
        this.rootView = frameLayout;
        this.CTAContainer = linearLayout;
        this.CTAIcon = imageView;
        this.CTAText = textView;
        this.contentWrapper = frameLayout2;
        this.icon = imageView2;
        this.selectionViewBG = frameLayout3;
        this.state = chevronView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentSelectionViewWithCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSelectionViewWithCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_selection_view_with_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSelectionViewWithCtaBinding bind(View view) {
        int i = R.id.CTAContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.CTAIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.CTAText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.contentWrapper;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.icon;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            FrameLayout frameLayout2 = (FrameLayout) view;
                            i = R.id.state;
                            ChevronView chevronView = (ChevronView) ViewBindings.findChildViewById(view, i);
                            if (chevronView != null) {
                                return new UiComponentSelectionViewWithCtaBinding(frameLayout2, linearLayout, imageView, textView, frameLayout, imageView2, frameLayout2, chevronView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
