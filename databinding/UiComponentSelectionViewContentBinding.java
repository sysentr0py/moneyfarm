package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.PrivateTextView;

/* loaded from: classes9.dex */
public final class UiComponentSelectionViewContentBinding implements ViewBinding {
    public final View dividerHeaderText;
    public final View dividerTextFooter;
    public final PrivateTextView footer;
    public final PrivateTextView header;
    private final LinearLayout rootView;
    public final TextView text;
    public final LinearLayout uiComponentSelectionViewContent;

    private UiComponentSelectionViewContentBinding(LinearLayout linearLayout, View view, View view2, PrivateTextView privateTextView, PrivateTextView privateTextView2, TextView textView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.dividerHeaderText = view;
        this.dividerTextFooter = view2;
        this.footer = privateTextView;
        this.header = privateTextView2;
        this.text = textView;
        this.uiComponentSelectionViewContent = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentSelectionViewContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSelectionViewContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_selection_view_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSelectionViewContentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.dividerHeaderText;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerTextFooter))) != null) {
            i = R.id.footer;
            PrivateTextView privateTextView = (PrivateTextView) ViewBindings.findChildViewById(view, i);
            if (privateTextView != null) {
                i = R.id.header;
                PrivateTextView privateTextView2 = (PrivateTextView) ViewBindings.findChildViewById(view, i);
                if (privateTextView2 != null) {
                    i = R.id.text;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new UiComponentSelectionViewContentBinding(linearLayout, findChildViewById2, findChildViewById, privateTextView, privateTextView2, textView, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
