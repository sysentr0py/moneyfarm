package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class EntryInvestibleCashHeaderBinding implements ViewBinding {
    public final ButtonSimple headerAddFundsCta;
    public final TextView headerAvailableCashLabel;
    public final BlurTextView headerAvailableCashValue;
    public final TextView headerInvestibleCashLabel;
    public final BlurTextView headerInvestibleCashValue;
    public final TextView headerShareInvestingCashLabel;
    public final BlurTextView headerShareInvestingCashValue;
    private final CardView rootView;

    private EntryInvestibleCashHeaderBinding(CardView cardView, ButtonSimple buttonSimple, TextView textView, BlurTextView blurTextView, TextView textView2, BlurTextView blurTextView2, TextView textView3, BlurTextView blurTextView3) {
        this.rootView = cardView;
        this.headerAddFundsCta = buttonSimple;
        this.headerAvailableCashLabel = textView;
        this.headerAvailableCashValue = blurTextView;
        this.headerInvestibleCashLabel = textView2;
        this.headerInvestibleCashValue = blurTextView2;
        this.headerShareInvestingCashLabel = textView3;
        this.headerShareInvestingCashValue = blurTextView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestibleCashHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestibleCashHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investible_cash_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestibleCashHeaderBinding bind(View view) {
        int i = R.id.header_add_funds_cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.header_available_cash_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.header_available_cash_value;
                BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
                if (blurTextView != null) {
                    i = R.id.header_investible_cash_label;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.header_investible_cash_value;
                        BlurTextView blurTextView2 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                        if (blurTextView2 != null) {
                            i = R.id.header_share_investing_cash_label;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.header_share_investing_cash_value;
                                BlurTextView blurTextView3 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                                if (blurTextView3 != null) {
                                    return new EntryInvestibleCashHeaderBinding((CardView) view, buttonSimple, textView, blurTextView, textView2, blurTextView2, textView3, blurTextView3);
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
