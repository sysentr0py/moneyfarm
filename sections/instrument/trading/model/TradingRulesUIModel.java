package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRulesUIModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", "Landroid/os/Parcelable;", "availableForTradingCash", "Ljava/math/BigDecimal;", "getAvailableForTradingCash", "()Ljava/math/BigDecimal;", "Simple", "Detailed", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Simple;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface TradingRulesUIModel extends Parcelable {
    BigDecimal getAvailableForTradingCash();

    /* compiled from: TradingRulesUIModel.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Simple;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", "availableForTradingCash", "Ljava/math/BigDecimal;", "constructor-impl", "(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;", "getAvailableForTradingCash", "()Ljava/math/BigDecimal;", "describeContents", "", "describeContents-impl", "(Ljava/math/BigDecimal;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/math/BigDecimal;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(Ljava/math/BigDecimal;)Ljava/lang/String;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "writeToParcel-impl", "(Ljava/math/BigDecimal;Landroid/os/Parcel;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class Simple implements TradingRulesUIModel {
        public static final Parcelable.Creator<Simple> CREATOR = new Creator();
        private final BigDecimal availableForTradingCash;

        /* compiled from: TradingRulesUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<Simple> {
            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Simple createFromParcel(Parcel parcel) {
                return Simple.m19723boximpl(m19732createFromParcelEcFqLQQ(parcel));
            }

            /* renamed from: createFromParcel-EcFqLQQ, reason: not valid java name */
            public final BigDecimal m19732createFromParcelEcFqLQQ(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return Simple.m19724constructorimpl((BigDecimal) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Simple[] newArray(int i) {
                return new Simple[i];
            }
        }

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Simple m19723boximpl(BigDecimal bigDecimal) {
            return new Simple(bigDecimal);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static BigDecimal m19724constructorimpl(BigDecimal availableForTradingCash) {
            Intrinsics.checkNotNullParameter(availableForTradingCash, "availableForTradingCash");
            return availableForTradingCash;
        }

        /* renamed from: describeContents-impl, reason: not valid java name */
        public static final int m19725describeContentsimpl(BigDecimal bigDecimal) {
            return 0;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m19726equalsimpl(BigDecimal bigDecimal, Object obj) {
            return (obj instanceof Simple) && Intrinsics.areEqual(bigDecimal, ((Simple) obj).m19731unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m19727equalsimpl0(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
            return Intrinsics.areEqual(bigDecimal, bigDecimal2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m19728hashCodeimpl(BigDecimal bigDecimal) {
            return bigDecimal.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m19729toStringimpl(BigDecimal bigDecimal) {
            return "Simple(availableForTradingCash=" + bigDecimal + ")";
        }

        /* renamed from: writeToParcel-impl, reason: not valid java name */
        public static final void m19730writeToParcelimpl(BigDecimal bigDecimal, Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(bigDecimal);
        }

        public boolean equals(Object obj) {
            return m19726equalsimpl(this.availableForTradingCash, obj);
        }

        public int hashCode() {
            return m19728hashCodeimpl(this.availableForTradingCash);
        }

        public String toString() {
            return m19729toStringimpl(this.availableForTradingCash);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ BigDecimal m19731unboximpl() {
            return this.availableForTradingCash;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return m19725describeContentsimpl(this.availableForTradingCash);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            m19730writeToParcelimpl(this.availableForTradingCash, dest, i);
        }

        private /* synthetic */ Simple(BigDecimal bigDecimal) {
            this.availableForTradingCash = bigDecimal;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel
        public BigDecimal getAvailableForTradingCash() {
            return this.availableForTradingCash;
        }
    }

    /* compiled from: TradingRulesUIModel.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001,BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", "totalAvailableCash", "Ljava/math/BigDecimal;", "unsettledCash", "volatilityReserve", "Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "fees", "", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed$FeeEntry;", "availableForTradingCash", "maximumAllowedInvestmentAmount", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;Ljava/util/List;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getTotalAvailableCash", "()Ljava/math/BigDecimal;", "getUnsettledCash", "getVolatilityReserve", "()Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "getFees", "()Ljava/util/List;", "getAvailableForTradingCash", "getMaximumAllowedInvestmentAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FeeEntry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Detailed implements TradingRulesUIModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<Detailed> CREATOR = new Creator();
        private final BigDecimal availableForTradingCash;
        private final List<FeeEntry> fees;
        private final BigDecimal maximumAllowedInvestmentAmount;
        private final BigDecimal totalAvailableCash;
        private final BigDecimal unsettledCash;
        private final VolatilityReserveUIModel volatilityReserve;

        /* compiled from: TradingRulesUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<Detailed> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Detailed createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                BigDecimal bigDecimal = (BigDecimal) parcel.readSerializable();
                BigDecimal bigDecimal2 = (BigDecimal) parcel.readSerializable();
                ArrayList arrayList = null;
                VolatilityReserveUIModel createFromParcel = parcel.readInt() == 0 ? null : VolatilityReserveUIModel.CREATOR.createFromParcel(parcel);
                if (parcel.readInt() != 0) {
                    int readInt = parcel.readInt();
                    arrayList = new ArrayList(readInt);
                    for (int i = 0; i != readInt; i++) {
                        arrayList.add(FeeEntry.CREATOR.createFromParcel(parcel));
                    }
                }
                return new Detailed(bigDecimal, bigDecimal2, createFromParcel, arrayList, (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Detailed[] newArray(int i) {
                return new Detailed[i];
            }
        }

        public static /* synthetic */ Detailed copy$default(Detailed detailed, BigDecimal bigDecimal, BigDecimal bigDecimal2, VolatilityReserveUIModel volatilityReserveUIModel, List list, BigDecimal bigDecimal3, BigDecimal bigDecimal4, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = detailed.totalAvailableCash;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = detailed.unsettledCash;
            }
            if ((i & 4) != 0) {
                volatilityReserveUIModel = detailed.volatilityReserve;
            }
            if ((i & 8) != 0) {
                list = detailed.fees;
            }
            if ((i & 16) != 0) {
                bigDecimal3 = detailed.availableForTradingCash;
            }
            if ((i & 32) != 0) {
                bigDecimal4 = detailed.maximumAllowedInvestmentAmount;
            }
            BigDecimal bigDecimal5 = bigDecimal3;
            BigDecimal bigDecimal6 = bigDecimal4;
            return detailed.copy(bigDecimal, bigDecimal2, volatilityReserveUIModel, list, bigDecimal5, bigDecimal6);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getTotalAvailableCash() {
            return this.totalAvailableCash;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getUnsettledCash() {
            return this.unsettledCash;
        }

        /* renamed from: component3, reason: from getter */
        public final VolatilityReserveUIModel getVolatilityReserve() {
            return this.volatilityReserve;
        }

        public final List<FeeEntry> component4() {
            return this.fees;
        }

        /* renamed from: component5, reason: from getter */
        public final BigDecimal getAvailableForTradingCash() {
            return this.availableForTradingCash;
        }

        /* renamed from: component6, reason: from getter */
        public final BigDecimal getMaximumAllowedInvestmentAmount() {
            return this.maximumAllowedInvestmentAmount;
        }

        public final Detailed copy(BigDecimal totalAvailableCash, BigDecimal unsettledCash, VolatilityReserveUIModel volatilityReserve, List<FeeEntry> fees, BigDecimal availableForTradingCash, BigDecimal maximumAllowedInvestmentAmount) {
            Intrinsics.checkNotNullParameter(totalAvailableCash, "totalAvailableCash");
            Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
            Intrinsics.checkNotNullParameter(availableForTradingCash, "availableForTradingCash");
            return new Detailed(totalAvailableCash, unsettledCash, volatilityReserve, fees, availableForTradingCash, maximumAllowedInvestmentAmount);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detailed)) {
                return false;
            }
            Detailed detailed = (Detailed) other;
            return Intrinsics.areEqual(this.totalAvailableCash, detailed.totalAvailableCash) && Intrinsics.areEqual(this.unsettledCash, detailed.unsettledCash) && Intrinsics.areEqual(this.volatilityReserve, detailed.volatilityReserve) && Intrinsics.areEqual(this.fees, detailed.fees) && Intrinsics.areEqual(this.availableForTradingCash, detailed.availableForTradingCash) && Intrinsics.areEqual(this.maximumAllowedInvestmentAmount, detailed.maximumAllowedInvestmentAmount);
        }

        public int hashCode() {
            int hashCode = ((this.totalAvailableCash.hashCode() * 31) + this.unsettledCash.hashCode()) * 31;
            VolatilityReserveUIModel volatilityReserveUIModel = this.volatilityReserve;
            int hashCode2 = (hashCode + (volatilityReserveUIModel == null ? 0 : volatilityReserveUIModel.hashCode())) * 31;
            List<FeeEntry> list = this.fees;
            int hashCode3 = (((hashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.availableForTradingCash.hashCode()) * 31;
            BigDecimal bigDecimal = this.maximumAllowedInvestmentAmount;
            return hashCode3 + (bigDecimal != null ? bigDecimal.hashCode() : 0);
        }

        public String toString() {
            return "Detailed(totalAvailableCash=" + this.totalAvailableCash + ", unsettledCash=" + this.unsettledCash + ", volatilityReserve=" + this.volatilityReserve + ", fees=" + this.fees + ", availableForTradingCash=" + this.availableForTradingCash + ", maximumAllowedInvestmentAmount=" + this.maximumAllowedInvestmentAmount + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.totalAvailableCash);
            dest.writeSerializable(this.unsettledCash);
            VolatilityReserveUIModel volatilityReserveUIModel = this.volatilityReserve;
            if (volatilityReserveUIModel == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                volatilityReserveUIModel.writeToParcel(dest, flags);
            }
            List<FeeEntry> list = this.fees;
            if (list == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list.size());
                Iterator<FeeEntry> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, flags);
                }
            }
            dest.writeSerializable(this.availableForTradingCash);
            dest.writeSerializable(this.maximumAllowedInvestmentAmount);
        }

        public Detailed(BigDecimal totalAvailableCash, BigDecimal unsettledCash, VolatilityReserveUIModel volatilityReserveUIModel, List<FeeEntry> list, BigDecimal availableForTradingCash, BigDecimal bigDecimal) {
            Intrinsics.checkNotNullParameter(totalAvailableCash, "totalAvailableCash");
            Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
            Intrinsics.checkNotNullParameter(availableForTradingCash, "availableForTradingCash");
            this.totalAvailableCash = totalAvailableCash;
            this.unsettledCash = unsettledCash;
            this.volatilityReserve = volatilityReserveUIModel;
            this.fees = list;
            this.availableForTradingCash = availableForTradingCash;
            this.maximumAllowedInvestmentAmount = bigDecimal;
        }

        public final BigDecimal getTotalAvailableCash() {
            return this.totalAvailableCash;
        }

        public final BigDecimal getUnsettledCash() {
            return this.unsettledCash;
        }

        public final VolatilityReserveUIModel getVolatilityReserve() {
            return this.volatilityReserve;
        }

        public final List<FeeEntry> getFees() {
            return this.fees;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel
        public BigDecimal getAvailableForTradingCash() {
            return this.availableForTradingCash;
        }

        public final BigDecimal getMaximumAllowedInvestmentAmount() {
            return this.maximumAllowedInvestmentAmount;
        }

        /* compiled from: TradingRulesUIModel.kt */
        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J:\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001dR\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed$FeeEntry;", "Landroid/os/Parcelable;", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "isEstimate", "", "tradingInfo", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;ZLcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getAmount", "()Ljava/math/BigDecimal;", "()Z", "getTradingInfo", "()Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "component1", "component1-JxLJQgU", "component2", "component3", "component4", "copy", "copy-Wmx-dr0", "(Ljava/lang/String;Ljava/math/BigDecimal;ZLcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;)Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed$FeeEntry;", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class FeeEntry implements Parcelable {
            public static final int $stable = 8;
            public static final Parcelable.Creator<FeeEntry> CREATOR = new Creator();
            private final BigDecimal amount;
            private final boolean isEstimate;
            private final String labelKey;
            private final TradingInfoModalUIModel tradingInfo;

            /* compiled from: TradingRulesUIModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<FeeEntry> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final FeeEntry createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new FeeEntry(((MfSSmithersKey) parcel.readParcelable(FeeEntry.class.getClassLoader())).m12710unboximpl(), (BigDecimal) parcel.readSerializable(), parcel.readInt() != 0, (TradingInfoModalUIModel) parcel.readParcelable(FeeEntry.class.getClassLoader()), null);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final FeeEntry[] newArray(int i) {
                    return new FeeEntry[i];
                }
            }

            public /* synthetic */ FeeEntry(String str, BigDecimal bigDecimal, boolean z, TradingInfoModalUIModel tradingInfoModalUIModel, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, bigDecimal, z, tradingInfoModalUIModel);
            }

            /* renamed from: copy-Wmx-dr0$default, reason: not valid java name */
            public static /* synthetic */ FeeEntry m19719copyWmxdr0$default(FeeEntry feeEntry, String str, BigDecimal bigDecimal, boolean z, TradingInfoModalUIModel tradingInfoModalUIModel, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = feeEntry.labelKey;
                }
                if ((i & 2) != 0) {
                    bigDecimal = feeEntry.amount;
                }
                if ((i & 4) != 0) {
                    z = feeEntry.isEstimate;
                }
                if ((i & 8) != 0) {
                    tradingInfoModalUIModel = feeEntry.tradingInfo;
                }
                return feeEntry.m19721copyWmxdr0(str, bigDecimal, z, tradingInfoModalUIModel);
            }

            /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
            public final String getLabelKey() {
                return this.labelKey;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getAmount() {
                return this.amount;
            }

            /* renamed from: component3, reason: from getter */
            public final boolean getIsEstimate() {
                return this.isEstimate;
            }

            /* renamed from: component4, reason: from getter */
            public final TradingInfoModalUIModel getTradingInfo() {
                return this.tradingInfo;
            }

            /* renamed from: copy-Wmx-dr0, reason: not valid java name */
            public final FeeEntry m19721copyWmxdr0(String labelKey, BigDecimal amount, boolean isEstimate, TradingInfoModalUIModel tradingInfo) {
                Intrinsics.checkNotNullParameter(labelKey, "labelKey");
                Intrinsics.checkNotNullParameter(amount, "amount");
                return new FeeEntry(labelKey, amount, isEstimate, tradingInfo, null);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FeeEntry)) {
                    return false;
                }
                FeeEntry feeEntry = (FeeEntry) other;
                return MfSSmithersKey.m12706equalsimpl0(this.labelKey, feeEntry.labelKey) && Intrinsics.areEqual(this.amount, feeEntry.amount) && this.isEstimate == feeEntry.isEstimate && Intrinsics.areEqual(this.tradingInfo, feeEntry.tradingInfo);
            }

            public int hashCode() {
                int m12707hashCodeimpl = ((((MfSSmithersKey.m12707hashCodeimpl(this.labelKey) * 31) + this.amount.hashCode()) * 31) + Boolean.hashCode(this.isEstimate)) * 31;
                TradingInfoModalUIModel tradingInfoModalUIModel = this.tradingInfo;
                return m12707hashCodeimpl + (tradingInfoModalUIModel == null ? 0 : tradingInfoModalUIModel.hashCode());
            }

            public String toString() {
                return "FeeEntry(labelKey=" + MfSSmithersKey.m12708toStringimpl(this.labelKey) + ", amount=" + this.amount + ", isEstimate=" + this.isEstimate + ", tradingInfo=" + this.tradingInfo + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeParcelable(MfSSmithersKey.m12702boximpl(this.labelKey), flags);
                dest.writeSerializable(this.amount);
                dest.writeInt(this.isEstimate ? 1 : 0);
                dest.writeParcelable(this.tradingInfo, flags);
            }

            private FeeEntry(String labelKey, BigDecimal amount, boolean z, TradingInfoModalUIModel tradingInfoModalUIModel) {
                Intrinsics.checkNotNullParameter(labelKey, "labelKey");
                Intrinsics.checkNotNullParameter(amount, "amount");
                this.labelKey = labelKey;
                this.amount = amount;
                this.isEstimate = z;
                this.tradingInfo = tradingInfoModalUIModel;
            }

            public final BigDecimal getAmount() {
                return this.amount;
            }

            /* renamed from: getLabelKey-JxLJQgU, reason: not valid java name */
            public final String m19722getLabelKeyJxLJQgU() {
                return this.labelKey;
            }

            public final TradingInfoModalUIModel getTradingInfo() {
                return this.tradingInfo;
            }

            public final boolean isEstimate() {
                return this.isEstimate;
            }
        }
    }
}
