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
import com.moneyfarm.ui.BlurTextView;

/* loaded from: classes9.dex */
public final class EntryPortfolioDetailAssetBinding implements ViewBinding {
    public final BlurTextView amount;
    public final View border;
    public final LinearLayout instruments;
    public final TextView label;
    private final CardView rootView;

    private EntryPortfolioDetailAssetBinding(CardView cardView, BlurTextView blurTextView, View view, LinearLayout linearLayout, TextView textView) {
        this.rootView = cardView;
        this.amount = blurTextView;
        this.border = view;
        this.instruments = linearLayout;
        this.label = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryPortfolioDetailAssetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryPortfolioDetailAssetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_portfolio_detail_asset, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryPortfolioDetailAssetBinding bind(View view) {
        View findChildViewById;
        int i = R.id.amount;
        BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
        if (blurTextView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.border))) != null) {
            i = R.id.instruments;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.label;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new EntryPortfolioDetailAssetBinding((CardView) view, blurTextView, findChildViewById, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
