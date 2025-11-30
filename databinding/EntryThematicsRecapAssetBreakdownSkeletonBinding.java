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
import com.moneyfarm.ui.HeaderSimple;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class EntryThematicsRecapAssetBreakdownSkeletonBinding implements ViewBinding {
    public final CardView expectedReturnsCard;
    private final LinearLayout rootView;
    public final ConstraintLayout skeleton;
    public final View skeleton1;
    public final View skeleton2;
    public final View skeleton3;
    public final View skeleton4;
    public final View skeleton5;
    public final ShimmerLayout skeletonContainerView;
    public final HeaderSimple skeletonThematicsRecapHolderTitle;

    private EntryThematicsRecapAssetBreakdownSkeletonBinding(LinearLayout linearLayout, CardView cardView, ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, View view5, ShimmerLayout shimmerLayout, HeaderSimple headerSimple) {
        this.rootView = linearLayout;
        this.expectedReturnsCard = cardView;
        this.skeleton = constraintLayout;
        this.skeleton1 = view;
        this.skeleton2 = view2;
        this.skeleton3 = view3;
        this.skeleton4 = view4;
        this.skeleton5 = view5;
        this.skeletonContainerView = shimmerLayout;
        this.skeletonThematicsRecapHolderTitle = headerSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryThematicsRecapAssetBreakdownSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryThematicsRecapAssetBreakdownSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_thematics_recap_asset_breakdown_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryThematicsRecapAssetBreakdownSkeletonBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        int i = R.id.expectedReturnsCard;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.skeleton;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.skeleton2))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.skeleton3))) != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.skeleton4))) != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.skeleton5))) != null) {
                i = R.id.skeleton_container_view;
                ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                if (shimmerLayout != null) {
                    i = R.id.skeletonThematicsRecapHolderTitle;
                    HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
                    if (headerSimple != null) {
                        return new EntryThematicsRecapAssetBreakdownSkeletonBinding((LinearLayout) view, cardView, constraintLayout, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4, findChildViewById5, shimmerLayout, headerSimple);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
