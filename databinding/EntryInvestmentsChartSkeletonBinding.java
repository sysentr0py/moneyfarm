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
public final class EntryInvestmentsChartSkeletonBinding implements ViewBinding {
    private final CardView rootView;
    public final ConstraintLayout skeleton;
    public final View skeleton1;
    public final View skeleton10;
    public final View skeleton2;
    public final View skeleton3;
    public final View skeleton4;
    public final View skeleton5;
    public final View skeleton6;
    public final View skeleton7;
    public final View skeleton8;
    public final View skeleton9;
    public final ShimmerLayout skeletonContainerView;

    private EntryInvestmentsChartSkeletonBinding(CardView cardView, ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10, ShimmerLayout shimmerLayout) {
        this.rootView = cardView;
        this.skeleton = constraintLayout;
        this.skeleton1 = view;
        this.skeleton10 = view2;
        this.skeleton2 = view3;
        this.skeleton3 = view4;
        this.skeleton4 = view5;
        this.skeleton5 = view6;
        this.skeleton6 = view7;
        this.skeleton7 = view8;
        this.skeleton8 = view9;
        this.skeleton9 = view10;
        this.skeletonContainerView = shimmerLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsChartSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsChartSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_chart_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsChartSkeletonBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        View findChildViewById6;
        View findChildViewById7;
        View findChildViewById8;
        View findChildViewById9;
        View findChildViewById10;
        int i = R.id.skeleton;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.skeleton10))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.skeleton2))) != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.skeleton3))) != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.skeleton4))) != null && (findChildViewById6 = ViewBindings.findChildViewById(view, (i = R.id.skeleton5))) != null && (findChildViewById7 = ViewBindings.findChildViewById(view, (i = R.id.skeleton6))) != null && (findChildViewById8 = ViewBindings.findChildViewById(view, (i = R.id.skeleton7))) != null && (findChildViewById9 = ViewBindings.findChildViewById(view, (i = R.id.skeleton8))) != null && (findChildViewById10 = ViewBindings.findChildViewById(view, (i = R.id.skeleton9))) != null) {
            i = R.id.skeleton_container_view;
            ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
            if (shimmerLayout != null) {
                return new EntryInvestmentsChartSkeletonBinding((CardView) view, constraintLayout, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4, findChildViewById5, findChildViewById6, findChildViewById7, findChildViewById8, findChildViewById9, findChildViewById10, shimmerLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
