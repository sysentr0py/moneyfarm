package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;

/* loaded from: classes9.dex */
public final class EntryInvestibleCashNotificationBinding implements ViewBinding {
    public final NotificationView notification;
    private final NotificationView rootView;

    private EntryInvestibleCashNotificationBinding(NotificationView notificationView, NotificationView notificationView2) {
        this.rootView = notificationView;
        this.notification = notificationView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NotificationView getRoot() {
        return this.rootView;
    }

    public static EntryInvestibleCashNotificationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestibleCashNotificationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investible_cash_notification, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestibleCashNotificationBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        NotificationView notificationView = (NotificationView) view;
        return new EntryInvestibleCashNotificationBinding(notificationView, notificationView);
    }
}
