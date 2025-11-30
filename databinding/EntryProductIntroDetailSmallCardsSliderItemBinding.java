package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.InfoSmallCard;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailSmallCardsSliderItemBinding implements ViewBinding {
    public final InfoSmallCard card;
    private final ConstraintLayout rootView;

    private EntryProductIntroDetailSmallCardsSliderItemBinding(ConstraintLayout constraintLayout, InfoSmallCard infoSmallCard) {
        this.rootView = constraintLayout;
        this.card = infoSmallCard;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailSmallCardsSliderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailSmallCardsSliderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_small_cards_slider_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailSmallCardsSliderItemBinding bind(View view) {
        int i = R.id.card;
        InfoSmallCard infoSmallCard = (InfoSmallCard) ViewBindings.findChildViewById(view, i);
        if (infoSmallCard != null) {
            return new EntryProductIntroDetailSmallCardsSliderItemBinding((ConstraintLayout) view, infoSmallCard);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
