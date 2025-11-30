package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewDetailsInvestmentFocusBinding implements ViewBinding {
    public final ScreenPortfolioPreviewDetailsEntryBinding detailsEntry;
    public final NotificationView detailsEntryAlert;
    public final EntryEsgRatingFooterBinding detailsEntryEsgImpactFooter;
    private final LinearLayout rootView;

    private ScreenPortfolioPreviewDetailsInvestmentFocusBinding(LinearLayout linearLayout, ScreenPortfolioPreviewDetailsEntryBinding screenPortfolioPreviewDetailsEntryBinding, NotificationView notificationView, EntryEsgRatingFooterBinding entryEsgRatingFooterBinding) {
        this.rootView = linearLayout;
        this.detailsEntry = screenPortfolioPreviewDetailsEntryBinding;
        this.detailsEntryAlert = notificationView;
        this.detailsEntryEsgImpactFooter = entryEsgRatingFooterBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewDetailsInvestmentFocusBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewDetailsInvestmentFocusBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_details_investment_focus, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewDetailsInvestmentFocusBinding bind(View view) {
        View findChildViewById;
        int i = R.id.detailsEntry;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            ScreenPortfolioPreviewDetailsEntryBinding bind = ScreenPortfolioPreviewDetailsEntryBinding.bind(findChildViewById2);
            int i2 = R.id.detailsEntryAlert;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i2);
            if (notificationView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.detailsEntryEsgImpactFooter))) != null) {
                return new ScreenPortfolioPreviewDetailsInvestmentFocusBinding((LinearLayout) view, bind, notificationView, EntryEsgRatingFooterBinding.bind(findChildViewById));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
