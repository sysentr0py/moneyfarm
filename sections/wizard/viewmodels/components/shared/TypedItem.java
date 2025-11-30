package com.moneyfarm.sections.wizard.viewmodels.components.shared;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.BookACallContext;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: TypedItem.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 92\u00020\u0001:\u00046789B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BS\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0002\u0010\u0011J\u0012\u0010*\u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0002J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R&\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR,\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b#\u0010\u0003\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001eR&\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 ¨\u0006:"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem;", "", "<init>", "()V", "seen0", "", "type", "Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Type;", "style", "Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Style;", "mValue", "", "mValues", "", "format", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Type;Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Style;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "getType", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Type;", "setType", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Type;)V", "getStyle$annotations", "getStyle", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Style;", "setStyle", "(Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Style;)V", "getMValue$annotations", "getMValue", "()Ljava/lang/String;", "setMValue", "(Ljava/lang/String;)V", "value", "getValue", "getMValues$annotations", "getMValues", "()Ljava/util/List;", "setMValues", "(Ljava/util/List;)V", "values", "getValues", "info", "getFormat$annotations", "getFormat", "setFormat", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "Type", "Style", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes11.dex */
public final class TypedItem {

    @SerializedName("format")
    private String format;

    @SerializedName("value")
    private String mValue;

    @SerializedName("values")
    private List<String> mValues;

    @SerializedName("style")
    private Style style;

    @SerializedName("type")
    private Type type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.shared.TypedItem$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TypedItem._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.shared.TypedItem$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = TypedItem._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.shared.TypedItem$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = TypedItem._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), null};

    /* compiled from: TypedItem.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.Generic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.Percent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.Currency.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Type.values().length];
            try {
                iArr2[Type.Raw.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Type.I18n.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Type.Date.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Type.Numeric.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.sections.wizard.viewmodels.components.shared.TypedItem.Type", Type.values(), new String[]{"raw", "i18n", StringLookupFactory.KEY_DATE, "numeric"}, new Annotation[][]{null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.sections.wizard.viewmodels.components.shared.TypedItem.Style", Style.values(), new String[]{BookACallContext.KEY_GENERIC, ProfileMeasurement.UNIT_PERCENT, "currency"}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    @SerialName("format")
    public static /* synthetic */ void getFormat$annotations() {
    }

    @SerialName("value")
    public static /* synthetic */ void getMValue$annotations() {
    }

    @SerialName("values")
    public static /* synthetic */ void getMValues$annotations() {
    }

    @SerialName("style")
    public static /* synthetic */ void getStyle$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* compiled from: TypedItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TypedItem> serializer() {
            return TypedItem$$serializer.INSTANCE;
        }
    }

    public TypedItem() {
    }

    public /* synthetic */ TypedItem(int i, Type type, Style style, String str, List list, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.type = null;
        } else {
            this.type = type;
        }
        if ((i & 2) == 0) {
            this.style = null;
        } else {
            this.style = style;
        }
        if ((i & 4) == 0) {
            this.mValue = null;
        } else {
            this.mValue = str;
        }
        if ((i & 8) == 0) {
            this.mValues = null;
        } else {
            this.mValues = list;
        }
        if ((i & 16) == 0) {
            this.format = null;
        } else {
            this.format = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_playStoreRelease(TypedItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.style != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.style);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.mValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.mValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.mValues != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.mValues);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.format == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.format);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TypedItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Type;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Raw", "I18n", HttpHeaders.DATE, "Numeric", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Type implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String key;

        @SerializedName("raw")
        @SerialName("raw")
        public static final Type Raw = new Type("Raw", 0, "raw");

        @SerializedName("i18n")
        @SerialName("i18n")
        public static final Type I18n = new Type("I18n", 1, "i18n");

        @SerializedName(StringLookupFactory.KEY_DATE)
        @SerialName(StringLookupFactory.KEY_DATE)
        public static final Type Date = new Type(HttpHeaders.DATE, 2, StringLookupFactory.KEY_DATE);

        @SerializedName("numeric")
        @SerialName("numeric")
        public static final Type Numeric = new Type("Numeric", 3, "numeric");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Raw, I18n, Date, Numeric};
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
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TypedItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/shared/TypedItem$Style;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Generic", "Percent", "Currency", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Style implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        private final String key;

        @SerializedName(BookACallContext.KEY_GENERIC)
        @SerialName(BookACallContext.KEY_GENERIC)
        public static final Style Generic = new Style("Generic", 0, BookACallContext.KEY_GENERIC);

        @SerializedName(ProfileMeasurement.UNIT_PERCENT)
        @SerialName(ProfileMeasurement.UNIT_PERCENT)
        public static final Style Percent = new Style("Percent", 1, ProfileMeasurement.UNIT_PERCENT);

        @SerializedName("currency")
        @SerialName("currency")
        public static final Style Currency = new Style("Currency", 2, "currency");

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Generic, Percent, Currency};
        }

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        private Style(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final Type getType() {
        return this.type;
    }

    public final void setType(Type type) {
        this.type = type;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final String getMValue() {
        return this.mValue;
    }

    public final void setMValue(String str) {
        this.mValue = str;
    }

    public final String getValue() {
        String str = this.mValue;
        if (str != null) {
            return info(str);
        }
        return null;
    }

    public final List<String> getMValues() {
        return this.mValues;
    }

    public final void setMValues(List<String> list) {
        this.mValues = list;
    }

    public final String getValues() {
        List<String> list = this.mValues;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String info = info((String) it.next());
            if (info != null) {
                arrayList.add(info);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, ", ", null, null, 0, null, null, 62, null);
    }

    private final String info(String value) {
        String str = value;
        Type type = this.type;
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            return str;
        }
        if (i == 2) {
            return MfS.INSTANCE.smithers(str, new MfSParam[0]);
        }
        if (i == 3) {
            return MfStringUtils.INSTANCE.formatDateLong(MfStringUtils.INSTANCE.parseServerDate(str));
        }
        if (i != 4) {
            return null;
        }
        Double valueOf = StringsKt.toLongOrNull(str) != null ? Double.valueOf(r2.longValue()) : StringsKt.toDoubleOrNull(str);
        if (valueOf != null) {
            double doubleValue = valueOf.doubleValue();
            Style style = this.style;
            int i2 = style != null ? WhenMappings.$EnumSwitchMapping$0[style.ordinal()] : -1;
            if (i2 != 1) {
                if (i2 == 2) {
                    str = MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(doubleValue), false, 2, null);
                } else {
                    str = i2 != 3 ? null : MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, new BigDecimal(String.valueOf(doubleValue)), false, null, 6, null);
                }
            }
            return str == null ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : str;
        }
        return InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
    }

    public final String getFormat() {
        return this.format;
    }

    public final void setFormat(String str) {
        this.format = str;
    }
}
