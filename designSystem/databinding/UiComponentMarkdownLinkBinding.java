package com.moneyfarm.designSystem.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class UiComponentMarkdownLinkBinding implements ViewBinding {
    private final LinkSimple rootView;

    private UiComponentMarkdownLinkBinding(LinkSimple linkSimple) {
        this.rootView = linkSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinkSimple getRoot() {
        return this.rootView;
    }

    public static UiComponentMarkdownLinkBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMarkdownLinkBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_markdown_link, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMarkdownLinkBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentMarkdownLinkBinding((LinkSimple) view);
    }
}
