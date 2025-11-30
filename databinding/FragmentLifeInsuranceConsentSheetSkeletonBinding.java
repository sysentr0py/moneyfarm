package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class FragmentLifeInsuranceConsentSheetSkeletonBinding implements ViewBinding {
    private final ShimmerLayout rootView;

    private FragmentLifeInsuranceConsentSheetSkeletonBinding(ShimmerLayout shimmerLayout) {
        this.rootView = shimmerLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ShimmerLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLifeInsuranceConsentSheetSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLifeInsuranceConsentSheetSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_life_insurance_consent_sheet_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLifeInsuranceConsentSheetSkeletonBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new FragmentLifeInsuranceConsentSheetSkeletonBinding((ShimmerLayout) view);
    }
}
