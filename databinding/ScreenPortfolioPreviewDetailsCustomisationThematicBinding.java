package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewDetailsCustomisationThematicBinding implements ViewBinding {
    public final ScreenPortfolioPreviewDetailsEntryBinding detailsEntry;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewDetailsCustomisationThematicBinding(LinearLayout linearLayout, ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding) {
        this.rootView = linearLayout;
        this.detailsEntry = screenPortfolioPreviewDetailsEntryBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewDetailsCustomisationThematicBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewDetailsCustomisationThematicBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_details_customisation_thematic, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewDetailsCustomisationThematicBinding bind(View view) {
        int i = R.id.detailsEntry;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            return new ScreenPortfolioPreviewDetailsCustomisationThematicBinding((LinearLayout) view, ScreenPortfolioPreviewDetailsEntryBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
