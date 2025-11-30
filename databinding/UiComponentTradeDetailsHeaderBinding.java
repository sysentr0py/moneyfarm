package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.PrivateTextView;

/* loaded from: classes9.dex */
public final class UiComponentTradeDetailsHeaderBinding implements ViewBinding {
    public final Barrier barrier;
    private final ConstraintLayout rootView;
    public final TextView textViewDate;
    public final TextView textViewPortfolioName;
    public final PrivateTextView textViewPurchasedAmount;
    public final TextView textViewPurchasedLabel;
    public final PrivateTextView textViewSoldAmount;
    public final TextView textViewSoldLabel;
    public final ConstraintLayout uiComponentTradeDetailsHeader;

    private UiComponentTradeDetailsHeaderBinding(ConstraintLayout constraintLayout, Barrier barrier, TextView textView, TextView textView2, PrivateTextView privateTextView, TextView textView3, PrivateTextView privateTextView2, TextView textView4, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.barrier = barrier;
        this.textViewDate = textView;
        this.textViewPortfolioName = textView2;
        this.textViewPurchasedAmount = privateTextView;
        this.textViewPurchasedLabel = textView3;
        this.textViewSoldAmount = privateTextView2;
        this.textViewSoldLabel = textView4;
        this.uiComponentTradeDetailsHeader = constraintLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentTradeDetailsHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentTradeDetailsHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_trade_details_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentTradeDetailsHeaderBinding bind(View view) {
        int i = R.id.barrier;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i);
        if (barrier != null) {
            i = R.id.textViewDate;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.textViewPortfolioName;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.textViewPurchasedAmount;
                    PrivateTextView privateTextView = (PrivateTextView) ViewBindings.findChildViewById(view, i);
                    if (privateTextView != null) {
                        i = R.id.textViewPurchasedLabel;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.textViewSoldAmount;
                            PrivateTextView privateTextView2 = (PrivateTextView) ViewBindings.findChildViewById(view, i);
                            if (privateTextView2 != null) {
                                i = R.id.textViewSoldLabel;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    return new UiComponentTradeDetailsHeaderBinding(constraintLayout, barrier, textView, textView2, privateTextView, textView3, privateTextView2, textView4, constraintLayout);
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
