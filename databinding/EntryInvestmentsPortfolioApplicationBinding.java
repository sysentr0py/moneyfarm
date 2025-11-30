package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.OnBoardingContent;

/* loaded from: classes9.dex */
public final class EntryInvestmentsPortfolioApplicationBinding implements ViewBinding {
    public final OnBoardingContent applicationEntryBreadcrumbsBubbles;
    public final LinearLayout applicationEntryBreadcrumbsBubblesContainer;
    public final ImageView applicationEntryBreadcrumbsChevron;
    public final CardView applicationEntryBreadcrumbsContainer;
    public final LinearLayout applicationEntryBreadcrumbsExpander;
    public final TextView applicationEntryBreadcrumbsTitle;
    public final TextView applicationEntryBreadcrumbsTitleStepCounter;
    public final LinkSimple ctaDelete;
    public final Space ctaSpacer;
    public final View errorOverlay;
    public final LinearLayout icons;
    public final TextView info;
    public final TextView investmentStrategy;
    public final View loadingOverlay;
    public final TextView name;
    public final LinearLayout notifications;
    public final ButtonSimple primaryCta;
    private final CardView rootView;
    public final ButtonSimple secondaryCta;

    private EntryInvestmentsPortfolioApplicationBinding(CardView cardView, OnBoardingContent onBoardingContent, LinearLayout linearLayout, ImageView imageView, CardView cardView2, LinearLayout linearLayout2, TextView textView, TextView textView2, LinkSimple linkSimple, Space space, View view, LinearLayout linearLayout3, TextView textView3, TextView textView4, View view2, TextView textView5, LinearLayout linearLayout4, ButtonSimple buttonSimple, ButtonSimple buttonSimple2) {
        this.rootView = cardView;
        this.applicationEntryBreadcrumbsBubbles = onBoardingContent;
        this.applicationEntryBreadcrumbsBubblesContainer = linearLayout;
        this.applicationEntryBreadcrumbsChevron = imageView;
        this.applicationEntryBreadcrumbsContainer = cardView2;
        this.applicationEntryBreadcrumbsExpander = linearLayout2;
        this.applicationEntryBreadcrumbsTitle = textView;
        this.applicationEntryBreadcrumbsTitleStepCounter = textView2;
        this.ctaDelete = linkSimple;
        this.ctaSpacer = space;
        this.errorOverlay = view;
        this.icons = linearLayout3;
        this.info = textView3;
        this.investmentStrategy = textView4;
        this.loadingOverlay = view2;
        this.name = textView5;
        this.notifications = linearLayout4;
        this.primaryCta = buttonSimple;
        this.secondaryCta = buttonSimple2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsPortfolioApplicationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsPortfolioApplicationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_portfolio_application, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsPortfolioApplicationBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.applicationEntryBreadcrumbsBubbles;
        OnBoardingContent onBoardingContent = (OnBoardingContent) ViewBindings.findChildViewById(view, i);
        if (onBoardingContent != null) {
            i = R.id.applicationEntryBreadcrumbsBubblesContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.applicationEntryBreadcrumbsChevron;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.applicationEntryBreadcrumbsContainer;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                    if (cardView != null) {
                        i = R.id.applicationEntryBreadcrumbsExpander;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.applicationEntryBreadcrumbsTitle;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.applicationEntryBreadcrumbsTitleStepCounter;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.ctaDelete;
                                    LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                                    if (linkSimple != null) {
                                        i = R.id.ctaSpacer;
                                        Space space = (Space) ViewBindings.findChildViewById(view, i);
                                        if (space != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.errorOverlay))) != null) {
                                            i = R.id.icons;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.info;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.investmentStrategy;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.loadingOverlay))) != null) {
                                                        i = R.id.name;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            i = R.id.notifications;
                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.primaryCta;
                                                                ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                                                if (buttonSimple != null) {
                                                                    i = R.id.secondaryCta;
                                                                    ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                                                    if (buttonSimple2 != null) {
                                                                        return new EntryInvestmentsPortfolioApplicationBinding((CardView) view, onBoardingContent, linearLayout, imageView, cardView, linearLayout2, textView, textView2, linkSimple, space, findChildViewById, linearLayout3, textView3, textView4, findChildViewById2, textView5, linearLayout4, buttonSimple, buttonSimple2);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
