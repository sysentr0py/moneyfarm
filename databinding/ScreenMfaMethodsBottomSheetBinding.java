package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;

/* loaded from: classes9.dex */
public final class ScreenMfaMethodsBottomSheetBinding implements ViewBinding {
    public final MarkdownView mfaMethodsCaption;
    public final LinearLayout mfaMethodsEntries;
    public final TextView mfaMethodsTitle;
    private final LinearLayout rootView;

    private ScreenMfaMethodsBottomSheetBinding(LinearLayout linearLayout, MarkdownView markdownView, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.mfaMethodsCaption = markdownView;
        this.mfaMethodsEntries = linearLayout2;
        this.mfaMethodsTitle = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenMfaMethodsBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaMethodsBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_methods_bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaMethodsBottomSheetBinding bind(View view) {
        int i = R.id.mfaMethodsCaption;
        MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
        if (markdownView != null) {
            i = R.id.mfaMethodsEntries;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.mfaMethodsTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new ScreenMfaMethodsBottomSheetBinding((LinearLayout) view, markdownView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
