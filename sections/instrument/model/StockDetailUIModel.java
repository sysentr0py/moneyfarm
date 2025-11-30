package com.moneyfarm.sections.instrument.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.PerformanceUtilsKt;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StockDetailUIModel.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 {2\u00020\u0001:\u0001{BÛ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u000f\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u000b\u0012\b\u0010!\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b#\u0010$J&\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050H2\u0006\u0010I\u001a\u00020\u00182\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0003J\u0015\u0010K\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u000f¢\u0006\u0002\u0010LJ\t\u0010V\u001a\u00020\u0003HÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u000bHÆ\u0003J\t\u0010]\u001a\u00020\u000bHÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\t\u0010_\u001a\u00020\u000fHÆ\u0003J\t\u0010`\u001a\u00020\u000fHÆ\u0003J\t\u0010a\u001a\u00020\u000fHÆ\u0003J\t\u0010b\u001a\u00020\u000fHÆ\u0003J\t\u0010c\u001a\u00020\u000fHÆ\u0003J\t\u0010d\u001a\u00020\u000fHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010f\u001a\u00020\u0018HÆ\u0003J\t\u0010g\u001a\u00020\u001aHÆ\u0003J\t\u0010h\u001a\u00020\u000fHÆ\u0003J\u000f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010m\u001a\u00020\u000fHÆ\u0003J\u0090\u0002\u0010n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010oJ\u0006\u0010p\u001a\u00020\u0005J\u0013\u0010q\u001a\u00020\u00182\b\u0010r\u001a\u0004\u0018\u00010sHÖ\u0003J\t\u0010t\u001a\u00020\u0005HÖ\u0001J\t\u0010u\u001a\u00020\u0003HÖ\u0001J\u0016\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b7\u00104R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b8\u00104R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b9\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\u001b\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b@\u00104R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u0013\u0010 \u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bD\u00100R\u0013\u0010!\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\bE\u00100R\u0011\u0010\"\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bF\u00104R\u0017\u0010M\u001a\u00020\u0003¢\u0006\u000e\n\u0000\u0012\u0004\bN\u0010O\u001a\u0004\bP\u0010&R\u0017\u0010Q\u001a\u00020\u0003¢\u0006\u000e\n\u0000\u0012\u0004\bR\u0010O\u001a\u0004\bS\u0010&R\u0011\u0010T\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bU\u0010&¨\u0006|"}, d2 = {"Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "Landroid/os/Parcelable;", "id", "", "iconRes", "", "iconUrl", "iconPlaceholderRes", "isin", "nameStock", "quantity", "", "tradableQuantity", "fractionalQuantityPrecision", "latestPrice", "", "performanceNet", "performanceGross", "averagePriceNet", "averagePriceGross", "marketValue", "priceUpdatedAt", "Ljava/util/Date;", "hasHoldings", "", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "minimumInvestment", "tickSize", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentTickSize;", "currency", "accruedInterest", "averageFxRate", "pricePerformance", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;IDDDDDDLjava/util/Date;ZLcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;DLjava/util/List;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;D)V", "getId", "()Ljava/lang/String;", "getIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconUrl", "getIconPlaceholderRes", "()I", "getIsin", "getNameStock", "getQuantity", "()Ljava/lang/Number;", "getTradableQuantity", "getFractionalQuantityPrecision", "getLatestPrice", "()D", "getPerformanceNet", "getPerformanceGross", "getAveragePriceNet", "getAveragePriceGross", "getMarketValue", "getPriceUpdatedAt", "()Ljava/util/Date;", "getHasHoldings", "()Z", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getMinimumInvestment", "getTickSize", "()Ljava/util/List;", "getCurrency", "getAccruedInterest", "getAverageFxRate", "getPricePerformance", "pricePerformanceGrossFormatted", "Lkotlin/Pair;", "hideProfitAmount", "currencyCode", "calculateAccruedInterestAmount", "(D)Ljava/lang/Double;", "tradableQuantityFormatted", "getTradableQuantityFormatted$annotations", "()V", "getTradableQuantityFormatted", "quantityFormatted", "getQuantityFormatted$annotations", "getQuantityFormatted", "latestPriceFormatted", "getLatestPriceFormatted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;IDDDDDDLjava/util/Date;ZLcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;DLjava/util/List;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;D)Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "describeContents", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class StockDetailUIModel implements Parcelable {
    public static final double ACCRUED_INTEREST_MULTIPLIER = 0.01d;
    private final Number accruedInterest;
    private final AssetTypeEntity assetType;
    private final Number averageFxRate;
    private final double averagePriceGross;
    private final double averagePriceNet;
    private final String currency;
    private final int fractionalQuantityPrecision;
    private final boolean hasHoldings;
    private final int iconPlaceholderRes;
    private final Integer iconRes;
    private final String iconUrl;
    private final String id;
    private final String isin;
    private final double latestPrice;
    private final double marketValue;
    private final double minimumInvestment;
    private final String nameStock;
    private final double performanceGross;
    private final double performanceNet;
    private final double pricePerformance;
    private final Date priceUpdatedAt;
    private final Number quantity;
    private final String quantityFormatted;
    private final List<InstrumentTickSize> tickSize;
    private final Number tradableQuantity;
    private final String tradableQuantityFormatted;
    public static final int $stable = 8;
    public static final Parcelable.Creator<StockDetailUIModel> CREATOR = new Creator();

    /* compiled from: StockDetailUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<StockDetailUIModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StockDetailUIModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String readString = parcel.readString();
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString2 = parcel.readString();
            int readInt = parcel.readInt();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            Number number = (Number) parcel.readSerializable();
            Number number2 = (Number) parcel.readSerializable();
            int readInt2 = parcel.readInt();
            double readDouble = parcel.readDouble();
            double readDouble2 = parcel.readDouble();
            double readDouble3 = parcel.readDouble();
            double readDouble4 = parcel.readDouble();
            double readDouble5 = parcel.readDouble();
            double readDouble6 = parcel.readDouble();
            Date date = (Date) parcel.readSerializable();
            boolean z = parcel.readInt() != 0;
            AssetTypeEntity valueOf2 = AssetTypeEntity.valueOf(parcel.readString());
            double readDouble7 = parcel.readDouble();
            boolean z2 = z;
            int readInt3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt3);
            int i = 0;
            while (i != readInt3) {
                arrayList.add(parcel.readSerializable());
                i++;
                readInt3 = readInt3;
            }
            return new StockDetailUIModel(readString, valueOf, readString2, readInt, readString3, readString4, number, number2, readInt2, readDouble, readDouble2, readDouble3, readDouble4, readDouble5, readDouble6, date, z2, valueOf2, readDouble7, arrayList, parcel.readString(), (Number) parcel.readSerializable(), (Number) parcel.readSerializable(), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StockDetailUIModel[] newArray(int i) {
            return new StockDetailUIModel[i];
        }
    }

    public static /* synthetic */ StockDetailUIModel copy$default(StockDetailUIModel stockDetailUIModel, String str, Integer num, String str2, int i, String str3, String str4, Number number, Number number2, int i2, double d, double d2, double d3, double d4, double d5, double d6, Date date, boolean z, AssetTypeEntity assetTypeEntity, double d7, List list, String str5, Number number3, Number number4, double d8, int i3, Object obj) {
        double d9;
        Number number5;
        String str6;
        double d10;
        double d11;
        double d12;
        AssetTypeEntity assetTypeEntity2;
        double d13;
        List list2;
        Number number6;
        Date date2;
        int i4;
        String str7;
        String str8;
        Number number7;
        Number number8;
        int i5;
        double d14;
        double d15;
        boolean z2;
        double d16;
        String str9;
        String str10 = (i3 & 1) != 0 ? stockDetailUIModel.id : str;
        Integer num2 = (i3 & 2) != 0 ? stockDetailUIModel.iconRes : num;
        String str11 = (i3 & 4) != 0 ? stockDetailUIModel.iconUrl : str2;
        int i6 = (i3 & 8) != 0 ? stockDetailUIModel.iconPlaceholderRes : i;
        String str12 = (i3 & 16) != 0 ? stockDetailUIModel.isin : str3;
        String str13 = (i3 & 32) != 0 ? stockDetailUIModel.nameStock : str4;
        Number number9 = (i3 & 64) != 0 ? stockDetailUIModel.quantity : number;
        Number number10 = (i3 & 128) != 0 ? stockDetailUIModel.tradableQuantity : number2;
        int i7 = (i3 & 256) != 0 ? stockDetailUIModel.fractionalQuantityPrecision : i2;
        double d17 = (i3 & 512) != 0 ? stockDetailUIModel.latestPrice : d;
        double d18 = (i3 & 1024) != 0 ? stockDetailUIModel.performanceNet : d2;
        String str14 = str10;
        Integer num3 = num2;
        double d19 = (i3 & 2048) != 0 ? stockDetailUIModel.performanceGross : d3;
        double d20 = (i3 & 4096) != 0 ? stockDetailUIModel.averagePriceNet : d4;
        double d21 = (i3 & 8192) != 0 ? stockDetailUIModel.averagePriceGross : d5;
        double d22 = (i3 & 16384) != 0 ? stockDetailUIModel.marketValue : d6;
        Date date3 = (i3 & 32768) != 0 ? stockDetailUIModel.priceUpdatedAt : date;
        boolean z3 = (i3 & 65536) != 0 ? stockDetailUIModel.hasHoldings : z;
        double d23 = d22;
        AssetTypeEntity assetTypeEntity3 = (i3 & 131072) != 0 ? stockDetailUIModel.assetType : assetTypeEntity;
        double d24 = (i3 & 262144) != 0 ? stockDetailUIModel.minimumInvestment : d7;
        List list3 = (i3 & 524288) != 0 ? stockDetailUIModel.tickSize : list;
        String str15 = (i3 & 1048576) != 0 ? stockDetailUIModel.currency : str5;
        List list4 = list3;
        Number number11 = (i3 & 2097152) != 0 ? stockDetailUIModel.accruedInterest : number3;
        Number number12 = (i3 & 4194304) != 0 ? stockDetailUIModel.averageFxRate : number4;
        if ((i3 & 8388608) != 0) {
            str6 = str15;
            number5 = number12;
            d9 = stockDetailUIModel.pricePerformance;
            d11 = d21;
            d12 = d23;
            assetTypeEntity2 = assetTypeEntity3;
            d13 = d24;
            list2 = list4;
            number6 = number11;
            date2 = date3;
            str8 = str13;
            number7 = number9;
            number8 = number10;
            i5 = i7;
            d14 = d17;
            d15 = d18;
            z2 = z3;
            d16 = d19;
            d10 = d20;
            str9 = str11;
            i4 = i6;
            str7 = str12;
        } else {
            d9 = d8;
            number5 = number12;
            str6 = str15;
            d10 = d20;
            d11 = d21;
            d12 = d23;
            assetTypeEntity2 = assetTypeEntity3;
            d13 = d24;
            list2 = list4;
            number6 = number11;
            date2 = date3;
            i4 = i6;
            str7 = str12;
            str8 = str13;
            number7 = number9;
            number8 = number10;
            i5 = i7;
            d14 = d17;
            d15 = d18;
            z2 = z3;
            d16 = d19;
            str9 = str11;
        }
        return stockDetailUIModel.copy(str14, num3, str9, i4, str7, str8, number7, number8, i5, d14, d15, d16, d10, d11, d12, date2, z2, assetTypeEntity2, d13, list2, str6, number6, number5, d9);
    }

    public static /* synthetic */ void getQuantityFormatted$annotations() {
    }

    public static /* synthetic */ void getTradableQuantityFormatted$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final double getLatestPrice() {
        return this.latestPrice;
    }

    /* renamed from: component11, reason: from getter */
    public final double getPerformanceNet() {
        return this.performanceNet;
    }

    /* renamed from: component12, reason: from getter */
    public final double getPerformanceGross() {
        return this.performanceGross;
    }

    /* renamed from: component13, reason: from getter */
    public final double getAveragePriceNet() {
        return this.averagePriceNet;
    }

    /* renamed from: component14, reason: from getter */
    public final double getAveragePriceGross() {
        return this.averagePriceGross;
    }

    /* renamed from: component15, reason: from getter */
    public final double getMarketValue() {
        return this.marketValue;
    }

    /* renamed from: component16, reason: from getter */
    public final Date getPriceUpdatedAt() {
        return this.priceUpdatedAt;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getHasHoldings() {
        return this.hasHoldings;
    }

    /* renamed from: component18, reason: from getter */
    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    /* renamed from: component19, reason: from getter */
    public final double getMinimumInvestment() {
        return this.minimumInvestment;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getIconRes() {
        return this.iconRes;
    }

    public final List<InstrumentTickSize> component20() {
        return this.tickSize;
    }

    /* renamed from: component21, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component22, reason: from getter */
    public final Number getAccruedInterest() {
        return this.accruedInterest;
    }

    /* renamed from: component23, reason: from getter */
    public final Number getAverageFxRate() {
        return this.averageFxRate;
    }

    /* renamed from: component24, reason: from getter */
    public final double getPricePerformance() {
        return this.pricePerformance;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    /* renamed from: component5, reason: from getter */
    public final String getIsin() {
        return this.isin;
    }

    /* renamed from: component6, reason: from getter */
    public final String getNameStock() {
        return this.nameStock;
    }

    /* renamed from: component7, reason: from getter */
    public final Number getQuantity() {
        return this.quantity;
    }

    /* renamed from: component8, reason: from getter */
    public final Number getTradableQuantity() {
        return this.tradableQuantity;
    }

    /* renamed from: component9, reason: from getter */
    public final int getFractionalQuantityPrecision() {
        return this.fractionalQuantityPrecision;
    }

    public final StockDetailUIModel copy(String id, Integer iconRes, String iconUrl, int iconPlaceholderRes, String isin, String nameStock, Number quantity, Number tradableQuantity, int fractionalQuantityPrecision, double latestPrice, double performanceNet, double performanceGross, double averagePriceNet, double averagePriceGross, double marketValue, Date priceUpdatedAt, boolean hasHoldings, AssetTypeEntity assetType, double minimumInvestment, List<InstrumentTickSize> tickSize, String currency, Number accruedInterest, Number averageFxRate, double pricePerformance) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(nameStock, "nameStock");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(tradableQuantity, "tradableQuantity");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(tickSize, "tickSize");
        return new StockDetailUIModel(id, iconRes, iconUrl, iconPlaceholderRes, isin, nameStock, quantity, tradableQuantity, fractionalQuantityPrecision, latestPrice, performanceNet, performanceGross, averagePriceNet, averagePriceGross, marketValue, priceUpdatedAt, hasHoldings, assetType, minimumInvestment, tickSize, currency, accruedInterest, averageFxRate, pricePerformance);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockDetailUIModel)) {
            return false;
        }
        StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) other;
        return Intrinsics.areEqual(this.id, stockDetailUIModel.id) && Intrinsics.areEqual(this.iconRes, stockDetailUIModel.iconRes) && Intrinsics.areEqual(this.iconUrl, stockDetailUIModel.iconUrl) && this.iconPlaceholderRes == stockDetailUIModel.iconPlaceholderRes && Intrinsics.areEqual(this.isin, stockDetailUIModel.isin) && Intrinsics.areEqual(this.nameStock, stockDetailUIModel.nameStock) && Intrinsics.areEqual(this.quantity, stockDetailUIModel.quantity) && Intrinsics.areEqual(this.tradableQuantity, stockDetailUIModel.tradableQuantity) && this.fractionalQuantityPrecision == stockDetailUIModel.fractionalQuantityPrecision && Double.compare(this.latestPrice, stockDetailUIModel.latestPrice) == 0 && Double.compare(this.performanceNet, stockDetailUIModel.performanceNet) == 0 && Double.compare(this.performanceGross, stockDetailUIModel.performanceGross) == 0 && Double.compare(this.averagePriceNet, stockDetailUIModel.averagePriceNet) == 0 && Double.compare(this.averagePriceGross, stockDetailUIModel.averagePriceGross) == 0 && Double.compare(this.marketValue, stockDetailUIModel.marketValue) == 0 && Intrinsics.areEqual(this.priceUpdatedAt, stockDetailUIModel.priceUpdatedAt) && this.hasHoldings == stockDetailUIModel.hasHoldings && this.assetType == stockDetailUIModel.assetType && Double.compare(this.minimumInvestment, stockDetailUIModel.minimumInvestment) == 0 && Intrinsics.areEqual(this.tickSize, stockDetailUIModel.tickSize) && Intrinsics.areEqual(this.currency, stockDetailUIModel.currency) && Intrinsics.areEqual(this.accruedInterest, stockDetailUIModel.accruedInterest) && Intrinsics.areEqual(this.averageFxRate, stockDetailUIModel.averageFxRate) && Double.compare(this.pricePerformance, stockDetailUIModel.pricePerformance) == 0;
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        Integer num = this.iconRes;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.iconUrl;
        int hashCode3 = (((((((((((((((((((((((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.iconPlaceholderRes)) * 31) + this.isin.hashCode()) * 31) + this.nameStock.hashCode()) * 31) + this.quantity.hashCode()) * 31) + this.tradableQuantity.hashCode()) * 31) + Integer.hashCode(this.fractionalQuantityPrecision)) * 31) + Double.hashCode(this.latestPrice)) * 31) + Double.hashCode(this.performanceNet)) * 31) + Double.hashCode(this.performanceGross)) * 31) + Double.hashCode(this.averagePriceNet)) * 31) + Double.hashCode(this.averagePriceGross)) * 31) + Double.hashCode(this.marketValue)) * 31;
        Date date = this.priceUpdatedAt;
        int hashCode4 = (((((((((hashCode3 + (date == null ? 0 : date.hashCode())) * 31) + Boolean.hashCode(this.hasHoldings)) * 31) + this.assetType.hashCode()) * 31) + Double.hashCode(this.minimumInvestment)) * 31) + this.tickSize.hashCode()) * 31;
        String str2 = this.currency;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Number number = this.accruedInterest;
        int hashCode6 = (hashCode5 + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.averageFxRate;
        return ((hashCode6 + (number2 != null ? number2.hashCode() : 0)) * 31) + Double.hashCode(this.pricePerformance);
    }

    public String toString() {
        return "StockDetailUIModel(id=" + this.id + ", iconRes=" + this.iconRes + ", iconUrl=" + this.iconUrl + ", iconPlaceholderRes=" + this.iconPlaceholderRes + ", isin=" + this.isin + ", nameStock=" + this.nameStock + ", quantity=" + this.quantity + ", tradableQuantity=" + this.tradableQuantity + ", fractionalQuantityPrecision=" + this.fractionalQuantityPrecision + ", latestPrice=" + this.latestPrice + ", performanceNet=" + this.performanceNet + ", performanceGross=" + this.performanceGross + ", averagePriceNet=" + this.averagePriceNet + ", averagePriceGross=" + this.averagePriceGross + ", marketValue=" + this.marketValue + ", priceUpdatedAt=" + this.priceUpdatedAt + ", hasHoldings=" + this.hasHoldings + ", assetType=" + this.assetType + ", minimumInvestment=" + this.minimumInvestment + ", tickSize=" + this.tickSize + ", currency=" + this.currency + ", accruedInterest=" + this.accruedInterest + ", averageFxRate=" + this.averageFxRate + ", pricePerformance=" + this.pricePerformance + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int intValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        Integer num = this.iconRes;
        if (num == null) {
            intValue = 0;
        } else {
            dest.writeInt(1);
            intValue = num.intValue();
        }
        dest.writeInt(intValue);
        dest.writeString(this.iconUrl);
        dest.writeInt(this.iconPlaceholderRes);
        dest.writeString(this.isin);
        dest.writeString(this.nameStock);
        dest.writeSerializable(this.quantity);
        dest.writeSerializable(this.tradableQuantity);
        dest.writeInt(this.fractionalQuantityPrecision);
        dest.writeDouble(this.latestPrice);
        dest.writeDouble(this.performanceNet);
        dest.writeDouble(this.performanceGross);
        dest.writeDouble(this.averagePriceNet);
        dest.writeDouble(this.averagePriceGross);
        dest.writeDouble(this.marketValue);
        dest.writeSerializable(this.priceUpdatedAt);
        dest.writeInt(this.hasHoldings ? 1 : 0);
        dest.writeString(this.assetType.name());
        dest.writeDouble(this.minimumInvestment);
        List<InstrumentTickSize> list = this.tickSize;
        dest.writeInt(list.size());
        Iterator<InstrumentTickSize> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        dest.writeString(this.currency);
        dest.writeSerializable(this.accruedInterest);
        dest.writeSerializable(this.averageFxRate);
        dest.writeDouble(this.pricePerformance);
    }

    public StockDetailUIModel(String id, Integer num, String str, int i, String isin, String nameStock, Number quantity, Number tradableQuantity, int i2, double d, double d2, double d3, double d4, double d5, double d6, Date date, boolean z, AssetTypeEntity assetType, double d7, List<InstrumentTickSize> tickSize, String str2, Number number, Number number2, double d8) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(nameStock, "nameStock");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(tradableQuantity, "tradableQuantity");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(tickSize, "tickSize");
        this.id = id;
        this.iconRes = num;
        this.iconUrl = str;
        this.iconPlaceholderRes = i;
        this.isin = isin;
        this.nameStock = nameStock;
        this.quantity = quantity;
        this.tradableQuantity = tradableQuantity;
        this.fractionalQuantityPrecision = i2;
        this.latestPrice = d;
        this.performanceNet = d2;
        this.performanceGross = d3;
        this.averagePriceNet = d4;
        this.averagePriceGross = d5;
        this.marketValue = d6;
        this.priceUpdatedAt = date;
        this.hasHoldings = z;
        this.assetType = assetType;
        this.minimumInvestment = d7;
        this.tickSize = tickSize;
        this.currency = str2;
        this.accruedInterest = number;
        this.averageFxRate = number2;
        this.pricePerformance = d8;
        this.tradableQuantityFormatted = InstrumentUtilsKt.parseWithFractional(Double.valueOf(tradableQuantity.doubleValue()), i2);
        this.quantityFormatted = InstrumentUtilsKt.parseWithFractional(Double.valueOf(quantity.doubleValue()), i2);
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getIconRes() {
        return this.iconRes;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    public final String getIsin() {
        return this.isin;
    }

    public final String getNameStock() {
        return this.nameStock;
    }

    public final Number getQuantity() {
        return this.quantity;
    }

    public final Number getTradableQuantity() {
        return this.tradableQuantity;
    }

    public final int getFractionalQuantityPrecision() {
        return this.fractionalQuantityPrecision;
    }

    public final double getLatestPrice() {
        return this.latestPrice;
    }

    public final double getPerformanceNet() {
        return this.performanceNet;
    }

    public final double getPerformanceGross() {
        return this.performanceGross;
    }

    public final double getAveragePriceNet() {
        return this.averagePriceNet;
    }

    public final double getAveragePriceGross() {
        return this.averagePriceGross;
    }

    public final double getMarketValue() {
        return this.marketValue;
    }

    public final Date getPriceUpdatedAt() {
        return this.priceUpdatedAt;
    }

    public final boolean getHasHoldings() {
        return this.hasHoldings;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final double getMinimumInvestment() {
        return this.minimumInvestment;
    }

    public final List<InstrumentTickSize> getTickSize() {
        return this.tickSize;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Number getAccruedInterest() {
        return this.accruedInterest;
    }

    public final Number getAverageFxRate() {
        return this.averageFxRate;
    }

    public final double getPricePerformance() {
        return this.pricePerformance;
    }

    public static /* synthetic */ Pair pricePerformanceGrossFormatted$default(StockDetailUIModel stockDetailUIModel, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return stockDetailUIModel.pricePerformanceGrossFormatted(z, str);
    }

    public final Pair<String, Integer> pricePerformanceGrossFormatted(boolean hideProfitAmount, String currencyCode) {
        double d = this.performanceGross;
        Double valueOf = Double.valueOf(this.pricePerformance);
        valueOf.doubleValue();
        if (hideProfitAmount) {
            valueOf = null;
        }
        return PerformanceUtilsKt.getPerformanceHoldingArrows(d, valueOf, currencyCode);
    }

    public final Double calculateAccruedInterestAmount(double quantity) {
        Number number = this.accruedInterest;
        if (number != null) {
            return Double.valueOf(number.doubleValue() * 0.01d * quantity);
        }
        return null;
    }

    public final String getTradableQuantityFormatted() {
        return this.tradableQuantityFormatted;
    }

    public final String getQuantityFormatted() {
        return this.quantityFormatted;
    }

    public final String getLatestPriceFormatted() {
        return InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(this.latestPrice), this.assetType, this.currency);
    }
}
