package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.FaqList;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailFaqsBinding implements ViewBinding {
    public final FaqList faqList;
    public final EntryProductIntroDetailSectionHeaderBinding header;
    private final LinearLayout rootView;

    private EntryProductIntroDetailFaqsBinding(LinearLayout linearLayout, FaqList faqList, EntryProductIntroDetailSectionHeaderBinding entryProductIntroDetailSectionHeaderBinding) {
        this.rootView = linearLayout;
        this.faqList = faqList;
        this.header = entryProductIntroDetailSectionHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailFaqsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailFaqsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_faqs, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailFaqsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.faq_list;
        FaqList faqList = (FaqList) ViewBindings.findChildViewById(view, i);
        if (faqList != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.header))) != null) {
            return new EntryProductIntroDetailFaqsBinding((LinearLayout) view, faqList, EntryProductIntroDetailSectionHeaderBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
