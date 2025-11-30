package com.moneyfarm.core.interactors.mfa;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.auth0.android.guardian.sdk.CurrentDevice;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.guardian.sdk.Guardian;
import com.auth0.android.guardian.sdk.GuardianAPIClient;
import com.auth0.android.guardian.sdk.GuardianAPIRequest;
import com.auth0.android.guardian.sdk.GuardianException;
import com.auth0.android.guardian.sdk.Notification;
import com.moneyfarm.core.facilities.tracking.Trackers;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.ViewHierarchyNode;
import java.security.KeyPair;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuardianWrapper.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001/B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ$\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ,\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u001c0\u001c0\u00162\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u001c\u0010$\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u00162\u0006\u0010\u001b\u001a\u00020\u001cJÁ\u0001\u0010%\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00010\u0001 \u0018* \u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00010\u0001\u0018\u00010'0& \u0018*J\u0012D\u0012B\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00010\u0001 \u0018* \u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00010\u0001\u0018\u00010'0&\u0018\u00010\u00160\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0003J\u0010\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014¨\u00060"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;", "", "domain", "", "debugEnabled", "", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Ljava/lang/String;ZLcom/moneyfarm/core/facilities/tracking/Trackers;)V", "guardian", "Lcom/auth0/android/guardian/sdk/Guardian;", "getGuardian$annotations", "()V", "getGuardian", "()Lcom/auth0/android/guardian/sdk/Guardian;", "guardianApiClient", "Lcom/auth0/android/guardian/sdk/GuardianAPIClient;", "getGuardianApiClient$annotations", "getGuardianApiClient", "()Lcom/auth0/android/guardian/sdk/GuardianAPIClient;", "allow", "Lcom/auth0/android/guardian/sdk/GuardianAPIRequest;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "notification", "Lcom/auth0/android/guardian/sdk/Notification;", "enrollment", "Lcom/auth0/android/guardian/sdk/Enrollment;", "reject", "enroll", "enrollmentData", "currentDevice", "Lcom/auth0/android/guardian/sdk/CurrentDevice;", "keyPair", "Ljava/security/KeyPair;", "delete", "update", "", "", ViewHierarchyNode.JsonKeys.IDENTIFIER, "name", "fcmToken", "logException", "", "exception", "", "Builder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GuardianWrapper {
    public static final int $stable = 8;
    private final Guardian guardian;
    private final GuardianAPIClient guardianApiClient;
    private final Trackers trackers;

    public /* synthetic */ GuardianWrapper(String str, boolean z, Trackers trackers, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, trackers);
    }

    public static /* synthetic */ void getGuardian$annotations() {
    }

    public static /* synthetic */ void getGuardianApiClient$annotations() {
    }

    private GuardianWrapper(String str, boolean z, Trackers trackers) {
        this.trackers = trackers;
        Uri build = new Uri.Builder().scheme("https").authority(str).build();
        GuardianAPIClient build2 = new GuardianAPIClient.Builder().url(build).build();
        Intrinsics.checkNotNullExpressionValue(build2, "build(...)");
        this.guardianApiClient = build2;
        Guardian build3 = new Guardian.Builder().url(build).build();
        Intrinsics.checkNotNullExpressionValue(build3, "build(...)");
        this.guardian = build3;
    }

    /* compiled from: GuardianWrapper.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper$Builder;", "", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "mDomain", "", "mDebugEnabled", "", "domain", "debugMode", "debugEnabled", OperatingSystem.JsonKeys.BUILD, "Lcom/moneyfarm/core/interactors/mfa/GuardianWrapper;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Builder {
        public static final int $stable = 8;
        private boolean mDebugEnabled;
        private String mDomain;
        private final Trackers trackers;

        public Builder(Trackers trackers) {
            Intrinsics.checkNotNullParameter(trackers, "trackers");
            this.trackers = trackers;
            this.mDomain = "";
        }

        public final Builder domain(String domain) {
            Intrinsics.checkNotNullParameter(domain, "domain");
            this.mDomain = domain;
            return this;
        }

        public final Builder debugMode(boolean debugEnabled) {
            this.mDebugEnabled = debugEnabled;
            return this;
        }

        public final GuardianWrapper build() {
            return new GuardianWrapper(this.mDomain, this.mDebugEnabled, this.trackers, null);
        }
    }

    public final Guardian getGuardian() {
        return this.guardian;
    }

    public final GuardianAPIClient getGuardianApiClient() {
        return this.guardianApiClient;
    }

    public final GuardianAPIRequest<Void> allow(Notification notification, Enrollment enrollment) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(enrollment, "enrollment");
        GuardianAPIRequest<Void> allow = this.guardian.allow(notification, enrollment);
        Intrinsics.checkNotNullExpressionValue(allow, "allow(...)");
        return allow;
    }

    public final GuardianAPIRequest<Void> reject(Notification notification, Enrollment enrollment) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(enrollment, "enrollment");
        GuardianAPIRequest<Void> reject = this.guardian.reject(notification, enrollment);
        Intrinsics.checkNotNullExpressionValue(reject, "reject(...)");
        return reject;
    }

    public final GuardianAPIRequest<Enrollment> enroll(String enrollmentData, CurrentDevice currentDevice, KeyPair keyPair) {
        Intrinsics.checkNotNullParameter(enrollmentData, "enrollmentData");
        Intrinsics.checkNotNullParameter(currentDevice, "currentDevice");
        Intrinsics.checkNotNullParameter(keyPair, "keyPair");
        GuardianAPIRequest<Enrollment> enroll = this.guardian.enroll(enrollmentData, currentDevice, keyPair);
        Intrinsics.checkNotNullExpressionValue(enroll, "enroll(...)");
        return enroll;
    }

    public final GuardianAPIRequest<Void> delete(Enrollment enrollment) {
        Intrinsics.checkNotNullParameter(enrollment, "enrollment");
        GuardianAPIRequest<Void> delete = this.guardian.delete(enrollment);
        Intrinsics.checkNotNullExpressionValue(delete, "delete(...)");
        return delete;
    }

    public final GuardianAPIRequest<Map<String, Object>> update(Enrollment enrollment, String identifier, String name, String fcmToken) {
        Intrinsics.checkNotNullParameter(enrollment, "enrollment");
        return this.guardianApiClient.device(enrollment.getId(), enrollment.getUserId(), enrollment.getSigningKey()).update(identifier, name, fcmToken);
    }

    public final void logException(Throwable exception) {
        Exception exc;
        if (exception == null) {
            return;
        }
        Trackers trackers = this.trackers;
        if (exception instanceof GuardianException) {
            GuardianException guardianException = (GuardianException) exception;
            exc = new Exception("errorCode = " + guardianException.getErrorCode() + ", errorResponse = " + guardianException.getMessage() + ", ex= " + exception, guardianException.getCause());
        } else {
            exc = new Exception("Guardian generic Exception", exception.getCause());
        }
        trackers.trackException(exc);
    }
}
