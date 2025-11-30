package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddPensionEvent.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionEvent;", "", "<init>", "()V", "Error", "None", "UpdatedRequestList", "SignatureLoaded", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent$Error;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent$None;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent$SignatureLoaded;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent$UpdatedRequestList;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AddPensionEvent {
    public static final int $stable = 0;

    public /* synthetic */ AddPensionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: AddPensionEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionEvent$Error;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error extends AddPensionEvent {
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
            return 404762143;
        }

        public String toString() {
            return "Error";
        }

        private Error() {
            super(null);
        }
    }

    private AddPensionEvent() {
    }

    /* compiled from: AddPensionEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionEvent$None;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class None extends AddPensionEvent {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -679414719;
        }

        public String toString() {
            return "None";
        }

        private None() {
            super(null);
        }
    }

    /* compiled from: AddPensionEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionEvent$UpdatedRequestList;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent;", "requests", "", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "<init>", "(Ljava/util/List;)V", "getRequests", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UpdatedRequestList extends AddPensionEvent {
        public static final int $stable = 8;
        private final List<FindCheckTransferEntity> requests;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdatedRequestList copy$default(UpdatedRequestList updatedRequestList, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = updatedRequestList.requests;
            }
            return updatedRequestList.copy(list);
        }

        public final List<FindCheckTransferEntity> component1() {
            return this.requests;
        }

        public final UpdatedRequestList copy(List<FindCheckTransferEntity> requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return new UpdatedRequestList(requests);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdatedRequestList) && Intrinsics.areEqual(this.requests, ((UpdatedRequestList) other).requests);
        }

        public int hashCode() {
            return this.requests.hashCode();
        }

        public String toString() {
            return "UpdatedRequestList(requests=" + this.requests + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatedRequestList(List<FindCheckTransferEntity> requests) {
            super(null);
            Intrinsics.checkNotNullParameter(requests, "requests");
            this.requests = requests;
        }

        public final List<FindCheckTransferEntity> getRequests() {
            return this.requests;
        }
    }

    /* compiled from: AddPensionEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionEvent$SignatureLoaded;", "Lcom/moneyfarm/sections/pension/add/AddPensionEvent;", "userSignatureEntity", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;)V", "getUserSignatureEntity", "()Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SignatureLoaded extends AddPensionEvent {
        public static final int $stable = 8;
        private final UserSignatureEntity userSignatureEntity;

        public static /* synthetic */ SignatureLoaded copy$default(SignatureLoaded signatureLoaded, UserSignatureEntity userSignatureEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                userSignatureEntity = signatureLoaded.userSignatureEntity;
            }
            return signatureLoaded.copy(userSignatureEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final UserSignatureEntity getUserSignatureEntity() {
            return this.userSignatureEntity;
        }

        public final SignatureLoaded copy(UserSignatureEntity userSignatureEntity) {
            Intrinsics.checkNotNullParameter(userSignatureEntity, "userSignatureEntity");
            return new SignatureLoaded(userSignatureEntity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignatureLoaded) && Intrinsics.areEqual(this.userSignatureEntity, ((SignatureLoaded) other).userSignatureEntity);
        }

        public int hashCode() {
            return this.userSignatureEntity.hashCode();
        }

        public String toString() {
            return "SignatureLoaded(userSignatureEntity=" + this.userSignatureEntity + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignatureLoaded(UserSignatureEntity userSignatureEntity) {
            super(null);
            Intrinsics.checkNotNullParameter(userSignatureEntity, "userSignatureEntity");
            this.userSignatureEntity = userSignatureEntity;
        }

        public final UserSignatureEntity getUserSignatureEntity() {
            return this.userSignatureEntity;
        }
    }
}
