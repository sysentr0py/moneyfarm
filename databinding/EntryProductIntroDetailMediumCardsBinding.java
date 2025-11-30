package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailMediumCardsBinding implements ViewBinding {
    public final LinearLayout cards;
    public final EntryProductIntroDetailSectionHeaderBinding header;
    private final LinearLayout rootView;

    private EntryProductIntroDetailMediumCardsBinding(LinearLayout linearLayout, LinearLayout linearLayout2, EntryProductIntroDetailSectionHeaderBinding entryProductIntroDetailSectionHeaderBinding) {
        this.rootView = linearLayout;
        this.cards = linearLayout2;
        this.header = entryProductIntroDetailSectionHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailMediumCardsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailMediumCardsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_medium_cards, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailMediumCardsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.cards;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.header))) != null) {
            return new EntryProductIntroDetailMediumCardsBinding((LinearLayout) view, linearLayout, EntryProductIntroDetailSectionHeaderBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
