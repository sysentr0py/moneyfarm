package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.SelectionDetailedView;

/* loaded from: classes9.dex */
public final class ScreenMfaRecoveryCodeSummaryBinding implements ViewBinding {
    public final ScrollView mfaLoginScrollContainer;
    public final CellFormItemSelectionDetailed mfaRecoveryCodeSummaryCheck;
    public final SelectionDetailedView mfaRecoveryCodeSummaryField;
    public final HeaderSimpleMarkdown mfaRecoveryCodeSummaryHeader;
    private final ScrollView rootView;

    private ScreenMfaRecoveryCodeSummaryBinding(ScrollView scrollView, ScrollView scrollView2, CellFormItemSelectionDetailed cellFormItemSelectionDetailed, SelectionDetailedView selectionDetailedView, HeaderSimpleMarkdown headerSimpleMarkdown) {
        this.rootView = scrollView;
        this.mfaLoginScrollContainer = scrollView2;
        this.mfaRecoveryCodeSummaryCheck = cellFormItemSelectionDetailed;
        this.mfaRecoveryCodeSummaryField = selectionDetailedView;
        this.mfaRecoveryCodeSummaryHeader = headerSimpleMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenMfaRecoveryCodeSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaRecoveryCodeSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_recovery_code_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaRecoveryCodeSummaryBinding bind(View view) {
        ScrollView scrollView = (ScrollView) view;
        int i = R.id.mfaRecoveryCodeSummaryCheck;
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = (CellFormItemSelectionDetailed) ViewBindings.findChildViewById(view, i);
        if (cellFormItemSelectionDetailed != null) {
            i = R.id.mfaRecoveryCodeSummaryField;
            SelectionDetailedView selectionDetailedView = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
            if (selectionDetailedView != null) {
                i = R.id.mfaRecoveryCodeSummaryHeader;
                HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
                if (headerSimpleMarkdown != null) {
                    return new ScreenMfaRecoveryCodeSummaryBinding(scrollView, scrollView, cellFormItemSelectionDetailed, selectionDetailedView, headerSimpleMarkdown);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
