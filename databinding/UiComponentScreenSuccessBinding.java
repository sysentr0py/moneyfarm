package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;

/* loaded from: classes9.dex */
public final class UiComponentScreenSuccessBinding implements ViewBinding {
    public final ButtonSimple button;
    public final LinearLayout contentWrapper;
    public final CardView contentWrapperCard;
    public final LinearLayout contentWrapperNoCard;
    public final HeaderIcon header;
    private final LinearLayout rootView;
    public final ImageView toolbarIcon;

    private UiComponentScreenSuccessBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, LinearLayout linearLayout2, CardView cardView, LinearLayout linearLayout3, HeaderIcon headerIcon, ImageView imageView) {
        this.rootView = linearLayout;
        this.button = buttonSimple;
        this.contentWrapper = linearLayout2;
        this.contentWrapperCard = cardView;
        this.contentWrapperNoCard = linearLayout3;
        this.header = headerIcon;
        this.toolbarIcon = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentScreenSuccessBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentScreenSuccessBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_screen_success, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentScreenSuccessBinding bind(View view) {
        int i = R.id.button;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.contentWrapper;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.contentWrapperCard;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView != null) {
                    i = R.id.contentWrapperNoCard;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.header;
                        HeaderIcon headerIcon = (HeaderIcon) ViewBindings.findChildViewById(view, i);
                        if (headerIcon != null) {
                            i = R.id.toolbarIcon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                return new UiComponentScreenSuccessBinding((LinearLayout) view, buttonSimple, linearLayout, cardView, linearLayout2, headerIcon, imageView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
