package com.moneyfarm.core.facilities.implementations;

import android.app.Application;
import android.content.ContentResolver;
import android.content.res.Configuration;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITracker;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SalesforceMessagingFacility.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ:\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0016J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010%\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010&H\u0016J\u0018\u0010'\u001a\u00020\r2\u000e\u0010(\u001a\n\u0018\u00010)j\u0004\u0018\u0001`*H\u0016J\u0010\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\rH\u0016J\b\u0010/\u001a\u00020\rH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/SalesforceMessagingFacility;", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", RemoteConfigComponent.DEFAULT_NAMESPACE, "Lcom/google/firebase/messaging/FirebaseMessaging;", "manager", "Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;", "<init>", "(Landroid/app/Application;Lcom/google/firebase/messaging/FirebaseMessaging;Lcom/moneyfarm/core/salesforcemessaging/SalesForceMessagingManager;)V", "getApplication", "()Landroid/app/Application;", "trackScreen", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "", "description", "extras", "", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "refreshPushToken", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SalesforceMessagingFacility implements ITracker {
    public static final int $stable = 8;
    private final Application application;
    private final FirebaseMessaging firebase;
    private final SalesForceMessagingManager manager;

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackDeeplink(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackError(MfError error) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackErrorMfErrorEntity(MfErrorEntity error) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackException(Exception throwable) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackLog(int level, String text) {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
    }

    public SalesforceMessagingFacility(Application application, FirebaseMessaging firebase2, SalesForceMessagingManager manager) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(firebase2, "firebase");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.application = application;
        this.firebase = firebase2;
        this.manager = manager;
    }

    public final Application getApplication() {
        return this.application;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public Map<String, Object> getDeviceConfig(Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
        return super.getDeviceConfig(configuration, contentResolver, preferencesManager);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackUser(UserEntity user, boolean isNew) {
        if (user == null) {
            return;
        }
        this.manager.initialize(this.application, user);
        refreshPushToken();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void reset() {
        this.manager.logout(this.application);
    }

    private final void refreshPushToken() {
        this.firebase.getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.moneyfarm.core.facilities.implementations.SalesforceMessagingFacility$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                SalesforceMessagingFacility.refreshPushToken$lambda$1(SalesforceMessagingFacility.this, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshPushToken$lambda$1(SalesforceMessagingFacility salesforceMessagingFacility, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            SalesForceMessagingManager salesForceMessagingManager = salesforceMessagingFacility.manager;
            Application application = salesforceMessagingFacility.application;
            Intrinsics.checkNotNull(str);
            salesForceMessagingManager.updatePushNotificationToken(application, str);
        }
    }
}
