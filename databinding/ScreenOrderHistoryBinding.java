package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenOrderHistoryBinding implements ViewBinding {
    public final LinearProgressIndicator appendProgress;
    public final ComposeView ordersEmptyState;
    public final LinearProgressIndicator prependProgress;
    public final RecyclerView recyclerViewData;
    private final FrameLayout rootView;

    private ScreenOrderHistoryBinding(FrameLayout frameLayout, LinearProgressIndicator linearProgressIndicator, ComposeView composeView, LinearProgressIndicator linearProgressIndicator2, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.appendProgress = linearProgressIndicator;
        this.ordersEmptyState = composeView;
        this.prependProgress = linearProgressIndicator2;
        this.recyclerViewData = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ScreenOrderHistoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenOrderHistoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_order_history, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenOrderHistoryBinding bind(View view) {
        int i = R.id.append_progress;
        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(view, i);
        if (linearProgressIndicator != null) {
            i = R.id.ordersEmptyState;
            ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
            if (composeView != null) {
                i = R.id.prepend_progress;
                LinearProgressIndicator linearProgressIndicator2 = (LinearProgressIndicator) ViewBindings.findChildViewById(view, i);
                if (linearProgressIndicator2 != null) {
                    i = R.id.recyclerViewData;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        return new ScreenOrderHistoryBinding((FrameLayout) view, linearProgressIndicator, composeView, linearProgressIndicator2, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
