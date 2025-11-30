package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailHighlightMediumCardsBinding implements ViewBinding {
    public final LinearLayout cards;
    public final EntryProductIntroDetailSectionHeaderBinding header;
    private final ConstraintLayout rootView;

    private EntryProductIntroDetailHighlightMediumCardsBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, EntryProductIntroDetailSectionHeaderBinding entryProductIntroDetailSectionHeaderBinding) {
        this.rootView = constraintLayout;
        this.cards = linearLayout;
        this.header = entryProductIntroDetailSectionHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailHighlightMediumCardsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailHighlightMediumCardsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_highlight_medium_cards, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailHighlightMediumCardsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.cards;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.header))) != null) {
            return new EntryProductIntroDetailHighlightMediumCardsBinding((ConstraintLayout) view, linearLayout, EntryProductIntroDetailSectionHeaderBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
