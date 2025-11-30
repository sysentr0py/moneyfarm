package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.InfoBoxEntry;

/* loaded from: classes9.dex */
public final class EntryPortfolioAssetInstrumentDetailDataSourceItemBinding implements ViewBinding {
    public final CardView card;
    public final InfoBoxEntry infoBox;
    private final CardView rootView;

    private EntryPortfolioAssetInstrumentDetailDataSourceItemBinding(CardView cardView, CardView cardView2, InfoBoxEntry infoBoxEntry) {
        this.rootView = cardView;
        this.card = cardView2;
        this.infoBox = infoBoxEntry;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioAssetInstrumentDetailDataSourceItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioAssetInstrumentDetailDataSourceItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_asset_instrument_detail_data_source_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioAssetInstrumentDetailDataSourceItemBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.infoBox;
        InfoBoxEntry infoBoxEntry = (InfoBoxEntry) ViewBindings.findChildViewById(view, i);
        if (infoBoxEntry != null) {
            return new EntryPortfolioAssetInstrumentDetailDataSourceItemBinding(cardView, cardView, infoBoxEntry);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
