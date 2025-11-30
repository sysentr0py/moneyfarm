package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewDetailsBinding implements ViewBinding {
    public final CardView detailsCard;
    public final FrameLayout detailsCardContent;
    public final LinearLayout detailsCardContentCollapsed;
    public final LinearLayout detailsCardContentExpanded;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding detailsHeader;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewDetailsBinding(LinearLayout linearLayout, CardView cardView, FrameLayout frameLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding) {
        this.rootView = linearLayout;
        this.detailsCard = cardView;
        this.detailsCardContent = frameLayout;
        this.detailsCardContentCollapsed = linearLayout2;
        this.detailsCardContentExpanded = linearLayout3;
        this.detailsHeader = screenPortfolioPreviewCollapsableHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_details, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewDetailsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.detailsCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.detailsCardContent;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.detailsCardContentCollapsed;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.detailsCardContentExpanded;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.detailsHeader))) != null) {
                        return new ScreenPortfolioPreviewDetailsBinding((LinearLayout) view, cardView, frameLayout, linearLayout, linearLayout2, ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
