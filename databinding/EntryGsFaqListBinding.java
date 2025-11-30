package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.FaqList;

/* loaded from: classes9.dex */
public final class EntryGsFaqListBinding implements ViewBinding {
    public final FaqList faqList;
    public final TextView header;
    private final LinearLayout rootView;

    private EntryGsFaqListBinding(LinearLayout linearLayout, FaqList faqList, TextView textView) {
        this.rootView = linearLayout;
        this.faqList = faqList;
        this.header = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsFaqListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsFaqListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_faq_list, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsFaqListBinding bind(View view) {
        int i = R.id.faq_list;
        FaqList faqList = (FaqList) ViewBindings.findChildViewById(view, i);
        if (faqList != null) {
            i = R.id.header;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new EntryGsFaqListBinding((LinearLayout) view, faqList, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
