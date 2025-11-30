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

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailAssetInstrumentBinding implements ViewBinding {
    public final TextView amountLabel;
    public final BlurTextView amountValue;
    public final TextView name;
    private final CardView rootView;
    public final TextView sharesLabel;
    public final BlurTextView sharesValue;
    public final TextView sideLabel;
    public final TextView sideValue;

    private EntryPortfolioDetailAssetInstrumentBinding(CardView cardView, TextView textView, BlurTextView blurTextView, TextView textView2, TextView textView3, BlurTextView blurTextView2, TextView textView4, TextView textView5) {
        this.rootView = cardView;
        this.amountLabel = textView;
        this.amountValue = blurTextView;
        this.name = textView2;
        this.sharesLabel = textView3;
        this.sharesValue = blurTextView2;
        this.sideLabel = textView4;
        this.sideValue = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailAssetInstrumentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailAssetInstrumentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_asset_instrument, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailAssetInstrumentBinding bind(View view) {
        int i = R.id.amountLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.amountValue;
            BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
            if (blurTextView != null) {
                i = R.id.name;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.sharesLabel;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.sharesValue;
                        BlurTextView blurTextView2 = (BlurTextView) ViewBindings.findChildViewById(view, i);
                        if (blurTextView2 != null) {
                            i = R.id.sideLabel;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.sideValue;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView5 != null) {
                                    return new EntryPortfolioDetailAssetInstrumentBinding((CardView) view, textView, blurTextView, textView2, textView3, blurTextView2, textView4, textView5);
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
