package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentOrdersEntity.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", "Landroid/os/Parcelable;", "items", "", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "InvestmentOrder", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class InvestmentOrdersEntity implements Parcelable {
    public static final Parcelable.Creator<InvestmentOrdersEntity> CREATOR = new Creator();
    private final List<InvestmentOrder> items;

    /* compiled from: InvestmentOrdersEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<InvestmentOrdersEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InvestmentOrdersEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i != readInt; i++) {
                arrayList.add(InvestmentOrder.CREATOR.createFromParcel(parcel));
            }
            return new InvestmentOrdersEntity(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InvestmentOrdersEntity[] newArray(int i) {
            return new InvestmentOrdersEntity[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvestmentOrdersEntity copy$default(InvestmentOrdersEntity investmentOrdersEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = investmentOrdersEntity.items;
        }
        return investmentOrdersEntity.copy(list);
    }

    public final List<InvestmentOrder> component1() {
        return this.items;
    }

    public final InvestmentOrdersEntity copy(List<InvestmentOrder> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new InvestmentOrdersEntity(items);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InvestmentOrdersEntity) && Intrinsics.areEqual(this.items, ((InvestmentOrdersEntity) other).items);
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        return "InvestmentOrdersEntity(items=" + this.items + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<InvestmentOrder> list = this.items;
        dest.writeInt(list.size());
        Iterator<InvestmentOrder> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public InvestmentOrdersEntity(List<InvestmentOrder> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    public final List<InvestmentOrder> getItems() {
        return this.items;
    }

    /* compiled from: InvestmentOrdersEntity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "Landroid/os/Parcelable;", "id", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "frequency", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;)V", "getId", "()Ljava/lang/String;", "getAmount", "()Ljava/math/BigDecimal;", "getFrequency", "()Lcom/moneyfarm/domain/entities/payment/InvestmentOrderFrequencyEntity;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class InvestmentOrder implements Parcelable {
        public static final Parcelable.Creator<InvestmentOrder> CREATOR = new Creator();
        private final BigDecimal amount;
        private final InvestmentOrderFrequencyEntity frequency;
        private final String id;

        /* compiled from: InvestmentOrdersEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<InvestmentOrder> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InvestmentOrder createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new InvestmentOrder(parcel.readString(), (BigDecimal) parcel.readSerializable(), InvestmentOrderFrequencyEntity.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InvestmentOrder[] newArray(int i) {
                return new InvestmentOrder[i];
            }
        }

        public static /* synthetic */ InvestmentOrder copy$default(InvestmentOrder investmentOrder, String str, BigDecimal bigDecimal, InvestmentOrderFrequencyEntity investmentOrderFrequencyEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                str = investmentOrder.id;
            }
            if ((i & 2) != 0) {
                bigDecimal = investmentOrder.amount;
            }
            if ((i & 4) != 0) {
                investmentOrderFrequencyEntity = investmentOrder.frequency;
            }
            return investmentOrder.copy(str, bigDecimal, investmentOrderFrequencyEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component3, reason: from getter */
        public final InvestmentOrderFrequencyEntity getFrequency() {
            return this.frequency;
        }

        public final InvestmentOrder copy(String id, BigDecimal amount, InvestmentOrderFrequencyEntity frequency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            return new InvestmentOrder(id, amount, frequency);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvestmentOrder)) {
                return false;
            }
            InvestmentOrder investmentOrder = (InvestmentOrder) other;
            return Intrinsics.areEqual(this.id, investmentOrder.id) && Intrinsics.areEqual(this.amount, investmentOrder.amount) && Intrinsics.areEqual(this.frequency, investmentOrder.frequency);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.amount.hashCode()) * 31) + this.frequency.hashCode();
        }

        public String toString() {
            return "InvestmentOrder(id=" + this.id + ", amount=" + this.amount + ", frequency=" + this.frequency + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.id);
            dest.writeSerializable(this.amount);
            this.frequency.writeToParcel(dest, flags);
        }

        public InvestmentOrder(String id, BigDecimal amount, InvestmentOrderFrequencyEntity frequency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            this.id = id;
            this.amount = amount;
            this.frequency = frequency;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final InvestmentOrderFrequencyEntity getFrequency() {
            return this.frequency;
        }

        public final String getId() {
            return this.id;
        }
    }
}
