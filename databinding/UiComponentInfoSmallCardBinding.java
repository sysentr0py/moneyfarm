package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class UiComponentInfoSmallCardBinding implements ViewBinding {
    public final ButtonSimple infoSmallCardButtonCTA;
    public final ImageView infoSmallCardIllustration;
    public final LinkSimple infoSmallCardLinkCTA;
    public final TextView infoSmallCardText;
    public final LinearLayout infoSmallCardTextContents;
    public final TextView infoSmallCardTitle;
    private final CardView rootView;

    private UiComponentInfoSmallCardBinding(CardView cardView, ButtonSimple buttonSimple, ImageView imageView, LinkSimple linkSimple, TextView textView, LinearLayout linearLayout, TextView textView2) {
        this.rootView = cardView;
        this.infoSmallCardButtonCTA = buttonSimple;
        this.infoSmallCardIllustration = imageView;
        this.infoSmallCardLinkCTA = linkSimple;
        this.infoSmallCardText = textView;
        this.infoSmallCardTextContents = linearLayout;
        this.infoSmallCardTitle = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentInfoSmallCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentInfoSmallCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_info_small_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentInfoSmallCardBinding bind(View view) {
        int i = R.id.infoSmallCardButtonCTA;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.infoSmallCardIllustration;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.infoSmallCardLinkCTA;
                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                if (linkSimple != null) {
                    i = R.id.infoSmallCardText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.infoSmallCardTextContents;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.infoSmallCardTitle;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new UiComponentInfoSmallCardBinding((CardView) view, buttonSimple, imageView, linkSimple, textView, linearLayout, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
