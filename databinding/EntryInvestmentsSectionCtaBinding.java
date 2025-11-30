package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class EntryInvestmentsSectionCtaBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final LinkSimple sectionCta;

    private EntryInvestmentsSectionCtaBinding(LinearLayout linearLayout, LinkSimple linkSimple) {
        this.rootView = linearLayout;
        this.sectionCta = linkSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsSectionCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsSectionCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_section_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsSectionCtaBinding bind(View view) {
        int i = R.id.section_cta;
        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
        if (linkSimple != null) {
            return new EntryInvestmentsSectionCtaBinding((LinearLayout) view, linkSimple);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
