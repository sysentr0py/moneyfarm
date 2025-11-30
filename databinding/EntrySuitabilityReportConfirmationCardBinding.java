package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.SelectionDetailedViewMarkdown;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class EntrySuitabilityReportConfirmationCardBinding implements ViewBinding {
    public final SelectionDetailedViewMarkdown checkbox;
    public final NotificationView error;
    private final ConstraintLayout rootView;
    public final ShimmerLayout skeleton;

    private EntrySuitabilityReportConfirmationCardBinding(ConstraintLayout constraintLayout, SelectionDetailedViewMarkdown selectionDetailedViewMarkdown, NotificationView notificationView, ShimmerLayout shimmerLayout) {
        this.rootView = constraintLayout;
        this.checkbox = selectionDetailedViewMarkdown;
        this.error = notificationView;
        this.skeleton = shimmerLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EntrySuitabilityReportConfirmationCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntrySuitabilityReportConfirmationCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_suitability_report_confirmation_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntrySuitabilityReportConfirmationCardBinding bind(View view) {
        int i = R.id.checkbox;
        SelectionDetailedViewMarkdown selectionDetailedViewMarkdown = (SelectionDetailedViewMarkdown) ViewBindings.findChildViewById(view, i);
        if (selectionDetailedViewMarkdown != null) {
            i = R.id.error;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
            if (notificationView != null) {
                i = R.id.skeleton;
                ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                if (shimmerLayout != null) {
                    return new EntrySuitabilityReportConfirmationCardBinding((ConstraintLayout) view, selectionDetailedViewMarkdown, notificationView, shimmerLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
