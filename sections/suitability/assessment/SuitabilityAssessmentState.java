package com.moneyfarm.sections.suitability.assessment;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuitabilityAssessmentState.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState;", "", "<init>", "()V", "Loading", "ShowWebView", "Error", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState$Error;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState$Loading;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState$ShowWebView;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class SuitabilityAssessmentState {
    public static final int $stable = 0;

    public /* synthetic */ SuitabilityAssessmentState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: SuitabilityAssessmentState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState$Loading;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Loading extends SuitabilityAssessmentState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 359346816;
        }

        public String toString() {
            return "Loading";
        }

        private Loading() {
            super(null);
        }
    }

    private SuitabilityAssessmentState() {
    }

    /* compiled from: SuitabilityAssessmentState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState$ShowWebView;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState;", "url", "", "token", "payload", "expireAt", "", "closeUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getToken", "getPayload", "getExpireAt", "()J", "getCloseUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ShowWebView extends SuitabilityAssessmentState {
        public static final int $stable = 0;
        private final String closeUrl;
        private final long expireAt;
        private final String payload;
        private final String token;
        private final String url;

        public static /* synthetic */ ShowWebView copy$default(ShowWebView showWebView, String str, String str2, String str3, long j, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showWebView.url;
            }
            if ((i & 2) != 0) {
                str2 = showWebView.token;
            }
            if ((i & 4) != 0) {
                str3 = showWebView.payload;
            }
            if ((i & 8) != 0) {
                j = showWebView.expireAt;
            }
            if ((i & 16) != 0) {
                str4 = showWebView.closeUrl;
            }
            String str5 = str4;
            String str6 = str3;
            return showWebView.copy(str, str2, str6, j, str5);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        /* renamed from: component4, reason: from getter */
        public final long getExpireAt() {
            return this.expireAt;
        }

        /* renamed from: component5, reason: from getter */
        public final String getCloseUrl() {
            return this.closeUrl;
        }

        public final ShowWebView copy(String url, String token, String payload, long expireAt, String closeUrl) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(closeUrl, "closeUrl");
            return new ShowWebView(url, token, payload, expireAt, closeUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowWebView)) {
                return false;
            }
            ShowWebView showWebView = (ShowWebView) other;
            return Intrinsics.areEqual(this.url, showWebView.url) && Intrinsics.areEqual(this.token, showWebView.token) && Intrinsics.areEqual(this.payload, showWebView.payload) && this.expireAt == showWebView.expireAt && Intrinsics.areEqual(this.closeUrl, showWebView.closeUrl);
        }

        public int hashCode() {
            return (((((((this.url.hashCode() * 31) + this.token.hashCode()) * 31) + this.payload.hashCode()) * 31) + Long.hashCode(this.expireAt)) * 31) + this.closeUrl.hashCode();
        }

        public String toString() {
            return "ShowWebView(url=" + this.url + ", token=" + this.token + ", payload=" + this.payload + ", expireAt=" + this.expireAt + ", closeUrl=" + this.closeUrl + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowWebView(String url, String token, String payload, long j, String closeUrl) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(closeUrl, "closeUrl");
            this.url = url;
            this.token = token;
            this.payload = payload;
            this.expireAt = j;
            this.closeUrl = closeUrl;
        }

        public final String getCloseUrl() {
            return this.closeUrl;
        }

        public final long getExpireAt() {
            return this.expireAt;
        }

        public final String getPayload() {
            return this.payload;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* compiled from: SuitabilityAssessmentState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState$Error;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Error extends SuitabilityAssessmentState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -783637428;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
            super(null);
        }
    }
}
