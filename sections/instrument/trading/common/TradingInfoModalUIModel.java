package com.moneyfarm.sections.instrument.trading.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingInfoModalUIModel.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007\u0082\u0001\u0010\u001c\u001d\u001e\u001f !\"#$%&'()*+¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "Landroid/os/Parcelable;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "buttonTitle", "getButtonTitle", "StampDuty", "PTMLevy", "ESFTT", "FRFTT", "ITFTT", "IEStampOfDuty", "UKptmLevy", "UKStampOfDuty", "AccruedInterest", "AccruedInterestCost", "VolatilityReserve", "VolatilityReserveLimit", "EstimatedQuantity", "WithholdingTax", "AdvisoryFee", "CurrencyConversionFee", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$AccruedInterest;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$AccruedInterestCost;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$AdvisoryFee;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$CurrencyConversionFee;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$ESFTT;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$EstimatedQuantity;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$FRFTT;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$IEStampOfDuty;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$ITFTT;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$PTMLevy;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$StampDuty;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$UKStampOfDuty;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$UKptmLevy;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$VolatilityReserve;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$VolatilityReserveLimit;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$WithholdingTax;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class TradingInfoModalUIModel implements Parcelable {
    public static final int $stable = 0;

    public /* synthetic */ TradingInfoModalUIModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getDescription();

    public abstract String getTitle();

    private TradingInfoModalUIModel() {
    }

    public String getButtonTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]);
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$StampDuty;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "title", "getTitle", "description", "getDescription", "buttonTitle", "getButtonTitle", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class StampDuty extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final Parcelable.Creator<StampDuty> CREATOR = new Creator();
        private final String value;

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<StampDuty> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StampDuty createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new StampDuty(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StampDuty[] newArray(int i) {
                return new StampDuty[i];
            }
        }

        public static /* synthetic */ StampDuty copy$default(StampDuty stampDuty, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = stampDuty.value;
            }
            return stampDuty.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final StampDuty copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new StampDuty(value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StampDuty) && Intrinsics.areEqual(this.value, ((StampDuty) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "StampDuty(value=" + this.value + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.value);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StampDuty(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15375getPortfolioAssetsInstrumentTradingModalStampDutyTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15374getPortfolioAssetsInstrumentTradingModalStampDutyTextJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, this.value));
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getButtonTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15373getPortfolioAssetsInstrumentTradingModalStampDutySubmitJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$PTMLevy;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "buttonTitle", "getButtonTitle", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PTMLevy extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final PTMLevy INSTANCE = new PTMLevy();
        public static final Parcelable.Creator<PTMLevy> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<PTMLevy> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PTMLevy createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PTMLevy.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PTMLevy[] newArray(int i) {
                return new PTMLevy[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PTMLevy)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1882984476;
        }

        public String toString() {
            return "PTMLevy";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private PTMLevy() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15372getPortfolioAssetsInstrumentTradingModalPtmLevyTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15371getPortfolioAssetsInstrumentTradingModalPtmLevyTextJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getButtonTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15370getPortfolioAssetsInstrumentTradingModalPtmLevySubmitJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$ESFTT;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ESFTT extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final ESFTT INSTANCE = new ESFTT();
        public static final Parcelable.Creator<ESFTT> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<ESFTT> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ESFTT createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ESFTT.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ESFTT[] newArray(int i) {
                return new ESFTT[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ESFTT)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 390079767;
        }

        public String toString() {
            return "ESFTT";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private ESFTT() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17339getTaxModalEsFTTtaxationTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17338getTaxModalEsFTTtaxationTextJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$FRFTT;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FRFTT extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final FRFTT INSTANCE = new FRFTT();
        public static final Parcelable.Creator<FRFTT> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<FRFTT> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FRFTT createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return FRFTT.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FRFTT[] newArray(int i) {
                return new FRFTT[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FRFTT)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 390973497;
        }

        public String toString() {
            return "FRFTT";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private FRFTT() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17341getTaxModalFrFTTtaxationTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17340getTaxModalFrFTTtaxationTextJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$ITFTT;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ITFTT extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final ITFTT INSTANCE = new ITFTT();
        public static final Parcelable.Creator<ITFTT> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<ITFTT> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ITFTT createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ITFTT.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ITFTT[] newArray(int i) {
                return new ITFTT[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ITFTT)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 393803642;
        }

        public String toString() {
            return "ITFTT";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private ITFTT() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17345getTaxModalItFTTtaxationTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17344getTaxModalItFTTtaxationTextJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$IEStampOfDuty;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class IEStampOfDuty extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final IEStampOfDuty INSTANCE = new IEStampOfDuty();
        public static final Parcelable.Creator<IEStampOfDuty> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<IEStampOfDuty> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IEStampOfDuty createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return IEStampOfDuty.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IEStampOfDuty[] newArray(int i) {
                return new IEStampOfDuty[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IEStampOfDuty)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -399379341;
        }

        public String toString() {
            return "IEStampOfDuty";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private IEStampOfDuty() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17343getTaxModalIeStampOfDutyTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17342getTaxModalIeStampOfDutyTextJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$UKptmLevy;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UKptmLevy extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final UKptmLevy INSTANCE = new UKptmLevy();
        public static final Parcelable.Creator<UKptmLevy> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<UKptmLevy> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UKptmLevy createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return UKptmLevy.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UKptmLevy[] newArray(int i) {
                return new UKptmLevy[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UKptmLevy)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1829533934;
        }

        public String toString() {
            return "UKptmLevy";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private UKptmLevy() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17349getTaxModalUkptmLevyTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17348getTaxModalUkptmLevyTextJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$UKStampOfDuty;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UKStampOfDuty extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final UKStampOfDuty INSTANCE = new UKStampOfDuty();
        public static final Parcelable.Creator<UKStampOfDuty> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<UKStampOfDuty> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UKStampOfDuty createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return UKStampOfDuty.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UKStampOfDuty[] newArray(int i) {
                return new UKStampOfDuty[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UKStampOfDuty)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1149248185;
        }

        public String toString() {
            return "UKStampOfDuty";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private UKStampOfDuty() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17347getTaxModalUkStampOfDutyTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17346getTaxModalUkStampOfDutyTextJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$AccruedInterest;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AccruedInterest extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final AccruedInterest INSTANCE = new AccruedInterest();
        public static final Parcelable.Creator<AccruedInterest> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<AccruedInterest> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AccruedInterest createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return AccruedInterest.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AccruedInterest[] newArray(int i) {
                return new AccruedInterest[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccruedInterest)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1161554228;
        }

        public String toString() {
            return "AccruedInterest";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private AccruedInterest() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15272x871779a8(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15271xba782fcc(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$AccruedInterestCost;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AccruedInterestCost extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final AccruedInterestCost INSTANCE = new AccruedInterestCost();
        public static final Parcelable.Creator<AccruedInterestCost> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<AccruedInterestCost> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AccruedInterestCost createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return AccruedInterestCost.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AccruedInterestCost[] newArray(int i) {
                return new AccruedInterestCost[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccruedInterestCost)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -98306887;
        }

        public String toString() {
            return "AccruedInterestCost";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private AccruedInterestCost() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17337getTaxModalAccruedInterestTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17336getTaxModalAccruedInterestTextJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$VolatilityReserve;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "adjustmentPercentage", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getAdjustmentPercentage", "()Ljava/math/BigDecimal;", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class VolatilityReserve extends TradingInfoModalUIModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<VolatilityReserve> CREATOR = new Creator();
        private final BigDecimal adjustmentPercentage;

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<VolatilityReserve> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VolatilityReserve createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new VolatilityReserve((BigDecimal) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VolatilityReserve[] newArray(int i) {
                return new VolatilityReserve[i];
            }
        }

        public static /* synthetic */ VolatilityReserve copy$default(VolatilityReserve volatilityReserve, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = volatilityReserve.adjustmentPercentage;
            }
            return volatilityReserve.copy(bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getAdjustmentPercentage() {
            return this.adjustmentPercentage;
        }

        public final VolatilityReserve copy(BigDecimal adjustmentPercentage) {
            Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
            return new VolatilityReserve(adjustmentPercentage);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VolatilityReserve) && Intrinsics.areEqual(this.adjustmentPercentage, ((VolatilityReserve) other).adjustmentPercentage);
        }

        public int hashCode() {
            return this.adjustmentPercentage.hashCode();
        }

        public String toString() {
            return "VolatilityReserve(adjustmentPercentage=" + this.adjustmentPercentage + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.adjustmentPercentage);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VolatilityReserve(BigDecimal adjustmentPercentage) {
            super(null);
            Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
            this.adjustmentPercentage = adjustmentPercentage;
        }

        public final BigDecimal getAdjustmentPercentage() {
            return this.adjustmentPercentage;
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15496xbb6051eb(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15494xb30089cf(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, this.adjustmentPercentage, false, 2, null)));
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$VolatilityReserveLimit;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "adjustmentPercentage", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getAdjustmentPercentage", "()Ljava/math/BigDecimal;", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class VolatilityReserveLimit extends TradingInfoModalUIModel {
        public static final int $stable = 8;
        public static final Parcelable.Creator<VolatilityReserveLimit> CREATOR = new Creator();
        private final BigDecimal adjustmentPercentage;

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<VolatilityReserveLimit> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VolatilityReserveLimit createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new VolatilityReserveLimit((BigDecimal) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VolatilityReserveLimit[] newArray(int i) {
                return new VolatilityReserveLimit[i];
            }
        }

        public static /* synthetic */ VolatilityReserveLimit copy$default(VolatilityReserveLimit volatilityReserveLimit, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = volatilityReserveLimit.adjustmentPercentage;
            }
            return volatilityReserveLimit.copy(bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getAdjustmentPercentage() {
            return this.adjustmentPercentage;
        }

        public final VolatilityReserveLimit copy(BigDecimal adjustmentPercentage) {
            Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
            return new VolatilityReserveLimit(adjustmentPercentage);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VolatilityReserveLimit) && Intrinsics.areEqual(this.adjustmentPercentage, ((VolatilityReserveLimit) other).adjustmentPercentage);
        }

        public int hashCode() {
            return this.adjustmentPercentage.hashCode();
        }

        public String toString() {
            return "VolatilityReserveLimit(adjustmentPercentage=" + this.adjustmentPercentage + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.adjustmentPercentage);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VolatilityReserveLimit(BigDecimal adjustmentPercentage) {
            super(null);
            Intrinsics.checkNotNullParameter(adjustmentPercentage, "adjustmentPercentage");
            this.adjustmentPercentage = adjustmentPercentage;
        }

        public final BigDecimal getAdjustmentPercentage() {
            return this.adjustmentPercentage;
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15496xbb6051eb(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15495x668ddab8(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, this.adjustmentPercentage, false, 2, null)));
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$EstimatedQuantity;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class EstimatedQuantity extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final EstimatedQuantity INSTANCE = new EstimatedQuantity();
        public static final Parcelable.Creator<EstimatedQuantity> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<EstimatedQuantity> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EstimatedQuantity createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return EstimatedQuantity.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EstimatedQuantity[] newArray(int i) {
                return new EstimatedQuantity[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EstimatedQuantity)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 595896710;
        }

        public String toString() {
            return "EstimatedQuantity";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private EstimatedQuantity() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15464x6a122811(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15463xf78ab072(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$WithholdingTax;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class WithholdingTax extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final WithholdingTax INSTANCE = new WithholdingTax();
        public static final Parcelable.Creator<WithholdingTax> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<WithholdingTax> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithholdingTax createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return WithholdingTax.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WithholdingTax[] newArray(int i) {
                return new WithholdingTax[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithholdingTax)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1692850449;
        }

        public String toString() {
            return "WithholdingTax";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private WithholdingTax() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13983getInstrumentOrderBondWithholdingTaxInfoTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13982getInstrumentOrderBondWithholdingTaxInfoDescriptionJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$AdvisoryFee;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AdvisoryFee extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final AdvisoryFee INSTANCE = new AdvisoryFee();
        public static final Parcelable.Creator<AdvisoryFee> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<AdvisoryFee> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdvisoryFee createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return AdvisoryFee.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdvisoryFee[] newArray(int i) {
                return new AdvisoryFee[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdvisoryFee)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 300192748;
        }

        public String toString() {
            return "AdvisoryFee";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private AdvisoryFee() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13169getCertificateBuyPageReviewAdvisoryFeeInfoTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13168getCertificateBuyPageReviewAdvisoryFeeInfoDescriptionJxLJQgU(), new MfSParam[0]);
        }
    }

    /* compiled from: TradingInfoModalUIModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel$CurrencyConversionFee;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "description", "getDescription", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CurrencyConversionFee extends TradingInfoModalUIModel {
        public static final int $stable = 0;
        public static final CurrencyConversionFee INSTANCE = new CurrencyConversionFee();
        public static final Parcelable.Creator<CurrencyConversionFee> CREATOR = new Creator();

        /* compiled from: TradingInfoModalUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Creator implements Parcelable.Creator<CurrencyConversionFee> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CurrencyConversionFee createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return CurrencyConversionFee.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CurrencyConversionFee[] newArray(int i) {
                return new CurrencyConversionFee[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrencyConversionFee)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -829864162;
        }

        public String toString() {
            return "CurrencyConversionFee";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private CurrencyConversionFee() {
            super(null);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getTitle() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14004getInstrumentOrderFxRateFeesModalTitleJxLJQgU(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel
        public String getDescription() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14003getInstrumentOrderFxRateFeesModalDescriptionJxLJQgU(), new MfSParam[0]);
        }
    }
}
