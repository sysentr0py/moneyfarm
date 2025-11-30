package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingEstimateUIModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00182\u00020\u0001:\u0004\u0015\u0016\u0017\u0018J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0003\u0019\u001a\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "Landroid/os/Parcelable;", "quantity", "Ljava/math/BigDecimal;", "getQuantity", "()Ljava/math/BigDecimal;", "price", "getPrice", "estimatedTotal", "getEstimatedTotal", "fxRate", "getFxRate", "instrumentCurrency", "", "getInstrumentCurrency", "()Ljava/lang/String;", "estimatedVolatilityReserve", "Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "getEstimatedVolatilityReserve", "()Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "estimatePortfolioTotal", "ByQuantity", "ByAmount", "Bond", "Companion", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$Bond;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$ByAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$ByQuantity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface TradingEstimateUIModel extends Parcelable {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    BigDecimal estimatePortfolioTotal();

    BigDecimal getEstimatedTotal();

    VolatilityReserveUIModel getEstimatedVolatilityReserve();

    BigDecimal getFxRate();

    String getInstrumentCurrency();

    BigDecimal getPrice();

    BigDecimal getQuantity();

    /* compiled from: TradingEstimateUIModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$ByQuantity;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "quantity", "Ljava/math/BigDecimal;", "price", "fxRate", "instrumentCurrency", "", "estimatedVolatilityReserve", "Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;)V", "getQuantity", "()Ljava/math/BigDecimal;", "getPrice", "getFxRate", "getInstrumentCurrency", "()Ljava/lang/String;", "getEstimatedVolatilityReserve", "()Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "estimatedTotal", "getEstimatedTotal", "estimatePortfolioTotal", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ByQuantity implements TradingEstimateUIModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<ByQuantity> CREATOR = new Creator();
        private final VolatilityReserveUIModel estimatedVolatilityReserve;
        private final BigDecimal fxRate;
        private final String instrumentCurrency;
        private final BigDecimal price;
        private final BigDecimal quantity;

        /* compiled from: TradingEstimateUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<ByQuantity> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ByQuantity createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ByQuantity((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), parcel.readString(), parcel.readInt() == 0 ? null : VolatilityReserveUIModel.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ByQuantity[] newArray(int i) {
                return new ByQuantity[i];
            }
        }

        public static /* synthetic */ ByQuantity copy$default(ByQuantity byQuantity, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, String str, VolatilityReserveUIModel volatilityReserveUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = byQuantity.quantity;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = byQuantity.price;
            }
            if ((i & 4) != 0) {
                bigDecimal3 = byQuantity.fxRate;
            }
            if ((i & 8) != 0) {
                str = byQuantity.instrumentCurrency;
            }
            if ((i & 16) != 0) {
                volatilityReserveUIModel = byQuantity.estimatedVolatilityReserve;
            }
            VolatilityReserveUIModel volatilityReserveUIModel2 = volatilityReserveUIModel;
            BigDecimal bigDecimal4 = bigDecimal3;
            return byQuantity.copy(bigDecimal, bigDecimal2, bigDecimal4, str, volatilityReserveUIModel2);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getQuantity() {
            return this.quantity;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getPrice() {
            return this.price;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getFxRate() {
            return this.fxRate;
        }

        /* renamed from: component4, reason: from getter */
        public final String getInstrumentCurrency() {
            return this.instrumentCurrency;
        }

        /* renamed from: component5, reason: from getter */
        public final VolatilityReserveUIModel getEstimatedVolatilityReserve() {
            return this.estimatedVolatilityReserve;
        }

        public final ByQuantity copy(BigDecimal quantity, BigDecimal price, BigDecimal fxRate, String instrumentCurrency, VolatilityReserveUIModel estimatedVolatilityReserve) {
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            return new ByQuantity(quantity, price, fxRate, instrumentCurrency, estimatedVolatilityReserve);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ByQuantity)) {
                return false;
            }
            ByQuantity byQuantity = (ByQuantity) other;
            return Intrinsics.areEqual(this.quantity, byQuantity.quantity) && Intrinsics.areEqual(this.price, byQuantity.price) && Intrinsics.areEqual(this.fxRate, byQuantity.fxRate) && Intrinsics.areEqual(this.instrumentCurrency, byQuantity.instrumentCurrency) && Intrinsics.areEqual(this.estimatedVolatilityReserve, byQuantity.estimatedVolatilityReserve);
        }

        public int hashCode() {
            int hashCode = ((this.quantity.hashCode() * 31) + this.price.hashCode()) * 31;
            BigDecimal bigDecimal = this.fxRate;
            int hashCode2 = (hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
            String str = this.instrumentCurrency;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            VolatilityReserveUIModel volatilityReserveUIModel = this.estimatedVolatilityReserve;
            return hashCode3 + (volatilityReserveUIModel != null ? volatilityReserveUIModel.hashCode() : 0);
        }

        public String toString() {
            return "ByQuantity(quantity=" + this.quantity + ", price=" + this.price + ", fxRate=" + this.fxRate + ", instrumentCurrency=" + this.instrumentCurrency + ", estimatedVolatilityReserve=" + this.estimatedVolatilityReserve + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.quantity);
            dest.writeSerializable(this.price);
            dest.writeSerializable(this.fxRate);
            dest.writeString(this.instrumentCurrency);
            VolatilityReserveUIModel volatilityReserveUIModel = this.estimatedVolatilityReserve;
            if (volatilityReserveUIModel == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                volatilityReserveUIModel.writeToParcel(dest, flags);
            }
        }

        public ByQuantity(BigDecimal quantity, BigDecimal price, BigDecimal bigDecimal, String str, VolatilityReserveUIModel volatilityReserveUIModel) {
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            this.quantity = quantity;
            this.price = price;
            this.fxRate = bigDecimal;
            this.instrumentCurrency = str;
            this.estimatedVolatilityReserve = volatilityReserveUIModel;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getQuantity() {
            return this.quantity;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getPrice() {
            return this.price;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getFxRate() {
            return this.fxRate;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public String getInstrumentCurrency() {
            return this.instrumentCurrency;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public VolatilityReserveUIModel getEstimatedVolatilityReserve() {
            return this.estimatedVolatilityReserve;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getEstimatedTotal() {
            BigDecimal multiply = getQuantity().multiply(getPrice());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            return multiply;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal estimatePortfolioTotal() {
            BigDecimal fxRate = getFxRate();
            if (fxRate == null) {
                return null;
            }
            BigDecimal multiply = getQuantity().multiply(getPrice());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            BigDecimal multiply2 = multiply.multiply(fxRate);
            Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
            return multiply2;
        }
    }

    /* compiled from: TradingEstimateUIModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\n\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010 \u001a\u00020!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020!HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000e¨\u0006-"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$ByAmount;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "quantity", "Ljava/math/BigDecimal;", "price", "maxAmount", "instrumentCurrency", "", "estimatedVolatilityReserve", "Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "fxRate", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;Ljava/math/BigDecimal;)V", "getQuantity", "()Ljava/math/BigDecimal;", "getPrice", "getMaxAmount", "getInstrumentCurrency", "()Ljava/lang/String;", "getEstimatedVolatilityReserve", "()Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "getFxRate", "estimatedTotal", "getEstimatedTotal", "estimatePortfolioTotal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ByAmount implements TradingEstimateUIModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<ByAmount> CREATOR = new Creator();
        private final VolatilityReserveUIModel estimatedVolatilityReserve;
        private final BigDecimal fxRate;
        private final String instrumentCurrency;
        private final BigDecimal maxAmount;
        private final BigDecimal price;
        private final BigDecimal quantity;

        /* compiled from: TradingEstimateUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<ByAmount> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ByAmount createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ByAmount((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), parcel.readString(), parcel.readInt() == 0 ? null : VolatilityReserveUIModel.CREATOR.createFromParcel(parcel), (BigDecimal) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ByAmount[] newArray(int i) {
                return new ByAmount[i];
            }
        }

        public static /* synthetic */ ByAmount copy$default(ByAmount byAmount, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, String str, VolatilityReserveUIModel volatilityReserveUIModel, BigDecimal bigDecimal4, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = byAmount.quantity;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = byAmount.price;
            }
            if ((i & 4) != 0) {
                bigDecimal3 = byAmount.maxAmount;
            }
            if ((i & 8) != 0) {
                str = byAmount.instrumentCurrency;
            }
            if ((i & 16) != 0) {
                volatilityReserveUIModel = byAmount.estimatedVolatilityReserve;
            }
            if ((i & 32) != 0) {
                bigDecimal4 = byAmount.fxRate;
            }
            VolatilityReserveUIModel volatilityReserveUIModel2 = volatilityReserveUIModel;
            BigDecimal bigDecimal5 = bigDecimal4;
            return byAmount.copy(bigDecimal, bigDecimal2, bigDecimal3, str, volatilityReserveUIModel2, bigDecimal5);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getQuantity() {
            return this.quantity;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getPrice() {
            return this.price;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getMaxAmount() {
            return this.maxAmount;
        }

        /* renamed from: component4, reason: from getter */
        public final String getInstrumentCurrency() {
            return this.instrumentCurrency;
        }

        /* renamed from: component5, reason: from getter */
        public final VolatilityReserveUIModel getEstimatedVolatilityReserve() {
            return this.estimatedVolatilityReserve;
        }

        /* renamed from: component6, reason: from getter */
        public final BigDecimal getFxRate() {
            return this.fxRate;
        }

        public final ByAmount copy(BigDecimal quantity, BigDecimal price, BigDecimal maxAmount, String instrumentCurrency, VolatilityReserveUIModel estimatedVolatilityReserve, BigDecimal fxRate) {
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(maxAmount, "maxAmount");
            return new ByAmount(quantity, price, maxAmount, instrumentCurrency, estimatedVolatilityReserve, fxRate);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ByAmount)) {
                return false;
            }
            ByAmount byAmount = (ByAmount) other;
            return Intrinsics.areEqual(this.quantity, byAmount.quantity) && Intrinsics.areEqual(this.price, byAmount.price) && Intrinsics.areEqual(this.maxAmount, byAmount.maxAmount) && Intrinsics.areEqual(this.instrumentCurrency, byAmount.instrumentCurrency) && Intrinsics.areEqual(this.estimatedVolatilityReserve, byAmount.estimatedVolatilityReserve) && Intrinsics.areEqual(this.fxRate, byAmount.fxRate);
        }

        public int hashCode() {
            int hashCode = ((((this.quantity.hashCode() * 31) + this.price.hashCode()) * 31) + this.maxAmount.hashCode()) * 31;
            String str = this.instrumentCurrency;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            VolatilityReserveUIModel volatilityReserveUIModel = this.estimatedVolatilityReserve;
            int hashCode3 = (hashCode2 + (volatilityReserveUIModel == null ? 0 : volatilityReserveUIModel.hashCode())) * 31;
            BigDecimal bigDecimal = this.fxRate;
            return hashCode3 + (bigDecimal != null ? bigDecimal.hashCode() : 0);
        }

        public String toString() {
            return "ByAmount(quantity=" + this.quantity + ", price=" + this.price + ", maxAmount=" + this.maxAmount + ", instrumentCurrency=" + this.instrumentCurrency + ", estimatedVolatilityReserve=" + this.estimatedVolatilityReserve + ", fxRate=" + this.fxRate + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.quantity);
            dest.writeSerializable(this.price);
            dest.writeSerializable(this.maxAmount);
            dest.writeString(this.instrumentCurrency);
            VolatilityReserveUIModel volatilityReserveUIModel = this.estimatedVolatilityReserve;
            if (volatilityReserveUIModel == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                volatilityReserveUIModel.writeToParcel(dest, flags);
            }
            dest.writeSerializable(this.fxRate);
        }

        public ByAmount(BigDecimal quantity, BigDecimal price, BigDecimal maxAmount, String str, VolatilityReserveUIModel volatilityReserveUIModel, BigDecimal bigDecimal) {
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(maxAmount, "maxAmount");
            this.quantity = quantity;
            this.price = price;
            this.maxAmount = maxAmount;
            this.instrumentCurrency = str;
            this.estimatedVolatilityReserve = volatilityReserveUIModel;
            this.fxRate = bigDecimal;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getQuantity() {
            return this.quantity;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getPrice() {
            return this.price;
        }

        public final BigDecimal getMaxAmount() {
            return this.maxAmount;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public String getInstrumentCurrency() {
            return this.instrumentCurrency;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public VolatilityReserveUIModel getEstimatedVolatilityReserve() {
            return this.estimatedVolatilityReserve;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getFxRate() {
            return this.fxRate;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getEstimatedTotal() {
            BigDecimal multiply = getQuantity().multiply(getPrice());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            return multiply;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal estimatePortfolioTotal() {
            BigDecimal fxRate = getFxRate();
            if (fxRate == null) {
                return null;
            }
            BigDecimal multiply = getQuantity().multiply(getPrice());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            BigDecimal multiply2 = multiply.multiply(fxRate);
            Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
            return multiply2;
        }
    }

    /* compiled from: TradingEstimateUIModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\n\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000e¨\u0006/"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$Bond;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "quantity", "Ljava/math/BigDecimal;", "price", "fxRate", "accruedInterestAmount", "instrumentCurrency", "", "estimatedVolatilityReserve", "Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;)V", "getQuantity", "()Ljava/math/BigDecimal;", "getPrice", "getFxRate", "getAccruedInterestAmount", "getInstrumentCurrency", "()Ljava/lang/String;", "getEstimatedVolatilityReserve", "()Lcom/moneyfarm/sections/instrument/trading/model/VolatilityReserveUIModel;", "bondAmount", "getBondAmount", "estimatePortfolioTotal", "estimatedTotal", "getEstimatedTotal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Bond implements TradingEstimateUIModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<Bond> CREATOR = new Creator();
        private final BigDecimal accruedInterestAmount;
        private final VolatilityReserveUIModel estimatedVolatilityReserve;
        private final BigDecimal fxRate;
        private final String instrumentCurrency;
        private final BigDecimal price;
        private final BigDecimal quantity;

        /* compiled from: TradingEstimateUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<Bond> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Bond createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Bond((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), parcel.readString(), parcel.readInt() == 0 ? null : VolatilityReserveUIModel.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Bond[] newArray(int i) {
                return new Bond[i];
            }
        }

        public static /* synthetic */ Bond copy$default(Bond bond, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, String str, VolatilityReserveUIModel volatilityReserveUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = bond.quantity;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = bond.price;
            }
            if ((i & 4) != 0) {
                bigDecimal3 = bond.fxRate;
            }
            if ((i & 8) != 0) {
                bigDecimal4 = bond.accruedInterestAmount;
            }
            if ((i & 16) != 0) {
                str = bond.instrumentCurrency;
            }
            if ((i & 32) != 0) {
                volatilityReserveUIModel = bond.estimatedVolatilityReserve;
            }
            String str2 = str;
            VolatilityReserveUIModel volatilityReserveUIModel2 = volatilityReserveUIModel;
            return bond.copy(bigDecimal, bigDecimal2, bigDecimal3, bigDecimal4, str2, volatilityReserveUIModel2);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getQuantity() {
            return this.quantity;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getPrice() {
            return this.price;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getFxRate() {
            return this.fxRate;
        }

        /* renamed from: component4, reason: from getter */
        public final BigDecimal getAccruedInterestAmount() {
            return this.accruedInterestAmount;
        }

        /* renamed from: component5, reason: from getter */
        public final String getInstrumentCurrency() {
            return this.instrumentCurrency;
        }

        /* renamed from: component6, reason: from getter */
        public final VolatilityReserveUIModel getEstimatedVolatilityReserve() {
            return this.estimatedVolatilityReserve;
        }

        public final Bond copy(BigDecimal quantity, BigDecimal price, BigDecimal fxRate, BigDecimal accruedInterestAmount, String instrumentCurrency, VolatilityReserveUIModel estimatedVolatilityReserve) {
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(accruedInterestAmount, "accruedInterestAmount");
            return new Bond(quantity, price, fxRate, accruedInterestAmount, instrumentCurrency, estimatedVolatilityReserve);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bond)) {
                return false;
            }
            Bond bond = (Bond) other;
            return Intrinsics.areEqual(this.quantity, bond.quantity) && Intrinsics.areEqual(this.price, bond.price) && Intrinsics.areEqual(this.fxRate, bond.fxRate) && Intrinsics.areEqual(this.accruedInterestAmount, bond.accruedInterestAmount) && Intrinsics.areEqual(this.instrumentCurrency, bond.instrumentCurrency) && Intrinsics.areEqual(this.estimatedVolatilityReserve, bond.estimatedVolatilityReserve);
        }

        public int hashCode() {
            int hashCode = ((this.quantity.hashCode() * 31) + this.price.hashCode()) * 31;
            BigDecimal bigDecimal = this.fxRate;
            int hashCode2 = (((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.accruedInterestAmount.hashCode()) * 31;
            String str = this.instrumentCurrency;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            VolatilityReserveUIModel volatilityReserveUIModel = this.estimatedVolatilityReserve;
            return hashCode3 + (volatilityReserveUIModel != null ? volatilityReserveUIModel.hashCode() : 0);
        }

        public String toString() {
            return "Bond(quantity=" + this.quantity + ", price=" + this.price + ", fxRate=" + this.fxRate + ", accruedInterestAmount=" + this.accruedInterestAmount + ", instrumentCurrency=" + this.instrumentCurrency + ", estimatedVolatilityReserve=" + this.estimatedVolatilityReserve + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.quantity);
            dest.writeSerializable(this.price);
            dest.writeSerializable(this.fxRate);
            dest.writeSerializable(this.accruedInterestAmount);
            dest.writeString(this.instrumentCurrency);
            VolatilityReserveUIModel volatilityReserveUIModel = this.estimatedVolatilityReserve;
            if (volatilityReserveUIModel == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                volatilityReserveUIModel.writeToParcel(dest, flags);
            }
        }

        public Bond(BigDecimal quantity, BigDecimal price, BigDecimal bigDecimal, BigDecimal accruedInterestAmount, String str, VolatilityReserveUIModel volatilityReserveUIModel) {
            Intrinsics.checkNotNullParameter(quantity, "quantity");
            Intrinsics.checkNotNullParameter(price, "price");
            Intrinsics.checkNotNullParameter(accruedInterestAmount, "accruedInterestAmount");
            this.quantity = quantity;
            this.price = price;
            this.fxRate = bigDecimal;
            this.accruedInterestAmount = accruedInterestAmount;
            this.instrumentCurrency = str;
            this.estimatedVolatilityReserve = volatilityReserveUIModel;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getQuantity() {
            return this.quantity;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getPrice() {
            return this.price;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getFxRate() {
            return this.fxRate;
        }

        public final BigDecimal getAccruedInterestAmount() {
            return this.accruedInterestAmount;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public String getInstrumentCurrency() {
            return this.instrumentCurrency;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public VolatilityReserveUIModel getEstimatedVolatilityReserve() {
            return this.estimatedVolatilityReserve;
        }

        public final BigDecimal getBondAmount() {
            BigDecimal multiply = getQuantity().multiply(getPrice());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            return multiply;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal estimatePortfolioTotal() {
            BigDecimal fxRate = getFxRate();
            if (fxRate == null) {
                return null;
            }
            BigDecimal multiply = getQuantity().multiply(getPrice());
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            BigDecimal multiply2 = multiply.multiply(fxRate);
            Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
            return multiply2;
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel
        public BigDecimal getEstimatedTotal() {
            BigDecimal add = getBondAmount().add(this.accruedInterestAmount);
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            return add;
        }
    }

    /* compiled from: TradingEstimateUIModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$Companion;", "", "<init>", "()V", "toTradingAmountEntity", "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "useMaxValue", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final TradingAmountEntity toTradingAmountEntity(TradingEstimateUIModel tradingEstimateUIModel, boolean z) {
            TradingAmountTypeEntity tradingAmountTypeEntity;
            double doubleValue;
            Intrinsics.checkNotNullParameter(tradingEstimateUIModel, "<this>");
            if ((tradingEstimateUIModel instanceof Bond) || (tradingEstimateUIModel instanceof ByQuantity)) {
                tradingAmountTypeEntity = TradingAmountTypeEntity.Quantity;
                doubleValue = tradingEstimateUIModel.getQuantity().doubleValue();
            } else {
                if (!(tradingEstimateUIModel instanceof ByAmount)) {
                    throw new NoWhenBranchMatchedException();
                }
                tradingAmountTypeEntity = TradingAmountTypeEntity.Money;
                ByAmount byAmount = (ByAmount) tradingEstimateUIModel;
                doubleValue = (z ? byAmount.getMaxAmount() : byAmount.getEstimatedTotal()).setScale(2, RoundingMode.UP).doubleValue();
            }
            return new TradingAmountEntity(tradingAmountTypeEntity, doubleValue);
        }
    }
}
