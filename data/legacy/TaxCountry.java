package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.annotations.SerializedName;
import defpackage.read;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TaxCountry.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u00046789B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BQ\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0002\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u001f2\b\b\u0001\u0010 \u001a\u00020\u0005J\u0006\u0010!\u001a\u00020\u0005J\u0006\u0010*\u001a\u00020+J\u001e\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010-2\b\b\u0002\u0010.\u001a\u00020+J%\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R,\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0003\u001a\u0004\b$\u0010\u0013R&\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b%\u0010\u0003\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u0013\u0010(\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010\u0013¨\u0006:"}, d2 = {"Lcom/moneyfarm/data/legacy/TaxCountry;", "", "<init>", "()V", "seen0", "", "code", "", "identifiers", "", "Lcom/moneyfarm/data/legacy/TaxCountry$Identifier;", "mLabel", "mFlagResId", "mNormalizedLowercaseLabel", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCode$annotations", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getIdentifiers$annotations", "getIdentifiers", "()Ljava/util/List;", "setIdentifiers", "(Ljava/util/List;)V", "value", "getMLabel", "setMLabel", "setFlagResId", "", "resId", "getFlagResId", "flagResName", "getFlagResName$annotations", "getFlagResName", "getMNormalizedLowercaseLabel$annotations", "getMNormalizedLowercaseLabel", "setMNormalizedLowercaseLabel", "normalizedLowercaseLabel", "getNormalizedLowercaseLabel", "isValid", "", "getPutBody", "", "withIdentifier", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "Response", "Identifier", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final class TaxCountry {

    @SerializedName("code")
    private String code;

    @SerializedName("identifiers")
    private List<Identifier> identifiers;
    private int mFlagResId;
    private String mLabel;
    private String mNormalizedLowercaseLabel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.TaxCountry$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TaxCountry._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TaxCountry$Identifier$$serializer.INSTANCE);
    }

    @SerialName("code")
    public static /* synthetic */ void getCode$annotations() {
    }

    public static /* synthetic */ void getFlagResName$annotations() {
    }

    @SerialName("identifiers")
    public static /* synthetic */ void getIdentifiers$annotations() {
    }

    public static /* synthetic */ void getMNormalizedLowercaseLabel$annotations() {
    }

    public TaxCountry() {
        this.mFlagResId = -1;
    }

    public /* synthetic */ TaxCountry(int i, String str, List list, String str2, int i2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.code = null;
        } else {
            this.code = str;
        }
        if ((i & 2) == 0) {
            this.identifiers = null;
        } else {
            this.identifiers = list;
        }
        if ((i & 4) == 0) {
            this.mLabel = null;
        } else {
            this.mLabel = str2;
        }
        if ((i & 8) == 0) {
            this.mFlagResId = -1;
        } else {
            this.mFlagResId = i2;
        }
        if ((i & 16) == 0) {
            this.mNormalizedLowercaseLabel = null;
        } else {
            this.mNormalizedLowercaseLabel = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TaxCountry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.code != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.code);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.identifiers != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.identifiers);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.mLabel != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.mLabel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.mFlagResId != -1) {
            output.encodeIntElement(serialDesc, 3, self.mFlagResId);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.mNormalizedLowercaseLabel == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.mNormalizedLowercaseLabel);
    }

    /* compiled from: TaxCountry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u0005J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/legacy/TaxCountry$Companion;", "", "<init>", "()V", "isValid", "", "taxCountry", "Lcom/moneyfarm/data/legacy/TaxCountry;", "getPutBody", "", "", "item", "withIdentifier", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TaxCountry> serializer() {
            return TaxCountry$$serializer.INSTANCE;
        }

        public final boolean isValid(TaxCountry taxCountry) {
            return taxCountry != null && taxCountry.isValid();
        }

        public static /* synthetic */ Map getPutBody$default(Companion companion, TaxCountry taxCountry, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            return companion.getPutBody(taxCountry, z);
        }

        public final Map<String, Object> getPutBody(TaxCountry item, boolean withIdentifier) {
            List<Identifier> identifiers;
            Identifier identifier;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (item != null && (identifiers = item.getIdentifiers()) != null && (identifier = (Identifier) CollectionsKt.firstOrNull((List) identifiers)) != null) {
                linkedHashMap.put(ExifInterface.TAG_RW2_ISO, item.getCode());
                if (withIdentifier) {
                    linkedHashMap.put(ViewHierarchyNode.JsonKeys.IDENTIFIER, identifier.getPutBody());
                }
            }
            return linkedHashMap;
        }
    }

    public final String getCode() {
        return this.code;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final List<Identifier> getIdentifiers() {
        return this.identifiers;
    }

    public final void setIdentifiers(List<Identifier> list) {
        this.identifiers = list;
    }

    public final String getMLabel() {
        return this.mLabel;
    }

    public final void setMLabel(String str) {
        this.mLabel = str;
        this.mNormalizedLowercaseLabel = null;
    }

    public final void setFlagResId(int resId) {
        this.mFlagResId = resId;
    }

    /* renamed from: getFlagResId, reason: from getter */
    public final int getMFlagResId() {
        return this.mFlagResId;
    }

    public final String getFlagResName() {
        String str;
        String str2 = this.code;
        if (str2 != null) {
            str = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
        } else {
            str = null;
        }
        return "flag_" + str;
    }

    public final String getMNormalizedLowercaseLabel() {
        return this.mNormalizedLowercaseLabel;
    }

    public final void setMNormalizedLowercaseLabel(String str) {
        this.mNormalizedLowercaseLabel = str;
    }

    public final String getNormalizedLowercaseLabel() {
        String str = this.mNormalizedLowercaseLabel;
        if (str == null) {
            String str2 = this.mLabel;
            if (str2 != null) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    str = read.normalize(lowerCase);
                    this.mNormalizedLowercaseLabel = str;
                }
            }
            str = null;
            this.mNormalizedLowercaseLabel = str;
        }
        return str;
    }

    public final boolean isValid() {
        Identifier identifier;
        List<Identifier> list = this.identifiers;
        if (list == null || (identifier = (Identifier) CollectionsKt.firstOrNull((List) list)) == null) {
            return false;
        }
        return identifier.isValid();
    }

    public static /* synthetic */ Map getPutBody$default(TaxCountry taxCountry, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return taxCountry.getPutBody(z);
    }

    public final Map<String, Object> getPutBody(boolean withIdentifier) {
        return INSTANCE.getPutBody(this, withIdentifier);
    }

    /* compiled from: TaxCountry.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R,\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/legacy/TaxCountry$Response;", "", "<init>", "()V", "taxResidencies", "", "Lcom/moneyfarm/data/legacy/TaxCountry;", "getTaxResidencies$annotations", "getTaxResidencies", "()Ljava/util/List;", "setTaxResidencies", "(Ljava/util/List;)V", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Response {

        @SerializedName("items")
        private List<TaxCountry> taxResidencies;

        @SerialName("items")
        public static /* synthetic */ void getTaxResidencies$annotations() {
        }

        public final List<TaxCountry> getTaxResidencies() {
            return this.taxResidencies;
        }

        public final void setTaxResidencies(List<TaxCountry> list) {
            this.taxResidencies = list;
        }
    }

    /* compiled from: TaxCountry.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\rJ\u0006\u0010\u001f\u001a\u00020 J\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R(\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010\u0013\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R&\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R&\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R&\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/legacy/TaxCountry$Identifier;", "", "<init>", "()V", "seen0", "", "id", "validation", "", "type", "value", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getValidation$annotations", "getValidation", "()Ljava/lang/String;", "setValidation", "(Ljava/lang/String;)V", "getType$annotations", "getType", "setType", "getValue$annotations", "getValue", "setValue", "isValid", "", "getPutBody", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Companion", "$serializer", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final class Identifier {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("id")
        private Integer id;

        @SerializedName("type")
        private String type;

        @SerializedName("validation")
        private String validation;

        @SerializedName("value")
        private String value;

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getType$annotations() {
        }

        @SerialName("validation")
        public static /* synthetic */ void getValidation$annotations() {
        }

        @SerialName("value")
        public static /* synthetic */ void getValue$annotations() {
        }

        public Identifier() {
        }

        public /* synthetic */ Identifier(int i, Integer num, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.id = null;
            } else {
                this.id = num;
            }
            if ((i & 2) == 0) {
                this.validation = null;
            } else {
                this.validation = str;
            }
            if ((i & 4) == 0) {
                this.type = null;
            } else {
                this.type = str2;
            }
            if ((i & 8) == 0) {
                this.value = null;
            } else {
                this.value = str3;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Identifier self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.id);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.validation != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.validation);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.type != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.type);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.value == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.value);
        }

        /* compiled from: TaxCountry.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/legacy/TaxCountry$Identifier$Companion;", "", "<init>", "()V", "getPutBody", "", "", "item", "Lcom/moneyfarm/data/legacy/TaxCountry$Identifier;", "serializer", "Lkotlinx/serialization/KSerializer;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Identifier> serializer() {
                return TaxCountry$Identifier$$serializer.INSTANCE;
            }

            public final Map<String, Object> getPutBody(Identifier item) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (item != null) {
                    linkedHashMap.put("type", item.getType());
                    linkedHashMap.put("value", item.getValue());
                }
                return linkedHashMap;
            }
        }

        public final Integer getId() {
            return this.id;
        }

        public final void setId(Integer num) {
            this.id = num;
        }

        public final String getValidation() {
            return this.validation;
        }

        public final void setValidation(String str) {
            this.validation = str;
        }

        public final String getType() {
            return this.type;
        }

        public final void setType(String str) {
            this.type = str;
        }

        public final String getValue() {
            return this.value;
        }

        public final void setValue(String str) {
            this.value = str;
        }

        public final boolean isValid() {
            String str = this.value;
            return str != null && (StringsKt.isBlank(str) ^ true) && read.isValid(this.value, this.validation);
        }

        public final Map<String, Object> getPutBody() {
            return INSTANCE.getPutBody(this);
        }
    }
}
