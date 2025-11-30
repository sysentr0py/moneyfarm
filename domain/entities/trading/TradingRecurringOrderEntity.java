package com.moneyfarm.domain.entities.trading;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRecurringOrderEntity.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\t\u00109\u001a\u00020\u000eHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u0010=\u001a\u00020\u0015HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0089\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0006\u0010@\u001a\u00020\u0015J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020\u0015HÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001J\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006L"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "Landroid/os/Parcelable;", "id", "", "portfolioId", "instrument", "Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentEntity;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "side", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "status", "Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;", "timeInForce", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "createdAt", "updatedAt", "estimatedCosts", "", "Lcom/moneyfarm/domain/entities/trading/TradingCostEntity;", "dayOfMonth", "", "nextExecutionDate", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentEntity;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/util/Date;)V", "getId", "()Ljava/lang/String;", "getPortfolioId", "getInstrument", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentEntity;", "getAmount", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "getSide", "()Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "getStatus", "()Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;", "getTimeInForce", "()Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "getCreatedAt", "getUpdatedAt", "getEstimatedCosts", "()Ljava/util/List;", "getDayOfMonth", "()I", "getNextExecutionDate", "()Ljava/util/Date;", "totalCost", "", "getTotalCost", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingRecurringOrderEntity implements Parcelable {
    public static final Parcelable.Creator<TradingRecurringOrderEntity> CREATOR = new Creator();
    private final TradingAmountEntity amount;
    private final String createdAt;
    private final int dayOfMonth;
    private final List<TradingCostEntity> estimatedCosts;
    private final String id;
    private final TradingOrderInstrumentEntity instrument;
    private final Date nextExecutionDate;
    private final String portfolioId;
    private final TradingSideEntity side;
    private final RecurringOrderStatusEntity status;
    private final TradingTimeInForce timeInForce;
    private final String updatedAt;

    /* compiled from: TradingRecurringOrderEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<TradingRecurringOrderEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingRecurringOrderEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            TradingOrderInstrumentEntity createFromParcel = TradingOrderInstrumentEntity.CREATOR.createFromParcel(parcel);
            TradingAmountEntity createFromParcel2 = TradingAmountEntity.CREATOR.createFromParcel(parcel);
            TradingSideEntity valueOf = TradingSideEntity.valueOf(parcel.readString());
            RecurringOrderStatusEntity valueOf2 = RecurringOrderStatusEntity.valueOf(parcel.readString());
            TradingTimeInForce valueOf3 = TradingTimeInForce.valueOf(parcel.readString());
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i != readInt; i++) {
                arrayList.add(TradingCostEntity.CREATOR.createFromParcel(parcel));
            }
            return new TradingRecurringOrderEntity(readString, readString2, createFromParcel, createFromParcel2, valueOf, valueOf2, valueOf3, readString3, readString4, arrayList, parcel.readInt(), (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingRecurringOrderEntity[] newArray(int i) {
            return new TradingRecurringOrderEntity[i];
        }
    }

    public static /* synthetic */ TradingRecurringOrderEntity copy$default(TradingRecurringOrderEntity tradingRecurringOrderEntity, String str, String str2, TradingOrderInstrumentEntity tradingOrderInstrumentEntity, TradingAmountEntity tradingAmountEntity, TradingSideEntity tradingSideEntity, RecurringOrderStatusEntity recurringOrderStatusEntity, TradingTimeInForce tradingTimeInForce, String str3, String str4, List list, int i, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tradingRecurringOrderEntity.id;
        }
        if ((i2 & 2) != 0) {
            str2 = tradingRecurringOrderEntity.portfolioId;
        }
        if ((i2 & 4) != 0) {
            tradingOrderInstrumentEntity = tradingRecurringOrderEntity.instrument;
        }
        if ((i2 & 8) != 0) {
            tradingAmountEntity = tradingRecurringOrderEntity.amount;
        }
        if ((i2 & 16) != 0) {
            tradingSideEntity = tradingRecurringOrderEntity.side;
        }
        if ((i2 & 32) != 0) {
            recurringOrderStatusEntity = tradingRecurringOrderEntity.status;
        }
        if ((i2 & 64) != 0) {
            tradingTimeInForce = tradingRecurringOrderEntity.timeInForce;
        }
        if ((i2 & 128) != 0) {
            str3 = tradingRecurringOrderEntity.createdAt;
        }
        if ((i2 & 256) != 0) {
            str4 = tradingRecurringOrderEntity.updatedAt;
        }
        if ((i2 & 512) != 0) {
            list = tradingRecurringOrderEntity.estimatedCosts;
        }
        if ((i2 & 1024) != 0) {
            i = tradingRecurringOrderEntity.dayOfMonth;
        }
        if ((i2 & 2048) != 0) {
            date = tradingRecurringOrderEntity.nextExecutionDate;
        }
        int i3 = i;
        Date date2 = date;
        String str5 = str4;
        List list2 = list;
        TradingTimeInForce tradingTimeInForce2 = tradingTimeInForce;
        String str6 = str3;
        TradingSideEntity tradingSideEntity2 = tradingSideEntity;
        RecurringOrderStatusEntity recurringOrderStatusEntity2 = recurringOrderStatusEntity;
        return tradingRecurringOrderEntity.copy(str, str2, tradingOrderInstrumentEntity, tradingAmountEntity, tradingSideEntity2, recurringOrderStatusEntity2, tradingTimeInForce2, str6, str5, list2, i3, date2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<TradingCostEntity> component10() {
        return this.estimatedCosts;
    }

    /* renamed from: component11, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    /* renamed from: component12, reason: from getter */
    public final Date getNextExecutionDate() {
        return this.nextExecutionDate;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component3, reason: from getter */
    public final TradingOrderInstrumentEntity getInstrument() {
        return this.instrument;
    }

    /* renamed from: component4, reason: from getter */
    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingSideEntity getSide() {
        return this.side;
    }

    /* renamed from: component6, reason: from getter */
    public final RecurringOrderStatusEntity getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component9, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final TradingRecurringOrderEntity copy(String id, String portfolioId, TradingOrderInstrumentEntity instrument, TradingAmountEntity amount, TradingSideEntity side, RecurringOrderStatusEntity status, TradingTimeInForce timeInForce, String createdAt, String updatedAt, List<TradingCostEntity> estimatedCosts, int dayOfMonth, Date nextExecutionDate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(estimatedCosts, "estimatedCosts");
        return new TradingRecurringOrderEntity(id, portfolioId, instrument, amount, side, status, timeInForce, createdAt, updatedAt, estimatedCosts, dayOfMonth, nextExecutionDate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingRecurringOrderEntity)) {
            return false;
        }
        TradingRecurringOrderEntity tradingRecurringOrderEntity = (TradingRecurringOrderEntity) other;
        return Intrinsics.areEqual(this.id, tradingRecurringOrderEntity.id) && Intrinsics.areEqual(this.portfolioId, tradingRecurringOrderEntity.portfolioId) && Intrinsics.areEqual(this.instrument, tradingRecurringOrderEntity.instrument) && Intrinsics.areEqual(this.amount, tradingRecurringOrderEntity.amount) && this.side == tradingRecurringOrderEntity.side && this.status == tradingRecurringOrderEntity.status && this.timeInForce == tradingRecurringOrderEntity.timeInForce && Intrinsics.areEqual(this.createdAt, tradingRecurringOrderEntity.createdAt) && Intrinsics.areEqual(this.updatedAt, tradingRecurringOrderEntity.updatedAt) && Intrinsics.areEqual(this.estimatedCosts, tradingRecurringOrderEntity.estimatedCosts) && this.dayOfMonth == tradingRecurringOrderEntity.dayOfMonth && Intrinsics.areEqual(this.nextExecutionDate, tradingRecurringOrderEntity.nextExecutionDate);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((this.id.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.instrument.hashCode()) * 31) + this.amount.hashCode()) * 31) + this.side.hashCode()) * 31) + this.status.hashCode()) * 31) + this.timeInForce.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode()) * 31) + this.estimatedCosts.hashCode()) * 31) + Integer.hashCode(this.dayOfMonth)) * 31;
        Date date = this.nextExecutionDate;
        return hashCode + (date == null ? 0 : date.hashCode());
    }

    public String toString() {
        return "TradingRecurringOrderEntity(id=" + this.id + ", portfolioId=" + this.portfolioId + ", instrument=" + this.instrument + ", amount=" + this.amount + ", side=" + this.side + ", status=" + this.status + ", timeInForce=" + this.timeInForce + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", estimatedCosts=" + this.estimatedCosts + ", dayOfMonth=" + this.dayOfMonth + ", nextExecutionDate=" + this.nextExecutionDate + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.portfolioId);
        this.instrument.writeToParcel(dest, flags);
        this.amount.writeToParcel(dest, flags);
        dest.writeString(this.side.name());
        dest.writeString(this.status.name());
        dest.writeString(this.timeInForce.name());
        dest.writeString(this.createdAt);
        dest.writeString(this.updatedAt);
        List<TradingCostEntity> list = this.estimatedCosts;
        dest.writeInt(list.size());
        Iterator<TradingCostEntity> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.dayOfMonth);
        dest.writeSerializable(this.nextExecutionDate);
    }

    public TradingRecurringOrderEntity(String id, String portfolioId, TradingOrderInstrumentEntity instrument, TradingAmountEntity amount, TradingSideEntity side, RecurringOrderStatusEntity status, TradingTimeInForce timeInForce, String createdAt, String updatedAt, List<TradingCostEntity> estimatedCosts, int i, Date date) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(timeInForce, "timeInForce");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(estimatedCosts, "estimatedCosts");
        this.id = id;
        this.portfolioId = portfolioId;
        this.instrument = instrument;
        this.amount = amount;
        this.side = side;
        this.status = status;
        this.timeInForce = timeInForce;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.estimatedCosts = estimatedCosts;
        this.dayOfMonth = i;
        this.nextExecutionDate = date;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final TradingOrderInstrumentEntity getInstrument() {
        return this.instrument;
    }

    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    public final TradingSideEntity getSide() {
        return this.side;
    }

    public final RecurringOrderStatusEntity getStatus() {
        return this.status;
    }

    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final List<TradingCostEntity> getEstimatedCosts() {
        return this.estimatedCosts;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final Date getNextExecutionDate() {
        return this.nextExecutionDate;
    }

    public final double getTotalCost() {
        Iterator<T> it = this.estimatedCosts.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((TradingCostEntity) it.next()).getValue();
        }
        return d + this.amount.getValue();
    }
}
