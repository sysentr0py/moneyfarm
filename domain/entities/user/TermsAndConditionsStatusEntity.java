package com.moneyfarm.domain.entities.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TermsAndConditionsStatusEntity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/user/TermsAndConditionsStatusEntity;", "", "accepted", "", "acceptedAt", "", "<init>", "(ZLjava/lang/String;)V", "getAccepted", "()Z", "getAcceptedAt", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TermsAndConditionsStatusEntity {
    private final boolean accepted;
    private final String acceptedAt;

    public static /* synthetic */ TermsAndConditionsStatusEntity copy$default(TermsAndConditionsStatusEntity termsAndConditionsStatusEntity, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = termsAndConditionsStatusEntity.accepted;
        }
        if ((i & 2) != 0) {
            str = termsAndConditionsStatusEntity.acceptedAt;
        }
        return termsAndConditionsStatusEntity.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAccepted() {
        return this.accepted;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAcceptedAt() {
        return this.acceptedAt;
    }

    public final TermsAndConditionsStatusEntity copy(boolean accepted, String acceptedAt) {
        return new TermsAndConditionsStatusEntity(accepted, acceptedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditionsStatusEntity)) {
            return false;
        }
        TermsAndConditionsStatusEntity termsAndConditionsStatusEntity = (TermsAndConditionsStatusEntity) other;
        return this.accepted == termsAndConditionsStatusEntity.accepted && Intrinsics.areEqual(this.acceptedAt, termsAndConditionsStatusEntity.acceptedAt);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.accepted) * 31;
        String str = this.acceptedAt;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TermsAndConditionsStatusEntity(accepted=" + this.accepted + ", acceptedAt=" + this.acceptedAt + ")";
    }

    public TermsAndConditionsStatusEntity(boolean z, String str) {
        this.accepted = z;
        this.acceptedAt = str;
    }

    public /* synthetic */ TermsAndConditionsStatusEntity(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str);
    }

    public final boolean getAccepted() {
        return this.accepted;
    }

    public final String getAcceptedAt() {
        return this.acceptedAt;
    }
}
