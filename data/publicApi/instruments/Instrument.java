package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: Instrument.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 ]2\u00020\u0001:\u0004Z[\\]B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017B©\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0016\u0010\u001cJ\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010<J¤\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\u0019HÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001J%\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u00002\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0001¢\u0006\u0002\bYR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010 R\u001c\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001e\u001a\u0004\b/\u00100R\u001c\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\u001e\u001a\u0004\b2\u0010 R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\u001e\u001a\u0004\b4\u0010 R\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b5\u0010\u001e\u001a\u0004\b6\u00107R\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010\u001e\u001a\u0004\b9\u00107R \u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010=\u0012\u0004\b:\u0010\u001e\u001a\u0004\b;\u0010<¨\u0006^"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "", "id", "", "name", "assetType", "Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "currency", "exchange", "isin", "assetClassName", "price", "Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;", "issuer", "logo", "sectors", "", "Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentSector;", "geographies", "Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentGeography;", "capitalisation", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getAssetType$annotations", "getAssetType", "()Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "getCurrency$annotations", "getCurrency", "getExchange$annotations", "getExchange", "getIsin$annotations", "getIsin", "getAssetClassName$annotations", "getAssetClassName", "getPrice$annotations", "getPrice", "()Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;", "getIssuer$annotations", "getIssuer", "getLogo$annotations", "getLogo", "getSectors$annotations", "getSectors", "()Ljava/util/List;", "getGeographies$annotations", "getGeographies", "getCapitalisation$annotations", "getCapitalisation", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "InstrumentSector", "InstrumentGeography", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Instrument {

    @SerializedName("assetClassName")
    private final String assetClassName;

    @SerializedName("assetType")
    private final AssetType assetType;

    @SerializedName("capitalization")
    private final Long capitalisation;

    @SerializedName("currency")
    private final String currency;

    @SerializedName("exchange")
    private final String exchange;

    @SerializedName("geographies")
    private final List<InstrumentGeography> geographies;

    @SerializedName("id")
    private final String id;

    @SerializedName("isin")
    private final String isin;

    @SerializedName("issuer")
    private final String issuer;

    @SerializedName("logo")
    private final String logo;

    @SerializedName("name")
    private final String name;

    @SerializedName("price")
    private final InstrumentPrice price;

    @SerializedName("sectors")
    private final List<InstrumentSector> sectors;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.Instrument$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Instrument._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.Instrument$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = Instrument._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.Instrument$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = Instrument._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AssetType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(Instrument$InstrumentSector$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(Instrument$InstrumentGeography$$serializer.INSTANCE);
    }

    public static /* synthetic */ Instrument copy$default(Instrument instrument, String str, String str2, AssetType assetType, String str3, String str4, String str5, String str6, InstrumentPrice instrumentPrice, String str7, String str8, List list, List list2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrument.id;
        }
        return instrument.copy(str, (i & 2) != 0 ? instrument.name : str2, (i & 4) != 0 ? instrument.assetType : assetType, (i & 8) != 0 ? instrument.currency : str3, (i & 16) != 0 ? instrument.exchange : str4, (i & 32) != 0 ? instrument.isin : str5, (i & 64) != 0 ? instrument.assetClassName : str6, (i & 128) != 0 ? instrument.price : instrumentPrice, (i & 256) != 0 ? instrument.issuer : str7, (i & 512) != 0 ? instrument.logo : str8, (i & 1024) != 0 ? instrument.sectors : list, (i & 2048) != 0 ? instrument.geographies : list2, (i & 4096) != 0 ? instrument.capitalisation : l);
    }

    @SerialName("assetClassName")
    public static /* synthetic */ void getAssetClassName$annotations() {
    }

    @SerialName("assetType")
    public static /* synthetic */ void getAssetType$annotations() {
    }

    @SerialName("capitalization")
    public static /* synthetic */ void getCapitalisation$annotations() {
    }

    @SerialName("currency")
    public static /* synthetic */ void getCurrency$annotations() {
    }

    @SerialName("exchange")
    public static /* synthetic */ void getExchange$annotations() {
    }

    @SerialName("geographies")
    public static /* synthetic */ void getGeographies$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("isin")
    public static /* synthetic */ void getIsin$annotations() {
    }

    @SerialName("issuer")
    public static /* synthetic */ void getIssuer$annotations() {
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

    @SerialName("sectors")
    public static /* synthetic */ void getSectors$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final List<InstrumentSector> component11() {
        return this.sectors;
    }

    public final List<InstrumentGeography> component12() {
        return this.geographies;
    }

    /* renamed from: component13, reason: from getter */
    public final Long getCapitalisation() {
        return this.capitalisation;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final AssetType getAssetType() {
        return this.assetType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component5, reason: from getter */
    public final String getExchange() {
        return this.exchange;
    }

    /* renamed from: component6, reason: from getter */
    public final String getIsin() {
        return this.isin;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAssetClassName() {
        return this.assetClassName;
    }

    /* renamed from: component8, reason: from getter */
    public final InstrumentPrice getPrice() {
        return this.price;
    }

    /* renamed from: component9, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    public final Instrument copy(String id, String name, AssetType assetType, String currency, String exchange, String isin, String assetClassName, InstrumentPrice price, String issuer, String logo, List<InstrumentSector> sectors, List<InstrumentGeography> geographies, Long capitalisation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(assetClassName, "assetClassName");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(sectors, "sectors");
        Intrinsics.checkNotNullParameter(geographies, "geographies");
        return new Instrument(id, name, assetType, currency, exchange, isin, assetClassName, price, issuer, logo, sectors, geographies, capitalisation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Instrument)) {
            return false;
        }
        Instrument instrument = (Instrument) other;
        return Intrinsics.areEqual(this.id, instrument.id) && Intrinsics.areEqual(this.name, instrument.name) && this.assetType == instrument.assetType && Intrinsics.areEqual(this.currency, instrument.currency) && Intrinsics.areEqual(this.exchange, instrument.exchange) && Intrinsics.areEqual(this.isin, instrument.isin) && Intrinsics.areEqual(this.assetClassName, instrument.assetClassName) && Intrinsics.areEqual(this.price, instrument.price) && Intrinsics.areEqual(this.issuer, instrument.issuer) && Intrinsics.areEqual(this.logo, instrument.logo) && Intrinsics.areEqual(this.sectors, instrument.sectors) && Intrinsics.areEqual(this.geographies, instrument.geographies) && Intrinsics.areEqual(this.capitalisation, instrument.capitalisation);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        AssetType assetType = this.assetType;
        int hashCode2 = (((((((((hashCode + (assetType == null ? 0 : assetType.hashCode())) * 31) + this.currency.hashCode()) * 31) + this.exchange.hashCode()) * 31) + this.isin.hashCode()) * 31) + this.assetClassName.hashCode()) * 31;
        InstrumentPrice instrumentPrice = this.price;
        int hashCode3 = (((hashCode2 + (instrumentPrice == null ? 0 : instrumentPrice.hashCode())) * 31) + this.issuer.hashCode()) * 31;
        String str = this.logo;
        int hashCode4 = (((((hashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.sectors.hashCode()) * 31) + this.geographies.hashCode()) * 31;
        Long l = this.capitalisation;
        return hashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "Instrument(id=" + this.id + ", name=" + this.name + ", assetType=" + this.assetType + ", currency=" + this.currency + ", exchange=" + this.exchange + ", isin=" + this.isin + ", assetClassName=" + this.assetClassName + ", price=" + this.price + ", issuer=" + this.issuer + ", logo=" + this.logo + ", sectors=" + this.sectors + ", geographies=" + this.geographies + ", capitalisation=" + this.capitalisation + ")";
    }

    /* compiled from: Instrument.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/Instrument$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Instrument> serializer() {
            return Instrument$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Instrument(int i, String str, String str2, AssetType assetType, String str3, String str4, String str5, String str6, InstrumentPrice instrumentPrice, String str7, String str8, List list, List list2, Long l, SerializationConstructorMarker serializationConstructorMarker) {
        if (8191 != (i & 8191)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8191, Instrument$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.assetType = assetType;
        this.currency = str3;
        this.exchange = str4;
        this.isin = str5;
        this.assetClassName = str6;
        this.price = instrumentPrice;
        this.issuer = str7;
        this.logo = str8;
        this.sectors = list;
        this.geographies = list2;
        this.capitalisation = l;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Instrument self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.assetType);
        output.encodeStringElement(serialDesc, 3, self.currency);
        output.encodeStringElement(serialDesc, 4, self.exchange);
        output.encodeStringElement(serialDesc, 5, self.isin);
        output.encodeStringElement(serialDesc, 6, self.assetClassName);
        output.encodeNullableSerializableElement(serialDesc, 7, InstrumentPrice$$serializer.INSTANCE, self.price);
        output.encodeStringElement(serialDesc, 8, self.issuer);
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.logo);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.sectors);
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.geographies);
        output.encodeNullableSerializableElement(serialDesc, 12, LongSerializer.INSTANCE, self.capitalisation);
    }

    public Instrument(String id, String name, AssetType assetType, String currency, String exchange, String isin, String assetClassName, InstrumentPrice instrumentPrice, String issuer, String str, List<InstrumentSector> sectors, List<InstrumentGeography> geographies, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(assetClassName, "assetClassName");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(sectors, "sectors");
        Intrinsics.checkNotNullParameter(geographies, "geographies");
        this.id = id;
        this.name = name;
        this.assetType = assetType;
        this.currency = currency;
        this.exchange = exchange;
        this.isin = isin;
        this.assetClassName = assetClassName;
        this.price = instrumentPrice;
        this.issuer = issuer;
        this.logo = str;
        this.sectors = sectors;
        this.geographies = geographies;
        this.capitalisation = l;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final AssetType getAssetType() {
        return this.assetType;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getExchange() {
        return this.exchange;
    }

    public final String getIsin() {
        return this.isin;
    }

    public final String getAssetClassName() {
        return this.assetClassName;
    }

    public final InstrumentPrice getPrice() {
        return this.price;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final List<InstrumentSector> getSectors() {
        return this.sectors;
    }

    public final List<InstrumentGeography> getGeographies() {
        return this.geographies;
    }

    public final Long getCapitalisation() {
        return this.capitalisation;
    }

    /* compiled from: Instrument.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentSector;", "", "code", "", "weight", "", "<init>", "(Ljava/lang/String;F)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;FLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCode$annotations", "()V", "getCode", "()Ljava/lang/String;", "getWeight$annotations", "getWeight", "()F", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class InstrumentSector {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("code")
        private final String code;

        @SerializedName("weight")
        private final float weight;

        public static /* synthetic */ InstrumentSector copy$default(InstrumentSector instrumentSector, String str, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = instrumentSector.code;
            }
            if ((i & 2) != 0) {
                f = instrumentSector.weight;
            }
            return instrumentSector.copy(str, f);
        }

        @SerialName("code")
        public static /* synthetic */ void getCode$annotations() {
        }

        @SerialName("weight")
        public static /* synthetic */ void getWeight$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* renamed from: component2, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        public final InstrumentSector copy(String code, float weight) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new InstrumentSector(code, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentSector)) {
                return false;
            }
            InstrumentSector instrumentSector = (InstrumentSector) other;
            return Intrinsics.areEqual(this.code, instrumentSector.code) && Float.compare(this.weight, instrumentSector.weight) == 0;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + Float.hashCode(this.weight);
        }

        public String toString() {
            return "InstrumentSector(code=" + this.code + ", weight=" + this.weight + ")";
        }

        /* compiled from: Instrument.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentSector$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentSector;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<InstrumentSector> serializer() {
                return Instrument$InstrumentSector$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InstrumentSector(int i, String str, float f, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, Instrument$InstrumentSector$$serializer.INSTANCE.getDescriptor());
            }
            this.code = str;
            this.weight = f;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentSector self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.code);
            output.encodeFloatElement(serialDesc, 1, self.weight);
        }

        public InstrumentSector(String code, float f) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.weight = f;
        }

        public final String getCode() {
            return this.code;
        }

        public final float getWeight() {
            return this.weight;
        }
    }

    /* compiled from: Instrument.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentGeography;", "", "code", "", "weight", "", "<init>", "(Ljava/lang/String;F)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;FLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCode$annotations", "()V", "getCode", "()Ljava/lang/String;", "getWeight$annotations", "getWeight", "()F", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class InstrumentGeography {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("code")
        private final String code;

        @SerializedName("weight")
        private final float weight;

        public static /* synthetic */ InstrumentGeography copy$default(InstrumentGeography instrumentGeography, String str, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = instrumentGeography.code;
            }
            if ((i & 2) != 0) {
                f = instrumentGeography.weight;
            }
            return instrumentGeography.copy(str, f);
        }

        @SerialName("code")
        public static /* synthetic */ void getCode$annotations() {
        }

        @SerialName("weight")
        public static /* synthetic */ void getWeight$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* renamed from: component2, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        public final InstrumentGeography copy(String code, float weight) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new InstrumentGeography(code, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentGeography)) {
                return false;
            }
            InstrumentGeography instrumentGeography = (InstrumentGeography) other;
            return Intrinsics.areEqual(this.code, instrumentGeography.code) && Float.compare(this.weight, instrumentGeography.weight) == 0;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + Float.hashCode(this.weight);
        }

        public String toString() {
            return "InstrumentGeography(code=" + this.code + ", weight=" + this.weight + ")";
        }

        /* compiled from: Instrument.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentGeography$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/Instrument$InstrumentGeography;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<InstrumentGeography> serializer() {
                return Instrument$InstrumentGeography$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InstrumentGeography(int i, String str, float f, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, Instrument$InstrumentGeography$$serializer.INSTANCE.getDescriptor());
            }
            this.code = str;
            this.weight = f;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentGeography self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.code);
            output.encodeFloatElement(serialDesc, 1, self.weight);
        }

        public InstrumentGeography(String code, float f) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.weight = f;
        }

        public final String getCode() {
            return this.code;
        }

        public final float getWeight() {
            return this.weight;
        }
    }
}
