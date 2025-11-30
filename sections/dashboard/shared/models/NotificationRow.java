package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.common.ViewHolderNotification;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationRow.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/NotificationRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "notification", "Lcom/moneyfarm/ui/common/ViewHolderNotification$Notification;", "<init>", "(Lcom/moneyfarm/ui/common/ViewHolderNotification$Notification;)V", "getNotification", "()Lcom/moneyfarm/ui/common/ViewHolderNotification$Notification;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class NotificationRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final ViewHolderNotification.Notification notification;

    public static /* synthetic */ NotificationRow copy$default(NotificationRow notificationRow, ViewHolderNotification.Notification notification, int i, Object obj) {
        if ((i & 1) != 0) {
            notification = notificationRow.notification;
        }
        return notificationRow.copy(notification);
    }

    /* renamed from: component1, reason: from getter */
    public final ViewHolderNotification.Notification getNotification() {
        return this.notification;
    }

    public final NotificationRow copy(ViewHolderNotification.Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        return new NotificationRow(notification);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NotificationRow) && this.notification == ((NotificationRow) other).notification;
    }

    public int hashCode() {
        return this.notification.hashCode();
    }

    public String toString() {
        return "NotificationRow(notification=" + this.notification + ")";
    }

    public final ViewHolderNotification.Notification getNotification() {
        return this.notification;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationRow(ViewHolderNotification.Notification notification) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.notification = notification;
    }
}
