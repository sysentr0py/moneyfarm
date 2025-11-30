package com.moneyfarm.core.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import coil3.disk.DiskLruCache;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.RemoteMessage;
import com.moneyfarm.MfActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.NotificationHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlatformPushNotificationManager.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/core/push/PlatformPushNotificationManager;", "", "notificationHelper", "Lcom/moneyfarm/core/utils/NotificationHelper;", "<init>", "(Lcom/moneyfarm/core/utils/NotificationHelper;)V", "isPlatformPush", "", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "showPushNotification", "", "context", "Landroid/content/Context;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PlatformPushNotificationManager {
    public static final String MF_PUSH_MARKER_EXTRA = "mf_push";
    public static final int NOTIFICATION_ID = 8411;
    private final NotificationHelper notificationHelper;
    public static final int $stable = 8;

    public PlatformPushNotificationManager(NotificationHelper notificationHelper) {
        Intrinsics.checkNotNullParameter(notificationHelper, "notificationHelper");
        this.notificationHelper = notificationHelper;
    }

    public final boolean isPlatformPush(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        return remoteMessage.getData().containsKey(MF_PUSH_MARKER_EXTRA);
    }

    public final void showPushNotification(Context context, RemoteMessage remoteMessage) {
        RemoteMessage.Notification notification;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        Intent intent = remoteMessage.toIntent();
        intent.putExtra(Constants.MessageNotificationKeys.ENABLE_NOTIFICATION, DiskLruCache.VERSION);
        Bundle extras = intent.getExtras();
        if (extras == null || (notification = new RemoteMessage(extras).getNotification()) == null) {
            return;
        }
        Map<String, String> data = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        Intent intent2 = new Intent(context, (Class<?>) MfActivity.class);
        String str = data.get("deeplink");
        if (str == null) {
            str = context.getString(R.string.schema_moneyfarm) + "://dashboard";
        }
        intent2.setData(Uri.parse(str));
        this.notificationHelper.showNotification(notification, PendingIntent.getActivity(context, 0, intent2, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL), NOTIFICATION_ID);
    }
}
