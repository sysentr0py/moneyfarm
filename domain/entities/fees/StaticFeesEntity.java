package com.moneyfarm.domain.entities.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StaticFeesEntity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u001c\u001d\u001e\u001f !\"B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "", "vat", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Vat;", "fees", "", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Fee;", "custody", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;", "<init>", "(Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Vat;Ljava/util/List;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;)V", "getVat", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Vat;", "getFees", "()Ljava/util/List;", "getCustody", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "CalculationType", "Frequency", "Vat", "Fee", "Custody", "Bracket", "MinimumFlatAmount", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class StaticFeesEntity {
    private final Custody custody;
    private final List<Fee> fees;
    private final Vat vat;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StaticFeesEntity copy$default(StaticFeesEntity staticFeesEntity, Vat vat, List list, Custody custody, int i, Object obj) {
        if ((i & 1) != 0) {
            vat = staticFeesEntity.vat;
        }
        if ((i & 2) != 0) {
            list = staticFeesEntity.fees;
        }
        if ((i & 4) != 0) {
            custody = staticFeesEntity.custody;
        }
        return staticFeesEntity.copy(vat, list, custody);
    }

    /* renamed from: component1, reason: from getter */
    public final Vat getVat() {
        return this.vat;
    }

    public final List<Fee> component2() {
        return this.fees;
    }

    /* renamed from: component3, reason: from getter */
    public final Custody getCustody() {
        return this.custody;
    }

    public final StaticFeesEntity copy(Vat vat, List<Fee> fees, Custody custody) {
        Intrinsics.checkNotNullParameter(vat, "vat");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(custody, "custody");
        return new StaticFeesEntity(vat, fees, custody);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticFeesEntity)) {
            return false;
        }
        StaticFeesEntity staticFeesEntity = (StaticFeesEntity) other;
        return Intrinsics.areEqual(this.vat, staticFeesEntity.vat) && Intrinsics.areEqual(this.fees, staticFeesEntity.fees) && Intrinsics.areEqual(this.custody, staticFeesEntity.custody);
    }

    public int hashCode() {
        return (((this.vat.hashCode() * 31) + this.fees.hashCode()) * 31) + this.custody.hashCode();
    }

    public String toString() {
        return "StaticFeesEntity(vat=" + this.vat + ", fees=" + this.fees + ", custody=" + this.custody + ")";
    }

    public StaticFeesEntity(Vat vat, List<Fee> fees, Custody custody) {
        Intrinsics.checkNotNullParameter(vat, "vat");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(custody, "custody");
        this.vat = vat;
        this.fees = fees;
        this.custody = custody;
    }

    public final Custody getCustody() {
        return this.custody;
    }

    public final List<Fee> getFees() {
        return this.fees;
    }

    public final Vat getVat() {
        return this.vat;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: StaticFeesEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;", "", "<init>", "(Ljava/lang/String;I)V", "Percentage", "Fixed", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CalculationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CalculationType[] $VALUES;
        public static final CalculationType Percentage = new CalculationType("Percentage", 0);
        public static final CalculationType Fixed = new CalculationType("Fixed", 1);

        private static final /* synthetic */ CalculationType[] $values() {
            return new CalculationType[]{Percentage, Fixed};
        }

        public static EnumEntries<CalculationType> getEntries() {
            return $ENTRIES;
        }

        public static CalculationType valueOf(String str) {
            return (CalculationType) Enum.valueOf(CalculationType.class, str);
        }

        public static CalculationType[] values() {
            return (CalculationType[]) $VALUES.clone();
        }

        private CalculationType(String str, int i) {
        }

        static {
            CalculationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: StaticFeesEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", "", "<init>", "(Ljava/lang/String;I)V", "Monthly", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Frequency {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Frequency[] $VALUES;
        public static final Frequency Monthly = new Frequency("Monthly", 0);

        private static final /* synthetic */ Frequency[] $values() {
            return new Frequency[]{Monthly};
        }

        public static EnumEntries<Frequency> getEntries() {
            return $ENTRIES;
        }

        public static Frequency valueOf(String str) {
            return (Frequency) Enum.valueOf(Frequency.class, str);
        }

        public static Frequency[] values() {
            return (Frequency[]) $VALUES.clone();
        }

        private Frequency(String str, int i) {
        }

        static {
            Frequency[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: StaticFeesEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Vat;", "", "included", "", "vatRate", "", "<init>", "(ZD)V", "getIncluded", "()Z", "getVatRate", "()D", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Vat {
        private final boolean included;
        private final double vatRate;

        public static /* synthetic */ Vat copy$default(Vat vat, boolean z, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                z = vat.included;
            }
            if ((i & 2) != 0) {
                d = vat.vatRate;
            }
            return vat.copy(z, d);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIncluded() {
            return this.included;
        }

        /* renamed from: component2, reason: from getter */
        public final double getVatRate() {
            return this.vatRate;
        }

        public final Vat copy(boolean included, double vatRate) {
            return new Vat(included, vatRate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Vat)) {
                return false;
            }
            Vat vat = (Vat) other;
            return this.included == vat.included && Double.compare(this.vatRate, vat.vatRate) == 0;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.included) * 31) + Double.hashCode(this.vatRate);
        }

        public String toString() {
            return "Vat(included=" + this.included + ", vatRate=" + this.vatRate + ")";
        }

        public Vat(boolean z, double d) {
            this.included = z;
            this.vatRate = d;
        }

        public final boolean getIncluded() {
            return this.included;
        }

        public final double getVatRate() {
            return this.vatRate;
        }
    }

    /* compiled from: StaticFeesEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Fee;", "", "investmentStyle", "", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "allocationStrategy", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "brackets", "", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Bracket;", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/List;)V", "getInvestmentStyle", "()Ljava/util/Set;", "getAllocationStrategy", "getBrackets", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Fee {
        private final Set<InvestmentAllocationEntity> allocationStrategy;
        private final List<Bracket> brackets;
        private final Set<InvestmentStyleEntity> investmentStyle;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Fee copy$default(Fee fee, Set set, Set set2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                set = fee.investmentStyle;
            }
            if ((i & 2) != 0) {
                set2 = fee.allocationStrategy;
            }
            if ((i & 4) != 0) {
                list = fee.brackets;
            }
            return fee.copy(set, set2, list);
        }

        public final Set<InvestmentStyleEntity> component1() {
            return this.investmentStyle;
        }

        public final Set<InvestmentAllocationEntity> component2() {
            return this.allocationStrategy;
        }

        public final List<Bracket> component3() {
            return this.brackets;
        }

        public final Fee copy(Set<? extends InvestmentStyleEntity> investmentStyle, Set<? extends InvestmentAllocationEntity> allocationStrategy, List<Bracket> brackets) {
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(allocationStrategy, "allocationStrategy");
            Intrinsics.checkNotNullParameter(brackets, "brackets");
            return new Fee(investmentStyle, allocationStrategy, brackets);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fee)) {
                return false;
            }
            Fee fee = (Fee) other;
            return Intrinsics.areEqual(this.investmentStyle, fee.investmentStyle) && Intrinsics.areEqual(this.allocationStrategy, fee.allocationStrategy) && Intrinsics.areEqual(this.brackets, fee.brackets);
        }

        public int hashCode() {
            return (((this.investmentStyle.hashCode() * 31) + this.allocationStrategy.hashCode()) * 31) + this.brackets.hashCode();
        }

        public String toString() {
            return "Fee(investmentStyle=" + this.investmentStyle + ", allocationStrategy=" + this.allocationStrategy + ", brackets=" + this.brackets + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Fee(Set<? extends InvestmentStyleEntity> investmentStyle, Set<? extends InvestmentAllocationEntity> allocationStrategy, List<Bracket> brackets) {
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(allocationStrategy, "allocationStrategy");
            Intrinsics.checkNotNullParameter(brackets, "brackets");
            this.investmentStyle = investmentStyle;
            this.allocationStrategy = allocationStrategy;
            this.brackets = brackets;
        }

        public final Set<InvestmentAllocationEntity> getAllocationStrategy() {
            return this.allocationStrategy;
        }

        public final List<Bracket> getBrackets() {
            return this.brackets;
        }

        public final Set<InvestmentStyleEntity> getInvestmentStyle() {
            return this.investmentStyle;
        }
    }

    /* compiled from: StaticFeesEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JF\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;", "", "calculationType", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;", "frequency", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", "rate", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "minimumFlatAmount", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$MinimumFlatAmount;", "<init>", "(Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$MinimumFlatAmount;)V", "getCalculationType", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;", "getFrequency", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", "getRate", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAmount", "getMinimumFlatAmount", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$MinimumFlatAmount;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$MinimumFlatAmount;)Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Custody {
        private final Double amount;
        private final CalculationType calculationType;
        private final Frequency frequency;
        private final MinimumFlatAmount minimumFlatAmount;
        private final Double rate;

        public static /* synthetic */ Custody copy$default(Custody custody, CalculationType calculationType, Frequency frequency, Double d, Double d2, MinimumFlatAmount minimumFlatAmount, int i, Object obj) {
            if ((i & 1) != 0) {
                calculationType = custody.calculationType;
            }
            if ((i & 2) != 0) {
                frequency = custody.frequency;
            }
            if ((i & 4) != 0) {
                d = custody.rate;
            }
            if ((i & 8) != 0) {
                d2 = custody.amount;
            }
            if ((i & 16) != 0) {
                minimumFlatAmount = custody.minimumFlatAmount;
            }
            MinimumFlatAmount minimumFlatAmount2 = minimumFlatAmount;
            Double d3 = d;
            return custody.copy(calculationType, frequency, d3, d2, minimumFlatAmount2);
        }

        /* renamed from: component1, reason: from getter */
        public final CalculationType getCalculationType() {
            return this.calculationType;
        }

        /* renamed from: component2, reason: from getter */
        public final Frequency getFrequency() {
            return this.frequency;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getRate() {
            return this.rate;
        }

        /* renamed from: component4, reason: from getter */
        public final Double getAmount() {
            return this.amount;
        }

        /* renamed from: component5, reason: from getter */
        public final MinimumFlatAmount getMinimumFlatAmount() {
            return this.minimumFlatAmount;
        }

        public final Custody copy(CalculationType calculationType, Frequency frequency, Double rate, Double amount, MinimumFlatAmount minimumFlatAmount) {
            Intrinsics.checkNotNullParameter(calculationType, "calculationType");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            return new Custody(calculationType, frequency, rate, amount, minimumFlatAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Custody)) {
                return false;
            }
            Custody custody = (Custody) other;
            return this.calculationType == custody.calculationType && this.frequency == custody.frequency && Intrinsics.areEqual((Object) this.rate, (Object) custody.rate) && Intrinsics.areEqual((Object) this.amount, (Object) custody.amount) && Intrinsics.areEqual(this.minimumFlatAmount, custody.minimumFlatAmount);
        }

        public int hashCode() {
            int hashCode = ((this.calculationType.hashCode() * 31) + this.frequency.hashCode()) * 31;
            Double d = this.rate;
            int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.amount;
            int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
            MinimumFlatAmount minimumFlatAmount = this.minimumFlatAmount;
            return hashCode3 + (minimumFlatAmount != null ? minimumFlatAmount.hashCode() : 0);
        }

        public String toString() {
            return "Custody(calculationType=" + this.calculationType + ", frequency=" + this.frequency + ", rate=" + this.rate + ", amount=" + this.amount + ", minimumFlatAmount=" + this.minimumFlatAmount + ")";
        }

        public Custody(CalculationType calculationType, Frequency frequency, Double d, Double d2, MinimumFlatAmount minimumFlatAmount) {
            Intrinsics.checkNotNullParameter(calculationType, "calculationType");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            this.calculationType = calculationType;
            this.frequency = frequency;
            this.rate = d;
            this.amount = d2;
            this.minimumFlatAmount = minimumFlatAmount;
        }

        public final Double getAmount() {
            return this.amount;
        }

        public final CalculationType getCalculationType() {
            return this.calculationType;
        }

        public final Frequency getFrequency() {
            return this.frequency;
        }

        public final MinimumFlatAmount getMinimumFlatAmount() {
            return this.minimumFlatAmount;
        }

        public final Double getRate() {
            return this.rate;
        }
    }

    /* compiled from: StaticFeesEntity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006$"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Bracket;", "", "fromAmount", "", "toAmount", "calculationType", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;", "frequency", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", "rate", "<init>", "(DLjava/lang/Double;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;D)V", "getFromAmount", "()D", "getToAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCalculationType", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;", "getFrequency", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", "getRate", "component1", "component2", "component3", "component4", "component5", "copy", "(DLjava/lang/Double;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$CalculationType;Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;D)Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Bracket;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Bracket {
        private final CalculationType calculationType;
        private final Frequency frequency;
        private final double fromAmount;
        private final double rate;
        private final Double toAmount;

        public static /* synthetic */ Bracket copy$default(Bracket bracket, double d, Double d2, CalculationType calculationType, Frequency frequency, double d3, int i, Object obj) {
            if ((i & 1) != 0) {
                d = bracket.fromAmount;
            }
            double d4 = d;
            if ((i & 2) != 0) {
                d2 = bracket.toAmount;
            }
            Double d5 = d2;
            if ((i & 4) != 0) {
                calculationType = bracket.calculationType;
            }
            CalculationType calculationType2 = calculationType;
            if ((i & 8) != 0) {
                frequency = bracket.frequency;
            }
            Frequency frequency2 = frequency;
            if ((i & 16) != 0) {
                d3 = bracket.rate;
            }
            return bracket.copy(d4, d5, calculationType2, frequency2, d3);
        }

        /* renamed from: component1, reason: from getter */
        public final double getFromAmount() {
            return this.fromAmount;
        }

        /* renamed from: component2, reason: from getter */
        public final Double getToAmount() {
            return this.toAmount;
        }

        /* renamed from: component3, reason: from getter */
        public final CalculationType getCalculationType() {
            return this.calculationType;
        }

        /* renamed from: component4, reason: from getter */
        public final Frequency getFrequency() {
            return this.frequency;
        }

        /* renamed from: component5, reason: from getter */
        public final double getRate() {
            return this.rate;
        }

        public final Bracket copy(double fromAmount, Double toAmount, CalculationType calculationType, Frequency frequency, double rate) {
            Intrinsics.checkNotNullParameter(calculationType, "calculationType");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            return new Bracket(fromAmount, toAmount, calculationType, frequency, rate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bracket)) {
                return false;
            }
            Bracket bracket = (Bracket) other;
            return Double.compare(this.fromAmount, bracket.fromAmount) == 0 && Intrinsics.areEqual((Object) this.toAmount, (Object) bracket.toAmount) && this.calculationType == bracket.calculationType && this.frequency == bracket.frequency && Double.compare(this.rate, bracket.rate) == 0;
        }

        public int hashCode() {
            int hashCode = Double.hashCode(this.fromAmount) * 31;
            Double d = this.toAmount;
            return ((((((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.calculationType.hashCode()) * 31) + this.frequency.hashCode()) * 31) + Double.hashCode(this.rate);
        }

        public String toString() {
            return "Bracket(fromAmount=" + this.fromAmount + ", toAmount=" + this.toAmount + ", calculationType=" + this.calculationType + ", frequency=" + this.frequency + ", rate=" + this.rate + ")";
        }

        public Bracket(double d, Double d2, CalculationType calculationType, Frequency frequency, double d3) {
            Intrinsics.checkNotNullParameter(calculationType, "calculationType");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            this.fromAmount = d;
            this.toAmount = d2;
            this.calculationType = calculationType;
            this.frequency = frequency;
            this.rate = d3;
        }

        public final CalculationType getCalculationType() {
            return this.calculationType;
        }

        public final Frequency getFrequency() {
            return this.frequency;
        }

        public final double getFromAmount() {
            return this.fromAmount;
        }

        public final double getRate() {
            return this.rate;
        }

        public final Double getToAmount() {
            return this.toAmount;
        }
    }

    /* compiled from: StaticFeesEntity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$MinimumFlatAmount;", "", "frequency", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;D)V", "getFrequency", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Frequency;", "getAmount", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class MinimumFlatAmount {
        private final double amount;
        private final Frequency frequency;

        public static /* synthetic */ MinimumFlatAmount copy$default(MinimumFlatAmount minimumFlatAmount, Frequency frequency, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                frequency = minimumFlatAmount.frequency;
            }
            if ((i & 2) != 0) {
                d = minimumFlatAmount.amount;
            }
            return minimumFlatAmount.copy(frequency, d);
        }

        /* renamed from: component1, reason: from getter */
        public final Frequency getFrequency() {
            return this.frequency;
        }

        /* renamed from: component2, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        public final MinimumFlatAmount copy(Frequency frequency, double amount) {
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            return new MinimumFlatAmount(frequency, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MinimumFlatAmount)) {
                return false;
            }
            MinimumFlatAmount minimumFlatAmount = (MinimumFlatAmount) other;
            return this.frequency == minimumFlatAmount.frequency && Double.compare(this.amount, minimumFlatAmount.amount) == 0;
        }

        public int hashCode() {
            return (this.frequency.hashCode() * 31) + Double.hashCode(this.amount);
        }

        public String toString() {
            return "MinimumFlatAmount(frequency=" + this.frequency + ", amount=" + this.amount + ")";
        }

        public MinimumFlatAmount(Frequency frequency, double d) {
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            this.frequency = frequency;
            this.amount = d;
        }

        public final double getAmount() {
            return this.amount;
        }

        public final Frequency getFrequency() {
            return this.frequency;
        }
    }
}
