package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionDetailsEntryUIModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002$%B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\rJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003JF\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel;", "", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "value", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value;", "style", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$ValueStyle;", "info", "Lkotlin/Pair;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$ValueStyle;Lkotlin/Pair;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getValue", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value;", "getStyle", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$ValueStyle;", "getInfo", "()Lkotlin/Pair;", "component1", "component1-JxLJQgU", "component2", "component3", "component4", "copy", "copy-Wmx-dr0", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$ValueStyle;Lkotlin/Pair;)Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Value", "ValueStyle", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class CorporateActionDetailsEntryUIModel {
    public static final int $stable = 0;
    private final Pair<MfSSmithersKey, MfSSmithersKey> info;
    private final String label;
    private final ValueStyle style;
    private final Value value;

    public /* synthetic */ CorporateActionDetailsEntryUIModel(String str, Value value, ValueStyle valueStyle, Pair pair, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, value, valueStyle, pair);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: copy-Wmx-dr0$default, reason: not valid java name */
    public static /* synthetic */ CorporateActionDetailsEntryUIModel m19062copyWmxdr0$default(CorporateActionDetailsEntryUIModel corporateActionDetailsEntryUIModel, String str, Value value, ValueStyle valueStyle, Pair pair, int i, Object obj) {
        if ((i & 1) != 0) {
            str = corporateActionDetailsEntryUIModel.label;
        }
        if ((i & 2) != 0) {
            value = corporateActionDetailsEntryUIModel.value;
        }
        if ((i & 4) != 0) {
            valueStyle = corporateActionDetailsEntryUIModel.style;
        }
        if ((i & 8) != 0) {
            pair = corporateActionDetailsEntryUIModel.info;
        }
        return corporateActionDetailsEntryUIModel.m19064copyWmxdr0(str, value, valueStyle, pair);
    }

    /* renamed from: component1-JxLJQgU, reason: not valid java name and from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final Value getValue() {
        return this.value;
    }

    /* renamed from: component3, reason: from getter */
    public final ValueStyle getStyle() {
        return this.style;
    }

    public final Pair<MfSSmithersKey, MfSSmithersKey> component4() {
        return this.info;
    }

    /* renamed from: copy-Wmx-dr0, reason: not valid java name */
    public final CorporateActionDetailsEntryUIModel m19064copyWmxdr0(String label, Value value, ValueStyle style, Pair<MfSSmithersKey, MfSSmithersKey> info) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(style, "style");
        return new CorporateActionDetailsEntryUIModel(label, value, style, info, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionDetailsEntryUIModel)) {
            return false;
        }
        CorporateActionDetailsEntryUIModel corporateActionDetailsEntryUIModel = (CorporateActionDetailsEntryUIModel) other;
        return MfSSmithersKey.m12706equalsimpl0(this.label, corporateActionDetailsEntryUIModel.label) && Intrinsics.areEqual(this.value, corporateActionDetailsEntryUIModel.value) && this.style == corporateActionDetailsEntryUIModel.style && Intrinsics.areEqual(this.info, corporateActionDetailsEntryUIModel.info);
    }

    public int hashCode() {
        int m12707hashCodeimpl = ((((MfSSmithersKey.m12707hashCodeimpl(this.label) * 31) + this.value.hashCode()) * 31) + this.style.hashCode()) * 31;
        Pair<MfSSmithersKey, MfSSmithersKey> pair = this.info;
        return m12707hashCodeimpl + (pair == null ? 0 : pair.hashCode());
    }

    public String toString() {
        return "CorporateActionDetailsEntryUIModel(label=" + MfSSmithersKey.m12708toStringimpl(this.label) + ", value=" + this.value + ", style=" + this.style + ", info=" + this.info + ")";
    }

    private CorporateActionDetailsEntryUIModel(String label, Value value, ValueStyle style, Pair<MfSSmithersKey, MfSSmithersKey> pair) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(style, "style");
        this.label = label;
        this.value = value;
        this.style = style;
        this.info = pair;
    }

    public /* synthetic */ CorporateActionDetailsEntryUIModel(String str, Value value, ValueStyle valueStyle, Pair pair, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, value, (i & 4) != 0 ? ValueStyle.Regular : valueStyle, (i & 8) != 0 ? null : pair, null);
    }

    public final Pair<MfSSmithersKey, MfSSmithersKey> getInfo() {
        return this.info;
    }

    /* renamed from: getLabel-JxLJQgU, reason: not valid java name */
    public final String m19065getLabelJxLJQgU() {
        return this.label;
    }

    public final ValueStyle getStyle() {
        return this.style;
    }

    public final Value getValue() {
        return this.value;
    }

    /* compiled from: CorporateActionDetailsEntryUIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value;", "", "Smithers", "Raw", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value$Raw;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value$Smithers;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Value {

        /* compiled from: CorporateActionDetailsEntryUIModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\b\u0010\u0005J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value$Smithers;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value;", "_value", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "invoke", "invoke-JxLJQgU", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class Smithers implements Value {
            private final String _value;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Smithers m19074boximpl(String str) {
                return new Smithers(str);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static String m19075constructorimpl(String _value) {
                Intrinsics.checkNotNullParameter(_value, "_value");
                return _value;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19076equalsimpl(String str, Object obj) {
                return (obj instanceof Smithers) && MfSSmithersKey.m12706equalsimpl0(str, ((Smithers) obj).get_value());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19077equalsimpl0(String str, String str2) {
                return MfSSmithersKey.m12706equalsimpl0(str, str2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19078hashCodeimpl(String str) {
                return MfSSmithersKey.m12707hashCodeimpl(str);
            }

            /* renamed from: invoke-JxLJQgU, reason: not valid java name */
            public static final String m19079invokeJxLJQgU(String str) {
                return str;
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19080toStringimpl(String str) {
                return "Smithers(_value=" + MfSSmithersKey.m12708toStringimpl(str) + ")";
            }

            public boolean equals(Object obj) {
                return m19076equalsimpl(this._value, obj);
            }

            public int hashCode() {
                return m19078hashCodeimpl(this._value);
            }

            public String toString() {
                return m19080toStringimpl(this._value);
            }

            /* renamed from: unbox-impl, reason: not valid java name and from getter */
            public final /* synthetic */ String get_value() {
                return this._value;
            }

            private /* synthetic */ Smithers(String str) {
                this._value = str;
            }
        }

        /* compiled from: CorporateActionDetailsEntryUIModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value$Raw;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$Value;", "_value", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "invoke", "invoke-impl", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class Raw implements Value {
            private final String _value;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Raw m19066boximpl(String str) {
                return new Raw(str);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static String m19067constructorimpl(String _value) {
                Intrinsics.checkNotNullParameter(_value, "_value");
                return _value;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19068equalsimpl(String str, Object obj) {
                return (obj instanceof Raw) && Intrinsics.areEqual(str, ((Raw) obj).get_value());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19069equalsimpl0(String str, String str2) {
                return Intrinsics.areEqual(str, str2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19070hashCodeimpl(String str) {
                return str.hashCode();
            }

            /* renamed from: invoke-impl, reason: not valid java name */
            public static final String m19071invokeimpl(String str) {
                return str;
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19072toStringimpl(String str) {
                return "Raw(_value=" + str + ")";
            }

            public boolean equals(Object obj) {
                return m19068equalsimpl(this._value, obj);
            }

            public int hashCode() {
                return m19070hashCodeimpl(this._value);
            }

            public String toString() {
                return m19072toStringimpl(this._value);
            }

            /* renamed from: unbox-impl, reason: not valid java name and from getter */
            public final /* synthetic */ String get_value() {
                return this._value;
            }

            private /* synthetic */ Raw(String str) {
                this._value = str;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CorporateActionDetailsEntryUIModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsEntryUIModel$ValueStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Positive", "Info", "Regular", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ValueStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ValueStyle[] $VALUES;
        public static final ValueStyle Positive = new ValueStyle("Positive", 0);
        public static final ValueStyle Info = new ValueStyle("Info", 1);
        public static final ValueStyle Regular = new ValueStyle("Regular", 2);

        private static final /* synthetic */ ValueStyle[] $values() {
            return new ValueStyle[]{Positive, Info, Regular};
        }

        public static EnumEntries<ValueStyle> getEntries() {
            return $ENTRIES;
        }

        public static ValueStyle valueOf(String str) {
            return (ValueStyle) Enum.valueOf(ValueStyle.class, str);
        }

        public static ValueStyle[] values() {
            return (ValueStyle[]) $VALUES.clone();
        }

        static {
            ValueStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ValueStyle(String str, int i) {
        }
    }
}
