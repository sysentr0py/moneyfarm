package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class UiComponentPastPerfDetailBinding implements ViewBinding {
    public final CardView performanceDetailCard;
    public final TextView performanceDetailDisclaimer;
    public final LinkSimple performanceDetailDisclaimerCTA;
    private final LinearLayout rootView;
    public final ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContent;

    private UiComponentPastPerfDetailBinding(LinearLayout linearLayout, CardView cardView, TextView textView, LinkSimple linkSimple, ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContentBinding) {
        this.rootView = linearLayout;
        this.performanceDetailCard = cardView;
        this.performanceDetailDisclaimer = textView;
        this.performanceDetailDisclaimerCTA = linkSimple;
        this.screenPortfolioPreviewPastPerfContent = screenPortfolioPreviewPastPerfContentBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentPastPerfDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentPastPerfDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_past_perf_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentPastPerfDetailBinding bind(View view) {
        View findChildViewById;
        int i = R.id.performanceDetailCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.performanceDetailDisclaimer;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.performanceDetailDisclaimerCTA;
                LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                if (linkSimple != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.screen_portfolio_preview_past_perf_content))) != null) {
                    return new UiComponentPastPerfDetailBinding((LinearLayout) view, cardView, textView, linkSimple, ScreenPortfolioPreviewPastPerfContentBinding.bind(findChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
