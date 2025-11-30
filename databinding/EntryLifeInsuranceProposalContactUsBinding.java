package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.InfoSmallCard;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceProposalContactUsBinding implements ViewBinding {
    private final InfoSmallCard rootView;

    private EntryLifeInsuranceProposalContactUsBinding(InfoSmallCard infoSmallCard) {
        this.rootView = infoSmallCard;
    }

    @Override // androidx.viewbinding.ViewBinding
    public InfoSmallCard getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceProposalContactUsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceProposalContactUsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_proposal_contact_us, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceProposalContactUsBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryLifeInsuranceProposalContactUsBinding((InfoSmallCard) view);
    }
}
