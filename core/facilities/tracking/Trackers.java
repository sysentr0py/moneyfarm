package com.moneyfarm.core.facilities.tracking;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Trackers.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ:\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010J\u0018\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010 \u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010!J\u0012\u0010\"\u001a\u00020\u00052\n\u0010#\u001a\u00060$j\u0002`%J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020\u0005J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0+¨\u0006-"}, d2 = {"Lcom/moneyfarm/core/facilities/tracking/Trackers;", "", "<init>", "()V", "clear", "", "add", "tracker", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", "trackScreen", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "", "description", "extras", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "getAllTrackers", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class Trackers {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<ITracker> mTrackers = new ArrayList();

    public final void clear() {
        INSTANCE.clear();
    }

    public final void add(ITracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        INSTANCE.add(tracker);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackScreen$default(Trackers trackers, TrackableScreen trackableScreen, String str, String str2, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = null;
        }
        trackers.trackScreen(trackableScreen, str, str2, map);
    }

    public final void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        INSTANCE.trackScreen(screen, screenId, description, extras);
    }

    public final void trackUser(UserEntity user, boolean isNew) {
        INSTANCE.trackUser(user, isNew);
    }

    public final void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        INSTANCE.trackEvent(event);
    }

    public final void trackLog(int level, String text) {
        INSTANCE.trackLog(level, text);
    }

    public final void trackError(MfError error) {
        INSTANCE.trackError(error);
    }

    public final void trackErrorMfErrorEntity(MfErrorEntity error) {
        INSTANCE.trackErrorMfErrorEntity(error);
    }

    public final void trackException(Exception throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        INSTANCE.trackException(throwable);
    }

    public final void trackDeeplink(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        INSTANCE.trackDeeplink(uri);
    }

    public final void reset() {
        INSTANCE.reset();
    }

    public final List<ITracker> getAllTrackers() {
        return INSTANCE.getAllTrackers();
    }

    /* compiled from: Trackers.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006J:\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012J\u0018\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!J\u0006\u0010\"\u001a\u00020\bJ\u0016\u0010#\u001a\u00020\b2\u000e\u0010$\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&J\u000e\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020)J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0010\u0010+\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010,R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/moneyfarm/core/facilities/tracking/Trackers$Companion;", "", "<init>", "()V", "mTrackers", "", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", "clear", "", "add", "tracker", "trackScreen", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "", "description", "extras", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "reset", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "getAllTrackers", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void clear() {
            Trackers.mTrackers.clear();
        }

        public final void add(ITracker tracker) {
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            Trackers.mTrackers.add(tracker);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void trackScreen$default(Companion companion, TrackableScreen trackableScreen, String str, String str2, Map map, int i, Object obj) {
            if ((i & 8) != 0) {
                map = null;
            }
            companion.trackScreen(trackableScreen, str, str2, map);
        }

        public final void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            if (screen == TrackableScreen.UnknownScreen) {
                return;
            }
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackScreen(screen, screenId, description, extras);
            }
        }

        public final void trackUser(UserEntity user, boolean isNew) {
            String externalId = user != null ? user.getExternalId() : null;
            if (externalId == null || externalId.length() == 0) {
                return;
            }
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackUser(user, isNew);
            }
        }

        public final void trackEvent(ITrackableEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackEvent(event);
            }
        }

        public final void trackLog(int level, String text) {
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackLog(level, text);
            }
        }

        public final void trackError(MfError error) {
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackError(error);
            }
        }

        public final void reset() {
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).reset();
            }
        }

        public final void trackException(Exception throwable) {
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackException(throwable);
            }
        }

        public final void trackDeeplink(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackDeeplink(uri);
            }
        }

        public final List<ITracker> getAllTrackers() {
            return Trackers.mTrackers;
        }

        public final void trackErrorMfErrorEntity(MfErrorEntity error) {
            Iterator it = Trackers.mTrackers.iterator();
            while (it.hasNext()) {
                ((ITracker) it.next()).trackErrorMfErrorEntity(error);
            }
        }
    }
}
