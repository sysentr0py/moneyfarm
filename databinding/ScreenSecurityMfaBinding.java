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
public final class ScreenSecurityMfaBinding implements ViewBinding {
    public final LinearLayout mfaEnrollments;
    public final NotificationView mfaState;
    private final LinearLayout rootView;

    private ScreenSecurityMfaBinding(LinearLayout linearLayout, LinearLayout linearLayout2, NotificationView notificationView) {
        this.rootView = linearLayout;
        this.mfaEnrollments = linearLayout2;
        this.mfaState = notificationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSecurityMfaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSecurityMfaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_security_mfa, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSecurityMfaBinding bind(View view) {
        int i = R.id.mfaEnrollments;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.mfaState;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
            if (notificationView != null) {
                return new ScreenSecurityMfaBinding((LinearLayout) view, linearLayout, notificationView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
