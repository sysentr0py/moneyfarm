package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.AnySerializer;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: WizardDependency.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0004()*+B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001c\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u001aJ-\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\nHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardDependency;", "", "field", "", "ruleSets", "", "Lcom/moneyfarm/data/legacy/WizardDependency$RuleSet;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getField$annotations", "()V", "getField", "()Ljava/lang/String;", "getRuleSets$data_playStoreRelease$annotations", "getRuleSets$data_playStoreRelease", "()Ljava/util/List;", "validate", "", "value", "component1", "component2", "component2$data_playStoreRelease", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "RuleType", "RuleSet", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class WizardDependency {

    @SerializedName("field")
    private final String field;

    @SerializedName("ruleSets")
    private final List<List<RuleSet>> ruleSets;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.WizardDependency$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = WizardDependency._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* compiled from: WizardDependency.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RuleType.values().length];
            try {
                iArr[RuleType.Contains.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RuleType.EqualsTo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RuleType.IsContainedIn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RuleType.IsEmpty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RuleType.Never.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WizardDependency() {
        this((String) null, (List) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(new ArrayListSerializer(WizardDependency$RuleSet$$serializer.INSTANCE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WizardDependency copy$default(WizardDependency wizardDependency, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wizardDependency.field;
        }
        if ((i & 2) != 0) {
            list = wizardDependency.ruleSets;
        }
        return wizardDependency.copy(str, list);
    }

    @SerialName("field")
    public static /* synthetic */ void getField$annotations() {
    }

    @SerialName("ruleSets")
    public static /* synthetic */ void getRuleSets$data_playStoreRelease$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getField() {
        return this.field;
    }

    public final List<List<RuleSet>> component2$data_playStoreRelease() {
        return this.ruleSets;
    }

    public final WizardDependency copy(String field, List<? extends List<RuleSet>> ruleSets) {
        return new WizardDependency(field, ruleSets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WizardDependency)) {
            return false;
        }
        WizardDependency wizardDependency = (WizardDependency) other;
        return Intrinsics.areEqual(this.field, wizardDependency.field) && Intrinsics.areEqual(this.ruleSets, wizardDependency.ruleSets);
    }

    public int hashCode() {
        String str = this.field;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<List<RuleSet>> list = this.ruleSets;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "WizardDependency(field=" + this.field + ", ruleSets=" + this.ruleSets + ")";
    }

    /* compiled from: WizardDependency.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardDependency$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/WizardDependency;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WizardDependency> serializer() {
            return WizardDependency$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WizardDependency(int i, String str, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.field = null;
        } else {
            this.field = str;
        }
        if ((i & 2) == 0) {
            this.ruleSets = null;
        } else {
            this.ruleSets = list;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(WizardDependency self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.field != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.field);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.ruleSets == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.ruleSets);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WizardDependency(String str, List<? extends List<RuleSet>> list) {
        this.field = str;
        this.ruleSets = list;
    }

    public /* synthetic */ WizardDependency(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
    }

    public final String getField() {
        return this.field;
    }

    public final List<List<RuleSet>> getRuleSets$data_playStoreRelease() {
        return this.ruleSets;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: WizardDependency.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardDependency$RuleType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Contains", "EqualsTo", "IsContainedIn", "IsEmpty", "Never", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RuleType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RuleType[] $VALUES;
        public static final RuleType Contains = new RuleType("Contains", 0, "contains");
        public static final RuleType EqualsTo = new RuleType("EqualsTo", 1, "equalsTo");
        public static final RuleType IsContainedIn = new RuleType("IsContainedIn", 2, "isContainedIn");
        public static final RuleType IsEmpty = new RuleType("IsEmpty", 3, "isEmpty");
        public static final RuleType Never = new RuleType("Never", 4, "never");
        private final String key;

        private static final /* synthetic */ RuleType[] $values() {
            return new RuleType[]{Contains, EqualsTo, IsContainedIn, IsEmpty, Never};
        }

        public static EnumEntries<RuleType> getEntries() {
            return $ENTRIES;
        }

        public static RuleType valueOf(String str) {
            return (RuleType) Enum.valueOf(RuleType.class, str);
        }

        public static RuleType[] values() {
            return (RuleType[]) $VALUES.clone();
        }

        private RuleType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            RuleType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: WizardDependency.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u001c\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002J\u0017\u0010\u0017\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\u0018J\u0017\u0010\u0019\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\u001cJ\u0017\u0010\u001d\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0012¨\u00060"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardDependency$RuleSet;", "", "rule", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRule$annotations", "()V", "getRule", "()Ljava/lang/String;", "getValue$annotations", "getValue", "()Ljava/lang/Object;", "checkNumber", "", "l", "r", "contains", "contains$data_playStoreRelease", "equalsTo", "equalsTo$data_playStoreRelease", "isContainedIn", "isContainedIn$data_playStoreRelease", "isEmpty", "isEmpty$data_playStoreRelease", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class RuleSet {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("rule")
        private final String rule;

        @SerializedName("value")
        private final Object value;

        public static /* synthetic */ RuleSet copy$default(RuleSet ruleSet, String str, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = ruleSet.rule;
            }
            if ((i & 2) != 0) {
                obj = ruleSet.value;
            }
            return ruleSet.copy(str, obj);
        }

        @SerialName("rule")
        public static /* synthetic */ void getRule$annotations() {
        }

        @SerialName("value")
        @Serializable(with = AnySerializer.class)
        public static /* synthetic */ void getValue$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getRule() {
            return this.rule;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

        public final RuleSet copy(String rule, Object value) {
            Intrinsics.checkNotNullParameter(rule, "rule");
            return new RuleSet(rule, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RuleSet)) {
                return false;
            }
            RuleSet ruleSet = (RuleSet) other;
            return Intrinsics.areEqual(this.rule, ruleSet.rule) && Intrinsics.areEqual(this.value, ruleSet.value);
        }

        public int hashCode() {
            int hashCode = this.rule.hashCode() * 31;
            Object obj = this.value;
            return hashCode + (obj == null ? 0 : obj.hashCode());
        }

        public String toString() {
            return "RuleSet(rule=" + this.rule + ", value=" + this.value + ")";
        }

        /* compiled from: WizardDependency.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/WizardDependency$RuleSet$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/WizardDependency$RuleSet;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<RuleSet> serializer() {
                return WizardDependency$RuleSet$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ RuleSet(int i, String str, Object obj, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, WizardDependency$RuleSet$$serializer.INSTANCE.getDescriptor());
            }
            this.rule = str;
            this.value = obj;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(RuleSet self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.rule);
            output.encodeNullableSerializableElement(serialDesc, 1, AnySerializer.INSTANCE, self.value);
        }

        public RuleSet(String rule, Object obj) {
            Intrinsics.checkNotNullParameter(rule, "rule");
            this.rule = rule;
            this.value = obj;
        }

        public final String getRule() {
            return this.rule;
        }

        public final Object getValue() {
            return this.value;
        }

        private final boolean checkNumber(Object l, Object r) {
            return (l instanceof Number) && (r instanceof Number) && !Intrinsics.areEqual(l.getClass(), r.getClass()) && ((Number) l).doubleValue() == ((Number) r).doubleValue();
        }

        public final boolean contains$data_playStoreRelease(Object value) {
            Collection collection = value instanceof Collection ? (Collection) value : null;
            if (collection == null) {
                return false;
            }
            if (collection.contains(this.value)) {
                return true;
            }
            Collection collection2 = collection;
            if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (checkNumber(this.value, it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final boolean equalsTo$data_playStoreRelease(Object value) {
            return Intrinsics.areEqual(this.value, value) || checkNumber(value, this.value);
        }

        public final boolean isContainedIn$data_playStoreRelease(Object value) {
            Object obj = this.value;
            Collection collection = obj instanceof Collection ? (Collection) obj : null;
            if (collection == null) {
                return false;
            }
            if (collection.contains(value)) {
                return true;
            }
            Collection collection2 = collection;
            if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (checkNumber(value, it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final boolean isEmpty$data_playStoreRelease(Object value) {
            if (value == null) {
                return true;
            }
            if (value instanceof String) {
                return StringsKt.isBlank((CharSequence) value);
            }
            if (value instanceof List) {
                if (!((List) value).isEmpty()) {
                    Iterable iterable = (Iterable) value;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            if (it.next() != null) {
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
            if (!(value instanceof Map)) {
                if (value instanceof Boolean) {
                    return Intrinsics.areEqual(value, (Object) false);
                }
                return false;
            }
            Map map = (Map) value;
            if (!map.isEmpty() && !map.isEmpty()) {
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    if (((Map.Entry) it2.next()).getValue() != null) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public final boolean validate(Object value) {
        RuleType ruleType;
        boolean contains$data_playStoreRelease;
        List<List<RuleSet>> list = this.ruleSets;
        if (list == null) {
            return true;
        }
        List<List<RuleSet>> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<RuleSet> list3 = (List) it.next();
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (RuleSet ruleSet : list3) {
                    String rule = ruleSet.getRule();
                    RuleType[] values = RuleType.values();
                    int length = values.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            ruleType = null;
                            break;
                        }
                        ruleType = values[i];
                        RuleType ruleType2 = ruleType;
                        if (rule != null && StringsKt.equals(rule, ruleType2.getKey(), true)) {
                            break;
                        }
                        i++;
                    }
                    RuleType ruleType3 = ruleType;
                    int i2 = ruleType3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ruleType3.ordinal()];
                    if (i2 == 1) {
                        contains$data_playStoreRelease = ruleSet.contains$data_playStoreRelease(value);
                    } else if (i2 == 2) {
                        contains$data_playStoreRelease = ruleSet.equalsTo$data_playStoreRelease(value);
                    } else if (i2 == 3) {
                        contains$data_playStoreRelease = ruleSet.isContainedIn$data_playStoreRelease(value);
                    } else {
                        contains$data_playStoreRelease = i2 != 4 ? false : ruleSet.isEmpty$data_playStoreRelease(value);
                    }
                    if (!contains$data_playStoreRelease) {
                        break;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
