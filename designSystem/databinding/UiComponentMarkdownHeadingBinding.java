package com.moneyfarm.designSystem.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.designSystem.R;

/* loaded from: classes9.dex */
public final class UiComponentMarkdownHeadingBinding implements ViewBinding {
    private final TextView rootView;

    private UiComponentMarkdownHeadingBinding(TextView textView) {
        this.rootView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static UiComponentMarkdownHeadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMarkdownHeadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_markdown_heading, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMarkdownHeadingBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentMarkdownHeadingBinding((TextView) view);
    }
}
