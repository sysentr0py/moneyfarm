package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenInviteQrCodeBinding implements ViewBinding {
    public final ButtonSimple qrCodeCloseCTA;
    public final ImageView qrCodeImage;
    public final MarkdownView qrCodeMarkdown;
    public final TextView qrCodeTitle;
    private final LinearLayout rootView;

    private ScreenInviteQrCodeBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ImageView imageView, MarkdownView markdownView, TextView textView) {
        this.rootView = linearLayout;
        this.qrCodeCloseCTA = buttonSimple;
        this.qrCodeImage = imageView;
        this.qrCodeMarkdown = markdownView;
        this.qrCodeTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenInviteQrCodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenInviteQrCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_invite_qr_code, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenInviteQrCodeBinding bind(View view) {
        int i = R.id.qrCodeCloseCTA;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.qrCodeImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.qrCodeMarkdown;
                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                if (markdownView != null) {
                    i = R.id.qrCodeTitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new ScreenInviteQrCodeBinding((LinearLayout) view, buttonSimple, imageView, markdownView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
