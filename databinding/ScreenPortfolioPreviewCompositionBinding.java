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
public final class ScreenPortfolioPreviewCompositionBinding implements ViewBinding {
    public final CardView compositionCard;
    public final FrameLayout compositionCardContent;
    public final AssetBreakdownCardBinding compositionCardContentCollapsed;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding compositionHeader;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewCompositionBinding(LinearLayout linearLayout, CardView cardView, FrameLayout frameLayout, AssetBreakdownCardBinding assetBreakdownCardBinding, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding) {
        this.rootView = linearLayout;
        this.compositionCard = cardView;
        this.compositionCardContent = frameLayout;
        this.compositionCardContentCollapsed = assetBreakdownCardBinding;
        this.compositionHeader = screenPortfolioPreviewCollapsableHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewCompositionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewCompositionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_composition, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewCompositionBinding bind(View view) {
        View findChildViewById;
        int i = R.id.compositionCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.compositionCardContent;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.compositionCardContentCollapsed))) != null) {
                AssetBreakdownCardBinding bind = AssetBreakdownCardBinding.bind(findChildViewById);
                i = R.id.compositionHeader;
                View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById2 != null) {
                    return new ScreenPortfolioPreviewCompositionBinding((LinearLayout) view, cardView, frameLayout, bind, ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
