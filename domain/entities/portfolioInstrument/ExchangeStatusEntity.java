package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExchangeStatusEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/ExchangeStatusEntity;", "", "status", "", "details", "Lcom/moneyfarm/domain/entities/portfolioInstrument/ExchangeStatusDetailsEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/ExchangeStatusDetailsEntity;)V", "getStatus", "()Ljava/lang/String;", "getDetails", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/ExchangeStatusDetailsEntity;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ExchangeStatusEntity {
    private final ExchangeStatusDetailsEntity details;
    private final String status;

    public static /* synthetic */ ExchangeStatusEntity copy$default(ExchangeStatusEntity exchangeStatusEntity, String str, ExchangeStatusDetailsEntity exchangeStatusDetailsEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exchangeStatusEntity.status;
        }
        if ((i & 2) != 0) {
            exchangeStatusDetailsEntity = exchangeStatusEntity.details;
        }
        return exchangeStatusEntity.copy(str, exchangeStatusDetailsEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final ExchangeStatusDetailsEntity getDetails() {
        return this.details;
    }

    public final ExchangeStatusEntity copy(String status, ExchangeStatusDetailsEntity details) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        return new ExchangeStatusEntity(status, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeStatusEntity)) {
            return false;
        }
        ExchangeStatusEntity exchangeStatusEntity = (ExchangeStatusEntity) other;
        return Intrinsics.areEqual(this.status, exchangeStatusEntity.status) && Intrinsics.areEqual(this.details, exchangeStatusEntity.details);
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + this.details.hashCode();
    }

    public String toString() {
        return "ExchangeStatusEntity(status=" + this.status + ", details=" + this.details + ")";
    }

    public ExchangeStatusEntity(String status, ExchangeStatusDetailsEntity details) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        this.status = status;
        this.details = details;
    }

    public final ExchangeStatusDetailsEntity getDetails() {
        return this.details;
    }

    public final String getStatus() {
        return this.status;
    }
}
