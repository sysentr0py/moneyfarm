package com.moneyfarm.sections.mfa;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.auth0.android.guardian.sdk.Guardian;
import com.auth0.android.guardian.sdk.ParcelableNotification;
import com.google.firebase.messaging.RemoteMessage;
import com.moneyfarm.MfActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.NotificationHelper;
import com.moneyfarm.router.RouteUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MFAManager.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAManager;", "", "notificationHelper", "Lcom/moneyfarm/core/utils/NotificationHelper;", "<init>", "(Lcom/moneyfarm/core/utils/NotificationHelper;)V", "mGuardianNotificationLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/auth0/android/guardian/sdk/ParcelableNotification;", "guardianNotificationLiveData", "Landroidx/lifecycle/LiveData;", "getGuardianNotificationLiveData", "()Landroidx/lifecycle/LiveData;", "handleNotification", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "removeAppNotification", "", "removeNotificationData", "showNotification", "context", "Landroid/content/Context;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MFAManager {
    private static final String DEEP_LINK = "/deeplink/dashboard";
    public static final int NOTIFICATION_ID = 8437;
    private final MutableLiveData<ParcelableNotification> mGuardianNotificationLiveData;
    private final NotificationHelper notificationHelper;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public MFAManager(NotificationHelper notificationHelper) {
        Intrinsics.checkNotNullParameter(notificationHelper, "notificationHelper");
        this.notificationHelper = notificationHelper;
        this.mGuardianNotificationLiveData = new MutableLiveData<>();
    }

    /* compiled from: MFAManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/mfa/MFAManager$Companion;", "", "<init>", "()V", "NOTIFICATION_ID", "", "getNOTIFICATION_ID$annotations", "DEEP_LINK", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getNOTIFICATION_ID$annotations() {
        }

        private Companion() {
        }
    }

    public final LiveData<ParcelableNotification> getGuardianNotificationLiveData() {
        return this.mGuardianNotificationLiveData;
    }

    public final ParcelableNotification handleNotification(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        ParcelableNotification parseNotification = Guardian.parseNotification(remoteMessage.getData());
        if (parseNotification != null) {
            this.mGuardianNotificationLiveData.postValue(parseNotification);
        }
        return parseNotification;
    }

    public final void removeAppNotification() {
        this.notificationHelper.hideNotifications(NOTIFICATION_ID);
    }

    public final void removeNotificationData() {
        this.mGuardianNotificationLiveData.postValue(null);
    }

    public final void showNotification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) MfActivity.class);
        intent.setData(RouteUtils.INSTANCE.getUri(context, DEEP_LINK));
        NotificationHelper.showNotification$default(this.notificationHelper, context.getString(R.string.mfa_push_notification_title), context.getString(R.string.mfa_push_notification_message), PendingIntent.getActivity(context, 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL), NOTIFICATION_ID, 0, 16, null);
    }
}
