package com.moneyfarm.designSystem.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.designSystem.R;

/* loaded from: classes9.dex */
public final class UiComponentMarkdownParagraphBinding implements ViewBinding {
    private final TextView rootView;

    private UiComponentMarkdownParagraphBinding(TextView textView) {
        this.rootView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static UiComponentMarkdownParagraphBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMarkdownParagraphBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_markdown_paragraph, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMarkdownParagraphBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentMarkdownParagraphBinding((TextView) view);
    }
}
