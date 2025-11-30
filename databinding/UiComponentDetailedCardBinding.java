package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentDetailedCardBinding implements ViewBinding {
    public final CardView detailedCard;
    public final FrameLayout detailedCardCtaContainer;
    public final TextView detailedCardFooter;
    public final ImageView detailedCardIllustration;
    public final ChipGroup detailedCardTags;
    public final TextView detailedCardText;
    public final TextView detailedCardTitle;
    private final CardView rootView;

    private UiComponentDetailedCardBinding(CardView cardView, CardView cardView2, FrameLayout frameLayout, TextView textView, ImageView imageView, ChipGroup chipGroup, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.detailedCard = cardView2;
        this.detailedCardCtaContainer = frameLayout;
        this.detailedCardFooter = textView;
        this.detailedCardIllustration = imageView;
        this.detailedCardTags = chipGroup;
        this.detailedCardText = textView2;
        this.detailedCardTitle = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentDetailedCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentDetailedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_detailed_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentDetailedCardBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.detailed_card_cta_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.detailed_card_footer;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.detailed_card_illustration;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.detailed_card_tags;
                    ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
                    if (chipGroup != null) {
                        i = R.id.detailed_card_text;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.detailed_card_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new UiComponentDetailedCardBinding(cardView, cardView, frameLayout, textView, imageView, chipGroup, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
