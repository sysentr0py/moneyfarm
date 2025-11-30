package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceBranchDetailCostsComparisonBinding implements ViewBinding {
    public final TextView description;
    public final TextView footerLabel;
    public final ImageView illustration;
    private final LinearLayout rootView;
    public final EntryLifeInsuranceBranchDetailSectionHeaderBinding title;

    private EntryLifeInsuranceBranchDetailCostsComparisonBinding(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, EntryLifeInsuranceBranchDetailSectionHeaderBinding entryLifeInsuranceBranchDetailSectionHeaderBinding) {
        this.rootView = linearLayout;
        this.description = textView;
        this.footerLabel = textView2;
        this.illustration = imageView;
        this.title = entryLifeInsuranceBranchDetailSectionHeaderBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceBranchDetailCostsComparisonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceBranchDetailCostsComparisonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_branch_detail_costs_comparison, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceBranchDetailCostsComparisonBinding bind(View view) {
        View findChildViewById;
        int i = R.id.description;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.footerLabel;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.illustration;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title))) != null) {
                    return new EntryLifeInsuranceBranchDetailCostsComparisonBinding((LinearLayout) view, textView, textView2, imageView, EntryLifeInsuranceBranchDetailSectionHeaderBinding.bind(findChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
