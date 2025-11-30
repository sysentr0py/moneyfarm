package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class UiComponentSelectionOptionSkeletonBinding implements ViewBinding {
    public final CardView card;
    private final CardView rootView;
    public final ConstraintLayout skeleton;
    public final View skeleton1;
    public final View skeleton2;
    public final View skeleton3;
    public final ShimmerLayout skeletonContainerView;

    private UiComponentSelectionOptionSkeletonBinding(CardView cardView, CardView cardView2, ConstraintLayout constraintLayout, View view, View view2, View view3, ShimmerLayout shimmerLayout) {
        this.rootView = cardView;
        this.card = cardView2;
        this.skeleton = constraintLayout;
        this.skeleton1 = view;
        this.skeleton2 = view2;
        this.skeleton3 = view3;
        this.skeletonContainerView = shimmerLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static UiComponentSelectionOptionSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSelectionOptionSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_selection_option_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSelectionOptionSkeletonBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        CardView cardView = (CardView) view;
        int i = R.id.skeleton;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.skeleton2))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.skeleton3))) != null) {
            i = R.id.skeleton_container_view;
            ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
            if (shimmerLayout != null) {
                return new UiComponentSelectionOptionSkeletonBinding(cardView, cardView, constraintLayout, findChildViewById, findChildViewById2, findChildViewById3, shimmerLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
