package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenOnboardingDocumentReaderBinding implements ViewBinding {
    public final ButtonSimple btnSave;
    public final WebView html;
    public final ImageView pdf;
    public final ScrollView pdfScroll;
    private final LinearLayout rootView;

    private ScreenOnboardingDocumentReaderBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, WebView webView, ImageView imageView, ScrollView scrollView) {
        this.rootView = linearLayout;
        this.btnSave = buttonSimple;
        this.html = webView;
        this.pdf = imageView;
        this.pdfScroll = scrollView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenOnboardingDocumentReaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenOnboardingDocumentReaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_onboarding_document_reader, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenOnboardingDocumentReaderBinding bind(View view) {
        int i = R.id.btnSave;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.html;
            WebView webView = (WebView) ViewBindings.findChildViewById(view, i);
            if (webView != null) {
                i = R.id.pdf;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.pdfScroll;
                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                    if (scrollView != null) {
                        return new ScreenOnboardingDocumentReaderBinding((LinearLayout) view, buttonSimple, webView, imageView, scrollView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
