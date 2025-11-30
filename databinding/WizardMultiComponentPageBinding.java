package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class WizardMultiComponentPageBinding implements ViewBinding {
    public final LinearLayout contentWrapper;
    private final ScrollView rootView;
    public final ScrollView scrollContainer;

    private WizardMultiComponentPageBinding(ScrollView scrollView, LinearLayout linearLayout, ScrollView scrollView2) {
        this.rootView = scrollView;
        this.contentWrapper = linearLayout;
        this.scrollContainer = scrollView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static WizardMultiComponentPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WizardMultiComponentPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wizard_multi_component_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WizardMultiComponentPageBinding bind(View view) {
        int i = R.id.contentWrapper;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            ScrollView scrollView = (ScrollView) view;
            return new WizardMultiComponentPageBinding(scrollView, linearLayout, scrollView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
