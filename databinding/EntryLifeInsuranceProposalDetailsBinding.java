package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceProposalDetailsBinding implements ViewBinding {
    private final LinearLayout rootView;

    private EntryLifeInsuranceProposalDetailsBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceProposalDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceProposalDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_proposal_details, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceProposalDetailsBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryLifeInsuranceProposalDetailsBinding((LinearLayout) view);
    }
}
