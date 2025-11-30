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
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentMediumSmallCardBinding implements ViewBinding {
    public final CardView infoMediumCard;
    public final LinearLayout infoMediumContent;
    public final LinearLayout infoMediumCtaContainer;
    public final LinearLayout infoMediumCustomViewContainer;
    public final ImageView infoMediumIllustration;
    public final TextView infoMediumSubtitle;
    public final TextView infoMediumTitle;
    private final CardView rootView;
    public final ChipGroup tagsContainer;

    private UiComponentMediumSmallCardBinding(CardView cardView, CardView cardView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView, TextView textView, TextView textView2, ChipGroup chipGroup) {
        this.rootView = cardView;
        this.infoMediumCard = cardView2;
        this.infoMediumContent = linearLayout;
        this.infoMediumCtaContainer = linearLayout2;
        this.infoMediumCustomViewContainer = linearLayout3;
        this.infoMediumIllustration = imageView;
        this.infoMediumSubtitle = textView;
        this.infoMediumTitle = textView2;
        this.tagsContainer = chipGroup;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentMediumSmallCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMediumSmallCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_medium_small_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMediumSmallCardBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.info_medium_content;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.info_medium_cta_container;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                i = R.id.info_medium_custom_view_container;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout3 != null) {
                    i = R.id.info_medium_illustration;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.info_medium_subtitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.info_medium_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.tags_container;
                                ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
                                if (chipGroup != null) {
                                    return new UiComponentMediumSmallCardBinding(cardView, cardView, linearLayout, linearLayout2, linearLayout3, imageView, textView, textView2, chipGroup);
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
