package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentScreenFlowIntroBinding implements ViewBinding {
    private final ScrollView rootView;
    public final TextView subtitle;
    public final TextView title;
    public final View titleDivider;

    private UiComponentScreenFlowIntroBinding(ScrollView scrollView, TextView textView, TextView textView2, View view) {
        this.rootView = scrollView;
        this.subtitle = textView;
        this.title = textView2;
        this.titleDivider = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static UiComponentScreenFlowIntroBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentScreenFlowIntroBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_screen_flow_intro, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentScreenFlowIntroBinding bind(View view) {
        View findChildViewById;
        int i = R.id.subtitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.title;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleDivider))) != null) {
                return new UiComponentScreenFlowIntroBinding((ScrollView) view, textView, textView2, findChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
