package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionElectRequestEntity.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectRequestEntity;", "", "portfolioId", "", "optionId", "quantity", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)V", "getPortfolioId", "()Ljava/lang/String;", "getOptionId", "getQuantity", "()Ljava/math/BigDecimal;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CorporateActionElectRequestEntity {
    private final String optionId;
    private final String portfolioId;
    private final BigDecimal quantity;

    public static /* synthetic */ CorporateActionElectRequestEntity copy$default(CorporateActionElectRequestEntity corporateActionElectRequestEntity, String str, String str2, BigDecimal bigDecimal, int i, Object obj) {
        if ((i & 1) != 0) {
            str = corporateActionElectRequestEntity.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = corporateActionElectRequestEntity.optionId;
        }
        if ((i & 4) != 0) {
            bigDecimal = corporateActionElectRequestEntity.quantity;
        }
        return corporateActionElectRequestEntity.copy(str, str2, bigDecimal);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOptionId() {
        return this.optionId;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getQuantity() {
        return this.quantity;
    }

    public final CorporateActionElectRequestEntity copy(String portfolioId, String optionId, BigDecimal quantity) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        return new CorporateActionElectRequestEntity(portfolioId, optionId, quantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionElectRequestEntity)) {
            return false;
        }
        CorporateActionElectRequestEntity corporateActionElectRequestEntity = (CorporateActionElectRequestEntity) other;
        return Intrinsics.areEqual(this.portfolioId, corporateActionElectRequestEntity.portfolioId) && Intrinsics.areEqual(this.optionId, corporateActionElectRequestEntity.optionId) && Intrinsics.areEqual(this.quantity, corporateActionElectRequestEntity.quantity);
    }

    public int hashCode() {
        return (((this.portfolioId.hashCode() * 31) + this.optionId.hashCode()) * 31) + this.quantity.hashCode();
    }

    public String toString() {
        return "CorporateActionElectRequestEntity(portfolioId=" + this.portfolioId + ", optionId=" + this.optionId + ", quantity=" + this.quantity + ")";
    }

    public CorporateActionElectRequestEntity(String portfolioId, String optionId, BigDecimal quantity) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        this.portfolioId = portfolioId;
        this.optionId = optionId;
        this.quantity = quantity;
    }

    public final String getOptionId() {
        return this.optionId;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final BigDecimal getQuantity() {
        return this.quantity;
    }
}
