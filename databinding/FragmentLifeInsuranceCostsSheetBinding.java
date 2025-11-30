package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.StickyCTAs;

/* loaded from: classes9.dex */
public final class FragmentLifeInsuranceCostsSheetBinding implements ViewBinding {
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final StickyCTAs stickyCTAs;

    private FragmentLifeInsuranceCostsSheetBinding(LinearLayout linearLayout, RecyclerView recyclerView, StickyCTAs stickyCTAs) {
        this.rootView = linearLayout;
        this.recyclerView = recyclerView;
        this.stickyCTAs = stickyCTAs;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLifeInsuranceCostsSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLifeInsuranceCostsSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_life_insurance_costs_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLifeInsuranceCostsSheetBinding bind(View view) {
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.stickyCTAs;
            StickyCTAs stickyCTAs = (StickyCTAs) ViewBindings.findChildViewById(view, i);
            if (stickyCTAs != null) {
                return new FragmentLifeInsuranceCostsSheetBinding((LinearLayout) view, recyclerView, stickyCTAs);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
