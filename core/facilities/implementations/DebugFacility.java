package com.moneyfarm.core.facilities.implementations;

import android.app.Application;
import android.content.ContentResolver;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITracker;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DebugFacility.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0016J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0018\u0010%\u001a\u00020\r2\u000e\u0010&\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(H\u0016J\u0010\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\rH\u0016J\u0012\u0010-\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010.H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u00060"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/DebugFacility;", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "<init>", "(Landroid/app/Application;Lcom/moneyfarm/core/utils/PreferencesManager;)V", "getApplication", "()Landroid/app/Application;", "getPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "trackScreen", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "", "description", "extras", "", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DebugFacility implements ITracker {
    public static final String TAG = "[TRACKER]";
    private final Application application;
    private final PreferencesManager preferencesManager;
    public static final int $stable = 8;

    public DebugFacility(Application application, PreferencesManager preferencesManager) {
        this.application = application;
        this.preferencesManager = preferencesManager;
    }

    public final Application getApplication() {
        return this.application;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public Map<String, Object> getDeviceConfig(Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
        return super.getDeviceConfig(configuration, contentResolver, preferencesManager);
    }

    public final PreferencesManager getPreferencesManager() {
        return this.preferencesManager;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Log.i(TAG, "Screen: " + screen.name() + ", screenId: " + screenId + ", description: " + description + ", extras: " + extras);
    }

    private static final String trackUser$user(UserEntity userEntity) {
        if (userEntity == null) {
            return "is null";
        }
        String str = "ID: " + userEntity.getExternalId() + ", Platform: " + userEntity.getPlatform().name();
        return str == null ? "is null" : str;
    }

    private static final Map<String, Object> trackUser$deviceConfig(DebugFacility debugFacility) {
        Object[] objArr = {debugFacility.application, debugFacility.preferencesManager};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                return MapsKt.emptyMap();
            }
        }
        List filterNotNull = ArraysKt.filterNotNull(objArr);
        Object obj = filterNotNull.get(0);
        Object obj2 = filterNotNull.get(1);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) obj;
        Configuration configuration = application.getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        ContentResolver contentResolver = application.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.moneyfarm.core.utils.PreferencesManager");
        return debugFacility.getDeviceConfig(configuration, contentResolver, (PreferencesManager) obj2);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackUser(UserEntity user, boolean isNew) {
        Log.i(TAG, "User: " + trackUser$user(user) + ", isNew: " + isNew + ", deviceConfig: " + trackUser$deviceConfig(this));
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.i(TAG, "Event: " + event);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackLog(int level, String text) {
        Log.i(TAG, "Log: " + level + ", text: " + text);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackError(MfError error) {
        Log.i(TAG, "MfError: " + error);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackException(Exception throwable) {
        Log.e(TAG, "Exception:", throwable);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackDeeplink(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Log.i(TAG, "Deeplink: " + uri);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void reset() {
        Log.i(TAG, "reset()");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackErrorMfErrorEntity(MfErrorEntity error) {
        Log.e(TAG, "Exception:", error != null ? error.getCause() : null);
    }
}
