package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class UiComponentSegmentViewBinding implements ViewBinding {
    private final MaterialCardView rootView;
    public final MaterialCardView uiComponentButtonSegment;
    public final RelativeLayout uiComponentSegmentContainer;
    public final LinearLayout uiComponentSegmentDividersContainer;
    public final LinearLayout uiComponentSegmentItemsContainer;
    public final MaterialCardView uiComponentSegmentSelector;

    private UiComponentSegmentViewBinding(MaterialCardView materialCardView, MaterialCardView materialCardView2, RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, MaterialCardView materialCardView3) {
        this.rootView = materialCardView;
        this.uiComponentButtonSegment = materialCardView2;
        this.uiComponentSegmentContainer = relativeLayout;
        this.uiComponentSegmentDividersContainer = linearLayout;
        this.uiComponentSegmentItemsContainer = linearLayout2;
        this.uiComponentSegmentSelector = materialCardView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static UiComponentSegmentViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSegmentViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_segment_view, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSegmentViewBinding bind(View view) {
        MaterialCardView materialCardView = (MaterialCardView) view;
        int i = R.id.ui_component_segment_container;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
        if (relativeLayout != null) {
            i = R.id.ui_component_segment_dividers_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.ui_component_segment_items_container;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.ui_component_segment_selector;
                    MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(view, i);
                    if (materialCardView2 != null) {
                        return new UiComponentSegmentViewBinding(materialCardView, materialCardView, relativeLayout, linearLayout, linearLayout2, materialCardView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
