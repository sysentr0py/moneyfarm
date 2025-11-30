package com.moneyfarm.domain.entities.promotions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PromotionEntity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003()*BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JS\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/PromotionEntity;", "", "code", "", "description", "type", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Type;", "status", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Status;", "startDate", "endDate", "details", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Type;Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Status;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details;)V", "getCode", "()Ljava/lang/String;", "getDescription", "getType", "()Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Type;", "getStatus", "()Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Status;", "getStartDate", "getEndDate", "getDetails", "()Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Type", "Status", "Details", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PromotionEntity {
    private final String code;
    private final String description;
    private final Details details;
    private final String endDate;
    private final String startDate;
    private final Status status;
    private final Type type;

    public static /* synthetic */ PromotionEntity copy$default(PromotionEntity promotionEntity, String str, String str2, Type type, Status status, String str3, String str4, Details details, int i, Object obj) {
        if ((i & 1) != 0) {
            str = promotionEntity.code;
        }
        if ((i & 2) != 0) {
            str2 = promotionEntity.description;
        }
        if ((i & 4) != 0) {
            type = promotionEntity.type;
        }
        if ((i & 8) != 0) {
            status = promotionEntity.status;
        }
        if ((i & 16) != 0) {
            str3 = promotionEntity.startDate;
        }
        if ((i & 32) != 0) {
            str4 = promotionEntity.endDate;
        }
        if ((i & 64) != 0) {
            details = promotionEntity.details;
        }
        String str5 = str4;
        Details details2 = details;
        String str6 = str3;
        Type type2 = type;
        return promotionEntity.copy(str, str2, type2, status, str6, str5, details2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* renamed from: component7, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    public final PromotionEntity copy(String code, String description, Type type, Status status, String startDate, String endDate, Details details) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        return new PromotionEntity(code, description, type, status, startDate, endDate, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionEntity)) {
            return false;
        }
        PromotionEntity promotionEntity = (PromotionEntity) other;
        return Intrinsics.areEqual(this.code, promotionEntity.code) && Intrinsics.areEqual(this.description, promotionEntity.description) && this.type == promotionEntity.type && this.status == promotionEntity.status && Intrinsics.areEqual(this.startDate, promotionEntity.startDate) && Intrinsics.areEqual(this.endDate, promotionEntity.endDate) && Intrinsics.areEqual(this.details, promotionEntity.details);
    }

    public int hashCode() {
        int hashCode = ((((((this.code.hashCode() * 31) + this.description.hashCode()) * 31) + this.type.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.startDate;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endDate;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.details.hashCode();
    }

    public String toString() {
        return "PromotionEntity(code=" + this.code + ", description=" + this.description + ", type=" + this.type + ", status=" + this.status + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", details=" + this.details + ")";
    }

    public PromotionEntity(String code, String description, Type type, Status status, String str, String str2, Details details) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        this.code = code;
        this.description = description;
        this.type = type;
        this.status = status;
        this.startDate = str;
        this.endDate = str2;
        this.details = details;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Details getDetails() {
        return this.details;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final Type getType() {
        return this.type;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PromotionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Bonus", "Discount", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type Bonus = new Type("Bonus", 0);
        public static final Type Discount = new Type("Discount", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Bonus, Discount};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i) {
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PromotionEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Active", "Expired", "PendingActivation", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Active = new Status("Active", 0);
        public static final Status Expired = new Status("Expired", 1);
        public static final Status PendingActivation = new Status("PendingActivation", 2);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Active, Expired, PendingActivation};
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

    /* compiled from: PromotionEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details;", "", "Bonus", "Discount", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details$Bonus;", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details$Discount;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Details {

        /* compiled from: PromotionEntity.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details$Bonus;", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details;", "bonusAmount", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getBonusAmount", "()Ljava/math/BigDecimal;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Bonus implements Details {
            private final BigDecimal bonusAmount;

            public static /* synthetic */ Bonus copy$default(Bonus bonus, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = bonus.bonusAmount;
                }
                return bonus.copy(bigDecimal);
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getBonusAmount() {
                return this.bonusAmount;
            }

            public final Bonus copy(BigDecimal bonusAmount) {
                Intrinsics.checkNotNullParameter(bonusAmount, "bonusAmount");
                return new Bonus(bonusAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Bonus) && Intrinsics.areEqual(this.bonusAmount, ((Bonus) other).bonusAmount);
            }

            public int hashCode() {
                return this.bonusAmount.hashCode();
            }

            public String toString() {
                return "Bonus(bonusAmount=" + this.bonusAmount + ")";
            }

            public Bonus(BigDecimal bonusAmount) {
                Intrinsics.checkNotNullParameter(bonusAmount, "bonusAmount");
                this.bonusAmount = bonusAmount;
            }

            public final BigDecimal getBonusAmount() {
                return this.bonusAmount;
            }
        }

        /* compiled from: PromotionEntity.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details$Discount;", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity$Details;", "discountType", "", "discountValue", "Ljava/math/BigDecimal;", "discountedFeeTypes", "", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/util/List;)V", "getDiscountType", "()Ljava/lang/String;", "getDiscountValue", "()Ljava/math/BigDecimal;", "getDiscountedFeeTypes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Discount implements Details {
            private final String discountType;
            private final BigDecimal discountValue;
            private final List<String> discountedFeeTypes;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Discount copy$default(Discount discount, String str, BigDecimal bigDecimal, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = discount.discountType;
                }
                if ((i & 2) != 0) {
                    bigDecimal = discount.discountValue;
                }
                if ((i & 4) != 0) {
                    list = discount.discountedFeeTypes;
                }
                return discount.copy(str, bigDecimal, list);
            }

            /* renamed from: component1, reason: from getter */
            public final String getDiscountType() {
                return this.discountType;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getDiscountValue() {
                return this.discountValue;
            }

            public final List<String> component3() {
                return this.discountedFeeTypes;
            }

            public final Discount copy(String discountType, BigDecimal discountValue, List<String> discountedFeeTypes) {
                Intrinsics.checkNotNullParameter(discountType, "discountType");
                Intrinsics.checkNotNullParameter(discountValue, "discountValue");
                Intrinsics.checkNotNullParameter(discountedFeeTypes, "discountedFeeTypes");
                return new Discount(discountType, discountValue, discountedFeeTypes);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Discount)) {
                    return false;
                }
                Discount discount = (Discount) other;
                return Intrinsics.areEqual(this.discountType, discount.discountType) && Intrinsics.areEqual(this.discountValue, discount.discountValue) && Intrinsics.areEqual(this.discountedFeeTypes, discount.discountedFeeTypes);
            }

            public int hashCode() {
                return (((this.discountType.hashCode() * 31) + this.discountValue.hashCode()) * 31) + this.discountedFeeTypes.hashCode();
            }

            public String toString() {
                return "Discount(discountType=" + this.discountType + ", discountValue=" + this.discountValue + ", discountedFeeTypes=" + this.discountedFeeTypes + ")";
            }

            public Discount(String discountType, BigDecimal discountValue, List<String> discountedFeeTypes) {
                Intrinsics.checkNotNullParameter(discountType, "discountType");
                Intrinsics.checkNotNullParameter(discountValue, "discountValue");
                Intrinsics.checkNotNullParameter(discountedFeeTypes, "discountedFeeTypes");
                this.discountType = discountType;
                this.discountValue = discountValue;
                this.discountedFeeTypes = discountedFeeTypes;
            }

            public final String getDiscountType() {
                return this.discountType;
            }

            public final BigDecimal getDiscountValue() {
                return this.discountValue;
            }

            public final List<String> getDiscountedFeeTypes() {
                return this.discountedFeeTypes;
            }
        }
    }
}
