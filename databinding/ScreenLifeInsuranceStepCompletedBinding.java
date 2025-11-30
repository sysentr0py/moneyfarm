package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LizardPageHeader;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenLifeInsuranceStepCompletedBinding implements ViewBinding {
    public final ScreenLifeInsuranceContactUsSectionBinding contactUs;
    public final LinearLayout container;
    public final ButtonSimple cta;
    public final LizardPageHeader header;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;

    private ScreenLifeInsuranceStepCompletedBinding(NestedScrollView nestedScrollView, ScreenLifeInsuranceContactUsSectionBinding screenLifeInsuranceContactUsSectionBinding, LinearLayout linearLayout, ButtonSimple buttonSimple, LizardPageHeader lizardPageHeader, NestedScrollView nestedScrollView2) {
        this.rootView = nestedScrollView;
        this.contactUs = screenLifeInsuranceContactUsSectionBinding;
        this.container = linearLayout;
        this.cta = buttonSimple;
        this.header = lizardPageHeader;
        this.scrollView = nestedScrollView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsuranceStepCompletedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsuranceStepCompletedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_step_completed, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsuranceStepCompletedBinding bind(View view) {
        int i = R.id.contactUs;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            ScreenLifeInsuranceContactUsSectionBinding bind = ScreenLifeInsuranceContactUsSectionBinding.bind(findChildViewById);
            i = R.id.container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.cta;
                ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                if (buttonSimple != null) {
                    i = R.id.header;
                    LizardPageHeader lizardPageHeader = (LizardPageHeader) ViewBindings.findChildViewById(view, i);
                    if (lizardPageHeader != null) {
                        NestedScrollView nestedScrollView = (NestedScrollView) view;
                        return new ScreenLifeInsuranceStepCompletedBinding(nestedScrollView, bind, linearLayout, buttonSimple, lizardPageHeader, nestedScrollView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
