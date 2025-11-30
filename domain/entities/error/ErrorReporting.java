package com.moneyfarm.domain.entities.error;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfErrorEntity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0003H\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/error/ErrorReporting;", "", "url", "", "payload", SentryLogEvent.JsonKeys.BODY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getPayload", "getBody", "toString", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ErrorReporting {
    private final String body;
    private final String payload;
    private final String url;

    public static /* synthetic */ ErrorReporting copy$default(ErrorReporting errorReporting, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorReporting.url;
        }
        if ((i & 2) != 0) {
            str2 = errorReporting.payload;
        }
        if ((i & 4) != 0) {
            str3 = errorReporting.body;
        }
        return errorReporting.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final ErrorReporting copy(String url, String payload, String body) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new ErrorReporting(url, payload, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorReporting)) {
            return false;
        }
        ErrorReporting errorReporting = (ErrorReporting) other;
        return Intrinsics.areEqual(this.url, errorReporting.url) && Intrinsics.areEqual(this.payload, errorReporting.payload) && Intrinsics.areEqual(this.body, errorReporting.body);
    }

    public int hashCode() {
        int hashCode = this.url.hashCode() * 31;
        String str = this.payload;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.body;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public ErrorReporting(String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.payload = str;
        this.body = str2;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final String getUrl() {
        return this.url;
    }

    public String toString() {
        String str;
        String str2 = this.url;
        String str3 = this.payload;
        String str4 = null;
        if (str3 != null) {
            str = "Payload: " + str3;
        } else {
            str = null;
        }
        String str5 = this.body;
        if (str5 != null) {
            str4 = "Response: " + str5;
        }
        return str2 + "\n\n " + str + "\n\n " + str4;
    }
}
