package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.TagView;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DashboardViewHolderExtensions.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a@\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¨\u0006\u000f"}, d2 = {"addTag", "", "Lcom/google/android/material/chip/ChipGroup;", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "addNotification", "Landroid/view/ViewGroup;", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "label", "", "cta", "ctaListener", "Landroid/view/View$OnClickListener;", "cardListener", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DashboardViewHolderExtensionsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void addTag(ChipGroup chipGroup, UiModelTag model) {
        Intrinsics.checkNotNullParameter(chipGroup, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Context context = chipGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TagView tagView = new TagView(context, null, 2, 0 == true ? 1 : 0);
        tagView.setStyle(model.getStyle());
        DSExtensionsKt.setTextAndHideIfEmpty(tagView, model.getLabel());
        tagView.setIcon(model.getIconLeft(), model.getIconRight());
        chipGroup.addView(tagView);
    }

    public static /* synthetic */ void addNotification$default(ViewGroup viewGroup, NotificationType notificationType, CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, int i, Object obj) {
        if ((i & 4) != 0) {
            charSequence2 = null;
        }
        if ((i & 8) != 0) {
            onClickListener = null;
        }
        if ((i & 16) != 0) {
            onClickListener2 = null;
        }
        addNotification(viewGroup, notificationType, charSequence, charSequence2, onClickListener, onClickListener2);
    }

    public static final void addNotification(ViewGroup viewGroup, NotificationType type, CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NotificationView notificationView = new NotificationView(context, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView, type, false, false, 2, null);
        notificationView.setText(charSequence);
        notificationView.setCTA(charSequence2, onClickListener);
        if (onClickListener2 == null) {
            notificationView.dropClicks();
        } else {
            notificationView.setFullCardClick(onClickListener2);
        }
        viewGroup.addView(notificationView);
    }
}
