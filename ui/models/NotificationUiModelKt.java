package com.moneyfarm.ui.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.composables.AlertStyle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUiModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"toAlertType", "Lcom/moneyfarm/ds/composables/AlertStyle;", "Lcom/moneyfarm/ds/components/models/NotificationType;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class NotificationUiModelKt {
    public static /* synthetic */ AlertStyle toAlertType$default(NotificationType notificationType, IconInterface iconInterface, int i, Object obj) {
        if ((i & 1) != 0) {
            iconInterface = null;
        }
        return toAlertType(notificationType, iconInterface);
    }

    public static final AlertStyle toAlertType(NotificationType notificationType, IconInterface iconInterface) {
        Intrinsics.checkNotNullParameter(notificationType, "<this>");
        if (Intrinsics.areEqual(notificationType, NotificationType.Error.INSTANCE)) {
            return AlertStyle.Error.INSTANCE;
        }
        if (Intrinsics.areEqual(notificationType, NotificationType.Info.INSTANCE)) {
            return AlertStyle.Info.INSTANCE;
        }
        if (Intrinsics.areEqual(notificationType, NotificationType.Loader.INSTANCE)) {
            return AlertStyle.Loader.INSTANCE;
        }
        if (Intrinsics.areEqual(notificationType, NotificationType.Success.INSTANCE)) {
            return AlertStyle.Positive.INSTANCE;
        }
        if (Intrinsics.areEqual(notificationType, NotificationType.Tip.INSTANCE)) {
            return iconInterface != null ? new AlertStyle.Tip(iconInterface) : new AlertStyle.Tip(null, 1, null);
        }
        if (Intrinsics.areEqual(notificationType, NotificationType.Warning.INSTANCE)) {
            return AlertStyle.Warning.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
