package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.BlurTextView;

/* loaded from: classes9.dex */
public final class EntryInvestibleCashCardBinding implements ViewBinding {
    public final BlurTextView cardAmount;
    public final ImageView cardMenuIcon;
    public final TextView cardName;
    public final TextView cardType;
    private final CardView rootView;

    private EntryInvestibleCashCardBinding(CardView cardView, BlurTextView blurTextView, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = cardView;
        this.cardAmount = blurTextView;
        this.cardMenuIcon = imageView;
        this.cardName = textView;
        this.cardType = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestibleCashCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestibleCashCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investible_cash_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestibleCashCardBinding bind(View view) {
        int i = R.id.card_amount;
        BlurTextView blurTextView = (BlurTextView) ViewBindings.findChildViewById(view, i);
        if (blurTextView != null) {
            i = R.id.card_menu_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.card_name;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.card_type;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new EntryInvestibleCashCardBinding((CardView) view, blurTextView, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
