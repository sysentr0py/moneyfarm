package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.SelectionDetailedViewContentMarkdown;

/* loaded from: classes9.dex */
public final class ScreenOnboardingDocumentUploadBinding implements ViewBinding {
    public final SelectionDetailedViewContentMarkdown description;
    public final HeaderSection header;
    public final ImageView image;
    public final CardView imageWrapper;
    public final ImageView placeholder;
    private final LinearLayout rootView;
    public final View tapOverlay;
    public final RelativeLayout uploadedOverlay;
    public final TextView uploadedOverlayLabel;

    private ScreenOnboardingDocumentUploadBinding(LinearLayout linearLayout, SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown, HeaderSection headerSection, ImageView imageView, CardView cardView, ImageView imageView2, View view, RelativeLayout relativeLayout, TextView textView) {
        this.rootView = linearLayout;
        this.description = selectionDetailedViewContentMarkdown;
        this.header = headerSection;
        this.image = imageView;
        this.imageWrapper = cardView;
        this.placeholder = imageView2;
        this.tapOverlay = view;
        this.uploadedOverlay = relativeLayout;
        this.uploadedOverlayLabel = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenOnboardingDocumentUploadBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenOnboardingDocumentUploadBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_onboarding_document_upload, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenOnboardingDocumentUploadBinding bind(View view) {
        View findChildViewById;
        int i = R.id.description;
        SelectionDetailedViewContentMarkdown selectionDetailedViewContentMarkdown = (SelectionDetailedViewContentMarkdown) ViewBindings.findChildViewById(view, i);
        if (selectionDetailedViewContentMarkdown != null) {
            i = R.id.header;
            HeaderSection headerSection = (HeaderSection) ViewBindings.findChildViewById(view, i);
            if (headerSection != null) {
                i = R.id.image;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.imageWrapper;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                    if (cardView != null) {
                        i = R.id.placeholder;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.tapOverlay))) != null) {
                            i = R.id.uploadedOverlay;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                i = R.id.uploadedOverlayLabel;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    return new ScreenOnboardingDocumentUploadBinding((LinearLayout) view, selectionDetailedViewContentMarkdown, headerSection, imageView, cardView, imageView2, findChildViewById, relativeLayout, textView);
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
