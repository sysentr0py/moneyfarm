package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.FullScreenErrorState;

/* loaded from: classes9.dex */
public final class FragmentLifeInsuranceConsentSheetErrorBinding implements ViewBinding {
    private final FullScreenErrorState rootView;

    private FragmentLifeInsuranceConsentSheetErrorBinding(FullScreenErrorState fullScreenErrorState) {
        this.rootView = fullScreenErrorState;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FullScreenErrorState getRoot() {
        return this.rootView;
    }

    public static FragmentLifeInsuranceConsentSheetErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLifeInsuranceConsentSheetErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_life_insurance_consent_sheet_error, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLifeInsuranceConsentSheetErrorBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new FragmentLifeInsuranceConsentSheetErrorBinding((FullScreenErrorState) view);
    }
}
