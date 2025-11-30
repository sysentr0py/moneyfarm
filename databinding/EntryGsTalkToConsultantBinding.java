package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.InfoMediumCard;

/* loaded from: classes9.dex */
public final class EntryGsTalkToConsultantBinding implements ViewBinding {
    public final InfoMediumCard productTalkToCard;
    private final LinearLayout rootView;

    private EntryGsTalkToConsultantBinding(LinearLayout linearLayout, InfoMediumCard infoMediumCard) {
        this.rootView = linearLayout;
        this.productTalkToCard = infoMediumCard;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsTalkToConsultantBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsTalkToConsultantBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_talk_to_consultant, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsTalkToConsultantBinding bind(View view) {
        int i = R.id.product_talk_to_card;
        InfoMediumCard infoMediumCard = (InfoMediumCard) ViewBindings.findChildViewById(view, i);
        if (infoMediumCard != null) {
            return new EntryGsTalkToConsultantBinding((LinearLayout) view, infoMediumCard);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
