package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.FullScreenErrorState;

/* loaded from: classes9.dex */
public final class ScreenLifeInsurancePortfolioApplicationErrorBinding implements ViewBinding {
    public final FullScreenErrorState errorState;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;

    private ScreenLifeInsurancePortfolioApplicationErrorBinding(NestedScrollView nestedScrollView, FullScreenErrorState fullScreenErrorState, NestedScrollView nestedScrollView2) {
        this.rootView = nestedScrollView;
        this.errorState = fullScreenErrorState;
        this.scrollView = nestedScrollView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsurancePortfolioApplicationErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsurancePortfolioApplicationErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_portfolio_application_error, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsurancePortfolioApplicationErrorBinding bind(View view) {
        int i = R.id.errorState;
        FullScreenErrorState fullScreenErrorState = (FullScreenErrorState) ViewBindings.findChildViewById(view, i);
        if (fullScreenErrorState != null) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            return new ScreenLifeInsurancePortfolioApplicationErrorBinding(nestedScrollView, fullScreenErrorState, nestedScrollView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
