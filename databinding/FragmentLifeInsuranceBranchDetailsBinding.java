package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.segment.SegmentView;

/* loaded from: classes9.dex */
public final class FragmentLifeInsuranceBranchDetailsBinding implements ViewBinding {
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final SegmentView segmentView;

    private FragmentLifeInsuranceBranchDetailsBinding(LinearLayout linearLayout, RecyclerView recyclerView, SegmentView segmentView) {
        this.rootView = linearLayout;
        this.recyclerView = recyclerView;
        this.segmentView = segmentView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLifeInsuranceBranchDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLifeInsuranceBranchDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_life_insurance_branch_details, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLifeInsuranceBranchDetailsBinding bind(View view) {
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.segmentView;
            SegmentView segmentView = (SegmentView) ViewBindings.findChildViewById(view, i);
            if (segmentView != null) {
                return new FragmentLifeInsuranceBranchDetailsBinding((LinearLayout) view, recyclerView, segmentView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
