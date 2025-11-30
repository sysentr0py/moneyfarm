package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.github.mikephil.charting.charts.LineChart;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewExpectedPerfContentBinding implements ViewBinding {
    public final LineChart expectedPerformanceChart;
    public final EntryPortfolioPreviewExpectedChanceRowCardBinding expectedPerformanceChartChance0025;
    public final EntryPortfolioPreviewExpectedChanceRowCardBinding expectedPerformanceChartChance0275;
    public final EntryPortfolioPreviewExpectedChanceRowCardBinding expectedPerformanceChartChance0725;
    public final EntryPortfolioPreviewExpectedChanceRowCardBinding expectedPerformanceChartChance0975;
    public final TextView expectedPerformanceDisclaimer;
    public final LinkSimple expectedPerformanceDisclaimerCTA;
    public final EntryPortfolioPreviewCardHeaderBinding expectedPerformanceExpectedValue;
    public final EntryPortfolioPreviewCardHeaderBinding expectedPerformanceInvestmentValue;
    public final TextView expectedPerformanceYear;
    public final CardView performanceDetailCard;
    public final LinearLayout performanceDetailCardContent;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewExpectedPerfContentBinding(LinearLayout linearLayout, LineChart lineChart, EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding, EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding2, EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding3, EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding4, TextView textView, LinkSimple linkSimple, EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding, EntryPortfolioPreviewCardHeaderBinding entryPortfolioPreviewCardHeaderBinding2, TextView textView2, CardView cardView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.expectedPerformanceChart = lineChart;
        this.expectedPerformanceChartChance0025 = entryPortfolioPreviewExpectedChanceRowCardBinding;
        this.expectedPerformanceChartChance0275 = entryPortfolioPreviewExpectedChanceRowCardBinding2;
        this.expectedPerformanceChartChance0725 = entryPortfolioPreviewExpectedChanceRowCardBinding3;
        this.expectedPerformanceChartChance0975 = entryPortfolioPreviewExpectedChanceRowCardBinding4;
        this.expectedPerformanceDisclaimer = textView;
        this.expectedPerformanceDisclaimerCTA = linkSimple;
        this.expectedPerformanceExpectedValue = entryPortfolioPreviewCardHeaderBinding;
        this.expectedPerformanceInvestmentValue = entryPortfolioPreviewCardHeaderBinding2;
        this.expectedPerformanceYear = textView2;
        this.performanceDetailCard = cardView;
        this.performanceDetailCardContent = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewExpectedPerfContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewExpectedPerfContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_expected_perf_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewExpectedPerfContentBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.expectedPerformanceChart;
        LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
        if (lineChart != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.expectedPerformanceChartChance0025))) != null) {
            EntryPortfolioPreviewExpectedChanceRowCardBinding bind = EntryPortfolioPreviewExpectedChanceRowCardBinding.bind(findChildViewById);
            i = R.id.expectedPerformanceChartChance0275;
            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById3 != null) {
                EntryPortfolioPreviewExpectedChanceRowCardBinding bind2 = EntryPortfolioPreviewExpectedChanceRowCardBinding.bind(findChildViewById3);
                i = R.id.expectedPerformanceChartChance0725;
                View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById4 != null) {
                    EntryPortfolioPreviewExpectedChanceRowCardBinding bind3 = EntryPortfolioPreviewExpectedChanceRowCardBinding.bind(findChildViewById4);
                    i = R.id.expectedPerformanceChartChance0975;
                    View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById5 != null) {
                        EntryPortfolioPreviewExpectedChanceRowCardBinding bind4 = EntryPortfolioPreviewExpectedChanceRowCardBinding.bind(findChildViewById5);
                        i = R.id.expectedPerformanceDisclaimer;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.expectedPerformanceDisclaimerCTA;
                            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                            if (linkSimple != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.expectedPerformanceExpectedValue))) != null) {
                                EntryPortfolioPreviewCardHeaderBinding bind5 = EntryPortfolioPreviewCardHeaderBinding.bind(findChildViewById2);
                                i = R.id.expectedPerformanceInvestmentValue;
                                View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById6 != null) {
                                    EntryPortfolioPreviewCardHeaderBinding bind6 = EntryPortfolioPreviewCardHeaderBinding.bind(findChildViewById6);
                                    i = R.id.expectedPerformanceYear;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.performanceDetailCard;
                                        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                        if (cardView != null) {
                                            i = R.id.performanceDetailCardContent;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                return new ScreenPortfolioPreviewExpectedPerfContentBinding((LinearLayout) view, lineChart, bind, bind2, bind3, bind4, textView, linkSimple, bind5, bind6, textView2, cardView, linearLayout);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
