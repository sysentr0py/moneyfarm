package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class EntryInvestmentsPortfolioBinding implements ViewBinding {
    public final Barrier barrier3;
    public final ButtonSimple cta;
    public final View errorOverlay;
    public final LinearLayout icons;
    public final TextView info;
    public final BlurTextView marketValue;
    public final TextView name;
    public final LinearLayout notifications;
    public final TextView performance;
    public final LinearLayout performanceWrapper;
    public final TextView performanceYTD;
    private final CardView rootView;
    public final TextView sinceDate;
    public final TextView ytdLabel;

    private EntryInvestmentsPortfolioBinding(CardView cardView, Barrier barrier, ButtonSimple buttonSimple, View view, LinearLayout linearLayout, TextView textView, BlurTextView blurTextView, TextView textView2, LinearLayout linearLayout2, TextView textView3, LinearLayout linearLayout3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = cardView;
        this.barrier3 = barrier;
        this.cta = buttonSimple;
        this.errorOverlay = view;
        this.icons = linearLayout;
        this.info = textView;
        this.marketValue = blurTextView;
        this.name = textView2;
        this.notifications = linearLayout2;
        this.performance = textView3;
        this.performanceWrapper = linearLayout3;
        this.performanceYTD = textView4;
        this.sinceDate = textView5;
        this.ytdLabel = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsPortfolioBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsPortfolioBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_portfolio, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsPortfolioBinding bind(View view) {
        View findChildViewById;
        int i = R.id.barrier3;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i);
        if (barrier != null) {
            i = R.id.cta;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.errorOverlay))) != null) {
                i = R.id.icons;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.info;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.marketValue;
                        BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
                        if (blurTextView != null) {
                            i = R.id.name;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.notifications;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.performance;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.performanceWrapper;
                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout3 != null) {
                                            i = R.id.performanceYTD;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.sinceDate;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.ytdLabel;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView6 != null) {
                                                        return new EntryInvestmentsPortfolioBinding((CardView) view, barrier, buttonSimple, findChildViewById, linearLayout, textView, blurTextView, textView2, linearLayout2, textView3, linearLayout3, textView4, textView5, textView6);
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
