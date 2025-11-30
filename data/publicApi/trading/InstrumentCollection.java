package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.instruments.AssetType;
import com.moneyfarm.data.publicApi.trading.InstrumentCollection;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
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
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TradingCollectionsResponse.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 J2\u00020\u0001:\u0005FGHIJB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012Bq\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u00106\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jn\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u000eHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\"R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010'R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010+\u0012\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010*R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010.¨\u0006K"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection;", "", "id", "", "name", "assetTypes", "", "Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "type", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Type;", "description", "icon", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon;", "instrumentCount", "", "details", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Type;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Type;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getAssetTypes$annotations", "getAssetTypes", "()Ljava/util/List;", "getType$annotations", "getType", "()Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Type;", "getDescription$annotations", "getDescription", "getIcon$annotations", "getIcon", "()Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon;", "getInstrumentCount$annotations", "getInstrumentCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDetails$annotations", "getDetails", "()Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Type;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details;)Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "Details", "Icon", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InstrumentCollection {

    @SerializedName("assetTypes")
    private final List<AssetType> assetTypes;

    @SerializedName("description")
    private final String description;

    @SerializedName("details")
    private final Details details;

    @SerializedName("icon")
    private final Icon icon;

    @SerializedName("id")
    private final String id;

    @SerializedName("instrumentCount")
    private final Integer instrumentCount;

    @SerializedName("name")
    private final String name;

    @SerializedName("type")
    private final Type type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentCollection$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InstrumentCollection._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentCollection$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = InstrumentCollection._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(AssetType.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.InstrumentCollection.Type", Type.values(), new String[]{"curated", "market-data-driven", "manually-selected"}, new Annotation[][]{null, null, null}, null);
    }

    public static /* synthetic */ InstrumentCollection copy$default(InstrumentCollection instrumentCollection, String str, String str2, List list, Type type, String str3, Icon icon, Integer num, Details details, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instrumentCollection.id;
        }
        if ((i & 2) != 0) {
            str2 = instrumentCollection.name;
        }
        if ((i & 4) != 0) {
            list = instrumentCollection.assetTypes;
        }
        if ((i & 8) != 0) {
            type = instrumentCollection.type;
        }
        if ((i & 16) != 0) {
            str3 = instrumentCollection.description;
        }
        if ((i & 32) != 0) {
            icon = instrumentCollection.icon;
        }
        if ((i & 64) != 0) {
            num = instrumentCollection.instrumentCount;
        }
        if ((i & 128) != 0) {
            details = instrumentCollection.details;
        }
        Integer num2 = num;
        Details details2 = details;
        String str4 = str3;
        Icon icon2 = icon;
        return instrumentCollection.copy(str, str2, list, type, str4, icon2, num2, details2);
    }

    @SerialName("assetTypes")
    public static /* synthetic */ void getAssetTypes$annotations() {
    }

    @SerialName("description")
    public static /* synthetic */ void getDescription$annotations() {
    }

    @SerialName("details")
    public static /* synthetic */ void getDetails$annotations() {
    }

    @SerialName("icon")
    public static /* synthetic */ void getIcon$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("instrumentCount")
    public static /* synthetic */ void getInstrumentCount$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<AssetType> component3() {
        return this.assetTypes;
    }

    /* renamed from: component4, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getInstrumentCount() {
        return this.instrumentCount;
    }

    /* renamed from: component8, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    public final InstrumentCollection copy(String id, String name, List<? extends AssetType> assetTypes, Type type, String description, Icon icon, Integer instrumentCount, Details details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assetTypes, "assetTypes");
        return new InstrumentCollection(id, name, assetTypes, type, description, icon, instrumentCount, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentCollection)) {
            return false;
        }
        InstrumentCollection instrumentCollection = (InstrumentCollection) other;
        return Intrinsics.areEqual(this.id, instrumentCollection.id) && Intrinsics.areEqual(this.name, instrumentCollection.name) && Intrinsics.areEqual(this.assetTypes, instrumentCollection.assetTypes) && this.type == instrumentCollection.type && Intrinsics.areEqual(this.description, instrumentCollection.description) && Intrinsics.areEqual(this.icon, instrumentCollection.icon) && Intrinsics.areEqual(this.instrumentCount, instrumentCollection.instrumentCount) && Intrinsics.areEqual(this.details, instrumentCollection.details);
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.assetTypes.hashCode()) * 31;
        Type type = this.type;
        int hashCode2 = (hashCode + (type == null ? 0 : type.hashCode())) * 31;
        String str = this.description;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Icon icon = this.icon;
        int hashCode4 = (hashCode3 + (icon == null ? 0 : icon.hashCode())) * 31;
        Integer num = this.instrumentCount;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Details details = this.details;
        return hashCode5 + (details != null ? details.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentCollection(id=" + this.id + ", name=" + this.name + ", assetTypes=" + this.assetTypes + ", type=" + this.type + ", description=" + this.description + ", icon=" + this.icon + ", instrumentCount=" + this.instrumentCount + ", details=" + this.details + ")";
    }

    /* compiled from: TradingCollectionsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InstrumentCollection> serializer() {
            return InstrumentCollection$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InstrumentCollection(int i, String str, String str2, List list, Type type, String str3, Icon icon, Integer num, Details details, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, InstrumentCollection$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.assetTypes = list;
        this.type = type;
        if ((i & 16) == 0) {
            this.description = null;
        } else {
            this.description = str3;
        }
        if ((i & 32) == 0) {
            this.icon = null;
        } else {
            this.icon = icon;
        }
        if ((i & 64) == 0) {
            this.instrumentCount = null;
        } else {
            this.instrumentCount = num;
        }
        if ((i & 128) == 0) {
            this.details = null;
        } else {
            this.details = details;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentCollection self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.assetTypes);
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.type);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.description != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.description);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.icon != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, InstrumentCollection$Icon$$serializer.INSTANCE, self.icon);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.instrumentCount != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.instrumentCount);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.details == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, InstrumentCollection$Details$$serializer.INSTANCE, self.details);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentCollection(String id, String name, List<? extends AssetType> assetTypes, Type type, String str, Icon icon, Integer num, Details details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assetTypes, "assetTypes");
        this.id = id;
        this.name = name;
        this.assetTypes = assetTypes;
        this.type = type;
        this.description = str;
        this.icon = icon;
        this.instrumentCount = num;
        this.details = details;
    }

    public /* synthetic */ InstrumentCollection(String str, String str2, List list, Type type, String str3, Icon icon, Integer num, Details details, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, type, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : icon, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : details);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<AssetType> getAssetTypes() {
        return this.assetTypes;
    }

    public final Type getType() {
        return this.type;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Integer getInstrumentCount() {
        return this.instrumentCount;
    }

    public final Details getDetails() {
        return this.details;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TradingCollectionsResponse.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Type;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Curated", "MarketDataDriven", "ManuallySelected", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String value;

        @SerializedName("curated")
        @SerialName("curated")
        public static final Type Curated = new Type("Curated", 0, "curated");

        @SerializedName("market-data-driven")
        @SerialName("market-data-driven")
        public static final Type MarketDataDriven = new Type("MarketDataDriven", 1, "market-data-driven");

        @SerializedName("manually-selected")
        @SerialName("manually-selected")
        public static final Type ManuallySelected = new Type("ManuallySelected", 2, "manually-selected");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Curated, MarketDataDriven, ManuallySelected};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i, String str2) {
            this.value = str2;
        }

        public final String getValue() {
            return this.value;
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: TradingCollectionsResponse.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0003$%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details;", "", "category", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details$Category;", "field", "", "<init>", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details$Category;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details$Category;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCategory$annotations", "()V", "getCategory", "()Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details$Category;", "getField$annotations", "getField", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Category", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Details {

        @SerializedName("category")
        private final Category category;

        @SerializedName("field")
        private final String field;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentCollection$Details$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = InstrumentCollection.Details._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.InstrumentCollection.Details.Category", Category.values(), new String[]{"sector", "geography"}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ Details copy$default(Details details, Category category, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                category = details.category;
            }
            if ((i & 2) != 0) {
                str = details.field;
            }
            return details.copy(category, str);
        }

        @SerialName("category")
        public static /* synthetic */ void getCategory$annotations() {
        }

        @SerialName("field")
        public static /* synthetic */ void getField$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final Category getCategory() {
            return this.category;
        }

        /* renamed from: component2, reason: from getter */
        public final String getField() {
            return this.field;
        }

        public final Details copy(Category category, String field) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(field, "field");
            return new Details(category, field);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return this.category == details.category && Intrinsics.areEqual(this.field, details.field);
        }

        public int hashCode() {
            return (this.category.hashCode() * 31) + this.field.hashCode();
        }

        public String toString() {
            return "Details(category=" + this.category + ", field=" + this.field + ")";
        }

        /* compiled from: TradingCollectionsResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Details> serializer() {
                return InstrumentCollection$Details$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Details(int i, Category category, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, InstrumentCollection$Details$$serializer.INSTANCE.getDescriptor());
            }
            this.category = category;
            this.field = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Details self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.category);
            output.encodeStringElement(serialDesc, 1, self.field);
        }

        public Details(Category category, String field) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(field, "field");
            this.category = category;
            this.field = field;
        }

        public final Category getCategory() {
            return this.category;
        }

        public final String getField() {
            return this.field;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: TradingCollectionsResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Details$Category;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Sector", "Geography", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Category implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Category[] $VALUES;
            private final String key;

            @SerializedName("sector")
            @SerialName("sector")
            public static final Category Sector = new Category("Sector", 0, "sector");

            @SerializedName("geography")
            @SerialName("geography")
            public static final Category Geography = new Category("Geography", 1, "geography");

            private static final /* synthetic */ Category[] $values() {
                return new Category[]{Sector, Geography};
            }

            public static EnumEntries<Category> getEntries() {
                return $ENTRIES;
            }

            public static Category valueOf(String str) {
                return (Category) Enum.valueOf(Category.class, str);
            }

            public static Category[] values() {
                return (Category[]) $VALUES.clone();
            }

            private Category(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                Category[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: TradingCollectionsResponse.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0003$%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon;", "", "url", "", "colourMode", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon$ColourMode;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon$ColourMode;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon$ColourMode;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUrl$annotations", "()V", "getUrl", "()Ljava/lang/String;", "getColourMode$annotations", "getColourMode", "()Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon$ColourMode;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "ColourMode", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Icon {

        @SerializedName("colourMode")
        private final ColourMode colourMode;

        @SerializedName("url")
        private final String url;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.InstrumentCollection$Icon$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = InstrumentCollection.Icon._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.InstrumentCollection.Icon.ColourMode", ColourMode.values(), new String[]{"tint", "raw"}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ Icon copy$default(Icon icon, String str, ColourMode colourMode, int i, Object obj) {
            if ((i & 1) != 0) {
                str = icon.url;
            }
            if ((i & 2) != 0) {
                colourMode = icon.colourMode;
            }
            return icon.copy(str, colourMode);
        }

        @SerialName("colourMode")
        public static /* synthetic */ void getColourMode$annotations() {
        }

        @SerialName("url")
        public static /* synthetic */ void getUrl$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final ColourMode getColourMode() {
            return this.colourMode;
        }

        public final Icon copy(String url, ColourMode colourMode) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(colourMode, "colourMode");
            return new Icon(url, colourMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.areEqual(this.url, icon.url) && this.colourMode == icon.colourMode;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.colourMode.hashCode();
        }

        public String toString() {
            return "Icon(url=" + this.url + ", colourMode=" + this.colourMode + ")";
        }

        /* compiled from: TradingCollectionsResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Icon> serializer() {
                return InstrumentCollection$Icon$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Icon(int i, String str, ColourMode colourMode, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, InstrumentCollection$Icon$$serializer.INSTANCE.getDescriptor());
            }
            this.url = str;
            this.colourMode = colourMode;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Icon self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.url);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.colourMode);
        }

        public Icon(String url, ColourMode colourMode) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(colourMode, "colourMode");
            this.url = url;
            this.colourMode = colourMode;
        }

        public final String getUrl() {
            return this.url;
        }

        public final ColourMode getColourMode() {
            return this.colourMode;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: TradingCollectionsResponse.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentCollection$Icon$ColourMode;", "", "<init>", "(Ljava/lang/String;I)V", "Tint", "Raw", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class ColourMode {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ColourMode[] $VALUES;

            @SerializedName("tint")
            @SerialName("tint")
            public static final ColourMode Tint = new ColourMode("Tint", 0);

            @SerializedName("raw")
            @SerialName("raw")
            public static final ColourMode Raw = new ColourMode("Raw", 1);

            private static final /* synthetic */ ColourMode[] $values() {
                return new ColourMode[]{Tint, Raw};
            }

            public static EnumEntries<ColourMode> getEntries() {
                return $ENTRIES;
            }

            public static ColourMode valueOf(String str) {
                return (ColourMode) Enum.valueOf(ColourMode.class, str);
            }

            public static ColourMode[] values() {
                return (ColourMode[]) $VALUES.clone();
            }

            private ColourMode(String str, int i) {
            }

            static {
                ColourMode[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }
}
