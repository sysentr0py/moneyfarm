package com.moneyfarm.designSystem.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.NotificationView;

/* loaded from: classes9.dex */
public final class UiComponentMarkdownAlertBinding implements ViewBinding {
    private final NotificationView rootView;

    private UiComponentMarkdownAlertBinding(NotificationView notificationView) {
        this.rootView = notificationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NotificationView getRoot() {
        return this.rootView;
    }

    public static UiComponentMarkdownAlertBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentMarkdownAlertBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_markdown_alert, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentMarkdownAlertBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentMarkdownAlertBinding((NotificationView) view);
    }
}
