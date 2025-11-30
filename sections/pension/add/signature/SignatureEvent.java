package com.moneyfarm.sections.pension.add.signature;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SignatureEvent.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent;", "", "<init>", "()V", "SignatureError", "SignatureSaveSuccess", "Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent$SignatureError;", "Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent$SignatureSaveSuccess;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class SignatureEvent {
    public static final int $stable = 0;

    public /* synthetic */ SignatureEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: SignatureEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent$SignatureError;", "Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SignatureError extends SignatureEvent {
        public static final int $stable = 0;
        public static final SignatureError INSTANCE = new SignatureError();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignatureError)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1359951746;
        }

        public String toString() {
            return "SignatureError";
        }

        private SignatureError() {
            super(null);
        }
    }

    private SignatureEvent() {
    }

    /* compiled from: SignatureEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent$SignatureSaveSuccess;", "Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent;", "signatureEntity", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;)V", "getSignatureEntity", "()Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SignatureSaveSuccess extends SignatureEvent {
        public static final int $stable = 8;
        private final UserSignatureEntity signatureEntity;

        public static /* synthetic */ SignatureSaveSuccess copy$default(SignatureSaveSuccess signatureSaveSuccess, UserSignatureEntity userSignatureEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                userSignatureEntity = signatureSaveSuccess.signatureEntity;
            }
            return signatureSaveSuccess.copy(userSignatureEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final UserSignatureEntity getSignatureEntity() {
            return this.signatureEntity;
        }

        public final SignatureSaveSuccess copy(UserSignatureEntity signatureEntity) {
            Intrinsics.checkNotNullParameter(signatureEntity, "signatureEntity");
            return new SignatureSaveSuccess(signatureEntity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignatureSaveSuccess) && Intrinsics.areEqual(this.signatureEntity, ((SignatureSaveSuccess) other).signatureEntity);
        }

        public int hashCode() {
            return this.signatureEntity.hashCode();
        }

        public String toString() {
            return "SignatureSaveSuccess(signatureEntity=" + this.signatureEntity + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignatureSaveSuccess(UserSignatureEntity signatureEntity) {
            super(null);
            Intrinsics.checkNotNullParameter(signatureEntity, "signatureEntity");
            this.signatureEntity = signatureEntity;
        }

        public final UserSignatureEntity getSignatureEntity() {
            return this.signatureEntity;
        }
    }
}
