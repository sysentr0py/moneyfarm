package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;

/* loaded from: classes9.dex */
public final class FragmentLifeInsuranceConsentItemBinding implements ViewBinding {
    public final CellFormItemSelectionDetailed checkbox;
    public final TextView description;
    private final LinearLayout rootView;
    public final TextView title;

    private FragmentLifeInsuranceConsentItemBinding(LinearLayout linearLayout, CellFormItemSelectionDetailed cellFormItemSelectionDetailed, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.checkbox = cellFormItemSelectionDetailed;
        this.description = textView;
        this.title = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLifeInsuranceConsentItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLifeInsuranceConsentItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_life_insurance_consent_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLifeInsuranceConsentItemBinding bind(View view) {
        int i = R.id.checkbox;
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = (CellFormItemSelectionDetailed) ViewBindings.findChildViewById(view, i);
        if (cellFormItemSelectionDetailed != null) {
            i = R.id.description;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new FragmentLifeInsuranceConsentItemBinding((LinearLayout) view, cellFormItemSelectionDetailed, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
