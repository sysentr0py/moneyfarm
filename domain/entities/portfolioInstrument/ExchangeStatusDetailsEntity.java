package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExchangeStatusEntity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/ExchangeStatusDetailsEntity;", "", "openSince", "", "closesAt", "closedSince", "opensAt", "haltedFrom", "haltedTo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOpenSince", "()Ljava/lang/String;", "getClosesAt", "getClosedSince", "getOpensAt", "getHaltedFrom", "getHaltedTo", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ExchangeStatusDetailsEntity {
    private final String closedSince;
    private final String closesAt;
    private final String haltedFrom;
    private final String haltedTo;
    private final String openSince;
    private final String opensAt;

    public static /* synthetic */ ExchangeStatusDetailsEntity copy$default(ExchangeStatusDetailsEntity exchangeStatusDetailsEntity, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exchangeStatusDetailsEntity.openSince;
        }
        if ((i & 2) != 0) {
            str2 = exchangeStatusDetailsEntity.closesAt;
        }
        if ((i & 4) != 0) {
            str3 = exchangeStatusDetailsEntity.closedSince;
        }
        if ((i & 8) != 0) {
            str4 = exchangeStatusDetailsEntity.opensAt;
        }
        if ((i & 16) != 0) {
            str5 = exchangeStatusDetailsEntity.haltedFrom;
        }
        if ((i & 32) != 0) {
            str6 = exchangeStatusDetailsEntity.haltedTo;
        }
        String str7 = str5;
        String str8 = str6;
        return exchangeStatusDetailsEntity.copy(str, str2, str3, str4, str7, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOpenSince() {
        return this.openSince;
    }

    /* renamed from: component2, reason: from getter */
    public final String getClosesAt() {
        return this.closesAt;
    }

    /* renamed from: component3, reason: from getter */
    public final String getClosedSince() {
        return this.closedSince;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOpensAt() {
        return this.opensAt;
    }

    /* renamed from: component5, reason: from getter */
    public final String getHaltedFrom() {
        return this.haltedFrom;
    }

    /* renamed from: component6, reason: from getter */
    public final String getHaltedTo() {
        return this.haltedTo;
    }

    public final ExchangeStatusDetailsEntity copy(String openSince, String closesAt, String closedSince, String opensAt, String haltedFrom, String haltedTo) {
        return new ExchangeStatusDetailsEntity(openSince, closesAt, closedSince, opensAt, haltedFrom, haltedTo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeStatusDetailsEntity)) {
            return false;
        }
        ExchangeStatusDetailsEntity exchangeStatusDetailsEntity = (ExchangeStatusDetailsEntity) other;
        return Intrinsics.areEqual(this.openSince, exchangeStatusDetailsEntity.openSince) && Intrinsics.areEqual(this.closesAt, exchangeStatusDetailsEntity.closesAt) && Intrinsics.areEqual(this.closedSince, exchangeStatusDetailsEntity.closedSince) && Intrinsics.areEqual(this.opensAt, exchangeStatusDetailsEntity.opensAt) && Intrinsics.areEqual(this.haltedFrom, exchangeStatusDetailsEntity.haltedFrom) && Intrinsics.areEqual(this.haltedTo, exchangeStatusDetailsEntity.haltedTo);
    }

    public int hashCode() {
        String str = this.openSince;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.closesAt;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closedSince;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.opensAt;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.haltedFrom;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.haltedTo;
        return hashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ExchangeStatusDetailsEntity(openSince=" + this.openSince + ", closesAt=" + this.closesAt + ", closedSince=" + this.closedSince + ", opensAt=" + this.opensAt + ", haltedFrom=" + this.haltedFrom + ", haltedTo=" + this.haltedTo + ")";
    }

    public ExchangeStatusDetailsEntity(String str, String str2, String str3, String str4, String str5, String str6) {
        this.openSince = str;
        this.closesAt = str2;
        this.closedSince = str3;
        this.opensAt = str4;
        this.haltedFrom = str5;
        this.haltedTo = str6;
    }

    public final String getClosedSince() {
        return this.closedSince;
    }

    public final String getClosesAt() {
        return this.closesAt;
    }

    public final String getHaltedFrom() {
        return this.haltedFrom;
    }

    public final String getHaltedTo() {
        return this.haltedTo;
    }

    public final String getOpenSince() {
        return this.openSince;
    }

    public final String getOpensAt() {
        return this.opensAt;
    }
}
