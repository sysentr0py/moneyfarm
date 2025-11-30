package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;

/* loaded from: classes9.dex */
public final class EntryThematicsRecapSuitabilityErrorBinding implements ViewBinding {
    public final NotificationView error;
    private final FrameLayout rootView;

    private EntryThematicsRecapSuitabilityErrorBinding(FrameLayout frameLayout, NotificationView notificationView) {
        this.rootView = frameLayout;
        this.error = notificationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static EntryThematicsRecapSuitabilityErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryThematicsRecapSuitabilityErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_thematics_recap_suitability_error, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryThematicsRecapSuitabilityErrorBinding bind(View view) {
        int i = R.id.error;
        NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
        if (notificationView != null) {
            return new EntryThematicsRecapSuitabilityErrorBinding((FrameLayout) view, notificationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
