package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.views.RoundedProgressBar;

/* loaded from: classes9.dex */
public final class UiComponentCustomProgressBinding implements ViewBinding {
    public final Guideline guideline;
    public final TextView leftText;
    public final RoundedProgressBar progressView;
    public final LinearLayout rangeHeader;
    public final TextView rightText;
    private final ConstraintLayout rootView;

    private UiComponentCustomProgressBinding(ConstraintLayout constraintLayout, Guideline guideline, TextView textView, RoundedProgressBar roundedProgressBar, LinearLayout linearLayout, TextView textView2) {
        this.rootView = constraintLayout;
        this.guideline = guideline;
        this.leftText = textView;
        this.progressView = roundedProgressBar;
        this.rangeHeader = linearLayout;
        this.rightText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentCustomProgressBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentCustomProgressBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_custom_progress, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentCustomProgressBinding bind(View view) {
        int i = R.id.guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
        if (guideline != null) {
            i = R.id.leftText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.progressView;
                RoundedProgressBar roundedProgressBar = (RoundedProgressBar) ViewBindings.findChildViewById(view, i);
                if (roundedProgressBar != null) {
                    i = R.id.rangeHeader;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.rightText;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new UiComponentCustomProgressBinding((ConstraintLayout) view, guideline, textView, roundedProgressBar, linearLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
