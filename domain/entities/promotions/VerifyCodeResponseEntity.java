package com.moneyfarm.domain.entities.promotions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VerifyCodeResponseEntity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/VerifyCodeResponseEntity;", "", "isValid", "", "description", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class VerifyCodeResponseEntity {
    private final String description;
    private final boolean isValid;

    public static /* synthetic */ VerifyCodeResponseEntity copy$default(VerifyCodeResponseEntity verifyCodeResponseEntity, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = verifyCodeResponseEntity.isValid;
        }
        if ((i & 2) != 0) {
            str = verifyCodeResponseEntity.description;
        }
        return verifyCodeResponseEntity.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final VerifyCodeResponseEntity copy(boolean isValid, String description) {
        return new VerifyCodeResponseEntity(isValid, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyCodeResponseEntity)) {
            return false;
        }
        VerifyCodeResponseEntity verifyCodeResponseEntity = (VerifyCodeResponseEntity) other;
        return this.isValid == verifyCodeResponseEntity.isValid && Intrinsics.areEqual(this.description, verifyCodeResponseEntity.description);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.isValid) * 31;
        String str = this.description;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "VerifyCodeResponseEntity(isValid=" + this.isValid + ", description=" + this.description + ")";
    }

    public VerifyCodeResponseEntity(boolean z, String str) {
        this.isValid = z;
        this.description = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean isValid() {
        return this.isValid;
    }
}
