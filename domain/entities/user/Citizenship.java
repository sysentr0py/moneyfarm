package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Citizenship.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/user/Citizenship;", "", "isoCountryCode", "", "identifiers", "", "Lcom/moneyfarm/domain/entities/user/CitizenshipIdentifier;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getIsoCountryCode", "()Ljava/lang/String;", "getIdentifiers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class Citizenship {
    private final List<CitizenshipIdentifier> identifiers;
    private final String isoCountryCode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Citizenship copy$default(Citizenship citizenship, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = citizenship.isoCountryCode;
        }
        if ((i & 2) != 0) {
            list = citizenship.identifiers;
        }
        return citizenship.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }

    public final List<CitizenshipIdentifier> component2() {
        return this.identifiers;
    }

    public final Citizenship copy(String isoCountryCode, List<CitizenshipIdentifier> identifiers) {
        Intrinsics.checkNotNullParameter(isoCountryCode, "isoCountryCode");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        return new Citizenship(isoCountryCode, identifiers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Citizenship)) {
            return false;
        }
        Citizenship citizenship = (Citizenship) other;
        return Intrinsics.areEqual(this.isoCountryCode, citizenship.isoCountryCode) && Intrinsics.areEqual(this.identifiers, citizenship.identifiers);
    }

    public int hashCode() {
        return (this.isoCountryCode.hashCode() * 31) + this.identifiers.hashCode();
    }

    public String toString() {
        return "Citizenship(isoCountryCode=" + this.isoCountryCode + ", identifiers=" + this.identifiers + ")";
    }

    public Citizenship(String isoCountryCode, List<CitizenshipIdentifier> identifiers) {
        Intrinsics.checkNotNullParameter(isoCountryCode, "isoCountryCode");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        this.isoCountryCode = isoCountryCode;
        this.identifiers = identifiers;
    }

    public final List<CitizenshipIdentifier> getIdentifiers() {
        return this.identifiers;
    }

    public final String getIsoCountryCode() {
        return this.isoCountryCode;
    }
}
