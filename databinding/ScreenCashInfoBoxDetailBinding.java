package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenCashInfoBoxDetailBinding implements ViewBinding {
    public final ButtonSimple addFunds;
    public final RecyclerView cashRecyclerView;
    public final TextView cashTitle;
    public final View divider;
    private final LinearLayout rootView;

    private ScreenCashInfoBoxDetailBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, RecyclerView recyclerView, TextView textView, View view) {
        this.rootView = linearLayout;
        this.addFunds = buttonSimple;
        this.cashRecyclerView = recyclerView;
        this.cashTitle = textView;
        this.divider = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenCashInfoBoxDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenCashInfoBoxDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_cash_info_box_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenCashInfoBoxDetailBinding bind(View view) {
        View findChildViewById;
        int i = R.id.addFunds;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.cashRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.cashTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
                    return new ScreenCashInfoBoxDetailBinding((LinearLayout) view, buttonSimple, recyclerView, textView, findChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
