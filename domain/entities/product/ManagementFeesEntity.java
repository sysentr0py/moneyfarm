package com.moneyfarm.domain.entities.product;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ManagementFeesEntity.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002-.BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003JW\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u0006/"}, d2 = {"Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity;", "", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "distributionChannel", "", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "brackets", "", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketEntity;", "freeDiscountedAmount", "", "vatRate", "<init>", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "getDistributionChannel", "()Ljava/lang/String;", "getInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "getInvestmentAllocation", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getBrackets", "()Ljava/util/List;", "getFreeDiscountedAmount", "()Ljava/lang/Number;", "getVatRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "BracketEntity", "BracketTypeEntity", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ManagementFeesEntity {
    private final List<BracketEntity> brackets;
    private final String distributionChannel;
    private final Number freeDiscountedAmount;
    private final InvestmentAllocationEntity investmentAllocation;
    private final InvestmentStyleEntity investmentStyle;
    private final ProductEntity product;
    private final Number vatRate;

    public static /* synthetic */ ManagementFeesEntity copy$default(ManagementFeesEntity managementFeesEntity, ProductEntity productEntity, String str, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List list, Number number, Number number2, int i, Object obj) {
        if ((i & 1) != 0) {
            productEntity = managementFeesEntity.product;
        }
        if ((i & 2) != 0) {
            str = managementFeesEntity.distributionChannel;
        }
        if ((i & 4) != 0) {
            investmentStyleEntity = managementFeesEntity.investmentStyle;
        }
        if ((i & 8) != 0) {
            investmentAllocationEntity = managementFeesEntity.investmentAllocation;
        }
        if ((i & 16) != 0) {
            list = managementFeesEntity.brackets;
        }
        if ((i & 32) != 0) {
            number = managementFeesEntity.freeDiscountedAmount;
        }
        if ((i & 64) != 0) {
            number2 = managementFeesEntity.vatRate;
        }
        Number number3 = number;
        Number number4 = number2;
        List list2 = list;
        InvestmentStyleEntity investmentStyleEntity2 = investmentStyleEntity;
        return managementFeesEntity.copy(productEntity, str, investmentStyleEntity2, investmentAllocationEntity, list2, number3, number4);
    }

    /* renamed from: component1, reason: from getter */
    public final ProductEntity getProduct() {
        return this.product;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDistributionChannel() {
        return this.distributionChannel;
    }

    /* renamed from: component3, reason: from getter */
    public final InvestmentStyleEntity getInvestmentStyle() {
        return this.investmentStyle;
    }

    /* renamed from: component4, reason: from getter */
    public final InvestmentAllocationEntity getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    public final List<BracketEntity> component5() {
        return this.brackets;
    }

    /* renamed from: component6, reason: from getter */
    public final Number getFreeDiscountedAmount() {
        return this.freeDiscountedAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final Number getVatRate() {
        return this.vatRate;
    }

    public final ManagementFeesEntity copy(ProductEntity product, String distributionChannel, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<BracketEntity> brackets, Number freeDiscountedAmount, Number vatRate) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(brackets, "brackets");
        Intrinsics.checkNotNullParameter(vatRate, "vatRate");
        return new ManagementFeesEntity(product, distributionChannel, investmentStyle, investmentAllocation, brackets, freeDiscountedAmount, vatRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManagementFeesEntity)) {
            return false;
        }
        ManagementFeesEntity managementFeesEntity = (ManagementFeesEntity) other;
        return this.product == managementFeesEntity.product && Intrinsics.areEqual(this.distributionChannel, managementFeesEntity.distributionChannel) && this.investmentStyle == managementFeesEntity.investmentStyle && this.investmentAllocation == managementFeesEntity.investmentAllocation && Intrinsics.areEqual(this.brackets, managementFeesEntity.brackets) && Intrinsics.areEqual(this.freeDiscountedAmount, managementFeesEntity.freeDiscountedAmount) && Intrinsics.areEqual(this.vatRate, managementFeesEntity.vatRate);
    }

    public int hashCode() {
        int hashCode = ((((((((this.product.hashCode() * 31) + this.distributionChannel.hashCode()) * 31) + this.investmentStyle.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31) + this.brackets.hashCode()) * 31;
        Number number = this.freeDiscountedAmount;
        return ((hashCode + (number == null ? 0 : number.hashCode())) * 31) + this.vatRate.hashCode();
    }

    public String toString() {
        return "ManagementFeesEntity(product=" + this.product + ", distributionChannel=" + this.distributionChannel + ", investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", brackets=" + this.brackets + ", freeDiscountedAmount=" + this.freeDiscountedAmount + ", vatRate=" + this.vatRate + ")";
    }

    public ManagementFeesEntity(ProductEntity product, String distributionChannel, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<BracketEntity> brackets, Number number, Number vatRate) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(brackets, "brackets");
        Intrinsics.checkNotNullParameter(vatRate, "vatRate");
        this.product = product;
        this.distributionChannel = distributionChannel;
        this.investmentStyle = investmentStyle;
        this.investmentAllocation = investmentAllocation;
        this.brackets = brackets;
        this.freeDiscountedAmount = number;
        this.vatRate = vatRate;
    }

    public /* synthetic */ ManagementFeesEntity(ProductEntity productEntity, String str, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List list, Number number, Number number2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(productEntity, str, investmentStyleEntity, investmentAllocationEntity, list, (i & 32) != 0 ? null : number, number2);
    }

    public final ProductEntity getProduct() {
        return this.product;
    }

    public final String getDistributionChannel() {
        return this.distributionChannel;
    }

    public final InvestmentStyleEntity getInvestmentStyle() {
        return this.investmentStyle;
    }

    public final InvestmentAllocationEntity getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    public final List<BracketEntity> getBrackets() {
        return this.brackets;
    }

    public final Number getFreeDiscountedAmount() {
        return this.freeDiscountedAmount;
    }

    public final Number getVatRate() {
        return this.vatRate;
    }

    /* compiled from: ManagementFeesEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003JZ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006*"}, d2 = {"Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketEntity;", "", "type", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketTypeEntity;", "fee", "", "grossFee", "discountedFee", "grossDiscountedFee", "from", "", TypedValues.TransitionType.S_TO, "<init>", "(Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketTypeEntity;DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Number;Ljava/lang/Number;)V", "getType", "()Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketTypeEntity;", "getFee", "()D", "getGrossFee", "getDiscountedFee", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getGrossDiscountedFee", "getFrom", "()Ljava/lang/Number;", "getTo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketTypeEntity;DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Number;Ljava/lang/Number;)Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketEntity;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class BracketEntity {
        private final Double discountedFee;
        private final double fee;
        private final Number from;
        private final Double grossDiscountedFee;
        private final double grossFee;
        private final Number to;
        private final BracketTypeEntity type;

        public static /* synthetic */ BracketEntity copy$default(BracketEntity bracketEntity, BracketTypeEntity bracketTypeEntity, double d, double d2, Double d3, Double d4, Number number, Number number2, int i, Object obj) {
            if ((i & 1) != 0) {
                bracketTypeEntity = bracketEntity.type;
            }
            if ((i & 2) != 0) {
                d = bracketEntity.fee;
            }
            if ((i & 4) != 0) {
                d2 = bracketEntity.grossFee;
            }
            if ((i & 8) != 0) {
                d3 = bracketEntity.discountedFee;
            }
            if ((i & 16) != 0) {
                d4 = bracketEntity.grossDiscountedFee;
            }
            if ((i & 32) != 0) {
                number = bracketEntity.from;
            }
            if ((i & 64) != 0) {
                number2 = bracketEntity.to;
            }
            double d5 = d2;
            return bracketEntity.copy(bracketTypeEntity, d, d5, d3, d4, number, number2);
        }

        /* renamed from: component1, reason: from getter */
        public final BracketTypeEntity getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final double getFee() {
            return this.fee;
        }

        /* renamed from: component3, reason: from getter */
        public final double getGrossFee() {
            return this.grossFee;
        }

        /* renamed from: component4, reason: from getter */
        public final Double getDiscountedFee() {
            return this.discountedFee;
        }

        /* renamed from: component5, reason: from getter */
        public final Double getGrossDiscountedFee() {
            return this.grossDiscountedFee;
        }

        /* renamed from: component6, reason: from getter */
        public final Number getFrom() {
            return this.from;
        }

        /* renamed from: component7, reason: from getter */
        public final Number getTo() {
            return this.to;
        }

        public final BracketEntity copy(BracketTypeEntity type, double fee, double grossFee, Double discountedFee, Double grossDiscountedFee, Number from, Number to) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(from, "from");
            return new BracketEntity(type, fee, grossFee, discountedFee, grossDiscountedFee, from, to);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BracketEntity)) {
                return false;
            }
            BracketEntity bracketEntity = (BracketEntity) other;
            return this.type == bracketEntity.type && Double.compare(this.fee, bracketEntity.fee) == 0 && Double.compare(this.grossFee, bracketEntity.grossFee) == 0 && Intrinsics.areEqual((Object) this.discountedFee, (Object) bracketEntity.discountedFee) && Intrinsics.areEqual((Object) this.grossDiscountedFee, (Object) bracketEntity.grossDiscountedFee) && Intrinsics.areEqual(this.from, bracketEntity.from) && Intrinsics.areEqual(this.to, bracketEntity.to);
        }

        public int hashCode() {
            int hashCode = ((((this.type.hashCode() * 31) + Double.hashCode(this.fee)) * 31) + Double.hashCode(this.grossFee)) * 31;
            Double d = this.discountedFee;
            int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.grossDiscountedFee;
            int hashCode3 = (((hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31) + this.from.hashCode()) * 31;
            Number number = this.to;
            return hashCode3 + (number != null ? number.hashCode() : 0);
        }

        public String toString() {
            return "BracketEntity(type=" + this.type + ", fee=" + this.fee + ", grossFee=" + this.grossFee + ", discountedFee=" + this.discountedFee + ", grossDiscountedFee=" + this.grossDiscountedFee + ", from=" + this.from + ", to=" + this.to + ")";
        }

        public BracketEntity(BracketTypeEntity type, double d, double d2, Double d3, Double d4, Number from, Number number) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(from, "from");
            this.type = type;
            this.fee = d;
            this.grossFee = d2;
            this.discountedFee = d3;
            this.grossDiscountedFee = d4;
            this.from = from;
            this.to = number;
        }

        public /* synthetic */ BracketEntity(BracketTypeEntity bracketTypeEntity, double d, double d2, Double d3, Double d4, Number number, Number number2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bracketTypeEntity, d, d2, (i & 8) != 0 ? null : d3, (i & 16) != 0 ? null : d4, number, (i & 64) != 0 ? null : number2);
        }

        public final BracketTypeEntity getType() {
            return this.type;
        }

        public final double getFee() {
            return this.fee;
        }

        public final double getGrossFee() {
            return this.grossFee;
        }

        public final Double getDiscountedFee() {
            return this.discountedFee;
        }

        public final Double getGrossDiscountedFee() {
            return this.grossDiscountedFee;
        }

        public final Number getFrom() {
            return this.from;
        }

        public final Number getTo() {
            return this.to;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ManagementFeesEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketTypeEntity;", "", "<init>", "(Ljava/lang/String;I)V", "Percentage", "Fixed", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BracketTypeEntity {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BracketTypeEntity[] $VALUES;
        public static final BracketTypeEntity Percentage = new BracketTypeEntity("Percentage", 0);
        public static final BracketTypeEntity Fixed = new BracketTypeEntity("Fixed", 1);

        private static final /* synthetic */ BracketTypeEntity[] $values() {
            return new BracketTypeEntity[]{Percentage, Fixed};
        }

        public static EnumEntries<BracketTypeEntity> getEntries() {
            return $ENTRIES;
        }

        public static BracketTypeEntity valueOf(String str) {
            return (BracketTypeEntity) Enum.valueOf(BracketTypeEntity.class, str);
        }

        public static BracketTypeEntity[] values() {
            return (BracketTypeEntity[]) $VALUES.clone();
        }

        static {
            BracketTypeEntity[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BracketTypeEntity(String str, int i) {
        }
    }
}
