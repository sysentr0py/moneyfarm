package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewCompositionDetailBinding implements ViewBinding {
    public final ScrollView compositionDetail;
    public final EntryPortfolioAssetAllocationNewBinding compositionDetailAllocation;
    public final CardView compositionDetailCard;
    public final ScreenPortfolioPreviewCharacteristicsAndCompositionBinding compositionDetailCardCharacteristicsAndComposition;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding compositionDetailHeader;
    private final ScrollView rootView;

    private ScreenPortfolioPreviewCompositionDetailBinding(ScrollView scrollView, ScrollView scrollView2, EntryPortfolioAssetAllocationNewBinding entryPortfolioAssetAllocationNewBinding, CardView cardView, ScreenPortfolioPreviewCharacteristicsAndCompositionBinding screenPortfolioPreviewCharacteristicsAndCompositionBinding, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding) {
        this.rootView = scrollView;
        this.compositionDetail = scrollView2;
        this.compositionDetailAllocation = entryPortfolioAssetAllocationNewBinding;
        this.compositionDetailCard = cardView;
        this.compositionDetailCardCharacteristicsAndComposition = screenPortfolioPreviewCharacteristicsAndCompositionBinding;
        this.compositionDetailHeader = screenPortfolioPreviewCollapsableHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewCompositionDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewCompositionDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_composition_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewCompositionDetailBinding bind(View view) {
        View findChildViewById;
        ScrollView scrollView = (ScrollView) view;
        int i = R.id.compositionDetailAllocation;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            EntryPortfolioAssetAllocationNewBinding bind = EntryPortfolioAssetAllocationNewBinding.bind(findChildViewById2);
            i = R.id.compositionDetailCard;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.compositionDetailCardCharacteristicsAndComposition))) != null) {
                ScreenPortfolioPreviewCharacteristicsAndCompositionBinding bind2 = ScreenPortfolioPreviewCharacteristicsAndCompositionBinding.bind(findChildViewById);
                i = R.id.compositionDetailHeader;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    return new ScreenPortfolioPreviewCompositionDetailBinding(scrollView, scrollView, bind, cardView, bind2, ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById3));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
