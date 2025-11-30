package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryProductIntroDetailFeesTableBinding implements ViewBinding {
    public final ComposeView content;
    public final EntryProductIntroDetailSectionHeaderBinding header;
    private final LinearLayout rootView;

    private EntryProductIntroDetailFeesTableBinding(LinearLayout linearLayout, ComposeView composeView, EntryProductIntroDetailSectionHeaderBinding entryProductIntroDetailSectionHeaderBinding) {
        this.rootView = linearLayout;
        this.content = composeView;
        this.header = entryProductIntroDetailSectionHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryProductIntroDetailFeesTableBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryProductIntroDetailFeesTableBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_product_intro_detail_fees_table, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryProductIntroDetailFeesTableBinding bind(View view) {
        View findChildViewById;
        int i = R.id.content;
        ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
        if (composeView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.header))) != null) {
            return new EntryProductIntroDetailFeesTableBinding((LinearLayout) view, composeView, EntryProductIntroDetailSectionHeaderBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
