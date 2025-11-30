package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.PrivateTextView;

/* loaded from: classes9.dex */
public final class EntryInvestmentsHeaderBinding implements ViewBinding {
    public final ComposeView headerChartContainer;
    public final LinearLayout headerNetContributions;
    public final ImageView headerNetContributionsIcon;
    public final TextView headerNetContributionsLabel;
    public final PrivateTextView headerNetContributionsValue;
    public final ImageView headerPrivateMode;
    public final PrivateTextView headerProfitAndLoss;
    public final PrivateTextView headerTotalMarketValue;
    public final ImageView headerTotalMarketValueIcon;
    public final TextView headerTotalMarketValueLabel;
    public final ComposeView quickActionsContainer;
    private final CardView rootView;

    private EntryInvestmentsHeaderBinding(CardView cardView, ComposeView composeView, LinearLayout linearLayout, ImageView imageView, TextView textView, PrivateTextView privateTextView, ImageView imageView2, PrivateTextView privateTextView2, PrivateTextView privateTextView3, ImageView imageView3, TextView textView2, ComposeView composeView2) {
        this.rootView = cardView;
        this.headerChartContainer = composeView;
        this.headerNetContributions = linearLayout;
        this.headerNetContributionsIcon = imageView;
        this.headerNetContributionsLabel = textView;
        this.headerNetContributionsValue = privateTextView;
        this.headerPrivateMode = imageView2;
        this.headerProfitAndLoss = privateTextView2;
        this.headerTotalMarketValue = privateTextView3;
        this.headerTotalMarketValueIcon = imageView3;
        this.headerTotalMarketValueLabel = textView2;
        this.quickActionsContainer = composeView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsHeaderBinding bind(View view) {
        int i = R.id.header_chart_container;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null) {
            i = R.id.header_net_contributions;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.header_net_contributions_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.header_net_contributions_label;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.header_net_contributions_value;
                        PrivateTextView privateTextView = (PrivateTextView) ViewBindings.findChildViewById(view, i);
                        if (privateTextView != null) {
                            i = R.id.header_private_mode;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.header_profit_and_loss;
                                PrivateTextView privateTextView2 = (PrivateTextView) ViewBindings.findChildViewById(view, i);
                                if (privateTextView2 != null) {
                                    i = R.id.header_total_market_value;
                                    PrivateTextView privateTextView3 = (PrivateTextView) ViewBindings.findChildViewById(view, i);
                                    if (privateTextView3 != null) {
                                        i = R.id.header_total_market_value_icon;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView3 != null) {
                                            i = R.id.header_total_market_value_label;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.quick_actions_container;
                                                ComposeView composeView2 = (ComposeView) ViewBindings.findChildViewById(view, i);
                                                if (composeView2 != null) {
                                                    return new EntryInvestmentsHeaderBinding((CardView) view, composeView, linearLayout, imageView, textView, privateTextView, imageView2, privateTextView2, privateTextView3, imageView3, textView2, composeView2);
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
