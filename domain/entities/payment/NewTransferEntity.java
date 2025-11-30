package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferEntity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/NewTransferEntity;", "", TransferOnlyRoute.ARG_POLICY_NUMBER, "", "partialValue", "Ljava/math/BigDecimal;", TransferOnlyRoute.ARG_TOTAL_VALUE, TransferOnlyRoute.ARG_VALUATION_DATE, "externalProviderId", "hasBankruptcyOrder", "", "hasSafeguardedBenefits", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getPolicyNumber", "()Ljava/lang/String;", "getPartialValue", "()Ljava/math/BigDecimal;", "getTotalValue", "getValuationDate", "getExternalProviderId", "getHasBankruptcyOrder", "()Z", "getHasSafeguardedBenefits", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NewTransferEntity {
    private final String externalProviderId;
    private final boolean hasBankruptcyOrder;
    private final boolean hasSafeguardedBenefits;
    private final BigDecimal partialValue;
    private final String policyNumber;
    private final BigDecimal totalValue;
    private final String valuationDate;

    public NewTransferEntity(String policyNumber, BigDecimal partialValue, BigDecimal totalValue, String valuationDate, String externalProviderId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
        Intrinsics.checkNotNullParameter(partialValue, "partialValue");
        Intrinsics.checkNotNullParameter(totalValue, "totalValue");
        Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
        Intrinsics.checkNotNullParameter(externalProviderId, "externalProviderId");
        this.policyNumber = policyNumber;
        this.partialValue = partialValue;
        this.totalValue = totalValue;
        this.valuationDate = valuationDate;
        this.externalProviderId = externalProviderId;
        this.hasBankruptcyOrder = z;
        this.hasSafeguardedBenefits = z2;
    }

    public final String getPolicyNumber() {
        return this.policyNumber;
    }

    public final BigDecimal getPartialValue() {
        return this.partialValue;
    }

    public final BigDecimal getTotalValue() {
        return this.totalValue;
    }

    public final String getValuationDate() {
        return this.valuationDate;
    }

    public final String getExternalProviderId() {
        return this.externalProviderId;
    }

    public final boolean getHasBankruptcyOrder() {
        return this.hasBankruptcyOrder;
    }

    public final boolean getHasSafeguardedBenefits() {
        return this.hasSafeguardedBenefits;
    }
}
