package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentOnboardingContentItemBinding implements ViewBinding {
    public final TextView onboardingItemBullet;
    public final ConstraintLayout onboardingItemContent;
    public final CardView onboardingItemContentCard;
    public final ImageView onboardingItemIcon;
    public final LinearLayout onboardingItemRoot;
    public final TextView onboardingItemSubtitle;
    public final TextView onboardingItemTitle;
    private final LinearLayout rootView;

    private UiComponentOnboardingContentItemBinding(LinearLayout linearLayout, TextView textView, ConstraintLayout constraintLayout, CardView cardView, ImageView imageView, LinearLayout linearLayout2, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.onboardingItemBullet = textView;
        this.onboardingItemContent = constraintLayout;
        this.onboardingItemContentCard = cardView;
        this.onboardingItemIcon = imageView;
        this.onboardingItemRoot = linearLayout2;
        this.onboardingItemSubtitle = textView2;
        this.onboardingItemTitle = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentOnboardingContentItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentOnboardingContentItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_onboarding_content_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentOnboardingContentItemBinding bind(View view) {
        int i = R.id.onboardingItemBullet;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.onboardingItemContent;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.onboardingItemContentCard;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView != null) {
                    i = R.id.onboardingItemIcon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        i = R.id.onboardingItemSubtitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.onboardingItemTitle;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new UiComponentOnboardingContentItemBinding(linearLayout, textView, constraintLayout, cardView, imageView, linearLayout, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
