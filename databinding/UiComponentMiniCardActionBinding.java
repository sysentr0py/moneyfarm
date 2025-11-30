package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.TagView;

/* loaded from: classes9.dex */
public final class UiComponentMiniCardActionBinding implements ViewBinding {
    public final TagView miniCardActionBadge;
    public final ButtonSimple miniCardActionCta;
    public final ImageView miniCardActionImage;
    public final TextView miniCardActionTitle;
    private final CardView rootView;

    private UiComponentMiniCardActionBinding(CardView cardView, TagView tagView, ButtonSimple buttonSimple, ImageView imageView, TextView textView) {
        this.rootView = cardView;
        this.miniCardActionBadge = tagView;
        this.miniCardActionCta = buttonSimple;
        this.miniCardActionImage = imageView;
        this.miniCardActionTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentMiniCardActionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMiniCardActionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_mini_card_action, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMiniCardActionBinding bind(View view) {
        int i = R.id.miniCardActionBadge;
        TagView tagView = (TagView) ViewBindings.findChildViewById(view, i);
        if (tagView != null) {
            i = R.id.miniCardActionCta;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.miniCardActionImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.miniCardActionTitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new UiComponentMiniCardActionBinding((CardView) view, tagView, buttonSimple, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
