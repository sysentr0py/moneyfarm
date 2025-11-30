package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CreateInvestmentOrderRequestEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/CreateInvestmentOrderRequestEntity;", "", FirebaseAnalytics.Param.DESTINATION, "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "frequency", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;)V", "getDestination", "()Ljava/lang/String;", "getAmount", "()Ljava/math/BigDecimal;", "getFrequency", "()Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CreateInvestmentOrderRequestEntity {
    private final BigDecimal amount;
    private final String destination;
    private final InvestmentOrderFrequencyEntity frequency;

    public static /* synthetic */ CreateInvestmentOrderRequestEntity copy$default(CreateInvestmentOrderRequestEntity createInvestmentOrderRequestEntity, String str, BigDecimal bigDecimal, InvestmentOrderFrequencyEntity investmentOrderFrequencyEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createInvestmentOrderRequestEntity.destination;
        }
        if ((i & 2) != 0) {
            bigDecimal = createInvestmentOrderRequestEntity.amount;
        }
        if ((i & 4) != 0) {
            investmentOrderFrequencyEntity = createInvestmentOrderRequestEntity.frequency;
        }
        return createInvestmentOrderRequestEntity.copy(str, bigDecimal, investmentOrderFrequencyEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final InvestmentOrderFrequencyEntity getFrequency() {
        return this.frequency;
    }

    public final CreateInvestmentOrderRequestEntity copy(String destination, BigDecimal amount, InvestmentOrderFrequencyEntity frequency) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        return new CreateInvestmentOrderRequestEntity(destination, amount, frequency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateInvestmentOrderRequestEntity)) {
            return false;
        }
        CreateInvestmentOrderRequestEntity createInvestmentOrderRequestEntity = (CreateInvestmentOrderRequestEntity) other;
        return Intrinsics.areEqual(this.destination, createInvestmentOrderRequestEntity.destination) && Intrinsics.areEqual(this.amount, createInvestmentOrderRequestEntity.amount) && Intrinsics.areEqual(this.frequency, createInvestmentOrderRequestEntity.frequency);
    }

    public int hashCode() {
        return (((this.destination.hashCode() * 31) + this.amount.hashCode()) * 31) + this.frequency.hashCode();
    }

    public String toString() {
        return "CreateInvestmentOrderRequestEntity(destination=" + this.destination + ", amount=" + this.amount + ", frequency=" + this.frequency + ")";
    }

    public CreateInvestmentOrderRequestEntity(String destination, BigDecimal amount, InvestmentOrderFrequencyEntity frequency) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        this.destination = destination;
        this.amount = amount;
        this.frequency = frequency;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final InvestmentOrderFrequencyEntity getFrequency() {
        return this.frequency;
    }
}
