package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryPortfolioPreviewExpectedChanceRowCardBinding implements ViewBinding {
    public final CardView chanceCard;
    public final EntryPortfolioPreviewExpectedChanceRowBinding chanceCardContent;
    private final CardView rootView;

    private EntryPortfolioPreviewExpectedChanceRowCardBinding(CardView cardView, CardView cardView2, EntryPortfolioPreviewExpectedChanceRowBinding entryPortfolioPreviewExpectedChanceRowBinding) {
        this.rootView = cardView;
        this.chanceCard = cardView2;
        this.chanceCardContent = entryPortfolioPreviewExpectedChanceRowBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioPreviewExpectedChanceRowCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioPreviewExpectedChanceRowCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_preview_expected_chance_row_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioPreviewExpectedChanceRowCardBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.chanceCardContent;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            return new EntryPortfolioPreviewExpectedChanceRowCardBinding(cardView, cardView, EntryPortfolioPreviewExpectedChanceRowBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
