package com.moneyfarm.domain.entities.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaEntity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;", "", "id", "", "status", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity$Status;", "source", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;", "portfolioId", "transferDetails", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;", "documentKey", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity$Status;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getStatus", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity$Status;", "getSource", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;", "getPortfolioId", "getTransferDetails", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;", "getDocumentKey", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Status", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaResponseEntity {
    private final String documentKey;
    private final String id;
    private final String portfolioId;
    private final TransferIsaSourceEntity source;
    private final Status status;
    private final TransferIsaTransferDetailsEntity transferDetails;

    public static /* synthetic */ TransferIsaResponseEntity copy$default(TransferIsaResponseEntity transferIsaResponseEntity, String str, Status status, TransferIsaSourceEntity transferIsaSourceEntity, String str2, TransferIsaTransferDetailsEntity transferIsaTransferDetailsEntity, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaResponseEntity.id;
        }
        if ((i & 2) != 0) {
            status = transferIsaResponseEntity.status;
        }
        if ((i & 4) != 0) {
            transferIsaSourceEntity = transferIsaResponseEntity.source;
        }
        if ((i & 8) != 0) {
            str2 = transferIsaResponseEntity.portfolioId;
        }
        if ((i & 16) != 0) {
            transferIsaTransferDetailsEntity = transferIsaResponseEntity.transferDetails;
        }
        if ((i & 32) != 0) {
            str3 = transferIsaResponseEntity.documentKey;
        }
        TransferIsaTransferDetailsEntity transferIsaTransferDetailsEntity2 = transferIsaTransferDetailsEntity;
        String str4 = str3;
        return transferIsaResponseEntity.copy(str, status, transferIsaSourceEntity, str2, transferIsaTransferDetailsEntity2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component3, reason: from getter */
    public final TransferIsaSourceEntity getSource() {
        return this.source;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component5, reason: from getter */
    public final TransferIsaTransferDetailsEntity getTransferDetails() {
        return this.transferDetails;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDocumentKey() {
        return this.documentKey;
    }

    public final TransferIsaResponseEntity copy(String id, Status status, TransferIsaSourceEntity source, String portfolioId, TransferIsaTransferDetailsEntity transferDetails, String documentKey) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        return new TransferIsaResponseEntity(id, status, source, portfolioId, transferDetails, documentKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaResponseEntity)) {
            return false;
        }
        TransferIsaResponseEntity transferIsaResponseEntity = (TransferIsaResponseEntity) other;
        return Intrinsics.areEqual(this.id, transferIsaResponseEntity.id) && this.status == transferIsaResponseEntity.status && Intrinsics.areEqual(this.source, transferIsaResponseEntity.source) && Intrinsics.areEqual(this.portfolioId, transferIsaResponseEntity.portfolioId) && Intrinsics.areEqual(this.transferDetails, transferIsaResponseEntity.transferDetails) && Intrinsics.areEqual(this.documentKey, transferIsaResponseEntity.documentKey);
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        Status status = this.status;
        int hashCode2 = (((hashCode + (status == null ? 0 : status.hashCode())) * 31) + this.source.hashCode()) * 31;
        String str = this.portfolioId;
        int hashCode3 = (((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.transferDetails.hashCode()) * 31;
        String str2 = this.documentKey;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TransferIsaResponseEntity(id=" + this.id + ", status=" + this.status + ", source=" + this.source + ", portfolioId=" + this.portfolioId + ", transferDetails=" + this.transferDetails + ", documentKey=" + this.documentKey + ")";
    }

    public TransferIsaResponseEntity(String id, Status status, TransferIsaSourceEntity source, String str, TransferIsaTransferDetailsEntity transferDetails, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        this.id = id;
        this.status = status;
        this.source = source;
        this.portfolioId = str;
        this.transferDetails = transferDetails;
        this.documentKey = str2;
    }

    public final String getId() {
        return this.id;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final TransferIsaSourceEntity getSource() {
        return this.source;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final TransferIsaTransferDetailsEntity getTransferDetails() {
        return this.transferDetails;
    }

    public final String getDocumentKey() {
        return this.documentKey;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TransferIsaEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Requested", "AwaitingFunds", "ProcessingFunds", "Completed", "Cancelled", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Requested = new Status("Requested", 0);
        public static final Status AwaitingFunds = new Status("AwaitingFunds", 1);
        public static final Status ProcessingFunds = new Status("ProcessingFunds", 2);
        public static final Status Completed = new Status("Completed", 3);
        public static final Status Cancelled = new Status("Cancelled", 4);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Requested, AwaitingFunds, ProcessingFunds, Completed, Cancelled};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
