package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.TagView;

/* loaded from: classes9.dex */
public final class EntryInvestmentsBankAccountValidationBinding implements ViewBinding {
    public final ButtonSimple entryBankAccountValidationCta;
    public final HeaderSimple entryBankAccountValidationHeader;
    public final TagView entryBankAccountValidationTag;
    private final CardView rootView;

    private EntryInvestmentsBankAccountValidationBinding(CardView cardView, ButtonSimple buttonSimple, HeaderSimple headerSimple, TagView tagView) {
        this.rootView = cardView;
        this.entryBankAccountValidationCta = buttonSimple;
        this.entryBankAccountValidationHeader = headerSimple;
        this.entryBankAccountValidationTag = tagView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsBankAccountValidationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsBankAccountValidationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_bank_account_validation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsBankAccountValidationBinding bind(View view) {
        int i = R.id.entry_bank_account_validation_cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.entry_bank_account_validation_header;
            HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
            if (headerSimple != null) {
                i = R.id.entry_bank_account_validation_tag;
                TagView tagView = (TagView) ViewBindings.findChildViewById(view, i);
                if (tagView != null) {
                    return new EntryInvestmentsBankAccountValidationBinding((CardView) view, buttonSimple, headerSimple, tagView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
