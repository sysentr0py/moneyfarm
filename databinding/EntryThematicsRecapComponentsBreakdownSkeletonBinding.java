package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class EntryThematicsRecapComponentsBreakdownSkeletonBinding implements ViewBinding {
    public final CardView expectedReturnsCard;
    private final LinearLayout rootView;
    public final ConstraintLayout skeleton;
    public final View skeleton10;
    public final View skeleton7;
    public final View skeleton8;
    public final View skeleton9;
    public final ShimmerLayout skeletonContainerView;

    private EntryThematicsRecapComponentsBreakdownSkeletonBinding(LinearLayout linearLayout, CardView cardView, ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, ShimmerLayout shimmerLayout) {
        this.rootView = linearLayout;
        this.expectedReturnsCard = cardView;
        this.skeleton = constraintLayout;
        this.skeleton10 = view;
        this.skeleton7 = view2;
        this.skeleton8 = view3;
        this.skeleton9 = view4;
        this.skeletonContainerView = shimmerLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryThematicsRecapComponentsBreakdownSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryThematicsRecapComponentsBreakdownSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_thematics_recap_components_breakdown_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryThematicsRecapComponentsBreakdownSkeletonBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.expectedReturnsCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.skeleton;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton10))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.skeleton7))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.skeleton8))) != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.skeleton9))) != null) {
                i = R.id.skeleton_container_view;
                ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                if (shimmerLayout != null) {
                    return new EntryThematicsRecapComponentsBreakdownSkeletonBinding((LinearLayout) view, cardView, constraintLayout, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4, shimmerLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
