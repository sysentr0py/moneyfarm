package com.moneyfarm.core.utils;

import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.firebase.messaging.RemoteMessage;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationHelper.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J \u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u00070\n¢\u0006\u0002\b\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/core/utils/NotificationHelper;", "", "context", "Landroid/content/Context;", "channelId", "", "channelName", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "notificationManager", "Landroidx/core/app/NotificationManagerCompat;", "Lorg/jspecify/annotations/NonNull;", "showNotification", "", "title", "message", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "notificationId", "", "notificationPriority", "hideNotifications", "notification", "Lcom/google/firebase/messaging/RemoteMessage$Notification;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NotificationHelper {
    public static final int $stable = 8;
    private final String channelId;
    private final Context context;
    private final NotificationManagerCompat notificationManager;

    public NotificationHelper(Context context, String channelId, String channelName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.context = context;
        this.channelId = channelId;
        NotificationManagerCompat from = NotificationManagerCompat.from(context);
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        this.notificationManager = from;
        from.createNotificationChannel(new NotificationChannel(channelId, channelName, 3));
    }

    public static /* synthetic */ void showNotification$default(NotificationHelper notificationHelper, String str, String str2, PendingIntent pendingIntent, int i, int i2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = 0;
        }
        notificationHelper.showNotification(str, str2, pendingIntent, i, i2);
    }

    public final void showNotification(String title, String message, PendingIntent pendingIntent, int notificationId, int notificationPriority) {
        NotificationCompat.Builder color = new NotificationCompat.Builder(this.context, this.channelId).setContentTitle(title).setContentText(message).setContentIntent(pendingIntent).setAutoCancel(true).setDefaults(5).setPriority(notificationPriority).setCategory(NotificationCompat.CATEGORY_MESSAGE).setSmallIcon(R.drawable.ic_mf_push_notification).setColor(DSExtensionsKt.tokenToColor(this.context, com.moneyfarm.designSystem.R.color.AccentTokenPrimaryRegular));
        Intrinsics.checkNotNullExpressionValue(color, "setColor(...)");
        this.notificationManager.notify(notificationId, color.build());
    }

    public final void hideNotifications(int notificationId) {
        this.notificationManager.cancel(notificationId);
    }

    public final void showNotification(RemoteMessage.Notification notification, PendingIntent pendingIntent, int notificationId) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        String title = notification.getTitle();
        String body = notification.getBody();
        Integer notificationPriority = notification.getNotificationPriority();
        showNotification(title, body, pendingIntent, notificationId, notificationPriority != null ? notificationPriority.intValue() : 0);
    }
}
