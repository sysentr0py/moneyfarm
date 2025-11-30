package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaxResidence.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/user/TaxResidence;", "", "isoCountryCode", "", "identifierType", "identifierValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIsoCountryCode", "()Ljava/lang/String;", "getIdentifierType", "getIdentifierValue", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TaxResidence {
    private final String identifierType;
    private final String identifierValue;
    private final String isoCountryCode;

    public static /* synthetic */ TaxResidence copy$default(TaxResidence taxResidence, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = taxResidence.isoCountryCode;
        }
        if ((i & 2) != 0) {
            str2 = taxResidence.identifierType;
        }
        if ((i & 4) != 0) {
            str3 = taxResidence.identifierValue;
        }
        return taxResidence.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIdentifierType() {
        return this.identifierType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIdentifierValue() {
        return this.identifierValue;
    }

    public final TaxResidence copy(String isoCountryCode, String identifierType, String identifierValue) {
        Intrinsics.checkNotNullParameter(isoCountryCode, "isoCountryCode");
        Intrinsics.checkNotNullParameter(identifierType, "identifierType");
        Intrinsics.checkNotNullParameter(identifierValue, "identifierValue");
        return new TaxResidence(isoCountryCode, identifierType, identifierValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaxResidence)) {
            return false;
        }
        TaxResidence taxResidence = (TaxResidence) other;
        return Intrinsics.areEqual(this.isoCountryCode, taxResidence.isoCountryCode) && Intrinsics.areEqual(this.identifierType, taxResidence.identifierType) && Intrinsics.areEqual(this.identifierValue, taxResidence.identifierValue);
    }

    public int hashCode() {
        return (((this.isoCountryCode.hashCode() * 31) + this.identifierType.hashCode()) * 31) + this.identifierValue.hashCode();
    }

    public String toString() {
        return "TaxResidence(isoCountryCode=" + this.isoCountryCode + ", identifierType=" + this.identifierType + ", identifierValue=" + this.identifierValue + ")";
    }

    public TaxResidence(String isoCountryCode, String identifierType, String identifierValue) {
        Intrinsics.checkNotNullParameter(isoCountryCode, "isoCountryCode");
        Intrinsics.checkNotNullParameter(identifierType, "identifierType");
        Intrinsics.checkNotNullParameter(identifierValue, "identifierValue");
        this.isoCountryCode = isoCountryCode;
        this.identifierType = identifierType;
        this.identifierValue = identifierValue;
    }

    public final String getIdentifierType() {
        return this.identifierType;
    }

    public final String getIdentifierValue() {
        return this.identifierValue;
    }

    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }
}
