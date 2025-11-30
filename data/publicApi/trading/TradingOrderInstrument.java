package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.instruments.AssetType;
import io.sentry.protocol.Request;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TradingOrderInstrument.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eBk\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0010HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001J%\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0001¢\u0006\u0002\b=R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010%R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0015\u001a\u0004\b'\u0010\u0017¨\u0006@"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument;", "", "id", "", "name", "isin", "currency", "assetClassId", "assetType", "Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "price", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice;", "logo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getIsin$annotations", "getIsin", "getCurrency$annotations", "getCurrency", "getAssetClassId$annotations", "getAssetClassId", "getAssetType$annotations", "getAssetType", "()Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "getPrice$annotations", "getPrice", "()Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrumentPrice;", "getLogo$annotations", "getLogo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderInstrument {

    @SerializedName("assetClassId")
    private final String assetClassId;

    @SerializedName("assetType")
    private final AssetType assetType;

    @SerializedName("currency")
    private final String currency;

    @SerializedName("id")
    private final String id;

    @SerializedName("isin")
    private final String isin;

    @SerializedName("logo")
    private final String logo;

    @SerializedName("name")
    private final String name;

    @SerializedName("price")
    private final TradingOrderInstrumentPrice price;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderInstrument$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TradingOrderInstrument._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AssetType.INSTANCE.serializer();
    }

    public static /* synthetic */ TradingOrderInstrument copy$default(TradingOrderInstrument tradingOrderInstrument, String str, String str2, String str3, String str4, String str5, AssetType assetType, TradingOrderInstrumentPrice tradingOrderInstrumentPrice, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingOrderInstrument.id;
        }
        if ((i & 2) != 0) {
            str2 = tradingOrderInstrument.name;
        }
        if ((i & 4) != 0) {
            str3 = tradingOrderInstrument.isin;
        }
        if ((i & 8) != 0) {
            str4 = tradingOrderInstrument.currency;
        }
        if ((i & 16) != 0) {
            str5 = tradingOrderInstrument.assetClassId;
        }
        if ((i & 32) != 0) {
            assetType = tradingOrderInstrument.assetType;
        }
        if ((i & 64) != 0) {
            tradingOrderInstrumentPrice = tradingOrderInstrument.price;
        }
        if ((i & 128) != 0) {
            str6 = tradingOrderInstrument.logo;
        }
        TradingOrderInstrumentPrice tradingOrderInstrumentPrice2 = tradingOrderInstrumentPrice;
        String str7 = str6;
        String str8 = str5;
        AssetType assetType2 = assetType;
        return tradingOrderInstrument.copy(str, str2, str3, str4, str8, assetType2, tradingOrderInstrumentPrice2, str7);
    }

    @SerialName("assetClassId")
    public static /* synthetic */ void getAssetClassId$annotations() {
    }

    @SerialName("assetType")
    public static /* synthetic */ void getAssetType$annotations() {
    }

    @SerialName("currency")
    public static /* synthetic */ void getCurrency$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("isin")
    public static /* synthetic */ void getIsin$annotations() {
    }

    @SerialName("logo")
    public static /* synthetic */ void getLogo$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName("price")
    public static /* synthetic */ void getPrice$annotations() {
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
    public final AssetType getAssetType() {
        return this.assetType;
    }

    /* renamed from: component7, reason: from getter */
    public final TradingOrderInstrumentPrice getPrice() {
        return this.price;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final TradingOrderInstrument copy(String id, String name, String isin, String currency, String assetClassId, AssetType assetType, TradingOrderInstrumentPrice price, String logo) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(assetClassId, "assetClassId");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(price, "price");
        return new TradingOrderInstrument(id, name, isin, currency, assetClassId, assetType, price, logo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderInstrument)) {
            return false;
        }
        TradingOrderInstrument tradingOrderInstrument = (TradingOrderInstrument) other;
        return Intrinsics.areEqual(this.id, tradingOrderInstrument.id) && Intrinsics.areEqual(this.name, tradingOrderInstrument.name) && Intrinsics.areEqual(this.isin, tradingOrderInstrument.isin) && Intrinsics.areEqual(this.currency, tradingOrderInstrument.currency) && Intrinsics.areEqual(this.assetClassId, tradingOrderInstrument.assetClassId) && this.assetType == tradingOrderInstrument.assetType && Intrinsics.areEqual(this.price, tradingOrderInstrument.price) && Intrinsics.areEqual(this.logo, tradingOrderInstrument.logo);
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.isin.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.assetClassId.hashCode()) * 31) + this.assetType.hashCode()) * 31) + this.price.hashCode()) * 31;
        String str = this.logo;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TradingOrderInstrument(id=" + this.id + ", name=" + this.name + ", isin=" + this.isin + ", currency=" + this.currency + ", assetClassId=" + this.assetClassId + ", assetType=" + this.assetType + ", price=" + this.price + ", logo=" + this.logo + ")";
    }

    /* compiled from: TradingOrderInstrument.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderInstrument;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingOrderInstrument> serializer() {
            return TradingOrderInstrument$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingOrderInstrument(int i, String str, String str2, String str3, String str4, String str5, AssetType assetType, TradingOrderInstrumentPrice tradingOrderInstrumentPrice, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i, 127, TradingOrderInstrument$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.isin = str3;
        this.currency = str4;
        this.assetClassId = str5;
        this.assetType = assetType;
        this.price = tradingOrderInstrumentPrice;
        if ((i & 128) == 0) {
            this.logo = null;
        } else {
            this.logo = str6;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingOrderInstrument self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.isin);
        output.encodeStringElement(serialDesc, 3, self.currency);
        output.encodeStringElement(serialDesc, 4, self.assetClassId);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.assetType);
        output.encodeSerializableElement(serialDesc, 6, TradingOrderInstrumentPrice$$serializer.INSTANCE, self.price);
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.logo == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.logo);
    }

    public TradingOrderInstrument(String id, String name, String isin, String currency, String assetClassId, AssetType assetType, TradingOrderInstrumentPrice price, String str) {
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

    public /* synthetic */ TradingOrderInstrument(String str, String str2, String str3, String str4, String str5, AssetType assetType, TradingOrderInstrumentPrice tradingOrderInstrumentPrice, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, assetType, tradingOrderInstrumentPrice, (i & 128) != 0 ? null : str6);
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

    public final AssetType getAssetType() {
        return this.assetType;
    }

    public final TradingOrderInstrumentPrice getPrice() {
        return this.price;
    }

    public final String getLogo() {
        return this.logo;
    }
}
