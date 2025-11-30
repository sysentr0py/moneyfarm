package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionElectionOptionEntity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001?B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003J§\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u0010:\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006@"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity;", "", "id", "", "optionCode", "totalHoldings", "Ljava/math/BigDecimal;", "electedHoldings", "isDefaultOption", "", "minExercisableMultipleQuantity", "minExercisableQuantity", "price", "cashMovementType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;", "unelectedHoldings", "maximumElectableHoldings", "totalAvailableCash", "payDate", "Ljava/util/Date;", "replyDeadline", "Ljava/time/Instant;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;ZLjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/Date;Ljava/time/Instant;)V", "getId", "()Ljava/lang/String;", "getOptionCode", "getTotalHoldings", "()Ljava/math/BigDecimal;", "getElectedHoldings", "()Z", "getMinExercisableMultipleQuantity", "getMinExercisableQuantity", "getPrice", "getCashMovementType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;", "getUnelectedHoldings", "getMaximumElectableHoldings", "getTotalAvailableCash", "getPayDate", "()Ljava/util/Date;", "getReplyDeadline", "()Ljava/time/Instant;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "CashMovementType", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CorporateActionElectionOptionEntity {
    private final CashMovementType cashMovementType;
    private final BigDecimal electedHoldings;
    private final String id;
    private final boolean isDefaultOption;
    private final BigDecimal maximumElectableHoldings;
    private final BigDecimal minExercisableMultipleQuantity;
    private final BigDecimal minExercisableQuantity;
    private final String optionCode;
    private final Date payDate;
    private final BigDecimal price;
    private final Instant replyDeadline;
    private final BigDecimal totalAvailableCash;
    private final BigDecimal totalHoldings;
    private final BigDecimal unelectedHoldings;

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final BigDecimal getUnelectedHoldings() {
        return this.unelectedHoldings;
    }

    /* renamed from: component11, reason: from getter */
    public final BigDecimal getMaximumElectableHoldings() {
        return this.maximumElectableHoldings;
    }

    /* renamed from: component12, reason: from getter */
    public final BigDecimal getTotalAvailableCash() {
        return this.totalAvailableCash;
    }

    /* renamed from: component13, reason: from getter */
    public final Date getPayDate() {
        return this.payDate;
    }

    /* renamed from: component14, reason: from getter */
    public final Instant getReplyDeadline() {
        return this.replyDeadline;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOptionCode() {
        return this.optionCode;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getTotalHoldings() {
        return this.totalHoldings;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getElectedHoldings() {
        return this.electedHoldings;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsDefaultOption() {
        return this.isDefaultOption;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getMinExercisableMultipleQuantity() {
        return this.minExercisableMultipleQuantity;
    }

    /* renamed from: component7, reason: from getter */
    public final BigDecimal getMinExercisableQuantity() {
        return this.minExercisableQuantity;
    }

    /* renamed from: component8, reason: from getter */
    public final BigDecimal getPrice() {
        return this.price;
    }

    /* renamed from: component9, reason: from getter */
    public final CashMovementType getCashMovementType() {
        return this.cashMovementType;
    }

    public final CorporateActionElectionOptionEntity copy(String id, String optionCode, BigDecimal totalHoldings, BigDecimal electedHoldings, boolean isDefaultOption, BigDecimal minExercisableMultipleQuantity, BigDecimal minExercisableQuantity, BigDecimal price, CashMovementType cashMovementType, BigDecimal unelectedHoldings, BigDecimal maximumElectableHoldings, BigDecimal totalAvailableCash, Date payDate, Instant replyDeadline) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(optionCode, "optionCode");
        Intrinsics.checkNotNullParameter(totalHoldings, "totalHoldings");
        Intrinsics.checkNotNullParameter(electedHoldings, "electedHoldings");
        return new CorporateActionElectionOptionEntity(id, optionCode, totalHoldings, electedHoldings, isDefaultOption, minExercisableMultipleQuantity, minExercisableQuantity, price, cashMovementType, unelectedHoldings, maximumElectableHoldings, totalAvailableCash, payDate, replyDeadline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionElectionOptionEntity)) {
            return false;
        }
        CorporateActionElectionOptionEntity corporateActionElectionOptionEntity = (CorporateActionElectionOptionEntity) other;
        return Intrinsics.areEqual(this.id, corporateActionElectionOptionEntity.id) && Intrinsics.areEqual(this.optionCode, corporateActionElectionOptionEntity.optionCode) && Intrinsics.areEqual(this.totalHoldings, corporateActionElectionOptionEntity.totalHoldings) && Intrinsics.areEqual(this.electedHoldings, corporateActionElectionOptionEntity.electedHoldings) && this.isDefaultOption == corporateActionElectionOptionEntity.isDefaultOption && Intrinsics.areEqual(this.minExercisableMultipleQuantity, corporateActionElectionOptionEntity.minExercisableMultipleQuantity) && Intrinsics.areEqual(this.minExercisableQuantity, corporateActionElectionOptionEntity.minExercisableQuantity) && Intrinsics.areEqual(this.price, corporateActionElectionOptionEntity.price) && this.cashMovementType == corporateActionElectionOptionEntity.cashMovementType && Intrinsics.areEqual(this.unelectedHoldings, corporateActionElectionOptionEntity.unelectedHoldings) && Intrinsics.areEqual(this.maximumElectableHoldings, corporateActionElectionOptionEntity.maximumElectableHoldings) && Intrinsics.areEqual(this.totalAvailableCash, corporateActionElectionOptionEntity.totalAvailableCash) && Intrinsics.areEqual(this.payDate, corporateActionElectionOptionEntity.payDate) && Intrinsics.areEqual(this.replyDeadline, corporateActionElectionOptionEntity.replyDeadline);
    }

    public int hashCode() {
        int hashCode = ((((((((this.id.hashCode() * 31) + this.optionCode.hashCode()) * 31) + this.totalHoldings.hashCode()) * 31) + this.electedHoldings.hashCode()) * 31) + Boolean.hashCode(this.isDefaultOption)) * 31;
        BigDecimal bigDecimal = this.minExercisableMultipleQuantity;
        int hashCode2 = (hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        BigDecimal bigDecimal2 = this.minExercisableQuantity;
        int hashCode3 = (hashCode2 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
        BigDecimal bigDecimal3 = this.price;
        int hashCode4 = (hashCode3 + (bigDecimal3 == null ? 0 : bigDecimal3.hashCode())) * 31;
        CashMovementType cashMovementType = this.cashMovementType;
        int hashCode5 = (hashCode4 + (cashMovementType == null ? 0 : cashMovementType.hashCode())) * 31;
        BigDecimal bigDecimal4 = this.unelectedHoldings;
        int hashCode6 = (hashCode5 + (bigDecimal4 == null ? 0 : bigDecimal4.hashCode())) * 31;
        BigDecimal bigDecimal5 = this.maximumElectableHoldings;
        int hashCode7 = (hashCode6 + (bigDecimal5 == null ? 0 : bigDecimal5.hashCode())) * 31;
        BigDecimal bigDecimal6 = this.totalAvailableCash;
        int hashCode8 = (hashCode7 + (bigDecimal6 == null ? 0 : bigDecimal6.hashCode())) * 31;
        Date date = this.payDate;
        int hashCode9 = (hashCode8 + (date == null ? 0 : date.hashCode())) * 31;
        Instant instant = this.replyDeadline;
        return hashCode9 + (instant != null ? instant.hashCode() : 0);
    }

    public String toString() {
        return "CorporateActionElectionOptionEntity(id=" + this.id + ", optionCode=" + this.optionCode + ", totalHoldings=" + this.totalHoldings + ", electedHoldings=" + this.electedHoldings + ", isDefaultOption=" + this.isDefaultOption + ", minExercisableMultipleQuantity=" + this.minExercisableMultipleQuantity + ", minExercisableQuantity=" + this.minExercisableQuantity + ", price=" + this.price + ", cashMovementType=" + this.cashMovementType + ", unelectedHoldings=" + this.unelectedHoldings + ", maximumElectableHoldings=" + this.maximumElectableHoldings + ", totalAvailableCash=" + this.totalAvailableCash + ", payDate=" + this.payDate + ", replyDeadline=" + this.replyDeadline + ")";
    }

    public CorporateActionElectionOptionEntity(String id, String optionCode, BigDecimal totalHoldings, BigDecimal electedHoldings, boolean z, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, CashMovementType cashMovementType, BigDecimal bigDecimal4, BigDecimal bigDecimal5, BigDecimal bigDecimal6, Date date, Instant instant) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(optionCode, "optionCode");
        Intrinsics.checkNotNullParameter(totalHoldings, "totalHoldings");
        Intrinsics.checkNotNullParameter(electedHoldings, "electedHoldings");
        this.id = id;
        this.optionCode = optionCode;
        this.totalHoldings = totalHoldings;
        this.electedHoldings = electedHoldings;
        this.isDefaultOption = z;
        this.minExercisableMultipleQuantity = bigDecimal;
        this.minExercisableQuantity = bigDecimal2;
        this.price = bigDecimal3;
        this.cashMovementType = cashMovementType;
        this.unelectedHoldings = bigDecimal4;
        this.maximumElectableHoldings = bigDecimal5;
        this.totalAvailableCash = bigDecimal6;
        this.payDate = date;
        this.replyDeadline = instant;
    }

    public final String getId() {
        return this.id;
    }

    public final String getOptionCode() {
        return this.optionCode;
    }

    public final BigDecimal getTotalHoldings() {
        return this.totalHoldings;
    }

    public final BigDecimal getElectedHoldings() {
        return this.electedHoldings;
    }

    public final boolean isDefaultOption() {
        return this.isDefaultOption;
    }

    public final BigDecimal getMinExercisableMultipleQuantity() {
        return this.minExercisableMultipleQuantity;
    }

    public final BigDecimal getMinExercisableQuantity() {
        return this.minExercisableQuantity;
    }

    public final BigDecimal getPrice() {
        return this.price;
    }

    public final CashMovementType getCashMovementType() {
        return this.cashMovementType;
    }

    public final BigDecimal getUnelectedHoldings() {
        return this.unelectedHoldings;
    }

    public final BigDecimal getMaximumElectableHoldings() {
        return this.maximumElectableHoldings;
    }

    public final BigDecimal getTotalAvailableCash() {
        return this.totalAvailableCash;
    }

    public final Date getPayDate() {
        return this.payDate;
    }

    public final Instant getReplyDeadline() {
        return this.replyDeadline;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CorporateActionElectionOptionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;", "", "<init>", "(Ljava/lang/String;I)V", "Debit", "Credit", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CashMovementType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CashMovementType[] $VALUES;
        public static final CashMovementType Debit = new CashMovementType("Debit", 0);
        public static final CashMovementType Credit = new CashMovementType("Credit", 1);

        private static final /* synthetic */ CashMovementType[] $values() {
            return new CashMovementType[]{Debit, Credit};
        }

        public static EnumEntries<CashMovementType> getEntries() {
            return $ENTRIES;
        }

        public static CashMovementType valueOf(String str) {
            return (CashMovementType) Enum.valueOf(CashMovementType.class, str);
        }

        public static CashMovementType[] values() {
            return (CashMovementType[]) $VALUES.clone();
        }

        static {
            CashMovementType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CashMovementType(String str, int i) {
        }
    }
}
