package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class EntryInvestmentsSectionTitleBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final LinkSimple sectionTitleCta;
    public final TextView sectionTitleTitle;

    private EntryInvestmentsSectionTitleBinding(LinearLayout linearLayout, LinkSimple linkSimple, TextView textView) {
        this.rootView = linearLayout;
        this.sectionTitleCta = linkSimple;
        this.sectionTitleTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsSectionTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsSectionTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_section_title, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsSectionTitleBinding bind(View view) {
        int i = R.id.section_title_cta;
        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
        if (linkSimple != null) {
            i = R.id.section_title_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new EntryInvestmentsSectionTitleBinding((LinearLayout) view, linkSimple, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
