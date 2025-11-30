package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.ChevronView;

/* loaded from: classes9.dex */
public final class UiComponentInputFieldBinding implements ViewBinding {
    public final ImageView icon;
    public final EditText input;
    private final LinearLayout rootView;
    public final ChevronView state;
    public final TextView symbolLeft;
    public final LinearLayout uiComponentInputField;

    private UiComponentInputFieldBinding(LinearLayout linearLayout, ImageView imageView, EditText editText, ChevronView chevronView, TextView textView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.icon = imageView;
        this.input = editText;
        this.state = chevronView;
        this.symbolLeft = textView;
        this.uiComponentInputField = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentInputFieldBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentInputFieldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_input_field, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentInputFieldBinding bind(View view) {
        int i = R.id.icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.input;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
            if (editText != null) {
                i = R.id.state;
                ChevronView chevronView = (ChevronView) ViewBindings.findChildViewById(view, i);
                if (chevronView != null) {
                    i = R.id.symbolLeft;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new UiComponentInputFieldBinding(linearLayout, imageView, editText, chevronView, textView, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
