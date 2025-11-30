package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class FragmentLifeInsuranceConsentSheetBinding implements ViewBinding {
    public final FragmentLifeInsuranceConsentSheetContentBinding content;
    public final FragmentLifeInsuranceConsentSheetErrorBinding error;
    public final LayerLoadingBinding loadingView;
    public final ButtonSimple primaryCta;
    private final ConstraintLayout rootView;
    public final ButtonSimple secondaryCta;
    public final FragmentLifeInsuranceConsentSheetSkeletonBinding skeleton;

    private FragmentLifeInsuranceConsentSheetBinding(ConstraintLayout constraintLayout, FragmentLifeInsuranceConsentSheetContentBinding fragmentLifeInsuranceConsentSheetContentBinding, FragmentLifeInsuranceConsentSheetErrorBinding fragmentLifeInsuranceConsentSheetErrorBinding, LayerLoadingBinding layerLoadingBinding, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, FragmentLifeInsuranceConsentSheetSkeletonBinding fragmentLifeInsuranceConsentSheetSkeletonBinding) {
        this.rootView = constraintLayout;
        this.content = fragmentLifeInsuranceConsentSheetContentBinding;
        this.error = fragmentLifeInsuranceConsentSheetErrorBinding;
        this.loadingView = layerLoadingBinding;
        this.primaryCta = buttonSimple;
        this.secondaryCta = buttonSimple2;
        this.skeleton = fragmentLifeInsuranceConsentSheetSkeletonBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLifeInsuranceConsentSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLifeInsuranceConsentSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_life_insurance_consent_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLifeInsuranceConsentSheetBinding bind(View view) {
        View findChildViewById;
        int i = R.id.content;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            FragmentLifeInsuranceConsentSheetContentBinding bind = FragmentLifeInsuranceConsentSheetContentBinding.bind(findChildViewById2);
            i = R.id.error;
            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById3 != null) {
                FragmentLifeInsuranceConsentSheetErrorBinding bind2 = FragmentLifeInsuranceConsentSheetErrorBinding.bind(findChildViewById3);
                i = R.id.loading_view;
                View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById4 != null) {
                    LayerLoadingBinding bind3 = LayerLoadingBinding.bind(findChildViewById4);
                    i = R.id.primaryCta;
                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                    if (buttonSimple != null) {
                        i = R.id.secondaryCta;
                        ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                        if (buttonSimple2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton))) != null) {
                            return new FragmentLifeInsuranceConsentSheetBinding((ConstraintLayout) view, bind, bind2, bind3, buttonSimple, buttonSimple2, FragmentLifeInsuranceConsentSheetSkeletonBinding.bind(findChildViewById));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
