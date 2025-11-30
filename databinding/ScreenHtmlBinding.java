package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.views.SimpleProgressBar;

/* loaded from: classes9.dex */
public final class ScreenHtmlBinding implements ViewBinding {
    public final WebView html;
    public final SimpleProgressBar progress;
    private final LinearLayout rootView;

    private ScreenHtmlBinding(LinearLayout linearLayout, WebView webView, SimpleProgressBar simpleProgressBar) {
        this.rootView = linearLayout;
        this.html = webView;
        this.progress = simpleProgressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenHtmlBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenHtmlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_html, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenHtmlBinding bind(View view) {
        int i = R.id.html;
        WebView webView = (WebView) ViewBindings.findChildViewById(view, i);
        if (webView != null) {
            i = R.id.progress;
            SimpleProgressBar simpleProgressBar = (SimpleProgressBar) ViewBindings.findChildViewById(view, i);
            if (simpleProgressBar != null) {
                return new ScreenHtmlBinding((LinearLayout) view, webView, simpleProgressBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
