package com.moneyfarm.sections.pension.add.signature;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SignatureIntent.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/pension/add/signature/SignatureIntent;", "", "<init>", "()V", "SaveSignature", "Lcom/moneyfarm/sections/pension/add/signature/SignatureIntent$SaveSignature;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class SignatureIntent {
    public static final int $stable = 0;

    public /* synthetic */ SignatureIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: SignatureIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/pension/add/signature/SignatureIntent$SaveSignature;", "Lcom/moneyfarm/sections/pension/add/signature/SignatureIntent;", "signature", "", "<init>", "(Ljava/lang/String;)V", "getSignature", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SaveSignature extends SignatureIntent {
        public static final int $stable = 0;
        private final String signature;

        public static /* synthetic */ SaveSignature copy$default(SaveSignature saveSignature, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = saveSignature.signature;
            }
            return saveSignature.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSignature() {
            return this.signature;
        }

        public final SaveSignature copy(String signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            return new SaveSignature(signature);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveSignature) && Intrinsics.areEqual(this.signature, ((SaveSignature) other).signature);
        }

        public int hashCode() {
            return this.signature.hashCode();
        }

        public String toString() {
            return "SaveSignature(signature=" + this.signature + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveSignature(String signature) {
            super(null);
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.signature = signature;
        }

        public final String getSignature() {
            return this.signature;
        }
    }

    private SignatureIntent() {
    }
}
