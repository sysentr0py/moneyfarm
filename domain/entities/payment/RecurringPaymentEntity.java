package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPaymentEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006'"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/RecurringPaymentEntity;", "", "id", "", "paymentMethod", "Lcom/moneyfarm/domain/entities/payment/LegacyPaymentMethodEntity;", "paymentDay", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "from", FirebaseAnalytics.Param.DESTINATION, "destinationPortfolioId", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/LegacyPaymentMethodEntity;ILjava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPaymentMethod", "()Lcom/moneyfarm/domain/entities/payment/LegacyPaymentMethodEntity;", "getPaymentDay", "()I", "getAmount", "()Ljava/math/BigDecimal;", "getFrom", "getDestination", "getDestinationPortfolioId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class RecurringPaymentEntity {
    private final BigDecimal amount;
    private final String destination;
    private final String destinationPortfolioId;
    private final String from;
    private final String id;
    private final int paymentDay;
    private final LegacyPaymentMethodEntity paymentMethod;

    public static /* synthetic */ RecurringPaymentEntity copy$default(RecurringPaymentEntity recurringPaymentEntity, String str, LegacyPaymentMethodEntity legacyPaymentMethodEntity, int i, BigDecimal bigDecimal, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recurringPaymentEntity.id;
        }
        if ((i2 & 2) != 0) {
            legacyPaymentMethodEntity = recurringPaymentEntity.paymentMethod;
        }
        if ((i2 & 4) != 0) {
            i = recurringPaymentEntity.paymentDay;
        }
        if ((i2 & 8) != 0) {
            bigDecimal = recurringPaymentEntity.amount;
        }
        if ((i2 & 16) != 0) {
            str2 = recurringPaymentEntity.from;
        }
        if ((i2 & 32) != 0) {
            str3 = recurringPaymentEntity.destination;
        }
        if ((i2 & 64) != 0) {
            str4 = recurringPaymentEntity.destinationPortfolioId;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        int i3 = i;
        return recurringPaymentEntity.copy(str, legacyPaymentMethodEntity, i3, bigDecimal, str7, str5, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final LegacyPaymentMethodEntity getPaymentMethod() {
        return this.paymentMethod;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPaymentDay() {
        return this.paymentDay;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDestinationPortfolioId() {
        return this.destinationPortfolioId;
    }

    public final RecurringPaymentEntity copy(String id, LegacyPaymentMethodEntity paymentMethod, int paymentDay, BigDecimal amount, String from, String destination, String destinationPortfolioId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new RecurringPaymentEntity(id, paymentMethod, paymentDay, amount, from, destination, destinationPortfolioId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecurringPaymentEntity)) {
            return false;
        }
        RecurringPaymentEntity recurringPaymentEntity = (RecurringPaymentEntity) other;
        return Intrinsics.areEqual(this.id, recurringPaymentEntity.id) && this.paymentMethod == recurringPaymentEntity.paymentMethod && this.paymentDay == recurringPaymentEntity.paymentDay && Intrinsics.areEqual(this.amount, recurringPaymentEntity.amount) && Intrinsics.areEqual(this.from, recurringPaymentEntity.from) && Intrinsics.areEqual(this.destination, recurringPaymentEntity.destination) && Intrinsics.areEqual(this.destinationPortfolioId, recurringPaymentEntity.destinationPortfolioId);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.id.hashCode() * 31) + this.paymentMethod.hashCode()) * 31) + Integer.hashCode(this.paymentDay)) * 31) + this.amount.hashCode()) * 31) + this.from.hashCode()) * 31) + this.destination.hashCode()) * 31;
        String str = this.destinationPortfolioId;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RecurringPaymentEntity(id=" + this.id + ", paymentMethod=" + this.paymentMethod + ", paymentDay=" + this.paymentDay + ", amount=" + this.amount + ", from=" + this.from + ", destination=" + this.destination + ", destinationPortfolioId=" + this.destinationPortfolioId + ")";
    }

    public RecurringPaymentEntity(String id, LegacyPaymentMethodEntity paymentMethod, int i, BigDecimal amount, String from, String destination, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.id = id;
        this.paymentMethod = paymentMethod;
        this.paymentDay = i;
        this.amount = amount;
        this.from = from;
        this.destination = destination;
        this.destinationPortfolioId = str;
    }

    public final String getId() {
        return this.id;
    }

    public final LegacyPaymentMethodEntity getPaymentMethod() {
        return this.paymentMethod;
    }

    public final int getPaymentDay() {
        return this.paymentDay;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final String getDestinationPortfolioId() {
        return this.destinationPortfolioId;
    }
}
