package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.ScrollableSelection;

/* loaded from: classes9.dex */
public final class ScreenSippTransfersTermsBinding implements ViewBinding {
    private final ConstraintLayout rootView;
    public final CellSelectionDetailed sippTransferTermsCheckbox;
    public final ScrollableSelection sippTransferTermsContent;
    public final HeaderSimpleMarkdown sippTransferTermsHeader;

    private ScreenSippTransfersTermsBinding(ConstraintLayout constraintLayout, CellSelectionDetailed cellSelectionDetailed, ScrollableSelection scrollableSelection, HeaderSimpleMarkdown headerSimpleMarkdown) {
        this.rootView = constraintLayout;
        this.sippTransferTermsCheckbox = cellSelectionDetailed;
        this.sippTransferTermsContent = scrollableSelection;
        this.sippTransferTermsHeader = headerSimpleMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSippTransfersTermsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSippTransfersTermsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_sipp_transfers_terms, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSippTransfersTermsBinding bind(View view) {
        int i = R.id.sippTransferTermsCheckbox;
        CellSelectionDetailed cellSelectionDetailed = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
        if (cellSelectionDetailed != null) {
            i = R.id.sippTransferTermsContent;
            ScrollableSelection scrollableSelection = (ScrollableSelection) ViewBindings.findChildViewById(view, i);
            if (scrollableSelection != null) {
                i = R.id.sippTransferTermsHeader;
                HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
                if (headerSimpleMarkdown != null) {
                    return new ScreenSippTransfersTermsBinding((ConstraintLayout) view, cellSelectionDetailed, scrollableSelection, headerSimpleMarkdown);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
