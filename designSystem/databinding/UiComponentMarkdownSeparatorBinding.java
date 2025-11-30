package com.moneyfarm.designSystem.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.designSystem.R;

/* loaded from: classes9.dex */
public final class UiComponentMarkdownSeparatorBinding implements ViewBinding {
    private final View rootView;

    private UiComponentMarkdownSeparatorBinding(View view) {
        this.rootView = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static UiComponentMarkdownSeparatorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMarkdownSeparatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_markdown_separator, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMarkdownSeparatorBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentMarkdownSeparatorBinding(view);
    }
}
