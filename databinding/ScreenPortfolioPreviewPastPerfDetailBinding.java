package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewPastPerfDetailBinding implements ViewBinding {
    public final ScrollView pastPerfDetail;
    public final ScreenPortfolioPreviewCollapsableHeaderBinding pastPerfDetailHeader;
    public final CardView performanceDetailCard;
    public final LinearLayout performanceDetailCardContent;
    public final TextView performanceDetailCardContentPastPerformanceNotAvailableText;
    private final ScrollView rootView;
    public final ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContent;
    public final TextView screenPortfolioPreviewPastPerfDisclaimer;
    public final LinkSimple screenPortfolioPreviewPastPerfDisclaimerCTA;

    private ScreenPortfolioPreviewPastPerfDetailBinding(ScrollView scrollView, ScrollView scrollView2, ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding, CardView cardView, LinearLayout linearLayout, TextView textView, ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContentBinding, TextView textView2, LinkSimple linkSimple) {
        this.rootView = scrollView;
        this.pastPerfDetail = scrollView2;
        this.pastPerfDetailHeader = screenPortfolioPreviewCollapsableHeaderBinding;
        this.performanceDetailCard = cardView;
        this.performanceDetailCardContent = linearLayout;
        this.performanceDetailCardContentPastPerformanceNotAvailableText = textView;
        this.screenPortfolioPreviewPastPerfContent = screenPortfolioPreviewPastPerfContentBinding;
        this.screenPortfolioPreviewPastPerfDisclaimer = textView2;
        this.screenPortfolioPreviewPastPerfDisclaimerCTA = linkSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewPastPerfDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewPastPerfDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_past_perf_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewPastPerfDetailBinding bind(View view) {
        View findChildViewById;
        ScrollView scrollView = (ScrollView) view;
        int i = R.id.pastPerfDetailHeader;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            ScreenPortfolioPreviewCollapsableHeaderBinding bind = ScreenPortfolioPreviewCollapsableHeaderBinding.bind(findChildViewById2);
            i = R.id.performanceDetailCard;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.performanceDetailCardContent;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.performanceDetailCardContentPastPerformanceNotAvailableText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.screen_portfolio_preview_past_perf_content))) != null) {
                        ScreenPortfolioPreviewPastPerfContentBinding bind2 = ScreenPortfolioPreviewPastPerfContentBinding.bind(findChildViewById);
                        i = R.id.screenPortfolioPreviewPastPerfDisclaimer;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.screenPortfolioPreviewPastPerfDisclaimerCTA;
                            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                            if (linkSimple != null) {
                                return new ScreenPortfolioPreviewPastPerfDetailBinding(scrollView, scrollView, bind, cardView, linearLayout, textView, bind2, textView2, linkSimple);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
