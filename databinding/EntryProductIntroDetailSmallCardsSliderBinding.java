package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailSmallCardsSliderBinding implements ViewBinding {
    public final EntryProductIntroDetailSectionHeaderBinding header;
    private final LinearLayout rootView;
    public final RecyclerView scrollableContent;

    private EntryProductIntroDetailSmallCardsSliderBinding(LinearLayout linearLayout, EntryProductIntroDetailSectionHeaderBinding entryProductIntroDetailSectionHeaderBinding, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.header = entryProductIntroDetailSectionHeaderBinding;
        this.scrollableContent = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailSmallCardsSliderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailSmallCardsSliderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_small_cards_slider, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailSmallCardsSliderBinding bind(View view) {
        int i = R.id.header;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            EntryProductIntroDetailSectionHeaderBinding bind = EntryProductIntroDetailSectionHeaderBinding.bind(findChildViewById);
            int i2 = R.id.scrollableContent;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
            if (recyclerView != null) {
                return new EntryProductIntroDetailSmallCardsSliderBinding((LinearLayout) view, bind, recyclerView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
