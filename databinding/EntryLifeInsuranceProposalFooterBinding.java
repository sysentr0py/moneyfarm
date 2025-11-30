package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceProposalFooterBinding implements ViewBinding {
    private final MarkdownView rootView;

    private EntryLifeInsuranceProposalFooterBinding(MarkdownView markdownView) {
        this.rootView = markdownView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MarkdownView getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceProposalFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceProposalFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_proposal_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceProposalFooterBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new EntryLifeInsuranceProposalFooterBinding((MarkdownView) view);
    }
}
