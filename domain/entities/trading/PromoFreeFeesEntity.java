package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PromoFreeFeesEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "", "cashBackFees", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity$CashBackFees;", "<init>", "(Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity$CashBackFees;)V", "getCashBackFees", "()Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity$CashBackFees;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "CashBackFees", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PromoFreeFeesEntity {
    private final CashBackFees cashBackFees;

    public static /* synthetic */ PromoFreeFeesEntity copy$default(PromoFreeFeesEntity promoFreeFeesEntity, CashBackFees cashBackFees, int i, Object obj) {
        if ((i & 1) != 0) {
            cashBackFees = promoFreeFeesEntity.cashBackFees;
        }
        return promoFreeFeesEntity.copy(cashBackFees);
    }

    /* renamed from: component1, reason: from getter */
    public final CashBackFees getCashBackFees() {
        return this.cashBackFees;
    }

    public final PromoFreeFeesEntity copy(CashBackFees cashBackFees) {
        Intrinsics.checkNotNullParameter(cashBackFees, "cashBackFees");
        return new PromoFreeFeesEntity(cashBackFees);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PromoFreeFeesEntity) && Intrinsics.areEqual(this.cashBackFees, ((PromoFreeFeesEntity) other).cashBackFees);
    }

    public int hashCode() {
        return this.cashBackFees.hashCode();
    }

    public String toString() {
        return "PromoFreeFeesEntity(cashBackFees=" + this.cashBackFees + ")";
    }

    /* compiled from: PromoFreeFeesEntity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity$CashBackFees;", "", "oneOffInstruments", "", "", "recurringInstruments", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOneOffInstruments", "()Ljava/util/List;", "getRecurringInstruments", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class CashBackFees {
        private final List<String> oneOffInstruments;
        private final List<String> recurringInstruments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CashBackFees copy$default(CashBackFees cashBackFees, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = cashBackFees.oneOffInstruments;
            }
            if ((i & 2) != 0) {
                list2 = cashBackFees.recurringInstruments;
            }
            return cashBackFees.copy(list, list2);
        }

        public final List<String> component1() {
            return this.oneOffInstruments;
        }

        public final List<String> component2() {
            return this.recurringInstruments;
        }

        public final CashBackFees copy(List<String> oneOffInstruments, List<String> recurringInstruments) {
            Intrinsics.checkNotNullParameter(oneOffInstruments, "oneOffInstruments");
            Intrinsics.checkNotNullParameter(recurringInstruments, "recurringInstruments");
            return new CashBackFees(oneOffInstruments, recurringInstruments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CashBackFees)) {
                return false;
            }
            CashBackFees cashBackFees = (CashBackFees) other;
            return Intrinsics.areEqual(this.oneOffInstruments, cashBackFees.oneOffInstruments) && Intrinsics.areEqual(this.recurringInstruments, cashBackFees.recurringInstruments);
        }

        public int hashCode() {
            return (this.oneOffInstruments.hashCode() * 31) + this.recurringInstruments.hashCode();
        }

        public String toString() {
            return "CashBackFees(oneOffInstruments=" + this.oneOffInstruments + ", recurringInstruments=" + this.recurringInstruments + ")";
        }

        public CashBackFees(List<String> oneOffInstruments, List<String> recurringInstruments) {
            Intrinsics.checkNotNullParameter(oneOffInstruments, "oneOffInstruments");
            Intrinsics.checkNotNullParameter(recurringInstruments, "recurringInstruments");
            this.oneOffInstruments = oneOffInstruments;
            this.recurringInstruments = recurringInstruments;
        }

        public final List<String> getOneOffInstruments() {
            return this.oneOffInstruments;
        }

        public final List<String> getRecurringInstruments() {
            return this.recurringInstruments;
        }
    }

    public PromoFreeFeesEntity(CashBackFees cashBackFees) {
        Intrinsics.checkNotNullParameter(cashBackFees, "cashBackFees");
        this.cashBackFees = cashBackFees;
    }

    public final CashBackFees getCashBackFees() {
        return this.cashBackFees;
    }
}
