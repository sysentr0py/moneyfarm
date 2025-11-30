package com.moneyfarm.domain.entities.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/transferisa/TransferIsaRequestEntity;", "", "source", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;", "portfolioId", "", "transferDetails", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;)V", "getSource", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity;", "getPortfolioId", "()Ljava/lang/String;", "getTransferDetails", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TransferIsaRequestEntity {
    private final String portfolioId;
    private final TransferIsaSourceEntity source;
    private final TransferIsaTransferDetailsEntity transferDetails;

    public static /* synthetic */ TransferIsaRequestEntity copy$default(TransferIsaRequestEntity transferIsaRequestEntity, TransferIsaSourceEntity transferIsaSourceEntity, String str, TransferIsaTransferDetailsEntity transferIsaTransferDetailsEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            transferIsaSourceEntity = transferIsaRequestEntity.source;
        }
        if ((i & 2) != 0) {
            str = transferIsaRequestEntity.portfolioId;
        }
        if ((i & 4) != 0) {
            transferIsaTransferDetailsEntity = transferIsaRequestEntity.transferDetails;
        }
        return transferIsaRequestEntity.copy(transferIsaSourceEntity, str, transferIsaTransferDetailsEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final TransferIsaSourceEntity getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component3, reason: from getter */
    public final TransferIsaTransferDetailsEntity getTransferDetails() {
        return this.transferDetails;
    }

    public final TransferIsaRequestEntity copy(TransferIsaSourceEntity source, String portfolioId, TransferIsaTransferDetailsEntity transferDetails) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        return new TransferIsaRequestEntity(source, portfolioId, transferDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaRequestEntity)) {
            return false;
        }
        TransferIsaRequestEntity transferIsaRequestEntity = (TransferIsaRequestEntity) other;
        return Intrinsics.areEqual(this.source, transferIsaRequestEntity.source) && Intrinsics.areEqual(this.portfolioId, transferIsaRequestEntity.portfolioId) && Intrinsics.areEqual(this.transferDetails, transferIsaRequestEntity.transferDetails);
    }

    public int hashCode() {
        return (((this.source.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.transferDetails.hashCode();
    }

    public String toString() {
        return "TransferIsaRequestEntity(source=" + this.source + ", portfolioId=" + this.portfolioId + ", transferDetails=" + this.transferDetails + ")";
    }

    public TransferIsaRequestEntity(TransferIsaSourceEntity source, String portfolioId, TransferIsaTransferDetailsEntity transferDetails) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        this.source = source;
        this.portfolioId = portfolioId;
        this.transferDetails = transferDetails;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final TransferIsaSourceEntity getSource() {
        return this.source;
    }

    public final TransferIsaTransferDetailsEntity getTransferDetails() {
        return this.transferDetails;
    }
}
