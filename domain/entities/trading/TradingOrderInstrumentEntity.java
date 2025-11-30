package com.moneyfarm.domain.entities.trading;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderInstrumentEntity.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010#\u001a\u00020$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020$HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u00060"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentEntity;", "Landroid/os/Parcelable;", "id", "", "name", "isin", "currency", "assetClassId", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "price", "Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentPriceEntity;", "logo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentPriceEntity;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getIsin", "getCurrency", "getAssetClassId", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getPrice", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderInstrumentPriceEntity;", "getLogo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderInstrumentEntity implements Parcelable {
    public static final Parcelable.Creator<TradingOrderInstrumentEntity> CREATOR = new Creator();
    private final String assetClassId;
    private final AssetTypeEntity assetType;
    private final String currency;
    private final String id;
    private final String isin;
    private final String logo;
    private final String name;
    private final TradingOrderInstrumentPriceEntity price;

    /* compiled from: TradingOrderInstrumentEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<TradingOrderInstrumentEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingOrderInstrumentEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TradingOrderInstrumentEntity(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), AssetTypeEntity.valueOf(parcel.readString()), TradingOrderInstrumentPriceEntity.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingOrderInstrumentEntity[] newArray(int i) {
            return new TradingOrderInstrumentEntity[i];
        }
    }

    public static /* synthetic */ TradingOrderInstrumentEntity copy$default(TradingOrderInstrumentEntity tradingOrderInstrumentEntity, String str, String str2, String str3, String str4, String str5, AssetTypeEntity assetTypeEntity, TradingOrderInstrumentPriceEntity tradingOrderInstrumentPriceEntity, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingOrderInstrumentEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = tradingOrderInstrumentEntity.name;
        }
        if ((i & 4) != 0) {
            str3 = tradingOrderInstrumentEntity.isin;
        }
        if ((i & 8) != 0) {
            str4 = tradingOrderInstrumentEntity.currency;
        }
        if ((i & 16) != 0) {
            str5 = tradingOrderInstrumentEntity.assetClassId;
        }
        if ((i & 32) != 0) {
            assetTypeEntity = tradingOrderInstrumentEntity.assetType;
        }
        if ((i & 64) != 0) {
            tradingOrderInstrumentPriceEntity = tradingOrderInstrumentEntity.price;
        }
        if ((i & 128) != 0) {
            str6 = tradingOrderInstrumentEntity.logo;
        }
        TradingOrderInstrumentPriceEntity tradingOrderInstrumentPriceEntity2 = tradingOrderInstrumentPriceEntity;
        String str7 = str6;
        String str8 = str5;
        AssetTypeEntity assetTypeEntity2 = assetTypeEntity;
        return tradingOrderInstrumentEntity.copy(str, str2, str3, str4, str8, assetTypeEntity2, tradingOrderInstrumentPriceEntity2, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIsin() {
        return this.isin;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAssetClassId() {
        return this.assetClassId;
    }

    /* renamed from: component6, reason: from getter */
    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    /* renamed from: component7, reason: from getter */
    public final TradingOrderInstrumentPriceEntity getPrice() {
        return this.price;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final TradingOrderInstrumentEntity copy(String id, String name, String isin, String currency, String assetClassId, AssetTypeEntity assetType, TradingOrderInstrumentPriceEntity price, String logo) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(price, "price");
        return new TradingOrderInstrumentEntity(id, name, isin, currency, assetClassId, assetType, price, logo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderInstrumentEntity)) {
            return false;
        }
        TradingOrderInstrumentEntity tradingOrderInstrumentEntity = (TradingOrderInstrumentEntity) other;
        return Intrinsics.areEqual(this.id, tradingOrderInstrumentEntity.id) && Intrinsics.areEqual(this.name, tradingOrderInstrumentEntity.name) && Intrinsics.areEqual(this.isin, tradingOrderInstrumentEntity.isin) && Intrinsics.areEqual(this.currency, tradingOrderInstrumentEntity.currency) && Intrinsics.areEqual(this.assetClassId, tradingOrderInstrumentEntity.assetClassId) && this.assetType == tradingOrderInstrumentEntity.assetType && Intrinsics.areEqual(this.price, tradingOrderInstrumentEntity.price) && Intrinsics.areEqual(this.logo, tradingOrderInstrumentEntity.logo);
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.isin.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.assetClassId.hashCode()) * 31) + this.assetType.hashCode()) * 31) + this.price.hashCode()) * 31;
        String str = this.logo;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TradingOrderInstrumentEntity(id=" + this.id + ", name=" + this.name + ", isin=" + this.isin + ", currency=" + this.currency + ", assetClassId=" + this.assetClassId + ", assetType=" + this.assetType + ", price=" + this.price + ", logo=" + this.logo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.isin);
        dest.writeString(this.currency);
        dest.writeString(this.assetClassId);
        dest.writeString(this.assetType.name());
        this.price.writeToParcel(dest, flags);
        dest.writeString(this.logo);
    }

    public TradingOrderInstrumentEntity(String id, String name, String isin, String currency, String assetClassId, AssetTypeEntity assetType, TradingOrderInstrumentPriceEntity price, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(price, "price");
        this.id = id;
        this.name = name;
        this.isin = isin;
        this.currency = currency;
        this.assetClassId = assetClassId;
        this.assetType = assetType;
        this.price = price;
        this.logo = str;
    }

    public /* synthetic */ TradingOrderInstrumentEntity(String str, String str2, String str3, String str4, String str5, AssetTypeEntity assetTypeEntity, TradingOrderInstrumentPriceEntity tradingOrderInstrumentPriceEntity, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, assetTypeEntity, tradingOrderInstrumentPriceEntity, (i & 128) != 0 ? null : str6);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getIsin() {
        return this.isin;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getAssetClassId() {
        return this.assetClassId;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final TradingOrderInstrumentPriceEntity getPrice() {
        return this.price;
    }

    public final String getLogo() {
        return this.logo;
    }
}
