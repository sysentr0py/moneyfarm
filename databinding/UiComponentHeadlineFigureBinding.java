package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;

/* loaded from: classes9.dex */
public final class UiComponentHeadlineFigureBinding implements ViewBinding {
    public final TextView headlineFigureLabel;
    public final ImageView headlineFigureLegend;
    public final ImageView headlineFigureUnderline;
    public final BlurTextView headlineFigureValue;
    private final ConstraintLayout rootView;

    private UiComponentHeadlineFigureBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, ImageView imageView2, BlurTextView blurTextView) {
        this.rootView = constraintLayout;
        this.headlineFigureLabel = textView;
        this.headlineFigureLegend = imageView;
        this.headlineFigureUnderline = imageView2;
        this.headlineFigureValue = blurTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentHeadlineFigureBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentHeadlineFigureBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_headline_figure, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentHeadlineFigureBinding bind(View view) {
        int i = R.id.headlineFigureLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.headlineFigureLegend;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.headlineFigureUnderline;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.headlineFigureValue;
                    BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
                    if (blurTextView != null) {
                        return new UiComponentHeadlineFigureBinding((ConstraintLayout) view, textView, imageView, imageView2, blurTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
