package com.moneyfarm.domain.entities.promotions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReferralCodesResponseEntity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/ReferralCodesResponseEntity;", "", "referralCode", "", "invitationLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReferralCode", "()Ljava/lang/String;", "getInvitationLink", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ReferralCodesResponseEntity {
    private final String invitationLink;
    private final String referralCode;

    public static /* synthetic */ ReferralCodesResponseEntity copy$default(ReferralCodesResponseEntity referralCodesResponseEntity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = referralCodesResponseEntity.referralCode;
        }
        if ((i & 2) != 0) {
            str2 = referralCodesResponseEntity.invitationLink;
        }
        return referralCodesResponseEntity.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getReferralCode() {
        return this.referralCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInvitationLink() {
        return this.invitationLink;
    }

    public final ReferralCodesResponseEntity copy(String referralCode, String invitationLink) {
        Intrinsics.checkNotNullParameter(referralCode, "referralCode");
        return new ReferralCodesResponseEntity(referralCode, invitationLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralCodesResponseEntity)) {
            return false;
        }
        ReferralCodesResponseEntity referralCodesResponseEntity = (ReferralCodesResponseEntity) other;
        return Intrinsics.areEqual(this.referralCode, referralCodesResponseEntity.referralCode) && Intrinsics.areEqual(this.invitationLink, referralCodesResponseEntity.invitationLink);
    }

    public int hashCode() {
        int hashCode = this.referralCode.hashCode() * 31;
        String str = this.invitationLink;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReferralCodesResponseEntity(referralCode=" + this.referralCode + ", invitationLink=" + this.invitationLink + ")";
    }

    public ReferralCodesResponseEntity(String referralCode, String str) {
        Intrinsics.checkNotNullParameter(referralCode, "referralCode");
        this.referralCode = referralCode;
        this.invitationLink = str;
    }

    public final String getInvitationLink() {
        return this.invitationLink;
    }

    public final String getReferralCode() {
        return this.referralCode;
    }
}
