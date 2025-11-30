package com.moneyfarm.core.facilities.tracking;

import android.content.ContentResolver;
import android.content.res.Configuration;
import android.net.Uri;
import android.provider.Settings;
import android.util.DisplayMetrics;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.commons.lang3.BooleanUtils;

/* compiled from: ITracker.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH&J\u001a\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u001a\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\u0018\u0010\u001a\u001a\u00020\u00032\u000e\u0010\u001b\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\u0003H&J\u0012\u0010\"\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010#H&J,\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/facilities/tracking/ITracker;", "", "trackScreen", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "", "description", "extras", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getDeviceConfig", OnfidoLauncher.KEY_CONFIG, "Landroid/content/res/Configuration;", "contentResolver", "Landroid/content/ContentResolver;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ITracker {
    void reset();

    void trackDeeplink(Uri uri);

    void trackError(MfError error);

    void trackErrorMfErrorEntity(MfErrorEntity error);

    void trackEvent(ITrackableEvent event);

    void trackException(Exception throwable);

    void trackLog(int level, String text);

    void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras);

    void trackUser(UserEntity user, boolean isNew);

    /* compiled from: ITracker.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static Map<String, Object> getDeviceConfig(ITracker iTracker, Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
            return ITracker.super.getDeviceConfig(configuration, contentResolver, preferencesManager);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void trackScreen$default(ITracker iTracker, TrackableScreen trackableScreen, String str, String str2, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackScreen");
        }
        if ((i & 8) != 0) {
            map = null;
        }
        iTracker.trackScreen(trackableScreen, str, str2, map);
    }

    private static Object getDeviceConfig$tryPut(Map<String, Object> map, String str, Function0<? extends Object> function0) {
        Object obj;
        try {
            obj = function0.invoke();
        } catch (Throwable unused) {
            obj = "undefined";
        }
        return map.put(str, obj);
    }

    default Map<String, Object> getDeviceConfig(final Configuration configuration, final ContentResolver contentResolver, final PreferencesManager preferencesManager) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        getDeviceConfig$tryPut(linkedHashMap, "accessibilityDisplayScale", new Function0() { // from class: com.moneyfarm.core.facilities.tracking.ITracker$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object deviceConfig$lambda$6$lambda$0;
                deviceConfig$lambda$6$lambda$0 = ITracker.getDeviceConfig$lambda$6$lambda$0(configuration);
                return deviceConfig$lambda$6$lambda$0;
            }
        });
        getDeviceConfig$tryPut(linkedHashMap, "accessibilityFontScale", new Function0() { // from class: com.moneyfarm.core.facilities.tracking.ITracker$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object deviceConfig$lambda$6$lambda$1;
                deviceConfig$lambda$6$lambda$1 = ITracker.getDeviceConfig$lambda$6$lambda$1(configuration);
                return deviceConfig$lambda$6$lambda$1;
            }
        });
        getDeviceConfig$tryPut(linkedHashMap, "accessibilityFontWeightAdjustment", new Function0() { // from class: com.moneyfarm.core.facilities.tracking.ITracker$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object deviceConfig$lambda$6$lambda$2;
                deviceConfig$lambda$6$lambda$2 = ITracker.getDeviceConfig$lambda$6$lambda$2(configuration);
                return deviceConfig$lambda$6$lambda$2;
            }
        });
        getDeviceConfig$tryPut(linkedHashMap, "accessibilityInvertColors", new Function0() { // from class: com.moneyfarm.core.facilities.tracking.ITracker$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object deviceConfig$lambda$6$lambda$3;
                deviceConfig$lambda$6$lambda$3 = ITracker.getDeviceConfig$lambda$6$lambda$3(contentResolver);
                return deviceConfig$lambda$6$lambda$3;
            }
        });
        getDeviceConfig$tryPut(linkedHashMap, "nightModeAPP", new Function0() { // from class: com.moneyfarm.core.facilities.tracking.ITracker$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object deviceConfig$lambda$6$lambda$4;
                deviceConfig$lambda$6$lambda$4 = ITracker.getDeviceConfig$lambda$6$lambda$4(PreferencesManager.this);
                return deviceConfig$lambda$6$lambda$4;
            }
        });
        getDeviceConfig$tryPut(linkedHashMap, "nightModeOS", new Function0() { // from class: com.moneyfarm.core.facilities.tracking.ITracker$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object deviceConfig$lambda$6$lambda$5;
                deviceConfig$lambda$6$lambda$5 = ITracker.getDeviceConfig$lambda$6$lambda$5(configuration);
                return deviceConfig$lambda$6$lambda$5;
            }
        });
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Object getDeviceConfig$lambda$6$lambda$0(Configuration configuration) {
        return Double.valueOf(MathKt.roundToInt((configuration.densityDpi / DisplayMetrics.DENSITY_DEVICE_STABLE) * 100.0d) / 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Object getDeviceConfig$lambda$6$lambda$1(Configuration configuration) {
        return Float.valueOf(configuration.fontScale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Object getDeviceConfig$lambda$6$lambda$2(Configuration configuration) {
        int i;
        i = configuration.fontWeightAdjustment;
        return Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Object getDeviceConfig$lambda$6$lambda$3(ContentResolver contentResolver) {
        return String.valueOf(Settings.Secure.getInt(contentResolver, "accessibility_display_inversion_enabled") == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Object getDeviceConfig$lambda$6$lambda$4(PreferencesManager preferencesManager) {
        int appCompatDelegateNightMode = preferencesManager.getAppCompatDelegateNightMode();
        if (appCompatDelegateNightMode == -1) {
            return "followSystem";
        }
        if (appCompatDelegateNightMode == 1) {
            return BooleanUtils.FALSE;
        }
        if (appCompatDelegateNightMode == 2) {
            return "true";
        }
        return "unknown";
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Object getDeviceConfig$lambda$6$lambda$5(Configuration configuration) {
        boolean isNightModeActive;
        isNightModeActive = configuration.isNightModeActive();
        return String.valueOf(isNightModeActive);
    }
}
