package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentSegmentViewItemBinding implements ViewBinding {
    public final LinearLayout contentsWrapper;
    private final MaterialCardView rootView;
    public final TextView subtitle;
    public final TextView title;
    public final MaterialCardView uiComponentButtonSegment;

    private UiComponentSegmentViewItemBinding(MaterialCardView materialCardView, LinearLayout linearLayout, TextView textView, TextView textView2, MaterialCardView materialCardView2) {
        this.rootView = materialCardView;
        this.contentsWrapper = linearLayout;
        this.subtitle = textView;
        this.title = textView2;
        this.uiComponentButtonSegment = materialCardView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static UiComponentSegmentViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSegmentViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_segment_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSegmentViewItemBinding bind(View view) {
        int i = R.id.contents_wrapper;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.subtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    MaterialCardView materialCardView = (MaterialCardView) view;
                    return new UiComponentSegmentViewItemBinding(materialCardView, linearLayout, textView, textView2, materialCardView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
