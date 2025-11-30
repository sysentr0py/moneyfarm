package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class DsHeroComponentBinding implements ViewBinding {
    public final View heroComponentBottomBorder;
    public final LinearLayoutCompat heroComponentContentsRoot;
    public final ImageView heroComponentImage;
    public final MarkdownView heroComponentMarkdown;
    public final LinearLayoutCompat heroComponentRoot;
    public final LinearLayoutCompat heroComponentTexts;
    public final TextView heroComponentTitle;
    private final LinearLayoutCompat rootView;

    private DsHeroComponentBinding(LinearLayoutCompat linearLayoutCompat, View view, LinearLayoutCompat linearLayoutCompat2, ImageView imageView, MarkdownView markdownView, LinearLayoutCompat linearLayoutCompat3, LinearLayoutCompat linearLayoutCompat4, TextView textView) {
        this.rootView = linearLayoutCompat;
        this.heroComponentBottomBorder = view;
        this.heroComponentContentsRoot = linearLayoutCompat2;
        this.heroComponentImage = imageView;
        this.heroComponentMarkdown = markdownView;
        this.heroComponentRoot = linearLayoutCompat3;
        this.heroComponentTexts = linearLayoutCompat4;
        this.heroComponentTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }

    public static DsHeroComponentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DsHeroComponentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ds_hero_component, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static DsHeroComponentBinding bind(View view) {
        int i = R.id.heroComponentBottomBorder;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            i = R.id.heroComponentContentsRoot;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R.id.heroComponentImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.heroComponentMarkdown;
                    MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                    if (markdownView != null) {
                        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) view;
                        i = R.id.heroComponentTexts;
                        LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                        if (linearLayoutCompat3 != null) {
                            i = R.id.heroComponentTitle;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                return new DsHeroComponentBinding(linearLayoutCompat2, findChildViewById, linearLayoutCompat, imageView, markdownView, linearLayoutCompat2, linearLayoutCompat3, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
