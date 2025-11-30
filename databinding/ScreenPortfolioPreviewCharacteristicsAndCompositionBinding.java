package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewCharacteristicsAndCompositionBinding implements ViewBinding {
    public final CardView characteristicsAndCompositionCharacteristicsCard;
    public final LinearLayout characteristicsAndCompositionCharacteristicsContent;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding characteristicsAndCompositionCharacteristicsHeader;
    public final CardView characteristicsAndCompositionCompositionCard;
    public final LinearLayout characteristicsAndCompositionCompositionContent;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding characteristicsAndCompositionCompositionHeader;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewCharacteristicsAndCompositionBinding(LinearLayout linearLayout, CardView cardView, LinearLayout linearLayout2, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding, CardView cardView2, LinearLayout linearLayout3, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding2) {
        this.rootView = linearLayout;
        this.characteristicsAndCompositionCharacteristicsCard = cardView;
        this.characteristicsAndCompositionCharacteristicsContent = linearLayout2;
        this.characteristicsAndCompositionCharacteristicsHeader = screenPortfolioPreviewCollapsableHeaderBinding;
        this.characteristicsAndCompositionCompositionCard = cardView2;
        this.characteristicsAndCompositionCompositionContent = linearLayout3;
        this.characteristicsAndCompositionCompositionHeader = screenPortfolioPreviewCollapsableHeaderBinding2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewCharacteristicsAndCompositionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewCharacteristicsAndCompositionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_characteristics_and_composition, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewCharacteristicsAndCompositionBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.characteristicsAndCompositionCharacteristicsCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.characteristicsAndCompositionCharacteristicsContent;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.characteristicsAndCompositionCharacteristicsHeader))) != null) {
                ScreenPortfolioPreviewCollapsableHeaderBinding bind = ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById);
                i = R.id.characteristicsAndCompositionCompositionCard;
                CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i);
                if (cardView2 != null) {
                    i = R.id.characteristicsAndCompositionCompositionContent;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.characteristicsAndCompositionCompositionHeader))) != null) {
                        return new ScreenPortfolioPreviewCharacteristicsAndCompositionBinding((LinearLayout) view, cardView, linearLayout, bind, cardView2, linearLayout2, ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById2));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
