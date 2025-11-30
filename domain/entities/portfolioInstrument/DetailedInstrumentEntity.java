package com.moneyfarm.domain.entities.portfolioInstrument;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryThread;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: DetailedInstrumentEntity.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u001c|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001Bû\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020 \u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0014\u0012\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0014\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)¢\u0006\u0004\b*\u0010+J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\fHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\t\u0010_\u001a\u00020\u0005HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\t\u0010b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u000f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u0010AJ\u000b\u0010f\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\t\u0010h\u001a\u00020\u001eHÆ\u0003J\t\u0010i\u001a\u00020 HÆ\u0003J\t\u0010j\u001a\u00020 HÆ\u0003J\u000f\u0010k\u001a\b\u0012\u0004\u0012\u00020#0\u0014HÆ\u0003J\u0011\u0010l\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0014HÆ\u0003J\t\u0010m\u001a\u00020'HÆ\u0003J\t\u0010n\u001a\u00020)HÆ\u0003J¶\u0002\u0010o\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00142\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00142\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)HÆ\u0001¢\u0006\u0002\u0010pJ\u0006\u0010q\u001a\u00020\u001eJ\u0013\u0010r\u001a\u00020S2\b\u0010s\u001a\u0004\u0018\u00010tHÖ\u0003J\t\u0010u\u001a\u00020\u001eHÖ\u0001J\t\u0010v\u001a\u00020\u0005HÖ\u0001J\u0016\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010/R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010/R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010/R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0011\u0010!\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\bK\u0010JR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0014¢\u0006\b\n\u0000\u001a\u0004\bL\u0010>R\u0019\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bM\u0010>R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0011\u0010R\u001a\u00020S8F¢\u0006\u0006\u001a\u0004\bR\u0010T¨\u0006\u008c\u0001"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "Landroid/os/Parcelable;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "currency", "", "isin", "name", "displayName", "description", "id", "exchange", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;", "logo", "assetClassID", "assetClassName", "assetClassSpecification", "issuer", "issuerCountryCode", "geographicArea", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentComponentWeightEntity;", "sectors", "averageBidOfferSpread", "", "price", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPrice;", "priceHistory", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPriceHistory;", "fractionalQuantityPrecision", "", "minimumInitialAmount", "", "minimumAdditionalAmount", "supportedOrderTypes", "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "tickSize", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentTickSize;", "complexityClassification", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Complexity;", "details", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPrice;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPriceHistory;ILjava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Complexity;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;)V", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getCurrency", "()Ljava/lang/String;", "getIsin", "getName", "getDisplayName", "getDescription", "getId", "getExchange", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;", "getLogo", "getAssetClassID", "getAssetClassName", "getAssetClassSpecification", "getIssuer", "getIssuerCountryCode", "getGeographicArea", "()Ljava/util/List;", "getSectors", "getAverageBidOfferSpread", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPrice", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPrice;", "getPriceHistory", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPriceHistory;", "getFractionalQuantityPrecision", "()I", "getMinimumInitialAmount", "()Ljava/lang/Number;", "getMinimumAdditionalAmount", "getSupportedOrderTypes", "getTickSize", "getComplexityClassification", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Complexity;", "getDetails", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "isGSachs", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPrice;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPriceHistory;ILjava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Complexity;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "describeContents", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "InstrumentPriceHistory", "Detail", "EtpType", "InstrumentProductType", "BondDayCountConvention", "InstrumentPrice", "CertificateOutcome", "CertificateBarrierType", "DateFrequency", "ExchangeSource", "MutualFundType", "MutualFundIncomePreference", "CouponType", "InterestType", "RedemptionType", "Complexity", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class DetailedInstrumentEntity implements Parcelable {
    public static final Parcelable.Creator<DetailedInstrumentEntity> CREATOR = new Creator();
    private final String assetClassID;
    private final String assetClassName;
    private final String assetClassSpecification;
    private final AssetTypeEntity assetType;
    private final Double averageBidOfferSpread;
    private final Complexity complexityClassification;
    private final String currency;
    private final String description;
    private final Detail details;
    private final String displayName;
    private final ExchangeSource exchange;
    private final int fractionalQuantityPrecision;
    private final List<InstrumentComponentWeightEntity> geographicArea;
    private final String id;
    private final String isin;
    private final String issuer;
    private final String issuerCountryCode;
    private final String logo;
    private final Number minimumAdditionalAmount;
    private final Number minimumInitialAmount;
    private final String name;
    private final InstrumentPrice price;
    private final InstrumentPriceHistory priceHistory;
    private final List<InstrumentComponentWeightEntity> sectors;
    private final List<TradingTypeEntity> supportedOrderTypes;
    private final List<InstrumentTickSize> tickSize;

    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<DetailedInstrumentEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DetailedInstrumentEntity createFromParcel(Parcel parcel) {
            Double d;
            InstrumentPriceHistory createFromParcel;
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AssetTypeEntity valueOf = AssetTypeEntity.valueOf(parcel.readString());
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            ExchangeSource valueOf2 = ExchangeSource.valueOf(parcel.readString());
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            String readString10 = parcel.readString();
            String readString11 = parcel.readString();
            String readString12 = parcel.readString();
            int readInt = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(readInt);
            int i = 0;
            while (i != readInt) {
                arrayList3.add(parcel.readSerializable());
                i++;
                readInt = readInt;
            }
            ArrayList arrayList4 = arrayList3;
            int readInt2 = parcel.readInt();
            ArrayList arrayList5 = new ArrayList(readInt2);
            int i2 = 0;
            while (i2 != readInt2) {
                arrayList5.add(parcel.readSerializable());
                i2++;
                readInt2 = readInt2;
            }
            ArrayList arrayList6 = arrayList5;
            Double valueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            InstrumentPrice createFromParcel2 = parcel.readInt() == 0 ? null : InstrumentPrice.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                d = valueOf3;
                createFromParcel = null;
            } else {
                d = valueOf3;
                createFromParcel = InstrumentPriceHistory.CREATOR.createFromParcel(parcel);
            }
            InstrumentPriceHistory instrumentPriceHistory = createFromParcel;
            int readInt3 = parcel.readInt();
            Number number = (Number) parcel.readSerializable();
            Number number2 = (Number) parcel.readSerializable();
            int readInt4 = parcel.readInt();
            ArrayList arrayList7 = new ArrayList(readInt4);
            int i3 = 0;
            while (i3 != readInt4) {
                arrayList7.add(TradingTypeEntity.valueOf(parcel.readString()));
                i3++;
                readInt4 = readInt4;
            }
            ArrayList arrayList8 = arrayList7;
            if (parcel.readInt() == 0) {
                arrayList = arrayList8;
                arrayList2 = null;
            } else {
                int readInt5 = parcel.readInt();
                ArrayList arrayList9 = new ArrayList(readInt5);
                arrayList = arrayList8;
                int i4 = 0;
                while (i4 != readInt5) {
                    arrayList9.add(parcel.readSerializable());
                    i4++;
                    readInt5 = readInt5;
                }
                arrayList2 = arrayList9;
            }
            return new DetailedInstrumentEntity(valueOf, readString, readString2, readString3, readString4, readString5, readString6, valueOf2, readString7, readString8, readString9, readString10, readString11, readString12, arrayList4, arrayList6, d, createFromParcel2, instrumentPriceHistory, readInt3, number, number2, arrayList, arrayList2, Complexity.valueOf(parcel.readString()), (Detail) parcel.readParcelable(DetailedInstrumentEntity.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DetailedInstrumentEntity[] newArray(int i) {
            return new DetailedInstrumentEntity[i];
        }
    }

    public static /* synthetic */ DetailedInstrumentEntity copy$default(DetailedInstrumentEntity detailedInstrumentEntity, AssetTypeEntity assetTypeEntity, String str, String str2, String str3, String str4, String str5, String str6, ExchangeSource exchangeSource, String str7, String str8, String str9, String str10, String str11, String str12, List list, List list2, Double d, InstrumentPrice instrumentPrice, InstrumentPriceHistory instrumentPriceHistory, int i, Number number, Number number2, List list3, List list4, Complexity complexity, Detail detail, int i2, Object obj) {
        Detail detail2;
        Complexity complexity2;
        AssetTypeEntity assetTypeEntity2 = (i2 & 1) != 0 ? detailedInstrumentEntity.assetType : assetTypeEntity;
        String str13 = (i2 & 2) != 0 ? detailedInstrumentEntity.currency : str;
        String str14 = (i2 & 4) != 0 ? detailedInstrumentEntity.isin : str2;
        String str15 = (i2 & 8) != 0 ? detailedInstrumentEntity.name : str3;
        String str16 = (i2 & 16) != 0 ? detailedInstrumentEntity.displayName : str4;
        String str17 = (i2 & 32) != 0 ? detailedInstrumentEntity.description : str5;
        String str18 = (i2 & 64) != 0 ? detailedInstrumentEntity.id : str6;
        ExchangeSource exchangeSource2 = (i2 & 128) != 0 ? detailedInstrumentEntity.exchange : exchangeSource;
        String str19 = (i2 & 256) != 0 ? detailedInstrumentEntity.logo : str7;
        String str20 = (i2 & 512) != 0 ? detailedInstrumentEntity.assetClassID : str8;
        String str21 = (i2 & 1024) != 0 ? detailedInstrumentEntity.assetClassName : str9;
        String str22 = (i2 & 2048) != 0 ? detailedInstrumentEntity.assetClassSpecification : str10;
        String str23 = (i2 & 4096) != 0 ? detailedInstrumentEntity.issuer : str11;
        String str24 = (i2 & 8192) != 0 ? detailedInstrumentEntity.issuerCountryCode : str12;
        AssetTypeEntity assetTypeEntity3 = assetTypeEntity2;
        List list5 = (i2 & 16384) != 0 ? detailedInstrumentEntity.geographicArea : list;
        List list6 = (i2 & 32768) != 0 ? detailedInstrumentEntity.sectors : list2;
        Double d2 = (i2 & 65536) != 0 ? detailedInstrumentEntity.averageBidOfferSpread : d;
        InstrumentPrice instrumentPrice2 = (i2 & 131072) != 0 ? detailedInstrumentEntity.price : instrumentPrice;
        InstrumentPriceHistory instrumentPriceHistory2 = (i2 & 262144) != 0 ? detailedInstrumentEntity.priceHistory : instrumentPriceHistory;
        int i3 = (i2 & 524288) != 0 ? detailedInstrumentEntity.fractionalQuantityPrecision : i;
        Number number3 = (i2 & 1048576) != 0 ? detailedInstrumentEntity.minimumInitialAmount : number;
        Number number4 = (i2 & 2097152) != 0 ? detailedInstrumentEntity.minimumAdditionalAmount : number2;
        List list7 = (i2 & 4194304) != 0 ? detailedInstrumentEntity.supportedOrderTypes : list3;
        List list8 = (i2 & 8388608) != 0 ? detailedInstrumentEntity.tickSize : list4;
        Complexity complexity3 = (i2 & 16777216) != 0 ? detailedInstrumentEntity.complexityClassification : complexity;
        if ((i2 & 33554432) != 0) {
            complexity2 = complexity3;
            detail2 = detailedInstrumentEntity.details;
        } else {
            detail2 = detail;
            complexity2 = complexity3;
        }
        return detailedInstrumentEntity.copy(assetTypeEntity3, str13, str14, str15, str16, str17, str18, exchangeSource2, str19, str20, str21, str22, str23, str24, list5, list6, d2, instrumentPrice2, instrumentPriceHistory2, i3, number3, number4, list7, list8, complexity2, detail2);
    }

    /* renamed from: component1, reason: from getter */
    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    /* renamed from: component10, reason: from getter */
    public final String getAssetClassID() {
        return this.assetClassID;
    }

    /* renamed from: component11, reason: from getter */
    public final String getAssetClassName() {
        return this.assetClassName;
    }

    /* renamed from: component12, reason: from getter */
    public final String getAssetClassSpecification() {
        return this.assetClassSpecification;
    }

    /* renamed from: component13, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* renamed from: component14, reason: from getter */
    public final String getIssuerCountryCode() {
        return this.issuerCountryCode;
    }

    public final List<InstrumentComponentWeightEntity> component15() {
        return this.geographicArea;
    }

    public final List<InstrumentComponentWeightEntity> component16() {
        return this.sectors;
    }

    /* renamed from: component17, reason: from getter */
    public final Double getAverageBidOfferSpread() {
        return this.averageBidOfferSpread;
    }

    /* renamed from: component18, reason: from getter */
    public final InstrumentPrice getPrice() {
        return this.price;
    }

    /* renamed from: component19, reason: from getter */
    public final InstrumentPriceHistory getPriceHistory() {
        return this.priceHistory;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component20, reason: from getter */
    public final int getFractionalQuantityPrecision() {
        return this.fractionalQuantityPrecision;
    }

    /* renamed from: component21, reason: from getter */
    public final Number getMinimumInitialAmount() {
        return this.minimumInitialAmount;
    }

    /* renamed from: component22, reason: from getter */
    public final Number getMinimumAdditionalAmount() {
        return this.minimumAdditionalAmount;
    }

    public final List<TradingTypeEntity> component23() {
        return this.supportedOrderTypes;
    }

    public final List<InstrumentTickSize> component24() {
        return this.tickSize;
    }

    /* renamed from: component25, reason: from getter */
    public final Complexity getComplexityClassification() {
        return this.complexityClassification;
    }

    /* renamed from: component26, reason: from getter */
    public final Detail getDetails() {
        return this.details;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIsin() {
        return this.isin;
    }

    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component7, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component8, reason: from getter */
    public final ExchangeSource getExchange() {
        return this.exchange;
    }

    /* renamed from: component9, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final DetailedInstrumentEntity copy(AssetTypeEntity assetType, String currency, String isin, String name, String displayName, String description, String id, ExchangeSource exchange, String logo, String assetClassID, String assetClassName, String assetClassSpecification, String issuer, String issuerCountryCode, List<InstrumentComponentWeightEntity> geographicArea, List<InstrumentComponentWeightEntity> sectors, Double averageBidOfferSpread, InstrumentPrice price, InstrumentPriceHistory priceHistory, int fractionalQuantityPrecision, Number minimumInitialAmount, Number minimumAdditionalAmount, List<? extends TradingTypeEntity> supportedOrderTypes, List<InstrumentTickSize> tickSize, Complexity complexityClassification, Detail details) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        Intrinsics.checkNotNullParameter(assetClassID, "assetClassID");
        Intrinsics.checkNotNullParameter(assetClassName, "assetClassName");
        Intrinsics.checkNotNullParameter(assetClassSpecification, "assetClassSpecification");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(issuerCountryCode, "issuerCountryCode");
        Intrinsics.checkNotNullParameter(geographicArea, "geographicArea");
        Intrinsics.checkNotNullParameter(sectors, "sectors");
        Intrinsics.checkNotNullParameter(minimumInitialAmount, "minimumInitialAmount");
        Intrinsics.checkNotNullParameter(minimumAdditionalAmount, "minimumAdditionalAmount");
        Intrinsics.checkNotNullParameter(supportedOrderTypes, "supportedOrderTypes");
        Intrinsics.checkNotNullParameter(complexityClassification, "complexityClassification");
        Intrinsics.checkNotNullParameter(details, "details");
        return new DetailedInstrumentEntity(assetType, currency, isin, name, displayName, description, id, exchange, logo, assetClassID, assetClassName, assetClassSpecification, issuer, issuerCountryCode, geographicArea, sectors, averageBidOfferSpread, price, priceHistory, fractionalQuantityPrecision, minimumInitialAmount, minimumAdditionalAmount, supportedOrderTypes, tickSize, complexityClassification, details);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailedInstrumentEntity)) {
            return false;
        }
        DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) other;
        return this.assetType == detailedInstrumentEntity.assetType && Intrinsics.areEqual(this.currency, detailedInstrumentEntity.currency) && Intrinsics.areEqual(this.isin, detailedInstrumentEntity.isin) && Intrinsics.areEqual(this.name, detailedInstrumentEntity.name) && Intrinsics.areEqual(this.displayName, detailedInstrumentEntity.displayName) && Intrinsics.areEqual(this.description, detailedInstrumentEntity.description) && Intrinsics.areEqual(this.id, detailedInstrumentEntity.id) && this.exchange == detailedInstrumentEntity.exchange && Intrinsics.areEqual(this.logo, detailedInstrumentEntity.logo) && Intrinsics.areEqual(this.assetClassID, detailedInstrumentEntity.assetClassID) && Intrinsics.areEqual(this.assetClassName, detailedInstrumentEntity.assetClassName) && Intrinsics.areEqual(this.assetClassSpecification, detailedInstrumentEntity.assetClassSpecification) && Intrinsics.areEqual(this.issuer, detailedInstrumentEntity.issuer) && Intrinsics.areEqual(this.issuerCountryCode, detailedInstrumentEntity.issuerCountryCode) && Intrinsics.areEqual(this.geographicArea, detailedInstrumentEntity.geographicArea) && Intrinsics.areEqual(this.sectors, detailedInstrumentEntity.sectors) && Intrinsics.areEqual((Object) this.averageBidOfferSpread, (Object) detailedInstrumentEntity.averageBidOfferSpread) && Intrinsics.areEqual(this.price, detailedInstrumentEntity.price) && Intrinsics.areEqual(this.priceHistory, detailedInstrumentEntity.priceHistory) && this.fractionalQuantityPrecision == detailedInstrumentEntity.fractionalQuantityPrecision && Intrinsics.areEqual(this.minimumInitialAmount, detailedInstrumentEntity.minimumInitialAmount) && Intrinsics.areEqual(this.minimumAdditionalAmount, detailedInstrumentEntity.minimumAdditionalAmount) && Intrinsics.areEqual(this.supportedOrderTypes, detailedInstrumentEntity.supportedOrderTypes) && Intrinsics.areEqual(this.tickSize, detailedInstrumentEntity.tickSize) && this.complexityClassification == detailedInstrumentEntity.complexityClassification && Intrinsics.areEqual(this.details, detailedInstrumentEntity.details);
    }

    public int hashCode() {
        int hashCode = ((((((((this.assetType.hashCode() * 31) + this.currency.hashCode()) * 31) + this.isin.hashCode()) * 31) + this.name.hashCode()) * 31) + this.displayName.hashCode()) * 31;
        String str = this.description;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.id.hashCode()) * 31) + this.exchange.hashCode()) * 31;
        String str2 = this.logo;
        int hashCode3 = (((((((((((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.assetClassID.hashCode()) * 31) + this.assetClassName.hashCode()) * 31) + this.assetClassSpecification.hashCode()) * 31) + this.issuer.hashCode()) * 31) + this.issuerCountryCode.hashCode()) * 31) + this.geographicArea.hashCode()) * 31) + this.sectors.hashCode()) * 31;
        Double d = this.averageBidOfferSpread;
        int hashCode4 = (hashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        InstrumentPrice instrumentPrice = this.price;
        int hashCode5 = (hashCode4 + (instrumentPrice == null ? 0 : instrumentPrice.hashCode())) * 31;
        InstrumentPriceHistory instrumentPriceHistory = this.priceHistory;
        int hashCode6 = (((((((((hashCode5 + (instrumentPriceHistory == null ? 0 : instrumentPriceHistory.hashCode())) * 31) + Integer.hashCode(this.fractionalQuantityPrecision)) * 31) + this.minimumInitialAmount.hashCode()) * 31) + this.minimumAdditionalAmount.hashCode()) * 31) + this.supportedOrderTypes.hashCode()) * 31;
        List<InstrumentTickSize> list = this.tickSize;
        return ((((hashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.complexityClassification.hashCode()) * 31) + this.details.hashCode();
    }

    public String toString() {
        return "DetailedInstrumentEntity(assetType=" + this.assetType + ", currency=" + this.currency + ", isin=" + this.isin + ", name=" + this.name + ", displayName=" + this.displayName + ", description=" + this.description + ", id=" + this.id + ", exchange=" + this.exchange + ", logo=" + this.logo + ", assetClassID=" + this.assetClassID + ", assetClassName=" + this.assetClassName + ", assetClassSpecification=" + this.assetClassSpecification + ", issuer=" + this.issuer + ", issuerCountryCode=" + this.issuerCountryCode + ", geographicArea=" + this.geographicArea + ", sectors=" + this.sectors + ", averageBidOfferSpread=" + this.averageBidOfferSpread + ", price=" + this.price + ", priceHistory=" + this.priceHistory + ", fractionalQuantityPrecision=" + this.fractionalQuantityPrecision + ", minimumInitialAmount=" + this.minimumInitialAmount + ", minimumAdditionalAmount=" + this.minimumAdditionalAmount + ", supportedOrderTypes=" + this.supportedOrderTypes + ", tickSize=" + this.tickSize + ", complexityClassification=" + this.complexityClassification + ", details=" + this.details + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.assetType.name());
        dest.writeString(this.currency);
        dest.writeString(this.isin);
        dest.writeString(this.name);
        dest.writeString(this.displayName);
        dest.writeString(this.description);
        dest.writeString(this.id);
        dest.writeString(this.exchange.name());
        dest.writeString(this.logo);
        dest.writeString(this.assetClassID);
        dest.writeString(this.assetClassName);
        dest.writeString(this.assetClassSpecification);
        dest.writeString(this.issuer);
        dest.writeString(this.issuerCountryCode);
        List<InstrumentComponentWeightEntity> list = this.geographicArea;
        dest.writeInt(list.size());
        Iterator<InstrumentComponentWeightEntity> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        List<InstrumentComponentWeightEntity> list2 = this.sectors;
        dest.writeInt(list2.size());
        Iterator<InstrumentComponentWeightEntity> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeSerializable(it2.next());
        }
        Double d = this.averageBidOfferSpread;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        InstrumentPrice instrumentPrice = this.price;
        if (instrumentPrice == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            instrumentPrice.writeToParcel(dest, flags);
        }
        InstrumentPriceHistory instrumentPriceHistory = this.priceHistory;
        if (instrumentPriceHistory == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            instrumentPriceHistory.writeToParcel(dest, flags);
        }
        dest.writeInt(this.fractionalQuantityPrecision);
        dest.writeSerializable(this.minimumInitialAmount);
        dest.writeSerializable(this.minimumAdditionalAmount);
        List<TradingTypeEntity> list3 = this.supportedOrderTypes;
        dest.writeInt(list3.size());
        Iterator<TradingTypeEntity> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeString(it3.next().name());
        }
        List<InstrumentTickSize> list4 = this.tickSize;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<InstrumentTickSize> it4 = list4.iterator();
            while (it4.hasNext()) {
                dest.writeSerializable(it4.next());
            }
        }
        dest.writeString(this.complexityClassification.name());
        dest.writeParcelable(this.details, flags);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DetailedInstrumentEntity(AssetTypeEntity assetType, String currency, String isin, String name, String displayName, String str, String id, ExchangeSource exchange, String str2, String assetClassID, String assetClassName, String assetClassSpecification, String issuer, String issuerCountryCode, List<InstrumentComponentWeightEntity> geographicArea, List<InstrumentComponentWeightEntity> sectors, Double d, InstrumentPrice instrumentPrice, InstrumentPriceHistory instrumentPriceHistory, int i, Number minimumInitialAmount, Number minimumAdditionalAmount, List<? extends TradingTypeEntity> supportedOrderTypes, List<InstrumentTickSize> list, Complexity complexityClassification, Detail details) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        Intrinsics.checkNotNullParameter(assetClassID, "assetClassID");
        Intrinsics.checkNotNullParameter(assetClassName, "assetClassName");
        Intrinsics.checkNotNullParameter(assetClassSpecification, "assetClassSpecification");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(issuerCountryCode, "issuerCountryCode");
        Intrinsics.checkNotNullParameter(geographicArea, "geographicArea");
        Intrinsics.checkNotNullParameter(sectors, "sectors");
        Intrinsics.checkNotNullParameter(minimumInitialAmount, "minimumInitialAmount");
        Intrinsics.checkNotNullParameter(minimumAdditionalAmount, "minimumAdditionalAmount");
        Intrinsics.checkNotNullParameter(supportedOrderTypes, "supportedOrderTypes");
        Intrinsics.checkNotNullParameter(complexityClassification, "complexityClassification");
        Intrinsics.checkNotNullParameter(details, "details");
        this.assetType = assetType;
        this.currency = currency;
        this.isin = isin;
        this.name = name;
        this.displayName = displayName;
        this.description = str;
        this.id = id;
        this.exchange = exchange;
        this.logo = str2;
        this.assetClassID = assetClassID;
        this.assetClassName = assetClassName;
        this.assetClassSpecification = assetClassSpecification;
        this.issuer = issuer;
        this.issuerCountryCode = issuerCountryCode;
        this.geographicArea = geographicArea;
        this.sectors = sectors;
        this.averageBidOfferSpread = d;
        this.price = instrumentPrice;
        this.priceHistory = instrumentPriceHistory;
        this.fractionalQuantityPrecision = i;
        this.minimumInitialAmount = minimumInitialAmount;
        this.minimumAdditionalAmount = minimumAdditionalAmount;
        this.supportedOrderTypes = supportedOrderTypes;
        this.tickSize = list;
        this.complexityClassification = complexityClassification;
        this.details = details;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getIsin() {
        return this.isin;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final ExchangeSource getExchange() {
        return this.exchange;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getAssetClassID() {
        return this.assetClassID;
    }

    public final String getAssetClassName() {
        return this.assetClassName;
    }

    public final String getAssetClassSpecification() {
        return this.assetClassSpecification;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getIssuerCountryCode() {
        return this.issuerCountryCode;
    }

    public final List<InstrumentComponentWeightEntity> getGeographicArea() {
        return this.geographicArea;
    }

    public final List<InstrumentComponentWeightEntity> getSectors() {
        return this.sectors;
    }

    public final Double getAverageBidOfferSpread() {
        return this.averageBidOfferSpread;
    }

    public final InstrumentPrice getPrice() {
        return this.price;
    }

    public final InstrumentPriceHistory getPriceHistory() {
        return this.priceHistory;
    }

    public final int getFractionalQuantityPrecision() {
        return this.fractionalQuantityPrecision;
    }

    public final Number getMinimumInitialAmount() {
        return this.minimumInitialAmount;
    }

    public final Number getMinimumAdditionalAmount() {
        return this.minimumAdditionalAmount;
    }

    public final List<TradingTypeEntity> getSupportedOrderTypes() {
        return this.supportedOrderTypes;
    }

    public final List<InstrumentTickSize> getTickSize() {
        return this.tickSize;
    }

    public final Complexity getComplexityClassification() {
        return this.complexityClassification;
    }

    public final Detail getDetails() {
        return this.details;
    }

    public final boolean isGSachs() {
        if (this.exchange != ExchangeSource.XOFF) {
            return false;
        }
        Detail detail = this.details;
        return (detail instanceof Detail.Bond) || (detail instanceof Detail.Certificate);
    }

    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0019R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b¨\u0006&"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPriceHistory;", "Landroid/os/Parcelable;", "dayHigh", "", "dayLow", "yearChange", "yearHigh", "yearLow", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getDayHigh", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDayLow", "getYearChange", "getYearHigh", "getYearLow", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPriceHistory;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class InstrumentPriceHistory implements Parcelable {
        public static final Parcelable.Creator<InstrumentPriceHistory> CREATOR = new Creator();
        private final Double dayHigh;
        private final Double dayLow;
        private final Double yearChange;
        private final Double yearHigh;
        private final Double yearLow;

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<InstrumentPriceHistory> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InstrumentPriceHistory createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new InstrumentPriceHistory(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InstrumentPriceHistory[] newArray(int i) {
                return new InstrumentPriceHistory[i];
            }
        }

        public static /* synthetic */ InstrumentPriceHistory copy$default(InstrumentPriceHistory instrumentPriceHistory, Double d, Double d2, Double d3, Double d4, Double d5, int i, Object obj) {
            if ((i & 1) != 0) {
                d = instrumentPriceHistory.dayHigh;
            }
            if ((i & 2) != 0) {
                d2 = instrumentPriceHistory.dayLow;
            }
            if ((i & 4) != 0) {
                d3 = instrumentPriceHistory.yearChange;
            }
            if ((i & 8) != 0) {
                d4 = instrumentPriceHistory.yearHigh;
            }
            if ((i & 16) != 0) {
                d5 = instrumentPriceHistory.yearLow;
            }
            Double d6 = d5;
            Double d7 = d3;
            return instrumentPriceHistory.copy(d, d2, d7, d4, d6);
        }

        /* renamed from: component1, reason: from getter */
        public final Double getDayHigh() {
            return this.dayHigh;
        }

        /* renamed from: component2, reason: from getter */
        public final Double getDayLow() {
            return this.dayLow;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getYearChange() {
            return this.yearChange;
        }

        /* renamed from: component4, reason: from getter */
        public final Double getYearHigh() {
            return this.yearHigh;
        }

        /* renamed from: component5, reason: from getter */
        public final Double getYearLow() {
            return this.yearLow;
        }

        public final InstrumentPriceHistory copy(Double dayHigh, Double dayLow, Double yearChange, Double yearHigh, Double yearLow) {
            return new InstrumentPriceHistory(dayHigh, dayLow, yearChange, yearHigh, yearLow);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentPriceHistory)) {
                return false;
            }
            InstrumentPriceHistory instrumentPriceHistory = (InstrumentPriceHistory) other;
            return Intrinsics.areEqual((Object) this.dayHigh, (Object) instrumentPriceHistory.dayHigh) && Intrinsics.areEqual((Object) this.dayLow, (Object) instrumentPriceHistory.dayLow) && Intrinsics.areEqual((Object) this.yearChange, (Object) instrumentPriceHistory.yearChange) && Intrinsics.areEqual((Object) this.yearHigh, (Object) instrumentPriceHistory.yearHigh) && Intrinsics.areEqual((Object) this.yearLow, (Object) instrumentPriceHistory.yearLow);
        }

        public int hashCode() {
            Double d = this.dayHigh;
            int hashCode = (d == null ? 0 : d.hashCode()) * 31;
            Double d2 = this.dayLow;
            int hashCode2 = (hashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
            Double d3 = this.yearChange;
            int hashCode3 = (hashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
            Double d4 = this.yearHigh;
            int hashCode4 = (hashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
            Double d5 = this.yearLow;
            return hashCode4 + (d5 != null ? d5.hashCode() : 0);
        }

        public String toString() {
            return "InstrumentPriceHistory(dayHigh=" + this.dayHigh + ", dayLow=" + this.dayLow + ", yearChange=" + this.yearChange + ", yearHigh=" + this.yearHigh + ", yearLow=" + this.yearLow + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Double d = this.dayHigh;
            if (d == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d.doubleValue());
            }
            Double d2 = this.dayLow;
            if (d2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d2.doubleValue());
            }
            Double d3 = this.yearChange;
            if (d3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d3.doubleValue());
            }
            Double d4 = this.yearHigh;
            if (d4 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d4.doubleValue());
            }
            Double d5 = this.yearLow;
            if (d5 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d5.doubleValue());
            }
        }

        public InstrumentPriceHistory(Double d, Double d2, Double d3, Double d4, Double d5) {
            this.dayHigh = d;
            this.dayLow = d2;
            this.yearChange = d3;
            this.yearHigh = d4;
            this.yearLow = d5;
        }

        public final Double getDayHigh() {
            return this.dayHigh;
        }

        public final Double getDayLow() {
            return this.dayLow;
        }

        public final Double getYearChange() {
            return this.yearChange;
        }

        public final Double getYearHigh() {
            return this.yearHigh;
        }

        public final Double getYearLow() {
            return this.yearLow;
        }
    }

    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00102\u00020\u0001:\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016J)\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00030\u0005H\u0016¢\u0006\u0002\u0010\u0007J)\u0010\b\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002H\u00030\u0005H\u0016¢\u0006\u0002\u0010\u0007J)\u0010\n\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0016¢\u0006\u0002\u0010\u0007J)\u0010\f\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u00030\u0005H\u0016¢\u0006\u0002\u0010\u0007J)\u0010\u000e\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u00030\u0005H\u0016¢\u0006\u0002\u0010\u0007\u0082\u0001\u0006\r\u000b\t\u000f\u0006\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "Landroid/os/Parcelable;", "asStockDetail", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Stock;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "asEtpDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Etp;", "asCertificateDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Certificate;", "asBondDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond;", "asMutualFundsDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$MutualFunds;", "Companion", "Etp", "Stock", "Certificate", "Bond", "MutualFunds", "Unknown", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Unknown;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface Detail extends Parcelable {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final /* synthetic */ Companion INSTANCE = Companion.$$INSTANCE;

        @Deprecated
        public static final long MILLISECONDS_IN_A_YEAR = 31390000000L;

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Companion;", "", "<init>", "()V", "MILLISECONDS_IN_A_YEAR", "", "today", "isBeginOfDay", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final long MILLISECONDS_IN_A_YEAR = 31390000000L;

            private Companion() {
            }

            public final long today(boolean isBeginOfDay) {
                Calendar calendar = Calendar.getInstance();
                calendar.set(11, isBeginOfDay ? 0 : 23);
                calendar.set(12, isBeginOfDay ? 0 : 59);
                calendar.set(13, 0);
                return calendar.getTimeInMillis();
            }
        }

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003Jb\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010(J\u0006\u0010)\u001a\u00020*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020*HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014¨\u00066"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Etp;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "etpType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;", "issuerCountry", "", "wlPercentage", "", "totalExpenseRatio", "", "keyInvestorInformationDocument", "keyInformationDocument", "assetsUnderManagement", "", "position", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;Ljava/lang/String;Ljava/lang/Float;DLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getEtpType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;", "getIssuerCountry", "()Ljava/lang/String;", "getWlPercentage", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTotalExpenseRatio", "()D", "getKeyInvestorInformationDocument", "getKeyInformationDocument", "getAssetsUnderManagement", "()J", "getPosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;Ljava/lang/String;Ljava/lang/Float;DLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Etp;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Etp implements Detail {
            public static final Parcelable.Creator<Etp> CREATOR = new Creator();
            private final long assetsUnderManagement;
            private final EtpType etpType;
            private final String issuerCountry;
            private final String keyInformationDocument;
            private final String keyInvestorInformationDocument;
            private final String position;
            private final double totalExpenseRatio;
            private final Float wlPercentage;

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Etp> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Etp createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Etp(EtpType.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Etp[] newArray(int i) {
                    return new Etp[i];
                }
            }

            public static /* synthetic */ Etp copy$default(Etp etp, EtpType etpType, String str, Float f, double d, String str2, String str3, long j, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    etpType = etp.etpType;
                }
                if ((i & 2) != 0) {
                    str = etp.issuerCountry;
                }
                if ((i & 4) != 0) {
                    f = etp.wlPercentage;
                }
                if ((i & 8) != 0) {
                    d = etp.totalExpenseRatio;
                }
                if ((i & 16) != 0) {
                    str2 = etp.keyInvestorInformationDocument;
                }
                if ((i & 32) != 0) {
                    str3 = etp.keyInformationDocument;
                }
                if ((i & 64) != 0) {
                    j = etp.assetsUnderManagement;
                }
                if ((i & 128) != 0) {
                    str4 = etp.position;
                }
                String str5 = str4;
                double d2 = d;
                Float f2 = f;
                return etp.copy(etpType, str, f2, d2, str2, str3, j, str5);
            }

            /* renamed from: component1, reason: from getter */
            public final EtpType getEtpType() {
                return this.etpType;
            }

            /* renamed from: component2, reason: from getter */
            public final String getIssuerCountry() {
                return this.issuerCountry;
            }

            /* renamed from: component3, reason: from getter */
            public final Float getWlPercentage() {
                return this.wlPercentage;
            }

            /* renamed from: component4, reason: from getter */
            public final double getTotalExpenseRatio() {
                return this.totalExpenseRatio;
            }

            /* renamed from: component5, reason: from getter */
            public final String getKeyInvestorInformationDocument() {
                return this.keyInvestorInformationDocument;
            }

            /* renamed from: component6, reason: from getter */
            public final String getKeyInformationDocument() {
                return this.keyInformationDocument;
            }

            /* renamed from: component7, reason: from getter */
            public final long getAssetsUnderManagement() {
                return this.assetsUnderManagement;
            }

            /* renamed from: component8, reason: from getter */
            public final String getPosition() {
                return this.position;
            }

            public final Etp copy(EtpType etpType, String issuerCountry, Float wlPercentage, double totalExpenseRatio, String keyInvestorInformationDocument, String keyInformationDocument, long assetsUnderManagement, String position) {
                Intrinsics.checkNotNullParameter(etpType, "etpType");
                Intrinsics.checkNotNullParameter(keyInvestorInformationDocument, "keyInvestorInformationDocument");
                Intrinsics.checkNotNullParameter(keyInformationDocument, "keyInformationDocument");
                Intrinsics.checkNotNullParameter(position, "position");
                return new Etp(etpType, issuerCountry, wlPercentage, totalExpenseRatio, keyInvestorInformationDocument, keyInformationDocument, assetsUnderManagement, position);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Etp)) {
                    return false;
                }
                Etp etp = (Etp) other;
                return this.etpType == etp.etpType && Intrinsics.areEqual(this.issuerCountry, etp.issuerCountry) && Intrinsics.areEqual((Object) this.wlPercentage, (Object) etp.wlPercentage) && Double.compare(this.totalExpenseRatio, etp.totalExpenseRatio) == 0 && Intrinsics.areEqual(this.keyInvestorInformationDocument, etp.keyInvestorInformationDocument) && Intrinsics.areEqual(this.keyInformationDocument, etp.keyInformationDocument) && this.assetsUnderManagement == etp.assetsUnderManagement && Intrinsics.areEqual(this.position, etp.position);
            }

            public int hashCode() {
                int hashCode = this.etpType.hashCode() * 31;
                String str = this.issuerCountry;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                Float f = this.wlPercentage;
                return ((((((((((hashCode2 + (f != null ? f.hashCode() : 0)) * 31) + Double.hashCode(this.totalExpenseRatio)) * 31) + this.keyInvestorInformationDocument.hashCode()) * 31) + this.keyInformationDocument.hashCode()) * 31) + Long.hashCode(this.assetsUnderManagement)) * 31) + this.position.hashCode();
            }

            public String toString() {
                return "Etp(etpType=" + this.etpType + ", issuerCountry=" + this.issuerCountry + ", wlPercentage=" + this.wlPercentage + ", totalExpenseRatio=" + this.totalExpenseRatio + ", keyInvestorInformationDocument=" + this.keyInvestorInformationDocument + ", keyInformationDocument=" + this.keyInformationDocument + ", assetsUnderManagement=" + this.assetsUnderManagement + ", position=" + this.position + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.etpType.name());
                dest.writeString(this.issuerCountry);
                Float f = this.wlPercentage;
                if (f == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f.floatValue());
                }
                dest.writeDouble(this.totalExpenseRatio);
                dest.writeString(this.keyInvestorInformationDocument);
                dest.writeString(this.keyInformationDocument);
                dest.writeLong(this.assetsUnderManagement);
                dest.writeString(this.position);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asBondDetail(Function1<? super Bond, ? extends T> function1) {
                return (T) super.asBondDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asCertificateDetail(Function1<? super Certificate, ? extends T> function1) {
                return (T) super.asCertificateDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asEtpDetail(Function1<? super Etp, ? extends T> function1) {
                return (T) super.asEtpDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asMutualFundsDetail(Function1<? super MutualFunds, ? extends T> function1) {
                return (T) super.asMutualFundsDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asStockDetail(Function1<? super Stock, ? extends T> function1) {
                return (T) super.asStockDetail(function1);
            }

            public Etp(EtpType etpType, String str, Float f, double d, String keyInvestorInformationDocument, String keyInformationDocument, long j, String position) {
                Intrinsics.checkNotNullParameter(etpType, "etpType");
                Intrinsics.checkNotNullParameter(keyInvestorInformationDocument, "keyInvestorInformationDocument");
                Intrinsics.checkNotNullParameter(keyInformationDocument, "keyInformationDocument");
                Intrinsics.checkNotNullParameter(position, "position");
                this.etpType = etpType;
                this.issuerCountry = str;
                this.wlPercentage = f;
                this.totalExpenseRatio = d;
                this.keyInvestorInformationDocument = keyInvestorInformationDocument;
                this.keyInformationDocument = keyInformationDocument;
                this.assetsUnderManagement = j;
                this.position = position;
            }

            public final EtpType getEtpType() {
                return this.etpType;
            }

            public final String getIssuerCountry() {
                return this.issuerCountry;
            }

            public final Float getWlPercentage() {
                return this.wlPercentage;
            }

            public final double getTotalExpenseRatio() {
                return this.totalExpenseRatio;
            }

            public final String getKeyInvestorInformationDocument() {
                return this.keyInvestorInformationDocument;
            }

            public final String getKeyInformationDocument() {
                return this.keyInformationDocument;
            }

            public final long getAssetsUnderManagement() {
                return this.assetsUnderManagement;
            }

            public final String getPosition() {
                return this.position;
            }
        }

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\\\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020#R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u00060"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Stock;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "beta", "", "peRatio", "averageTargetPrice", "", "capitalization", "netIncome", "dividendYield", ECommerceParamNames.REVENUE, "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;DDLjava/lang/Double;D)V", "getBeta", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPeRatio", "getAverageTargetPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCapitalization", "()D", "getNetIncome", "getDividendYield", "getRevenue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;DDLjava/lang/Double;D)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Stock;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Stock implements Detail {
            public static final Parcelable.Creator<Stock> CREATOR = new Creator();
            private final Double averageTargetPrice;
            private final Float beta;
            private final double capitalization;
            private final Double dividendYield;
            private final double netIncome;
            private final Float peRatio;
            private final double revenue;

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Stock> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Stock createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Stock(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readDouble(), parcel.readDouble(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readDouble());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Stock[] newArray(int i) {
                    return new Stock[i];
                }
            }

            public static /* synthetic */ Stock copy$default(Stock stock, Float f, Float f2, Double d, double d2, double d3, Double d4, double d5, int i, Object obj) {
                if ((i & 1) != 0) {
                    f = stock.beta;
                }
                if ((i & 2) != 0) {
                    f2 = stock.peRatio;
                }
                if ((i & 4) != 0) {
                    d = stock.averageTargetPrice;
                }
                if ((i & 8) != 0) {
                    d2 = stock.capitalization;
                }
                if ((i & 16) != 0) {
                    d3 = stock.netIncome;
                }
                if ((i & 32) != 0) {
                    d4 = stock.dividendYield;
                }
                if ((i & 64) != 0) {
                    d5 = stock.revenue;
                }
                Double d6 = d4;
                double d7 = d3;
                double d8 = d2;
                Double d9 = d;
                return stock.copy(f, f2, d9, d8, d7, d6, d5);
            }

            /* renamed from: component1, reason: from getter */
            public final Float getBeta() {
                return this.beta;
            }

            /* renamed from: component2, reason: from getter */
            public final Float getPeRatio() {
                return this.peRatio;
            }

            /* renamed from: component3, reason: from getter */
            public final Double getAverageTargetPrice() {
                return this.averageTargetPrice;
            }

            /* renamed from: component4, reason: from getter */
            public final double getCapitalization() {
                return this.capitalization;
            }

            /* renamed from: component5, reason: from getter */
            public final double getNetIncome() {
                return this.netIncome;
            }

            /* renamed from: component6, reason: from getter */
            public final Double getDividendYield() {
                return this.dividendYield;
            }

            /* renamed from: component7, reason: from getter */
            public final double getRevenue() {
                return this.revenue;
            }

            public final Stock copy(Float beta, Float peRatio, Double averageTargetPrice, double capitalization, double netIncome, Double dividendYield, double revenue) {
                return new Stock(beta, peRatio, averageTargetPrice, capitalization, netIncome, dividendYield, revenue);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Stock)) {
                    return false;
                }
                Stock stock = (Stock) other;
                return Intrinsics.areEqual((Object) this.beta, (Object) stock.beta) && Intrinsics.areEqual((Object) this.peRatio, (Object) stock.peRatio) && Intrinsics.areEqual((Object) this.averageTargetPrice, (Object) stock.averageTargetPrice) && Double.compare(this.capitalization, stock.capitalization) == 0 && Double.compare(this.netIncome, stock.netIncome) == 0 && Intrinsics.areEqual((Object) this.dividendYield, (Object) stock.dividendYield) && Double.compare(this.revenue, stock.revenue) == 0;
            }

            public int hashCode() {
                Float f = this.beta;
                int hashCode = (f == null ? 0 : f.hashCode()) * 31;
                Float f2 = this.peRatio;
                int hashCode2 = (hashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
                Double d = this.averageTargetPrice;
                int hashCode3 = (((((hashCode2 + (d == null ? 0 : d.hashCode())) * 31) + Double.hashCode(this.capitalization)) * 31) + Double.hashCode(this.netIncome)) * 31;
                Double d2 = this.dividendYield;
                return ((hashCode3 + (d2 != null ? d2.hashCode() : 0)) * 31) + Double.hashCode(this.revenue);
            }

            public String toString() {
                return "Stock(beta=" + this.beta + ", peRatio=" + this.peRatio + ", averageTargetPrice=" + this.averageTargetPrice + ", capitalization=" + this.capitalization + ", netIncome=" + this.netIncome + ", dividendYield=" + this.dividendYield + ", revenue=" + this.revenue + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                Float f = this.beta;
                if (f == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f.floatValue());
                }
                Float f2 = this.peRatio;
                if (f2 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f2.floatValue());
                }
                Double d = this.averageTargetPrice;
                if (d == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeDouble(d.doubleValue());
                }
                dest.writeDouble(this.capitalization);
                dest.writeDouble(this.netIncome);
                Double d2 = this.dividendYield;
                if (d2 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeDouble(d2.doubleValue());
                }
                dest.writeDouble(this.revenue);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asBondDetail(Function1<? super Bond, ? extends T> function1) {
                return (T) super.asBondDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asCertificateDetail(Function1<? super Certificate, ? extends T> function1) {
                return (T) super.asCertificateDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asEtpDetail(Function1<? super Etp, ? extends T> function1) {
                return (T) super.asEtpDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asMutualFundsDetail(Function1<? super MutualFunds, ? extends T> function1) {
                return (T) super.asMutualFundsDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asStockDetail(Function1<? super Stock, ? extends T> function1) {
                return (T) super.asStockDetail(function1);
            }

            public Stock(Float f, Float f2, Double d, double d2, double d3, Double d4, double d5) {
                this.beta = f;
                this.peRatio = f2;
                this.averageTargetPrice = d;
                this.capitalization = d2;
                this.netIncome = d3;
                this.dividendYield = d4;
                this.revenue = d5;
            }

            public final Double getAverageTargetPrice() {
                return this.averageTargetPrice;
            }

            public final Float getBeta() {
                return this.beta;
            }

            public final double getCapitalization() {
                return this.capitalization;
            }

            public final Double getDividendYield() {
                return this.dividendYield;
            }

            public final double getNetIncome() {
                return this.netIncome;
            }

            public final Float getPeRatio() {
                return this.peRatio;
            }

            public final double getRevenue() {
                return this.revenue;
            }
        }

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b\u0012\n\u0010\t\u001a\u00060\u0007j\u0002`\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0016\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\r\u0010H\u001a\u00060\u0007j\u0002`\bHÆ\u0003J\r\u0010I\u001a\u00060\u0007j\u0002`\bHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\t\u0010K\u001a\u00020\rHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010M\u001a\u00020\u0010HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010O\u001a\u00020\u0012HÆ\u0003J\t\u0010P\u001a\u00020\u0012HÆ\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u0016\u0010R\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bHÆ\u0003¢\u0006\u0002\u00108J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010U\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010=J\u0010\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010W\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\t\u0010X\u001a\u00020\u001fHÆ\u0003Jì\u0001\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\b\u0002\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\f\b\u0002\u0010\t\u001a\u00060\u0007j\u0002`\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fHÆ\u0001¢\u0006\u0002\u0010ZJ\u0006\u0010[\u001a\u00020\u0010J\u0013\u0010\\\u001a\u00020\u001a2\b\u0010]\u001a\u0004\u0018\u00010^HÖ\u0003J\t\u0010_\u001a\u00020\u0010HÖ\u0001J\t\u0010`\u001a\u00020\u0012HÖ\u0001J\u0016\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0006\u001a\u00060\u0007j\u0002`\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\t\u001a\u00060\u0007j\u0002`\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0011\u0010\u0014\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010/\u001a\u0004\b6\u0010.R\u001b\u0010\u0016\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010/\u001a\u0004\b:\u0010.R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010/\u001a\u0004\b;\u0010.R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010>\u001a\u0004\b<\u0010=R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010/\u001a\u0004\b?\u0010.R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010D\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bE\u00101¨\u0006f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Certificate;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "barrier", "", "certificateType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "issuanceDate", "", "Lcom/moneyfarm/domain/entities/DateTime;", "maturityDate", "outcome", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateOutcome;", "payoutFrequency", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "protection", "riskLevel", "", "underlyingDescription", "", "productBrochureAndTargetMarketUrl", "keyInvestorInformationDocumentUrl", "annualEquivalentCost", "reserveByDate", "participationLevel", "interestTrigger", "memoryFeature", "", "autoCall", "barrierType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateBarrierType;", "redemptionType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;", "<init>", "(FLcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;JJLcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateOutcome;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;Ljava/lang/Float;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateBarrierType;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;)V", "getBarrier", "()F", "getCertificateType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "getIssuanceDate", "()J", "getMaturityDate", "getOutcome", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateOutcome;", "getPayoutFrequency", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "getProtection", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRiskLevel", "()I", "getUnderlyingDescription", "()Ljava/lang/String;", "getProductBrochureAndTargetMarketUrl", "getKeyInvestorInformationDocumentUrl", "getAnnualEquivalentCost", "getReserveByDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getParticipationLevel", "getInterestTrigger", "getMemoryFeature", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAutoCall", "getBarrierType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateBarrierType;", "getRedemptionType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;", "timeHorizonInYears", "getTimeHorizonInYears", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(FLcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;JJLcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateOutcome;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;Ljava/lang/Float;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateBarrierType;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Certificate;", "describeContents", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Certificate implements Detail {
            public static final Parcelable.Creator<Certificate> CREATOR = new Creator();
            private final Float annualEquivalentCost;
            private final Float autoCall;
            private final float barrier;
            private final CertificateBarrierType barrierType;
            private final InstrumentProductType certificateType;
            private final Float interestTrigger;
            private final long issuanceDate;
            private final String keyInvestorInformationDocumentUrl;
            private final long maturityDate;
            private final Boolean memoryFeature;
            private final CertificateOutcome outcome;
            private final Float participationLevel;
            private final DateFrequency payoutFrequency;
            private final String productBrochureAndTargetMarketUrl;
            private final Float protection;
            private final RedemptionType redemptionType;
            private final Long reserveByDate;
            private final int riskLevel;
            private final String underlyingDescription;

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Certificate> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Certificate createFromParcel(Parcel parcel) {
                    Boolean valueOf;
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    float readFloat = parcel.readFloat();
                    InstrumentProductType valueOf2 = InstrumentProductType.valueOf(parcel.readString());
                    long readLong = parcel.readLong();
                    long readLong2 = parcel.readLong();
                    CertificateOutcome createFromParcel = CertificateOutcome.CREATOR.createFromParcel(parcel);
                    DateFrequency valueOf3 = DateFrequency.valueOf(parcel.readString());
                    Float valueOf4 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                    int readInt = parcel.readInt();
                    String readString = parcel.readString();
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    Float valueOf5 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                    Long valueOf6 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                    Float valueOf7 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                    Float valueOf8 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                    if (parcel.readInt() == 0) {
                        valueOf = null;
                    } else {
                        valueOf = Boolean.valueOf(parcel.readInt() != 0);
                    }
                    return new Certificate(readFloat, valueOf2, readLong, readLong2, createFromParcel, valueOf3, valueOf4, readInt, readString, readString2, readString3, valueOf5, valueOf6, valueOf7, valueOf8, valueOf, parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? CertificateBarrierType.valueOf(parcel.readString()) : null, RedemptionType.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Certificate[] newArray(int i) {
                    return new Certificate[i];
                }
            }

            public static /* synthetic */ Certificate copy$default(Certificate certificate, float f, InstrumentProductType instrumentProductType, long j, long j2, CertificateOutcome certificateOutcome, DateFrequency dateFrequency, Float f2, int i, String str, String str2, String str3, Float f3, Long l, Float f4, Float f5, Boolean bool, Float f6, CertificateBarrierType certificateBarrierType, RedemptionType redemptionType, int i2, Object obj) {
                RedemptionType redemptionType2;
                CertificateBarrierType certificateBarrierType2;
                float f7 = (i2 & 1) != 0 ? certificate.barrier : f;
                InstrumentProductType instrumentProductType2 = (i2 & 2) != 0 ? certificate.certificateType : instrumentProductType;
                long j3 = (i2 & 4) != 0 ? certificate.issuanceDate : j;
                long j4 = (i2 & 8) != 0 ? certificate.maturityDate : j2;
                CertificateOutcome certificateOutcome2 = (i2 & 16) != 0 ? certificate.outcome : certificateOutcome;
                DateFrequency dateFrequency2 = (i2 & 32) != 0 ? certificate.payoutFrequency : dateFrequency;
                Float f8 = (i2 & 64) != 0 ? certificate.protection : f2;
                int i3 = (i2 & 128) != 0 ? certificate.riskLevel : i;
                String str4 = (i2 & 256) != 0 ? certificate.underlyingDescription : str;
                String str5 = (i2 & 512) != 0 ? certificate.productBrochureAndTargetMarketUrl : str2;
                String str6 = (i2 & 1024) != 0 ? certificate.keyInvestorInformationDocumentUrl : str3;
                Float f9 = (i2 & 2048) != 0 ? certificate.annualEquivalentCost : f3;
                float f10 = f7;
                Long l2 = (i2 & 4096) != 0 ? certificate.reserveByDate : l;
                Float f11 = (i2 & 8192) != 0 ? certificate.participationLevel : f4;
                Float f12 = (i2 & 16384) != 0 ? certificate.interestTrigger : f5;
                Boolean bool2 = (i2 & 32768) != 0 ? certificate.memoryFeature : bool;
                Float f13 = (i2 & 65536) != 0 ? certificate.autoCall : f6;
                CertificateBarrierType certificateBarrierType3 = (i2 & 131072) != 0 ? certificate.barrierType : certificateBarrierType;
                if ((i2 & 262144) != 0) {
                    certificateBarrierType2 = certificateBarrierType3;
                    redemptionType2 = certificate.redemptionType;
                } else {
                    redemptionType2 = redemptionType;
                    certificateBarrierType2 = certificateBarrierType3;
                }
                return certificate.copy(f10, instrumentProductType2, j3, j4, certificateOutcome2, dateFrequency2, f8, i3, str4, str5, str6, f9, l2, f11, f12, bool2, f13, certificateBarrierType2, redemptionType2);
            }

            /* renamed from: component1, reason: from getter */
            public final float getBarrier() {
                return this.barrier;
            }

            /* renamed from: component10, reason: from getter */
            public final String getProductBrochureAndTargetMarketUrl() {
                return this.productBrochureAndTargetMarketUrl;
            }

            /* renamed from: component11, reason: from getter */
            public final String getKeyInvestorInformationDocumentUrl() {
                return this.keyInvestorInformationDocumentUrl;
            }

            /* renamed from: component12, reason: from getter */
            public final Float getAnnualEquivalentCost() {
                return this.annualEquivalentCost;
            }

            /* renamed from: component13, reason: from getter */
            public final Long getReserveByDate() {
                return this.reserveByDate;
            }

            /* renamed from: component14, reason: from getter */
            public final Float getParticipationLevel() {
                return this.participationLevel;
            }

            /* renamed from: component15, reason: from getter */
            public final Float getInterestTrigger() {
                return this.interestTrigger;
            }

            /* renamed from: component16, reason: from getter */
            public final Boolean getMemoryFeature() {
                return this.memoryFeature;
            }

            /* renamed from: component17, reason: from getter */
            public final Float getAutoCall() {
                return this.autoCall;
            }

            /* renamed from: component18, reason: from getter */
            public final CertificateBarrierType getBarrierType() {
                return this.barrierType;
            }

            /* renamed from: component19, reason: from getter */
            public final RedemptionType getRedemptionType() {
                return this.redemptionType;
            }

            /* renamed from: component2, reason: from getter */
            public final InstrumentProductType getCertificateType() {
                return this.certificateType;
            }

            /* renamed from: component3, reason: from getter */
            public final long getIssuanceDate() {
                return this.issuanceDate;
            }

            /* renamed from: component4, reason: from getter */
            public final long getMaturityDate() {
                return this.maturityDate;
            }

            /* renamed from: component5, reason: from getter */
            public final CertificateOutcome getOutcome() {
                return this.outcome;
            }

            /* renamed from: component6, reason: from getter */
            public final DateFrequency getPayoutFrequency() {
                return this.payoutFrequency;
            }

            /* renamed from: component7, reason: from getter */
            public final Float getProtection() {
                return this.protection;
            }

            /* renamed from: component8, reason: from getter */
            public final int getRiskLevel() {
                return this.riskLevel;
            }

            /* renamed from: component9, reason: from getter */
            public final String getUnderlyingDescription() {
                return this.underlyingDescription;
            }

            public final Certificate copy(float barrier, InstrumentProductType certificateType, long issuanceDate, long maturityDate, CertificateOutcome outcome, DateFrequency payoutFrequency, Float protection, int riskLevel, String underlyingDescription, String productBrochureAndTargetMarketUrl, String keyInvestorInformationDocumentUrl, Float annualEquivalentCost, Long reserveByDate, Float participationLevel, Float interestTrigger, Boolean memoryFeature, Float autoCall, CertificateBarrierType barrierType, RedemptionType redemptionType) {
                Intrinsics.checkNotNullParameter(certificateType, "certificateType");
                Intrinsics.checkNotNullParameter(outcome, "outcome");
                Intrinsics.checkNotNullParameter(payoutFrequency, "payoutFrequency");
                Intrinsics.checkNotNullParameter(productBrochureAndTargetMarketUrl, "productBrochureAndTargetMarketUrl");
                Intrinsics.checkNotNullParameter(keyInvestorInformationDocumentUrl, "keyInvestorInformationDocumentUrl");
                Intrinsics.checkNotNullParameter(redemptionType, "redemptionType");
                return new Certificate(barrier, certificateType, issuanceDate, maturityDate, outcome, payoutFrequency, protection, riskLevel, underlyingDescription, productBrochureAndTargetMarketUrl, keyInvestorInformationDocumentUrl, annualEquivalentCost, reserveByDate, participationLevel, interestTrigger, memoryFeature, autoCall, barrierType, redemptionType);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Certificate)) {
                    return false;
                }
                Certificate certificate = (Certificate) other;
                return Float.compare(this.barrier, certificate.barrier) == 0 && this.certificateType == certificate.certificateType && this.issuanceDate == certificate.issuanceDate && this.maturityDate == certificate.maturityDate && Intrinsics.areEqual(this.outcome, certificate.outcome) && this.payoutFrequency == certificate.payoutFrequency && Intrinsics.areEqual((Object) this.protection, (Object) certificate.protection) && this.riskLevel == certificate.riskLevel && Intrinsics.areEqual(this.underlyingDescription, certificate.underlyingDescription) && Intrinsics.areEqual(this.productBrochureAndTargetMarketUrl, certificate.productBrochureAndTargetMarketUrl) && Intrinsics.areEqual(this.keyInvestorInformationDocumentUrl, certificate.keyInvestorInformationDocumentUrl) && Intrinsics.areEqual((Object) this.annualEquivalentCost, (Object) certificate.annualEquivalentCost) && Intrinsics.areEqual(this.reserveByDate, certificate.reserveByDate) && Intrinsics.areEqual((Object) this.participationLevel, (Object) certificate.participationLevel) && Intrinsics.areEqual((Object) this.interestTrigger, (Object) certificate.interestTrigger) && Intrinsics.areEqual(this.memoryFeature, certificate.memoryFeature) && Intrinsics.areEqual((Object) this.autoCall, (Object) certificate.autoCall) && this.barrierType == certificate.barrierType && this.redemptionType == certificate.redemptionType;
            }

            public int hashCode() {
                int hashCode = ((((((((((Float.hashCode(this.barrier) * 31) + this.certificateType.hashCode()) * 31) + Long.hashCode(this.issuanceDate)) * 31) + Long.hashCode(this.maturityDate)) * 31) + this.outcome.hashCode()) * 31) + this.payoutFrequency.hashCode()) * 31;
                Float f = this.protection;
                int hashCode2 = (((hashCode + (f == null ? 0 : f.hashCode())) * 31) + Integer.hashCode(this.riskLevel)) * 31;
                String str = this.underlyingDescription;
                int hashCode3 = (((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.productBrochureAndTargetMarketUrl.hashCode()) * 31) + this.keyInvestorInformationDocumentUrl.hashCode()) * 31;
                Float f2 = this.annualEquivalentCost;
                int hashCode4 = (hashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
                Long l = this.reserveByDate;
                int hashCode5 = (hashCode4 + (l == null ? 0 : l.hashCode())) * 31;
                Float f3 = this.participationLevel;
                int hashCode6 = (hashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
                Float f4 = this.interestTrigger;
                int hashCode7 = (hashCode6 + (f4 == null ? 0 : f4.hashCode())) * 31;
                Boolean bool = this.memoryFeature;
                int hashCode8 = (hashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
                Float f5 = this.autoCall;
                int hashCode9 = (hashCode8 + (f5 == null ? 0 : f5.hashCode())) * 31;
                CertificateBarrierType certificateBarrierType = this.barrierType;
                return ((hashCode9 + (certificateBarrierType != null ? certificateBarrierType.hashCode() : 0)) * 31) + this.redemptionType.hashCode();
            }

            public String toString() {
                return "Certificate(barrier=" + this.barrier + ", certificateType=" + this.certificateType + ", issuanceDate=" + this.issuanceDate + ", maturityDate=" + this.maturityDate + ", outcome=" + this.outcome + ", payoutFrequency=" + this.payoutFrequency + ", protection=" + this.protection + ", riskLevel=" + this.riskLevel + ", underlyingDescription=" + this.underlyingDescription + ", productBrochureAndTargetMarketUrl=" + this.productBrochureAndTargetMarketUrl + ", keyInvestorInformationDocumentUrl=" + this.keyInvestorInformationDocumentUrl + ", annualEquivalentCost=" + this.annualEquivalentCost + ", reserveByDate=" + this.reserveByDate + ", participationLevel=" + this.participationLevel + ", interestTrigger=" + this.interestTrigger + ", memoryFeature=" + this.memoryFeature + ", autoCall=" + this.autoCall + ", barrierType=" + this.barrierType + ", redemptionType=" + this.redemptionType + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeFloat(this.barrier);
                dest.writeString(this.certificateType.name());
                dest.writeLong(this.issuanceDate);
                dest.writeLong(this.maturityDate);
                this.outcome.writeToParcel(dest, flags);
                dest.writeString(this.payoutFrequency.name());
                Float f = this.protection;
                if (f == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f.floatValue());
                }
                dest.writeInt(this.riskLevel);
                dest.writeString(this.underlyingDescription);
                dest.writeString(this.productBrochureAndTargetMarketUrl);
                dest.writeString(this.keyInvestorInformationDocumentUrl);
                Float f2 = this.annualEquivalentCost;
                if (f2 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f2.floatValue());
                }
                Long l = this.reserveByDate;
                if (l == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeLong(l.longValue());
                }
                Float f3 = this.participationLevel;
                if (f3 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f3.floatValue());
                }
                Float f4 = this.interestTrigger;
                if (f4 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f4.floatValue());
                }
                Boolean bool = this.memoryFeature;
                if (bool == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeInt(bool.booleanValue() ? 1 : 0);
                }
                Float f5 = this.autoCall;
                if (f5 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f5.floatValue());
                }
                CertificateBarrierType certificateBarrierType = this.barrierType;
                if (certificateBarrierType == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeString(certificateBarrierType.name());
                }
                dest.writeString(this.redemptionType.name());
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asBondDetail(Function1<? super Bond, ? extends T> function1) {
                return (T) super.asBondDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asCertificateDetail(Function1<? super Certificate, ? extends T> function1) {
                return (T) super.asCertificateDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asEtpDetail(Function1<? super Etp, ? extends T> function1) {
                return (T) super.asEtpDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asMutualFundsDetail(Function1<? super MutualFunds, ? extends T> function1) {
                return (T) super.asMutualFundsDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asStockDetail(Function1<? super Stock, ? extends T> function1) {
                return (T) super.asStockDetail(function1);
            }

            public Certificate(float f, InstrumentProductType certificateType, long j, long j2, CertificateOutcome outcome, DateFrequency payoutFrequency, Float f2, int i, String str, String productBrochureAndTargetMarketUrl, String keyInvestorInformationDocumentUrl, Float f3, Long l, Float f4, Float f5, Boolean bool, Float f6, CertificateBarrierType certificateBarrierType, RedemptionType redemptionType) {
                Intrinsics.checkNotNullParameter(certificateType, "certificateType");
                Intrinsics.checkNotNullParameter(outcome, "outcome");
                Intrinsics.checkNotNullParameter(payoutFrequency, "payoutFrequency");
                Intrinsics.checkNotNullParameter(productBrochureAndTargetMarketUrl, "productBrochureAndTargetMarketUrl");
                Intrinsics.checkNotNullParameter(keyInvestorInformationDocumentUrl, "keyInvestorInformationDocumentUrl");
                Intrinsics.checkNotNullParameter(redemptionType, "redemptionType");
                this.barrier = f;
                this.certificateType = certificateType;
                this.issuanceDate = j;
                this.maturityDate = j2;
                this.outcome = outcome;
                this.payoutFrequency = payoutFrequency;
                this.protection = f2;
                this.riskLevel = i;
                this.underlyingDescription = str;
                this.productBrochureAndTargetMarketUrl = productBrochureAndTargetMarketUrl;
                this.keyInvestorInformationDocumentUrl = keyInvestorInformationDocumentUrl;
                this.annualEquivalentCost = f3;
                this.reserveByDate = l;
                this.participationLevel = f4;
                this.interestTrigger = f5;
                this.memoryFeature = bool;
                this.autoCall = f6;
                this.barrierType = certificateBarrierType;
                this.redemptionType = redemptionType;
            }

            public final float getBarrier() {
                return this.barrier;
            }

            public final InstrumentProductType getCertificateType() {
                return this.certificateType;
            }

            public final long getIssuanceDate() {
                return this.issuanceDate;
            }

            public final long getMaturityDate() {
                return this.maturityDate;
            }

            public final CertificateOutcome getOutcome() {
                return this.outcome;
            }

            public final DateFrequency getPayoutFrequency() {
                return this.payoutFrequency;
            }

            public final Float getProtection() {
                return this.protection;
            }

            public final int getRiskLevel() {
                return this.riskLevel;
            }

            public final String getUnderlyingDescription() {
                return this.underlyingDescription;
            }

            public final String getProductBrochureAndTargetMarketUrl() {
                return this.productBrochureAndTargetMarketUrl;
            }

            public final String getKeyInvestorInformationDocumentUrl() {
                return this.keyInvestorInformationDocumentUrl;
            }

            public final Float getAnnualEquivalentCost() {
                return this.annualEquivalentCost;
            }

            public final Long getReserveByDate() {
                return this.reserveByDate;
            }

            public final Float getParticipationLevel() {
                return this.participationLevel;
            }

            public final Float getInterestTrigger() {
                return this.interestTrigger;
            }

            public final Boolean getMemoryFeature() {
                return this.memoryFeature;
            }

            public final Float getAutoCall() {
                return this.autoCall;
            }

            public final CertificateBarrierType getBarrierType() {
                return this.barrierType;
            }

            public final RedemptionType getRedemptionType() {
                return this.redemptionType;
            }

            public final int getTimeHorizonInYears() {
                return (int) ((this.maturityDate - this.issuanceDate) / 31390000000L);
            }
        }

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002yzBÝ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u000e\u0010\u001a\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u0006\u0010\u001b\u001a\u00020\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u001d\u001a\u00020\t\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\b\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\r\u0010W\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\r\u0010X\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\t\u0010Z\u001a\u00020\u000bHÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\t\u0010\\\u001a\u00020\u000eHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010`\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010.J\t\u0010a\u001a\u00020\u0015HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0016\u0010d\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003¢\u0006\u0002\u0010AJ\t\u0010e\u001a\u00020\tHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010g\u001a\u00020\tHÆ\u0003J\t\u0010h\u001a\u00020\u001fHÆ\u0003J\t\u0010i\u001a\u00020!HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010#HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010%HÆ\u0003J\u0090\u0002\u0010l\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\f\b\u0002\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\b\b\u0002\u0010\u001b\u001a\u00020\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%HÆ\u0001¢\u0006\u0002\u0010mJ\u0006\u0010n\u001a\u00020\u000eJ\u0013\u0010o\u001a\u00020R2\b\u0010p\u001a\u0004\u0018\u00010qHÖ\u0003J\t\u0010r\u001a\u00020\u000eHÖ\u0001J\t\u0010s\u001a\u00020\u0010HÖ\u0001J\u0016\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0015\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b2\u0010.R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b8\u0010.R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010/\u001a\u0004\b9\u0010.R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001b\u0010\u001a\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u0011\u0010\u001b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bE\u00106R\u0011\u0010\u001d\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bF\u0010DR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0011\u0010O\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bP\u00104R\u0011\u0010Q\u001a\u00020R8F¢\u0006\u0006\u001a\u0004\bQ\u0010SR\u0013\u0010T\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bU\u0010A¨\u0006{"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "productType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "issuanceDate", "", "Lcom/moneyfarm/domain/entities/DateTime;", "maturityDate", "outcomeInterestRate", "", "payoutFrequency", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "protection", "riskLevel", "", "productBrochureAndTargetMarketUrl", "", "keyInvestorInformationDocumentUrl", "annualEquivalentCost", "structuringCost", "couponType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CouponType;", "accruedInterest", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$AccruedInterest;", "interestType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "reserveByDate", "issuePrice", "issuerCountry", "redemptionPrice", "nominalAmount", "", "dayCountConvention", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;", "redemptionType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;", "yield", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$Yield;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;JJLjava/lang/Float;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;Ljava/lang/Float;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CouponType;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$AccruedInterest;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;Ljava/lang/Long;FLjava/lang/String;FDLcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$Yield;)V", "getProductType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "getIssuanceDate", "()J", "getMaturityDate", "getOutcomeInterestRate", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPayoutFrequency", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "getProtection", "getRiskLevel", "()I", "getProductBrochureAndTargetMarketUrl", "()Ljava/lang/String;", "getKeyInvestorInformationDocumentUrl", "getAnnualEquivalentCost", "getStructuringCost", "getCouponType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CouponType;", "getAccruedInterest", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$AccruedInterest;", "getInterestType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "getReserveByDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIssuePrice", "()F", "getIssuerCountry", "getRedemptionPrice", "getNominalAmount", "()D", "getDayCountConvention", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;", "getRedemptionType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;", "getYield", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$Yield;", "timeHorizonInYears", "getTimeHorizonInYears", "isPurchasable", "", "()Z", "daysUntilReserveDate", "getDaysUntilReserveDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;JJLjava/lang/Float;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;Ljava/lang/Float;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CouponType;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$AccruedInterest;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;Ljava/lang/Long;FLjava/lang/String;FDLcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$Yield;)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond;", "describeContents", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AccruedInterest", "Yield", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Bond implements Detail {
            public static final Parcelable.Creator<Bond> CREATOR = new Creator();
            private final AccruedInterest accruedInterest;
            private final Float annualEquivalentCost;
            private final CouponType couponType;
            private final BondDayCountConvention dayCountConvention;
            private final InterestType interestType;
            private final long issuanceDate;
            private final float issuePrice;
            private final String issuerCountry;
            private final String keyInvestorInformationDocumentUrl;
            private final long maturityDate;
            private final double nominalAmount;
            private final Float outcomeInterestRate;
            private final DateFrequency payoutFrequency;
            private final String productBrochureAndTargetMarketUrl;
            private final InstrumentProductType productType;
            private final Float protection;
            private final float redemptionPrice;
            private final RedemptionType redemptionType;
            private final Long reserveByDate;
            private final int riskLevel;
            private final Float structuringCost;
            private final Yield yield;

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Bond> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Bond createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Bond(InstrumentProductType.valueOf(parcel.readString()), parcel.readLong(), parcel.readLong(), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), DateFrequency.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), CouponType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : AccruedInterest.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : InterestType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readFloat(), parcel.readString(), parcel.readFloat(), parcel.readDouble(), BondDayCountConvention.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : RedemptionType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Yield.CREATOR.createFromParcel(parcel));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Bond[] newArray(int i) {
                    return new Bond[i];
                }
            }

            public static /* synthetic */ Bond copy$default(Bond bond, InstrumentProductType instrumentProductType, long j, long j2, Float f, DateFrequency dateFrequency, Float f2, int i, String str, String str2, Float f3, Float f4, CouponType couponType, AccruedInterest accruedInterest, InterestType interestType, Long l, float f5, String str3, float f6, double d, BondDayCountConvention bondDayCountConvention, RedemptionType redemptionType, Yield yield, int i2, Object obj) {
                Yield yield2;
                BondDayCountConvention bondDayCountConvention2;
                InstrumentProductType instrumentProductType2 = (i2 & 1) != 0 ? bond.productType : instrumentProductType;
                long j3 = (i2 & 2) != 0 ? bond.issuanceDate : j;
                long j4 = (i2 & 4) != 0 ? bond.maturityDate : j2;
                Float f7 = (i2 & 8) != 0 ? bond.outcomeInterestRate : f;
                DateFrequency dateFrequency2 = (i2 & 16) != 0 ? bond.payoutFrequency : dateFrequency;
                Float f8 = (i2 & 32) != 0 ? bond.protection : f2;
                int i3 = (i2 & 64) != 0 ? bond.riskLevel : i;
                String str4 = (i2 & 128) != 0 ? bond.productBrochureAndTargetMarketUrl : str;
                String str5 = (i2 & 256) != 0 ? bond.keyInvestorInformationDocumentUrl : str2;
                Float f9 = (i2 & 512) != 0 ? bond.annualEquivalentCost : f3;
                Float f10 = (i2 & 1024) != 0 ? bond.structuringCost : f4;
                CouponType couponType2 = (i2 & 2048) != 0 ? bond.couponType : couponType;
                InstrumentProductType instrumentProductType3 = instrumentProductType2;
                AccruedInterest accruedInterest2 = (i2 & 4096) != 0 ? bond.accruedInterest : accruedInterest;
                InterestType interestType2 = (i2 & 8192) != 0 ? bond.interestType : interestType;
                Long l2 = (i2 & 16384) != 0 ? bond.reserveByDate : l;
                float f11 = (i2 & 32768) != 0 ? bond.issuePrice : f5;
                String str6 = (i2 & 65536) != 0 ? bond.issuerCountry : str3;
                float f12 = (i2 & 131072) != 0 ? bond.redemptionPrice : f6;
                Long l3 = l2;
                double d2 = (i2 & 262144) != 0 ? bond.nominalAmount : d;
                BondDayCountConvention bondDayCountConvention3 = (i2 & 524288) != 0 ? bond.dayCountConvention : bondDayCountConvention;
                RedemptionType redemptionType2 = (i2 & 1048576) != 0 ? bond.redemptionType : redemptionType;
                if ((i2 & 2097152) != 0) {
                    bondDayCountConvention2 = bondDayCountConvention3;
                    yield2 = bond.yield;
                } else {
                    yield2 = yield;
                    bondDayCountConvention2 = bondDayCountConvention3;
                }
                return bond.copy(instrumentProductType3, j3, j4, f7, dateFrequency2, f8, i3, str4, str5, f9, f10, couponType2, accruedInterest2, interestType2, l3, f11, str6, f12, d2, bondDayCountConvention2, redemptionType2, yield2);
            }

            /* renamed from: component1, reason: from getter */
            public final InstrumentProductType getProductType() {
                return this.productType;
            }

            /* renamed from: component10, reason: from getter */
            public final Float getAnnualEquivalentCost() {
                return this.annualEquivalentCost;
            }

            /* renamed from: component11, reason: from getter */
            public final Float getStructuringCost() {
                return this.structuringCost;
            }

            /* renamed from: component12, reason: from getter */
            public final CouponType getCouponType() {
                return this.couponType;
            }

            /* renamed from: component13, reason: from getter */
            public final AccruedInterest getAccruedInterest() {
                return this.accruedInterest;
            }

            /* renamed from: component14, reason: from getter */
            public final InterestType getInterestType() {
                return this.interestType;
            }

            /* renamed from: component15, reason: from getter */
            public final Long getReserveByDate() {
                return this.reserveByDate;
            }

            /* renamed from: component16, reason: from getter */
            public final float getIssuePrice() {
                return this.issuePrice;
            }

            /* renamed from: component17, reason: from getter */
            public final String getIssuerCountry() {
                return this.issuerCountry;
            }

            /* renamed from: component18, reason: from getter */
            public final float getRedemptionPrice() {
                return this.redemptionPrice;
            }

            /* renamed from: component19, reason: from getter */
            public final double getNominalAmount() {
                return this.nominalAmount;
            }

            /* renamed from: component2, reason: from getter */
            public final long getIssuanceDate() {
                return this.issuanceDate;
            }

            /* renamed from: component20, reason: from getter */
            public final BondDayCountConvention getDayCountConvention() {
                return this.dayCountConvention;
            }

            /* renamed from: component21, reason: from getter */
            public final RedemptionType getRedemptionType() {
                return this.redemptionType;
            }

            /* renamed from: component22, reason: from getter */
            public final Yield getYield() {
                return this.yield;
            }

            /* renamed from: component3, reason: from getter */
            public final long getMaturityDate() {
                return this.maturityDate;
            }

            /* renamed from: component4, reason: from getter */
            public final Float getOutcomeInterestRate() {
                return this.outcomeInterestRate;
            }

            /* renamed from: component5, reason: from getter */
            public final DateFrequency getPayoutFrequency() {
                return this.payoutFrequency;
            }

            /* renamed from: component6, reason: from getter */
            public final Float getProtection() {
                return this.protection;
            }

            /* renamed from: component7, reason: from getter */
            public final int getRiskLevel() {
                return this.riskLevel;
            }

            /* renamed from: component8, reason: from getter */
            public final String getProductBrochureAndTargetMarketUrl() {
                return this.productBrochureAndTargetMarketUrl;
            }

            /* renamed from: component9, reason: from getter */
            public final String getKeyInvestorInformationDocumentUrl() {
                return this.keyInvestorInformationDocumentUrl;
            }

            public final Bond copy(InstrumentProductType productType, long issuanceDate, long maturityDate, Float outcomeInterestRate, DateFrequency payoutFrequency, Float protection, int riskLevel, String productBrochureAndTargetMarketUrl, String keyInvestorInformationDocumentUrl, Float annualEquivalentCost, Float structuringCost, CouponType couponType, AccruedInterest accruedInterest, InterestType interestType, Long reserveByDate, float issuePrice, String issuerCountry, float redemptionPrice, double nominalAmount, BondDayCountConvention dayCountConvention, RedemptionType redemptionType, Yield yield) {
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(payoutFrequency, "payoutFrequency");
                Intrinsics.checkNotNullParameter(couponType, "couponType");
                Intrinsics.checkNotNullParameter(dayCountConvention, "dayCountConvention");
                return new Bond(productType, issuanceDate, maturityDate, outcomeInterestRate, payoutFrequency, protection, riskLevel, productBrochureAndTargetMarketUrl, keyInvestorInformationDocumentUrl, annualEquivalentCost, structuringCost, couponType, accruedInterest, interestType, reserveByDate, issuePrice, issuerCountry, redemptionPrice, nominalAmount, dayCountConvention, redemptionType, yield);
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
                return this.productType == bond.productType && this.issuanceDate == bond.issuanceDate && this.maturityDate == bond.maturityDate && Intrinsics.areEqual((Object) this.outcomeInterestRate, (Object) bond.outcomeInterestRate) && this.payoutFrequency == bond.payoutFrequency && Intrinsics.areEqual((Object) this.protection, (Object) bond.protection) && this.riskLevel == bond.riskLevel && Intrinsics.areEqual(this.productBrochureAndTargetMarketUrl, bond.productBrochureAndTargetMarketUrl) && Intrinsics.areEqual(this.keyInvestorInformationDocumentUrl, bond.keyInvestorInformationDocumentUrl) && Intrinsics.areEqual((Object) this.annualEquivalentCost, (Object) bond.annualEquivalentCost) && Intrinsics.areEqual((Object) this.structuringCost, (Object) bond.structuringCost) && this.couponType == bond.couponType && Intrinsics.areEqual(this.accruedInterest, bond.accruedInterest) && this.interestType == bond.interestType && Intrinsics.areEqual(this.reserveByDate, bond.reserveByDate) && Float.compare(this.issuePrice, bond.issuePrice) == 0 && Intrinsics.areEqual(this.issuerCountry, bond.issuerCountry) && Float.compare(this.redemptionPrice, bond.redemptionPrice) == 0 && Double.compare(this.nominalAmount, bond.nominalAmount) == 0 && this.dayCountConvention == bond.dayCountConvention && this.redemptionType == bond.redemptionType && Intrinsics.areEqual(this.yield, bond.yield);
            }

            public int hashCode() {
                int hashCode = ((((this.productType.hashCode() * 31) + Long.hashCode(this.issuanceDate)) * 31) + Long.hashCode(this.maturityDate)) * 31;
                Float f = this.outcomeInterestRate;
                int hashCode2 = (((hashCode + (f == null ? 0 : f.hashCode())) * 31) + this.payoutFrequency.hashCode()) * 31;
                Float f2 = this.protection;
                int hashCode3 = (((hashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31) + Integer.hashCode(this.riskLevel)) * 31;
                String str = this.productBrochureAndTargetMarketUrl;
                int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.keyInvestorInformationDocumentUrl;
                int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Float f3 = this.annualEquivalentCost;
                int hashCode6 = (hashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
                Float f4 = this.structuringCost;
                int hashCode7 = (((hashCode6 + (f4 == null ? 0 : f4.hashCode())) * 31) + this.couponType.hashCode()) * 31;
                AccruedInterest accruedInterest = this.accruedInterest;
                int hashCode8 = (hashCode7 + (accruedInterest == null ? 0 : accruedInterest.hashCode())) * 31;
                InterestType interestType = this.interestType;
                int hashCode9 = (hashCode8 + (interestType == null ? 0 : interestType.hashCode())) * 31;
                Long l = this.reserveByDate;
                int hashCode10 = (((hashCode9 + (l == null ? 0 : l.hashCode())) * 31) + Float.hashCode(this.issuePrice)) * 31;
                String str3 = this.issuerCountry;
                int hashCode11 = (((((((hashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31) + Float.hashCode(this.redemptionPrice)) * 31) + Double.hashCode(this.nominalAmount)) * 31) + this.dayCountConvention.hashCode()) * 31;
                RedemptionType redemptionType = this.redemptionType;
                int hashCode12 = (hashCode11 + (redemptionType == null ? 0 : redemptionType.hashCode())) * 31;
                Yield yield = this.yield;
                return hashCode12 + (yield != null ? yield.hashCode() : 0);
            }

            public String toString() {
                return "Bond(productType=" + this.productType + ", issuanceDate=" + this.issuanceDate + ", maturityDate=" + this.maturityDate + ", outcomeInterestRate=" + this.outcomeInterestRate + ", payoutFrequency=" + this.payoutFrequency + ", protection=" + this.protection + ", riskLevel=" + this.riskLevel + ", productBrochureAndTargetMarketUrl=" + this.productBrochureAndTargetMarketUrl + ", keyInvestorInformationDocumentUrl=" + this.keyInvestorInformationDocumentUrl + ", annualEquivalentCost=" + this.annualEquivalentCost + ", structuringCost=" + this.structuringCost + ", couponType=" + this.couponType + ", accruedInterest=" + this.accruedInterest + ", interestType=" + this.interestType + ", reserveByDate=" + this.reserveByDate + ", issuePrice=" + this.issuePrice + ", issuerCountry=" + this.issuerCountry + ", redemptionPrice=" + this.redemptionPrice + ", nominalAmount=" + this.nominalAmount + ", dayCountConvention=" + this.dayCountConvention + ", redemptionType=" + this.redemptionType + ", yield=" + this.yield + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.productType.name());
                dest.writeLong(this.issuanceDate);
                dest.writeLong(this.maturityDate);
                Float f = this.outcomeInterestRate;
                if (f == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f.floatValue());
                }
                dest.writeString(this.payoutFrequency.name());
                Float f2 = this.protection;
                if (f2 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f2.floatValue());
                }
                dest.writeInt(this.riskLevel);
                dest.writeString(this.productBrochureAndTargetMarketUrl);
                dest.writeString(this.keyInvestorInformationDocumentUrl);
                Float f3 = this.annualEquivalentCost;
                if (f3 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f3.floatValue());
                }
                Float f4 = this.structuringCost;
                if (f4 == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeFloat(f4.floatValue());
                }
                dest.writeString(this.couponType.name());
                AccruedInterest accruedInterest = this.accruedInterest;
                if (accruedInterest == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    accruedInterest.writeToParcel(dest, flags);
                }
                InterestType interestType = this.interestType;
                if (interestType == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeString(interestType.name());
                }
                Long l = this.reserveByDate;
                if (l == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeLong(l.longValue());
                }
                dest.writeFloat(this.issuePrice);
                dest.writeString(this.issuerCountry);
                dest.writeFloat(this.redemptionPrice);
                dest.writeDouble(this.nominalAmount);
                dest.writeString(this.dayCountConvention.name());
                RedemptionType redemptionType = this.redemptionType;
                if (redemptionType == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeString(redemptionType.name());
                }
                Yield yield = this.yield;
                if (yield == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    yield.writeToParcel(dest, flags);
                }
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asBondDetail(Function1<? super Bond, ? extends T> function1) {
                return (T) super.asBondDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asCertificateDetail(Function1<? super Certificate, ? extends T> function1) {
                return (T) super.asCertificateDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asEtpDetail(Function1<? super Etp, ? extends T> function1) {
                return (T) super.asEtpDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asMutualFundsDetail(Function1<? super MutualFunds, ? extends T> function1) {
                return (T) super.asMutualFundsDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asStockDetail(Function1<? super Stock, ? extends T> function1) {
                return (T) super.asStockDetail(function1);
            }

            public Bond(InstrumentProductType productType, long j, long j2, Float f, DateFrequency payoutFrequency, Float f2, int i, String str, String str2, Float f3, Float f4, CouponType couponType, AccruedInterest accruedInterest, InterestType interestType, Long l, float f5, String str3, float f6, double d, BondDayCountConvention dayCountConvention, RedemptionType redemptionType, Yield yield) {
                Intrinsics.checkNotNullParameter(productType, "productType");
                Intrinsics.checkNotNullParameter(payoutFrequency, "payoutFrequency");
                Intrinsics.checkNotNullParameter(couponType, "couponType");
                Intrinsics.checkNotNullParameter(dayCountConvention, "dayCountConvention");
                this.productType = productType;
                this.issuanceDate = j;
                this.maturityDate = j2;
                this.outcomeInterestRate = f;
                this.payoutFrequency = payoutFrequency;
                this.protection = f2;
                this.riskLevel = i;
                this.productBrochureAndTargetMarketUrl = str;
                this.keyInvestorInformationDocumentUrl = str2;
                this.annualEquivalentCost = f3;
                this.structuringCost = f4;
                this.couponType = couponType;
                this.accruedInterest = accruedInterest;
                this.interestType = interestType;
                this.reserveByDate = l;
                this.issuePrice = f5;
                this.issuerCountry = str3;
                this.redemptionPrice = f6;
                this.nominalAmount = d;
                this.dayCountConvention = dayCountConvention;
                this.redemptionType = redemptionType;
                this.yield = yield;
            }

            public final InstrumentProductType getProductType() {
                return this.productType;
            }

            public final long getIssuanceDate() {
                return this.issuanceDate;
            }

            public final long getMaturityDate() {
                return this.maturityDate;
            }

            public final Float getOutcomeInterestRate() {
                return this.outcomeInterestRate;
            }

            public final DateFrequency getPayoutFrequency() {
                return this.payoutFrequency;
            }

            public final Float getProtection() {
                return this.protection;
            }

            public final int getRiskLevel() {
                return this.riskLevel;
            }

            public final String getProductBrochureAndTargetMarketUrl() {
                return this.productBrochureAndTargetMarketUrl;
            }

            public final String getKeyInvestorInformationDocumentUrl() {
                return this.keyInvestorInformationDocumentUrl;
            }

            public final Float getAnnualEquivalentCost() {
                return this.annualEquivalentCost;
            }

            public final Float getStructuringCost() {
                return this.structuringCost;
            }

            public final CouponType getCouponType() {
                return this.couponType;
            }

            public final AccruedInterest getAccruedInterest() {
                return this.accruedInterest;
            }

            public final InterestType getInterestType() {
                return this.interestType;
            }

            public final Long getReserveByDate() {
                return this.reserveByDate;
            }

            public final float getIssuePrice() {
                return this.issuePrice;
            }

            public final String getIssuerCountry() {
                return this.issuerCountry;
            }

            public final float getRedemptionPrice() {
                return this.redemptionPrice;
            }

            public final double getNominalAmount() {
                return this.nominalAmount;
            }

            public final BondDayCountConvention getDayCountConvention() {
                return this.dayCountConvention;
            }

            public final RedemptionType getRedemptionType() {
                return this.redemptionType;
            }

            public final Yield getYield() {
                return this.yield;
            }

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$AccruedInterest;", "Landroid/os/Parcelable;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(D)V", "getAmount", "()D", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class AccruedInterest implements Parcelable {
                public static final Parcelable.Creator<AccruedInterest> CREATOR = new Creator();
                private final double amount;

                /* compiled from: DetailedInstrumentEntity.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes9.dex */
                public static final class Creator implements Parcelable.Creator<AccruedInterest> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final AccruedInterest createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new AccruedInterest(parcel.readDouble());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final AccruedInterest[] newArray(int i) {
                        return new AccruedInterest[i];
                    }
                }

                public static /* synthetic */ AccruedInterest copy$default(AccruedInterest accruedInterest, double d, int i, Object obj) {
                    if ((i & 1) != 0) {
                        d = accruedInterest.amount;
                    }
                    return accruedInterest.copy(d);
                }

                /* renamed from: component1, reason: from getter */
                public final double getAmount() {
                    return this.amount;
                }

                public final AccruedInterest copy(double amount) {
                    return new AccruedInterest(amount);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof AccruedInterest) && Double.compare(this.amount, ((AccruedInterest) other).amount) == 0;
                }

                public int hashCode() {
                    return Double.hashCode(this.amount);
                }

                public String toString() {
                    return "AccruedInterest(amount=" + this.amount + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeDouble(this.amount);
                }

                public AccruedInterest(double d) {
                    this.amount = d;
                }

                public final double getAmount() {
                    return this.amount;
                }
            }

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Bond$Yield;", "Landroid/os/Parcelable;", "ask", "Ljava/math/BigDecimal;", "bid", "mid", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getAsk", "()Ljava/math/BigDecimal;", "getBid", "getMid", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Yield implements Parcelable {
                public static final Parcelable.Creator<Yield> CREATOR = new Creator();
                private final BigDecimal ask;
                private final BigDecimal bid;
                private final BigDecimal mid;

                /* compiled from: DetailedInstrumentEntity.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes9.dex */
                public static final class Creator implements Parcelable.Creator<Yield> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Yield createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new Yield((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Yield[] newArray(int i) {
                        return new Yield[i];
                    }
                }

                public static /* synthetic */ Yield copy$default(Yield yield, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        bigDecimal = yield.ask;
                    }
                    if ((i & 2) != 0) {
                        bigDecimal2 = yield.bid;
                    }
                    if ((i & 4) != 0) {
                        bigDecimal3 = yield.mid;
                    }
                    return yield.copy(bigDecimal, bigDecimal2, bigDecimal3);
                }

                /* renamed from: component1, reason: from getter */
                public final BigDecimal getAsk() {
                    return this.ask;
                }

                /* renamed from: component2, reason: from getter */
                public final BigDecimal getBid() {
                    return this.bid;
                }

                /* renamed from: component3, reason: from getter */
                public final BigDecimal getMid() {
                    return this.mid;
                }

                public final Yield copy(BigDecimal ask, BigDecimal bid, BigDecimal mid) {
                    return new Yield(ask, bid, mid);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Yield)) {
                        return false;
                    }
                    Yield yield = (Yield) other;
                    return Intrinsics.areEqual(this.ask, yield.ask) && Intrinsics.areEqual(this.bid, yield.bid) && Intrinsics.areEqual(this.mid, yield.mid);
                }

                public int hashCode() {
                    BigDecimal bigDecimal = this.ask;
                    int hashCode = (bigDecimal == null ? 0 : bigDecimal.hashCode()) * 31;
                    BigDecimal bigDecimal2 = this.bid;
                    int hashCode2 = (hashCode + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
                    BigDecimal bigDecimal3 = this.mid;
                    return hashCode2 + (bigDecimal3 != null ? bigDecimal3.hashCode() : 0);
                }

                public String toString() {
                    return "Yield(ask=" + this.ask + ", bid=" + this.bid + ", mid=" + this.mid + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeSerializable(this.ask);
                    dest.writeSerializable(this.bid);
                    dest.writeSerializable(this.mid);
                }

                public Yield(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
                    this.ask = bigDecimal;
                    this.bid = bigDecimal2;
                    this.mid = bigDecimal3;
                }

                public final BigDecimal getAsk() {
                    return this.ask;
                }

                public final BigDecimal getBid() {
                    return this.bid;
                }

                public final BigDecimal getMid() {
                    return this.mid;
                }
            }

            public final int getTimeHorizonInYears() {
                return (int) ((this.maturityDate - this.issuanceDate) / 31390000000L);
            }

            public final boolean isPurchasable() {
                return Duration.m24286compareToLRDsOJo(DurationKt.toDuration(Detail.INSTANCE.today(false), DurationUnit.MILLISECONDS), DurationKt.toDuration(this.issuanceDate, DurationUnit.MILLISECONDS)) < 0;
            }

            public final Long getDaysUntilReserveDate() {
                Long l = this.reserveByDate;
                if (l == null) {
                    return null;
                }
                long longValue = l.longValue();
                long m24315minusLRDsOJo = Duration.m24315minusLRDsOJo(DurationKt.toDuration(longValue, DurationUnit.MILLISECONDS), DurationKt.toDuration(Detail.INSTANCE.today(true), DurationUnit.MILLISECONDS));
                Duration.Companion companion = Duration.INSTANCE;
                return Long.valueOf(Duration.m24295getInWholeDaysimpl(Duration.m24316plusLRDsOJo(m24315minusLRDsOJo, DurationKt.toDuration(1, DurationUnit.DAYS))));
            }
        }

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0006\u0010&\u001a\u00020\fJ\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\fHÖ\u0001J\t\u0010,\u001a\u00020\tHÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00062"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$MutualFunds;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "assetsUnderManagement", "", "fundType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundType;", "incomePreference", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundIncomePreference;", "keyInformationDocument", "", "keyInvestorInformationDocument", "riskLevel", "", "totalExpenseRatio", "", "<init>", "(JLcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundType;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundIncomePreference;Ljava/lang/String;Ljava/lang/String;ID)V", "getAssetsUnderManagement", "()J", "getFundType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundType;", "getIncomePreference", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundIncomePreference;", "getKeyInformationDocument", "()Ljava/lang/String;", "getKeyInvestorInformationDocument", "getRiskLevel", "()I", "getTotalExpenseRatio", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class MutualFunds implements Detail {
            public static final Parcelable.Creator<MutualFunds> CREATOR = new Creator();
            private final long assetsUnderManagement;
            private final MutualFundType fundType;
            private final MutualFundIncomePreference incomePreference;
            private final String keyInformationDocument;
            private final String keyInvestorInformationDocument;
            private final int riskLevel;
            private final double totalExpenseRatio;

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<MutualFunds> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MutualFunds createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new MutualFunds(parcel.readLong(), MutualFundType.valueOf(parcel.readString()), MutualFundIncomePreference.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readDouble());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MutualFunds[] newArray(int i) {
                    return new MutualFunds[i];
                }
            }

            public static /* synthetic */ MutualFunds copy$default(MutualFunds mutualFunds, long j, MutualFundType mutualFundType, MutualFundIncomePreference mutualFundIncomePreference, String str, String str2, int i, double d, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    j = mutualFunds.assetsUnderManagement;
                }
                long j2 = j;
                if ((i2 & 2) != 0) {
                    mutualFundType = mutualFunds.fundType;
                }
                MutualFundType mutualFundType2 = mutualFundType;
                if ((i2 & 4) != 0) {
                    mutualFundIncomePreference = mutualFunds.incomePreference;
                }
                MutualFundIncomePreference mutualFundIncomePreference2 = mutualFundIncomePreference;
                if ((i2 & 8) != 0) {
                    str = mutualFunds.keyInformationDocument;
                }
                return mutualFunds.copy(j2, mutualFundType2, mutualFundIncomePreference2, str, (i2 & 16) != 0 ? mutualFunds.keyInvestorInformationDocument : str2, (i2 & 32) != 0 ? mutualFunds.riskLevel : i, (i2 & 64) != 0 ? mutualFunds.totalExpenseRatio : d);
            }

            /* renamed from: component1, reason: from getter */
            public final long getAssetsUnderManagement() {
                return this.assetsUnderManagement;
            }

            /* renamed from: component2, reason: from getter */
            public final MutualFundType getFundType() {
                return this.fundType;
            }

            /* renamed from: component3, reason: from getter */
            public final MutualFundIncomePreference getIncomePreference() {
                return this.incomePreference;
            }

            /* renamed from: component4, reason: from getter */
            public final String getKeyInformationDocument() {
                return this.keyInformationDocument;
            }

            /* renamed from: component5, reason: from getter */
            public final String getKeyInvestorInformationDocument() {
                return this.keyInvestorInformationDocument;
            }

            /* renamed from: component6, reason: from getter */
            public final int getRiskLevel() {
                return this.riskLevel;
            }

            /* renamed from: component7, reason: from getter */
            public final double getTotalExpenseRatio() {
                return this.totalExpenseRatio;
            }

            public final MutualFunds copy(long assetsUnderManagement, MutualFundType fundType, MutualFundIncomePreference incomePreference, String keyInformationDocument, String keyInvestorInformationDocument, int riskLevel, double totalExpenseRatio) {
                Intrinsics.checkNotNullParameter(fundType, "fundType");
                Intrinsics.checkNotNullParameter(incomePreference, "incomePreference");
                Intrinsics.checkNotNullParameter(keyInformationDocument, "keyInformationDocument");
                Intrinsics.checkNotNullParameter(keyInvestorInformationDocument, "keyInvestorInformationDocument");
                return new MutualFunds(assetsUnderManagement, fundType, incomePreference, keyInformationDocument, keyInvestorInformationDocument, riskLevel, totalExpenseRatio);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MutualFunds)) {
                    return false;
                }
                MutualFunds mutualFunds = (MutualFunds) other;
                return this.assetsUnderManagement == mutualFunds.assetsUnderManagement && this.fundType == mutualFunds.fundType && this.incomePreference == mutualFunds.incomePreference && Intrinsics.areEqual(this.keyInformationDocument, mutualFunds.keyInformationDocument) && Intrinsics.areEqual(this.keyInvestorInformationDocument, mutualFunds.keyInvestorInformationDocument) && this.riskLevel == mutualFunds.riskLevel && Double.compare(this.totalExpenseRatio, mutualFunds.totalExpenseRatio) == 0;
            }

            public int hashCode() {
                return (((((((((((Long.hashCode(this.assetsUnderManagement) * 31) + this.fundType.hashCode()) * 31) + this.incomePreference.hashCode()) * 31) + this.keyInformationDocument.hashCode()) * 31) + this.keyInvestorInformationDocument.hashCode()) * 31) + Integer.hashCode(this.riskLevel)) * 31) + Double.hashCode(this.totalExpenseRatio);
            }

            public String toString() {
                return "MutualFunds(assetsUnderManagement=" + this.assetsUnderManagement + ", fundType=" + this.fundType + ", incomePreference=" + this.incomePreference + ", keyInformationDocument=" + this.keyInformationDocument + ", keyInvestorInformationDocument=" + this.keyInvestorInformationDocument + ", riskLevel=" + this.riskLevel + ", totalExpenseRatio=" + this.totalExpenseRatio + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeLong(this.assetsUnderManagement);
                dest.writeString(this.fundType.name());
                dest.writeString(this.incomePreference.name());
                dest.writeString(this.keyInformationDocument);
                dest.writeString(this.keyInvestorInformationDocument);
                dest.writeInt(this.riskLevel);
                dest.writeDouble(this.totalExpenseRatio);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asBondDetail(Function1<? super Bond, ? extends T> function1) {
                return (T) super.asBondDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asCertificateDetail(Function1<? super Certificate, ? extends T> function1) {
                return (T) super.asCertificateDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asEtpDetail(Function1<? super Etp, ? extends T> function1) {
                return (T) super.asEtpDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asMutualFundsDetail(Function1<? super MutualFunds, ? extends T> function1) {
                return (T) super.asMutualFundsDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asStockDetail(Function1<? super Stock, ? extends T> function1) {
                return (T) super.asStockDetail(function1);
            }

            public MutualFunds(long j, MutualFundType fundType, MutualFundIncomePreference incomePreference, String keyInformationDocument, String keyInvestorInformationDocument, int i, double d) {
                Intrinsics.checkNotNullParameter(fundType, "fundType");
                Intrinsics.checkNotNullParameter(incomePreference, "incomePreference");
                Intrinsics.checkNotNullParameter(keyInformationDocument, "keyInformationDocument");
                Intrinsics.checkNotNullParameter(keyInvestorInformationDocument, "keyInvestorInformationDocument");
                this.assetsUnderManagement = j;
                this.fundType = fundType;
                this.incomePreference = incomePreference;
                this.keyInformationDocument = keyInformationDocument;
                this.keyInvestorInformationDocument = keyInvestorInformationDocument;
                this.riskLevel = i;
                this.totalExpenseRatio = d;
            }

            public final long getAssetsUnderManagement() {
                return this.assetsUnderManagement;
            }

            public final MutualFundType getFundType() {
                return this.fundType;
            }

            public final MutualFundIncomePreference getIncomePreference() {
                return this.incomePreference;
            }

            public final String getKeyInformationDocument() {
                return this.keyInformationDocument;
            }

            public final String getKeyInvestorInformationDocument() {
                return this.keyInvestorInformationDocument;
            }

            public final int getRiskLevel() {
                return this.riskLevel;
            }

            public final double getTotalExpenseRatio() {
                return this.totalExpenseRatio;
            }
        }

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail$Unknown;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "<init>", "()V", "readResolve", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Unknown implements Detail {
            public static final Unknown INSTANCE = new Unknown();
            public static final Parcelable.Creator<Unknown> CREATOR = new Creator();

            /* compiled from: DetailedInstrumentEntity.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<Unknown> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Unknown createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Unknown.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Unknown[] newArray(int i) {
                    return new Unknown[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private Unknown() {
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asBondDetail(Function1<? super Bond, ? extends T> function1) {
                return (T) super.asBondDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asCertificateDetail(Function1<? super Certificate, ? extends T> function1) {
                return (T) super.asCertificateDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asEtpDetail(Function1<? super Etp, ? extends T> function1) {
                return (T) super.asEtpDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asMutualFundsDetail(Function1<? super MutualFunds, ? extends T> function1) {
                return (T) super.asMutualFundsDetail(function1);
            }

            @Override // com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity.Detail
            public <T> T asStockDetail(Function1<? super Stock, ? extends T> function1) {
                return (T) super.asStockDetail(function1);
            }

            private final Object readResolve() {
                return INSTANCE;
            }
        }

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class DefaultImpls {
            @Deprecated
            public static <T> T asStockDetail(Detail detail, Function1<? super Stock, ? extends T> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                return (T) Detail.super.asStockDetail(block);
            }

            @Deprecated
            public static <T> T asEtpDetail(Detail detail, Function1<? super Etp, ? extends T> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                return (T) Detail.super.asEtpDetail(block);
            }

            @Deprecated
            public static <T> T asCertificateDetail(Detail detail, Function1<? super Certificate, ? extends T> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                return (T) Detail.super.asCertificateDetail(block);
            }

            @Deprecated
            public static <T> T asBondDetail(Detail detail, Function1<? super Bond, ? extends T> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                return (T) Detail.super.asBondDetail(block);
            }

            @Deprecated
            public static <T> T asMutualFundsDetail(Detail detail, Function1<? super MutualFunds, ? extends T> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                return (T) Detail.super.asMutualFundsDetail(block);
            }
        }

        default <T> T asStockDetail(Function1<? super Stock, ? extends T> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Stock stock = this instanceof Stock ? (Stock) this : null;
            if (stock != null) {
                return block.invoke(stock);
            }
            return null;
        }

        default <T> T asEtpDetail(Function1<? super Etp, ? extends T> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Etp etp = this instanceof Etp ? (Etp) this : null;
            if (etp != null) {
                return block.invoke(etp);
            }
            return null;
        }

        default <T> T asCertificateDetail(Function1<? super Certificate, ? extends T> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Certificate certificate = this instanceof Certificate ? (Certificate) this : null;
            if (certificate != null) {
                return block.invoke(certificate);
            }
            return null;
        }

        default <T> T asBondDetail(Function1<? super Bond, ? extends T> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Bond bond = this instanceof Bond ? (Bond) this : null;
            if (bond != null) {
                return block.invoke(bond);
            }
            return null;
        }

        default <T> T asMutualFundsDetail(Function1<? super MutualFunds, ? extends T> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            MutualFunds mutualFunds = this instanceof MutualFunds ? (MutualFunds) this : null;
            if (mutualFunds != null) {
                return block.invoke(mutualFunds);
            }
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;", "", "<init>", "(Ljava/lang/String;I)V", "NOTE", "COMMODITY", "FUND", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EtpType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EtpType[] $VALUES;
        public static final EtpType NOTE = new EtpType("NOTE", 0);
        public static final EtpType COMMODITY = new EtpType("COMMODITY", 1);
        public static final EtpType FUND = new EtpType("FUND", 2);

        private static final /* synthetic */ EtpType[] $values() {
            return new EtpType[]{NOTE, COMMODITY, FUND};
        }

        public static EnumEntries<EtpType> getEntries() {
            return $ENTRIES;
        }

        public static EtpType valueOf(String str) {
            return (EtpType) Enum.valueOf(EtpType.class, str);
        }

        public static EtpType[] values() {
            return (EtpType[]) $VALUES.clone();
        }

        private EtpType(String str, int i) {
        }

        static {
            EtpType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "", "<init>", "(Ljava/lang/String;I)V", "INCOME", "GROWTH", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InstrumentProductType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InstrumentProductType[] $VALUES;
        public static final InstrumentProductType INCOME = new InstrumentProductType("INCOME", 0);
        public static final InstrumentProductType GROWTH = new InstrumentProductType("GROWTH", 1);

        private static final /* synthetic */ InstrumentProductType[] $values() {
            return new InstrumentProductType[]{INCOME, GROWTH};
        }

        public static EnumEntries<InstrumentProductType> getEntries() {
            return $ENTRIES;
        }

        public static InstrumentProductType valueOf(String str) {
            return (InstrumentProductType) Enum.valueOf(InstrumentProductType.class, str);
        }

        public static InstrumentProductType[] values() {
            return (InstrumentProductType[]) $VALUES.clone();
        }

        private InstrumentProductType(String str, int i) {
        }

        static {
            InstrumentProductType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;", "", "<init>", "(Ljava/lang/String;I)V", "CONV_30_360", "CONV_30E_360", "CONV_ACT_ACT", "CONV_ACT_360", "CONV_ACT_365", "CONV_1_1", "UNKNOWN", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BondDayCountConvention {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BondDayCountConvention[] $VALUES;
        public static final BondDayCountConvention CONV_30_360 = new BondDayCountConvention("CONV_30_360", 0);
        public static final BondDayCountConvention CONV_30E_360 = new BondDayCountConvention("CONV_30E_360", 1);
        public static final BondDayCountConvention CONV_ACT_ACT = new BondDayCountConvention("CONV_ACT_ACT", 2);
        public static final BondDayCountConvention CONV_ACT_360 = new BondDayCountConvention("CONV_ACT_360", 3);
        public static final BondDayCountConvention CONV_ACT_365 = new BondDayCountConvention("CONV_ACT_365", 4);
        public static final BondDayCountConvention CONV_1_1 = new BondDayCountConvention("CONV_1_1", 5);
        public static final BondDayCountConvention UNKNOWN = new BondDayCountConvention("UNKNOWN", 6);

        private static final /* synthetic */ BondDayCountConvention[] $values() {
            return new BondDayCountConvention[]{CONV_30_360, CONV_30E_360, CONV_ACT_ACT, CONV_ACT_360, CONV_ACT_365, CONV_1_1, UNKNOWN};
        }

        public static EnumEntries<BondDayCountConvention> getEntries() {
            return $ENTRIES;
        }

        public static BondDayCountConvention valueOf(String str) {
            return (BondDayCountConvention) Enum.valueOf(BondDayCountConvention.class, str);
        }

        public static BondDayCountConvention[] values() {
            return (BondDayCountConvention[]) $VALUES.clone();
        }

        private BondDayCountConvention(String str, int i) {
        }

        static {
            BondDayCountConvention[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0018\u001a\u00020\bHÆ\u0003JF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPrice;", "Landroid/os/Parcelable;", SentryThread.JsonKeys.CURRENT, "", "endOfDay", "previousEndOfDay", "opening", "updatedAt", "", "<init>", "(DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getCurrent", "()D", "getEndOfDay", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPreviousEndOfDay", "getOpening", "getUpdatedAt", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentPrice;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class InstrumentPrice implements Parcelable {
        public static final Parcelable.Creator<InstrumentPrice> CREATOR = new Creator();
        private final double current;
        private final Double endOfDay;
        private final Double opening;
        private final Double previousEndOfDay;
        private final String updatedAt;

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<InstrumentPrice> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InstrumentPrice createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new InstrumentPrice(parcel.readDouble(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final InstrumentPrice[] newArray(int i) {
                return new InstrumentPrice[i];
            }
        }

        public static /* synthetic */ InstrumentPrice copy$default(InstrumentPrice instrumentPrice, double d, Double d2, Double d3, Double d4, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                d = instrumentPrice.current;
            }
            double d5 = d;
            if ((i & 2) != 0) {
                d2 = instrumentPrice.endOfDay;
            }
            Double d6 = d2;
            if ((i & 4) != 0) {
                d3 = instrumentPrice.previousEndOfDay;
            }
            Double d7 = d3;
            if ((i & 8) != 0) {
                d4 = instrumentPrice.opening;
            }
            Double d8 = d4;
            if ((i & 16) != 0) {
                str = instrumentPrice.updatedAt;
            }
            return instrumentPrice.copy(d5, d6, d7, d8, str);
        }

        /* renamed from: component1, reason: from getter */
        public final double getCurrent() {
            return this.current;
        }

        /* renamed from: component2, reason: from getter */
        public final Double getEndOfDay() {
            return this.endOfDay;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getPreviousEndOfDay() {
            return this.previousEndOfDay;
        }

        /* renamed from: component4, reason: from getter */
        public final Double getOpening() {
            return this.opening;
        }

        /* renamed from: component5, reason: from getter */
        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final InstrumentPrice copy(double current, Double endOfDay, Double previousEndOfDay, Double opening, String updatedAt) {
            Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
            return new InstrumentPrice(current, endOfDay, previousEndOfDay, opening, updatedAt);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentPrice)) {
                return false;
            }
            InstrumentPrice instrumentPrice = (InstrumentPrice) other;
            return Double.compare(this.current, instrumentPrice.current) == 0 && Intrinsics.areEqual((Object) this.endOfDay, (Object) instrumentPrice.endOfDay) && Intrinsics.areEqual((Object) this.previousEndOfDay, (Object) instrumentPrice.previousEndOfDay) && Intrinsics.areEqual((Object) this.opening, (Object) instrumentPrice.opening) && Intrinsics.areEqual(this.updatedAt, instrumentPrice.updatedAt);
        }

        public int hashCode() {
            int hashCode = Double.hashCode(this.current) * 31;
            Double d = this.endOfDay;
            int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.previousEndOfDay;
            int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
            Double d3 = this.opening;
            return ((hashCode3 + (d3 != null ? d3.hashCode() : 0)) * 31) + this.updatedAt.hashCode();
        }

        public String toString() {
            return "InstrumentPrice(current=" + this.current + ", endOfDay=" + this.endOfDay + ", previousEndOfDay=" + this.previousEndOfDay + ", opening=" + this.opening + ", updatedAt=" + this.updatedAt + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeDouble(this.current);
            Double d = this.endOfDay;
            if (d == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d.doubleValue());
            }
            Double d2 = this.previousEndOfDay;
            if (d2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d2.doubleValue());
            }
            Double d3 = this.opening;
            if (d3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeDouble(d3.doubleValue());
            }
            dest.writeString(this.updatedAt);
        }

        public InstrumentPrice(double d, Double d2, Double d3, Double d4, String updatedAt) {
            Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
            this.current = d;
            this.endOfDay = d2;
            this.previousEndOfDay = d3;
            this.opening = d4;
            this.updatedAt = updatedAt;
        }

        public final double getCurrent() {
            return this.current;
        }

        public final Double getEndOfDay() {
            return this.endOfDay;
        }

        public final Double getOpening() {
            return this.opening;
        }

        public final Double getPreviousEndOfDay() {
            return this.previousEndOfDay;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }
    }

    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateOutcome;", "Landroid/os/Parcelable;", "maxCap", "", "maxInterest", "minInterest", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "getMaxCap", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMaxInterest", "getMinInterest", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateOutcome;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class CertificateOutcome implements Parcelable {
        public static final Parcelable.Creator<CertificateOutcome> CREATOR = new Creator();
        private final Float maxCap;
        private final Float maxInterest;
        private final Float minInterest;

        /* compiled from: DetailedInstrumentEntity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<CertificateOutcome> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CertificateOutcome createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CertificateOutcome(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CertificateOutcome[] newArray(int i) {
                return new CertificateOutcome[i];
            }
        }

        public static /* synthetic */ CertificateOutcome copy$default(CertificateOutcome certificateOutcome, Float f, Float f2, Float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                f = certificateOutcome.maxCap;
            }
            if ((i & 2) != 0) {
                f2 = certificateOutcome.maxInterest;
            }
            if ((i & 4) != 0) {
                f3 = certificateOutcome.minInterest;
            }
            return certificateOutcome.copy(f, f2, f3);
        }

        /* renamed from: component1, reason: from getter */
        public final Float getMaxCap() {
            return this.maxCap;
        }

        /* renamed from: component2, reason: from getter */
        public final Float getMaxInterest() {
            return this.maxInterest;
        }

        /* renamed from: component3, reason: from getter */
        public final Float getMinInterest() {
            return this.minInterest;
        }

        public final CertificateOutcome copy(Float maxCap, Float maxInterest, Float minInterest) {
            return new CertificateOutcome(maxCap, maxInterest, minInterest);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CertificateOutcome)) {
                return false;
            }
            CertificateOutcome certificateOutcome = (CertificateOutcome) other;
            return Intrinsics.areEqual((Object) this.maxCap, (Object) certificateOutcome.maxCap) && Intrinsics.areEqual((Object) this.maxInterest, (Object) certificateOutcome.maxInterest) && Intrinsics.areEqual((Object) this.minInterest, (Object) certificateOutcome.minInterest);
        }

        public int hashCode() {
            Float f = this.maxCap;
            int hashCode = (f == null ? 0 : f.hashCode()) * 31;
            Float f2 = this.maxInterest;
            int hashCode2 = (hashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
            Float f3 = this.minInterest;
            return hashCode2 + (f3 != null ? f3.hashCode() : 0);
        }

        public String toString() {
            return "CertificateOutcome(maxCap=" + this.maxCap + ", maxInterest=" + this.maxInterest + ", minInterest=" + this.minInterest + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Float f = this.maxCap;
            if (f == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeFloat(f.floatValue());
            }
            Float f2 = this.maxInterest;
            if (f2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeFloat(f2.floatValue());
            }
            Float f3 = this.minInterest;
            if (f3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeFloat(f3.floatValue());
            }
        }

        public CertificateOutcome(Float f, Float f2, Float f3) {
            this.maxCap = f;
            this.maxInterest = f2;
            this.minInterest = f3;
        }

        public final Float getMaxCap() {
            return this.maxCap;
        }

        public final Float getMaxInterest() {
            return this.maxInterest;
        }

        public final Float getMinInterest() {
            return this.minInterest;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateBarrierType;", "", "<init>", "(Ljava/lang/String;I)V", "MONTHLY", "QUARTERLY", "SEMIANNUAL", "YEARLY", "MATURITY", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CertificateBarrierType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CertificateBarrierType[] $VALUES;
        public static final CertificateBarrierType MONTHLY = new CertificateBarrierType("MONTHLY", 0);
        public static final CertificateBarrierType QUARTERLY = new CertificateBarrierType("QUARTERLY", 1);
        public static final CertificateBarrierType SEMIANNUAL = new CertificateBarrierType("SEMIANNUAL", 2);
        public static final CertificateBarrierType YEARLY = new CertificateBarrierType("YEARLY", 3);
        public static final CertificateBarrierType MATURITY = new CertificateBarrierType("MATURITY", 4);

        private static final /* synthetic */ CertificateBarrierType[] $values() {
            return new CertificateBarrierType[]{MONTHLY, QUARTERLY, SEMIANNUAL, YEARLY, MATURITY};
        }

        public static EnumEntries<CertificateBarrierType> getEntries() {
            return $ENTRIES;
        }

        public static CertificateBarrierType valueOf(String str) {
            return (CertificateBarrierType) Enum.valueOf(CertificateBarrierType.class, str);
        }

        public static CertificateBarrierType[] values() {
            return (CertificateBarrierType[]) $VALUES.clone();
        }

        private CertificateBarrierType(String str, int i) {
        }

        static {
            CertificateBarrierType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "", "<init>", "(Ljava/lang/String;I)V", "THRICE_ANNUALLY", "BIENNIALLY", "YEARLY", "SEMIANNUAL", "QUARTERLY", "BIMONTHLY", "MONTHLY", "SEMIMONTHLY", "WEEKLY", "DAILY", "UNKNOWN", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DateFrequency {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DateFrequency[] $VALUES;
        public static final DateFrequency THRICE_ANNUALLY = new DateFrequency("THRICE_ANNUALLY", 0);
        public static final DateFrequency BIENNIALLY = new DateFrequency("BIENNIALLY", 1);
        public static final DateFrequency YEARLY = new DateFrequency("YEARLY", 2);
        public static final DateFrequency SEMIANNUAL = new DateFrequency("SEMIANNUAL", 3);
        public static final DateFrequency QUARTERLY = new DateFrequency("QUARTERLY", 4);
        public static final DateFrequency BIMONTHLY = new DateFrequency("BIMONTHLY", 5);
        public static final DateFrequency MONTHLY = new DateFrequency("MONTHLY", 6);
        public static final DateFrequency SEMIMONTHLY = new DateFrequency("SEMIMONTHLY", 7);
        public static final DateFrequency WEEKLY = new DateFrequency("WEEKLY", 8);
        public static final DateFrequency DAILY = new DateFrequency("DAILY", 9);
        public static final DateFrequency UNKNOWN = new DateFrequency("UNKNOWN", 10);

        private static final /* synthetic */ DateFrequency[] $values() {
            return new DateFrequency[]{THRICE_ANNUALLY, BIENNIALLY, YEARLY, SEMIANNUAL, QUARTERLY, BIMONTHLY, MONTHLY, SEMIMONTHLY, WEEKLY, DAILY, UNKNOWN};
        }

        public static EnumEntries<DateFrequency> getEntries() {
            return $ENTRIES;
        }

        public static DateFrequency valueOf(String str) {
            return (DateFrequency) Enum.valueOf(DateFrequency.class, str);
        }

        public static DateFrequency[] values() {
            return (DateFrequency[]) $VALUES.clone();
        }

        private DateFrequency(String str, int i) {
        }

        static {
            DateFrequency[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CBOE", "ETLX", "MOTX", "MTAA", "TREU", "XAMS", "XBRU", "XETR", "XLON", "XMAD", "XMSM", "XMTU", "XOFF", "XPAR", "XNAS", "XNYS", "UNKNOWN", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ExchangeSource implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExchangeSource[] $VALUES;
        private final String key;
        public static final ExchangeSource CBOE = new ExchangeSource("CBOE", 0, "CBOE");
        public static final ExchangeSource ETLX = new ExchangeSource("ETLX", 1, "ETLX");
        public static final ExchangeSource MOTX = new ExchangeSource("MOTX", 2, "MOTX");
        public static final ExchangeSource MTAA = new ExchangeSource("MTAA", 3, "MTAA");
        public static final ExchangeSource TREU = new ExchangeSource("TREU", 4, "TREU");
        public static final ExchangeSource XAMS = new ExchangeSource("XAMS", 5, "XAMS");
        public static final ExchangeSource XBRU = new ExchangeSource("XBRU", 6, "XBRU");
        public static final ExchangeSource XETR = new ExchangeSource("XETR", 7, "XETR");
        public static final ExchangeSource XLON = new ExchangeSource("XLON", 8, "XLON");
        public static final ExchangeSource XMAD = new ExchangeSource("XMAD", 9, "XMAD");
        public static final ExchangeSource XMSM = new ExchangeSource("XMSM", 10, "XMSM");
        public static final ExchangeSource XMTU = new ExchangeSource("XMTU", 11, "XMTU");
        public static final ExchangeSource XOFF = new ExchangeSource("XOFF", 12, "XOFF");
        public static final ExchangeSource XPAR = new ExchangeSource("XPAR", 13, "XPAR");
        public static final ExchangeSource XNAS = new ExchangeSource("XNAS", 14, "XNAS");
        public static final ExchangeSource XNYS = new ExchangeSource("XNYS", 15, "XNYS");
        public static final ExchangeSource UNKNOWN = new ExchangeSource("UNKNOWN", 16, "");

        private static final /* synthetic */ ExchangeSource[] $values() {
            return new ExchangeSource[]{CBOE, ETLX, MOTX, MTAA, TREU, XAMS, XBRU, XETR, XLON, XMAD, XMSM, XMTU, XOFF, XPAR, XNAS, XNYS, UNKNOWN};
        }

        public static EnumEntries<ExchangeSource> getEntries() {
            return $ENTRIES;
        }

        public static ExchangeSource valueOf(String str) {
            return (ExchangeSource) Enum.valueOf(ExchangeSource.class, str);
        }

        public static ExchangeSource[] values() {
            return (ExchangeSource[]) $VALUES.clone();
        }

        private ExchangeSource(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            ExchangeSource[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "OEIC", "UNIT_TRUST", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MutualFundType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MutualFundType[] $VALUES;
        public static final MutualFundType OEIC = new MutualFundType("OEIC", 0, "oeic");
        public static final MutualFundType UNIT_TRUST = new MutualFundType("UNIT_TRUST", 1, "unit-trust");
        private final String key;

        private static final /* synthetic */ MutualFundType[] $values() {
            return new MutualFundType[]{OEIC, UNIT_TRUST};
        }

        public static EnumEntries<MutualFundType> getEntries() {
            return $ENTRIES;
        }

        public static MutualFundType valueOf(String str) {
            return (MutualFundType) Enum.valueOf(MutualFundType.class, str);
        }

        public static MutualFundType[] values() {
            return (MutualFundType[]) $VALUES.clone();
        }

        private MutualFundType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            MutualFundType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$MutualFundIncomePreference;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ACCUMULATION", "INCOME", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MutualFundIncomePreference implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MutualFundIncomePreference[] $VALUES;
        public static final MutualFundIncomePreference ACCUMULATION = new MutualFundIncomePreference("ACCUMULATION", 0, "accumulation");
        public static final MutualFundIncomePreference INCOME = new MutualFundIncomePreference("INCOME", 1, "income");
        private final String key;

        private static final /* synthetic */ MutualFundIncomePreference[] $values() {
            return new MutualFundIncomePreference[]{ACCUMULATION, INCOME};
        }

        public static EnumEntries<MutualFundIncomePreference> getEntries() {
            return $ENTRIES;
        }

        public static MutualFundIncomePreference valueOf(String str) {
            return (MutualFundIncomePreference) Enum.valueOf(MutualFundIncomePreference.class, str);
        }

        public static MutualFundIncomePreference[] values() {
            return (MutualFundIncomePreference[]) $VALUES.clone();
        }

        private MutualFundIncomePreference(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            MutualFundIncomePreference[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CouponType;", "", "<init>", "(Ljava/lang/String;I)V", "ZERO_COUPON", "RECURRING_COUPON", "ONE_OFF_COUPON", "UNKNOWN", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CouponType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CouponType[] $VALUES;
        public static final CouponType ZERO_COUPON = new CouponType("ZERO_COUPON", 0);
        public static final CouponType RECURRING_COUPON = new CouponType("RECURRING_COUPON", 1);
        public static final CouponType ONE_OFF_COUPON = new CouponType("ONE_OFF_COUPON", 2);
        public static final CouponType UNKNOWN = new CouponType("UNKNOWN", 3);

        private static final /* synthetic */ CouponType[] $values() {
            return new CouponType[]{ZERO_COUPON, RECURRING_COUPON, ONE_OFF_COUPON, UNKNOWN};
        }

        public static EnumEntries<CouponType> getEntries() {
            return $ENTRIES;
        }

        public static CouponType valueOf(String str) {
            return (CouponType) Enum.valueOf(CouponType.class, str);
        }

        public static CouponType[] values() {
            return (CouponType[]) $VALUES.clone();
        }

        private CouponType(String str, int i) {
        }

        static {
            CouponType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ShortTermDiscount", "FixedRate", "ZeroCoupon", "FloatingRate", "StepReset", "IndexLinked", "Unknown", "isDynamicRate", "", "()Z", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InterestType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InterestType[] $VALUES;
        private final String key;
        public static final InterestType ShortTermDiscount = new InterestType("ShortTermDiscount", 0, "short-term-discount");
        public static final InterestType FixedRate = new InterestType("FixedRate", 1, "fixed-rate");
        public static final InterestType ZeroCoupon = new InterestType("ZeroCoupon", 2, "zero-coupon");
        public static final InterestType FloatingRate = new InterestType("FloatingRate", 3, "floating-rate");
        public static final InterestType StepReset = new InterestType("StepReset", 4, "step-reset");
        public static final InterestType IndexLinked = new InterestType("IndexLinked", 5, "index-linked");
        public static final InterestType Unknown = new InterestType("Unknown", 6, "unknown");

        private static final /* synthetic */ InterestType[] $values() {
            return new InterestType[]{ShortTermDiscount, FixedRate, ZeroCoupon, FloatingRate, StepReset, IndexLinked, Unknown};
        }

        public static EnumEntries<InterestType> getEntries() {
            return $ENTRIES;
        }

        public static InterestType valueOf(String str) {
            return (InterestType) Enum.valueOf(InterestType.class, str);
        }

        public static InterestType[] values() {
            return (InterestType[]) $VALUES.clone();
        }

        private InterestType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            InterestType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final boolean isDynamicRate() {
            return ArraysKt.contains(new InterestType[]{FloatingRate, StepReset}, this);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;", "", "<init>", "(Ljava/lang/String;I)V", "MATURITY", "EARLY", "PARTIAL", "UNKNOWN", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RedemptionType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RedemptionType[] $VALUES;
        public static final RedemptionType MATURITY = new RedemptionType("MATURITY", 0);
        public static final RedemptionType EARLY = new RedemptionType("EARLY", 1);
        public static final RedemptionType PARTIAL = new RedemptionType("PARTIAL", 2);
        public static final RedemptionType UNKNOWN = new RedemptionType("UNKNOWN", 3);

        private static final /* synthetic */ RedemptionType[] $values() {
            return new RedemptionType[]{MATURITY, EARLY, PARTIAL, UNKNOWN};
        }

        public static EnumEntries<RedemptionType> getEntries() {
            return $ENTRIES;
        }

        public static RedemptionType valueOf(String str) {
            return (RedemptionType) Enum.valueOf(RedemptionType.class, str);
        }

        public static RedemptionType[] values() {
            return (RedemptionType[]) $VALUES.clone();
        }

        static {
            RedemptionType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RedemptionType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrumentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Complexity;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLEX", "SIMPLE", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Complexity {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Complexity[] $VALUES;
        public static final Complexity COMPLEX = new Complexity("COMPLEX", 0);
        public static final Complexity SIMPLE = new Complexity("SIMPLE", 1);

        private static final /* synthetic */ Complexity[] $values() {
            return new Complexity[]{COMPLEX, SIMPLE};
        }

        public static EnumEntries<Complexity> getEntries() {
            return $ENTRIES;
        }

        public static Complexity valueOf(String str) {
            return (Complexity) Enum.valueOf(Complexity.class, str);
        }

        public static Complexity[] values() {
            return (Complexity[]) $VALUES.clone();
        }

        static {
            Complexity[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Complexity(String str, int i) {
        }
    }
}
