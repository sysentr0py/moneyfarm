package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentHeaderCommonTextBinding implements ViewBinding {
    public final TextView caption;
    public final View captionDivider;
    private final View rootView;
    public final TextView subtitle;
    public final TextView title;
    public final View titleDivider;

    private UiComponentHeaderCommonTextBinding(View view, TextView textView, View view2, TextView textView2, TextView textView3, View view3) {
        this.rootView = view;
        this.caption = textView;
        this.captionDivider = view2;
        this.subtitle = textView2;
        this.title = textView3;
        this.titleDivider = view3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static UiComponentHeaderCommonTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ui_component_header_common_text, viewGroup);
        return bind(viewGroup);
    }

    public static UiComponentHeaderCommonTextBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.caption;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.captionDivider))) != null) {
            i = R.id.subtitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.title;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.titleDivider))) != null) {
                    return new UiComponentHeaderCommonTextBinding(view, textView, findChildViewById, textView2, textView3, findChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
