package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class EntryInvestmentsInAppCuratedContentBinding implements ViewBinding {
    public final ButtonSimple inAppCtaPrimary;
    public final ButtonSimple inAppCtaSecondary;
    public final ImageView inAppImage;
    public final ConstraintLayout inAppImageWrapper;
    public final TextView inAppText;
    public final TextView inAppTitle;
    private final LinearLayout rootView;

    private EntryInvestmentsInAppCuratedContentBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.inAppCtaPrimary = buttonSimple;
        this.inAppCtaSecondary = buttonSimple2;
        this.inAppImage = imageView;
        this.inAppImageWrapper = constraintLayout;
        this.inAppText = textView;
        this.inAppTitle = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsInAppCuratedContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsInAppCuratedContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_in_app_curated_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsInAppCuratedContentBinding bind(View view) {
        int i = R.id.inAppCtaPrimary;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.inAppCtaSecondary;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                i = R.id.inAppImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.inAppImageWrapper;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.inAppText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.inAppTitle;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new EntryInvestmentsInAppCuratedContentBinding((LinearLayout) view, buttonSimple, buttonSimple2, imageView, constraintLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
