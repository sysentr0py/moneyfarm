package com.moneyfarm.data.legacy;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.legacy.StaticFeesData;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.data.publicApi.InvestmentAllocationKt;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: StaticFeesData.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u0000 42\u00020\u0001:\t,-./01234B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J-\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\fHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0019¨\u00065"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData;", "", "vat", "Lcom/moneyfarm/data/legacy/StaticFeesData$Vat;", "fees", "", "Lcom/moneyfarm/data/legacy/StaticFeesData$Fee;", "custody", "Lcom/moneyfarm/data/legacy/StaticFeesData$Custody;", "<init>", "(Lcom/moneyfarm/data/legacy/StaticFeesData$Vat;Ljava/util/List;Lcom/moneyfarm/data/legacy/StaticFeesData$Custody;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/legacy/StaticFeesData$Vat;Ljava/util/List;Lcom/moneyfarm/data/legacy/StaticFeesData$Custody;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVat$annotations", "()V", "getVat", "()Lcom/moneyfarm/data/legacy/StaticFeesData$Vat;", "getFees$annotations", "getFees", "()Ljava/util/List;", "getCustody$annotations", "getCustody", "()Lcom/moneyfarm/data/legacy/StaticFeesData$Custody;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "CalculationType", "Frequency", "Vat", "Fee", "Custody", "Bracket", "MinimumFlatAmount", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class StaticFeesData {

    @SerializedName("custody")
    private final Custody custody;

    @SerializedName("feeDetails")
    private final List<Fee> fees;

    @SerializedName("vat")
    private final Vat vat;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = StaticFeesData._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StaticFeesData$Fee$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StaticFeesData copy$default(StaticFeesData staticFeesData, Vat vat, List list, Custody custody, int i, Object obj) {
        if ((i & 1) != 0) {
            vat = staticFeesData.vat;
        }
        if ((i & 2) != 0) {
            list = staticFeesData.fees;
        }
        if ((i & 4) != 0) {
            custody = staticFeesData.custody;
        }
        return staticFeesData.copy(vat, list, custody);
    }

    @SerialName("custody")
    public static /* synthetic */ void getCustody$annotations() {
    }

    @SerialName("feeDetails")
    public static /* synthetic */ void getFees$annotations() {
    }

    @SerialName("vat")
    public static /* synthetic */ void getVat$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Vat getVat() {
        return this.vat;
    }

    public final List<Fee> component2() {
        return this.fees;
    }

    /* renamed from: component3, reason: from getter */
    public final Custody getCustody() {
        return this.custody;
    }

    public final StaticFeesData copy(Vat vat, List<Fee> fees, Custody custody) {
        Intrinsics.checkNotNullParameter(vat, "vat");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(custody, "custody");
        return new StaticFeesData(vat, fees, custody);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticFeesData)) {
            return false;
        }
        StaticFeesData staticFeesData = (StaticFeesData) other;
        return Intrinsics.areEqual(this.vat, staticFeesData.vat) && Intrinsics.areEqual(this.fees, staticFeesData.fees) && Intrinsics.areEqual(this.custody, staticFeesData.custody);
    }

    public int hashCode() {
        return (((this.vat.hashCode() * 31) + this.fees.hashCode()) * 31) + this.custody.hashCode();
    }

    public String toString() {
        return "StaticFeesData(vat=" + this.vat + ", fees=" + this.fees + ", custody=" + this.custody + ")";
    }

    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<StaticFeesData> serializer() {
            return StaticFeesData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ StaticFeesData(int i, Vat vat, List list, Custody custody, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, StaticFeesData$$serializer.INSTANCE.getDescriptor());
        }
        this.vat = vat;
        this.fees = list;
        this.custody = custody;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(StaticFeesData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, StaticFeesData$Vat$$serializer.INSTANCE, self.vat);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.fees);
        output.encodeSerializableElement(serialDesc, 2, StaticFeesData$Custody$$serializer.INSTANCE, self.custody);
    }

    public StaticFeesData(Vat vat, List<Fee> fees, Custody custody) {
        Intrinsics.checkNotNullParameter(vat, "vat");
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(custody, "custody");
        this.vat = vat;
        this.fees = fees;
        this.custody = custody;
    }

    public final Vat getVat() {
        return this.vat;
    }

    public final List<Fee> getFees() {
        return this.fees;
    }

    public final Custody getCustody() {
        return this.custody;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;", "", "<init>", "(Ljava/lang/String;I)V", "Percentage", "Fixed", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CalculationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CalculationType[] $VALUES;

        @SerializedName("percentage")
        @SerialName("percentage")
        public static final CalculationType Percentage = new CalculationType("Percentage", 0);

        @SerializedName(InvestmentAllocationKt.FIXED_KEY)
        @SerialName(InvestmentAllocationKt.FIXED_KEY)
        public static final CalculationType Fixed = new CalculationType("Fixed", 1);

        private static final /* synthetic */ CalculationType[] $values() {
            return new CalculationType[]{Percentage, Fixed};
        }

        public static EnumEntries<CalculationType> getEntries() {
            return $ENTRIES;
        }

        public static CalculationType valueOf(String str) {
            return (CalculationType) Enum.valueOf(CalculationType.class, str);
        }

        public static CalculationType[] values() {
            return (CalculationType[]) $VALUES.clone();
        }

        private CalculationType(String str, int i) {
        }

        static {
            CalculationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", "", "<init>", "(Ljava/lang/String;I)V", "Monthly", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Frequency {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Frequency[] $VALUES;

        @SerializedName("monthly")
        @SerialName("monthly")
        public static final Frequency Monthly = new Frequency("Monthly", 0);

        private static final /* synthetic */ Frequency[] $values() {
            return new Frequency[]{Monthly};
        }

        public static EnumEntries<Frequency> getEntries() {
            return $ENTRIES;
        }

        public static Frequency valueOf(String str) {
            return (Frequency) Enum.valueOf(Frequency.class, str);
        }

        public static Frequency[] values() {
            return (Frequency[]) $VALUES.clone();
        }

        private Frequency(String str, int i) {
        }

        static {
            Frequency[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Vat;", "", "included", "", "vatRate", "", "<init>", "(ZD)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIncluded$annotations", "()V", "getIncluded", "()Z", "getVatRate$annotations", "getVatRate", "()D", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Vat {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("included")
        private final boolean included;

        @SerializedName("vatRate")
        private final double vatRate;

        public static /* synthetic */ Vat copy$default(Vat vat, boolean z, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                z = vat.included;
            }
            if ((i & 2) != 0) {
                d = vat.vatRate;
            }
            return vat.copy(z, d);
        }

        @SerialName("included")
        public static /* synthetic */ void getIncluded$annotations() {
        }

        @SerialName("vatRate")
        public static /* synthetic */ void getVatRate$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIncluded() {
            return this.included;
        }

        /* renamed from: component2, reason: from getter */
        public final double getVatRate() {
            return this.vatRate;
        }

        public final Vat copy(boolean included, double vatRate) {
            return new Vat(included, vatRate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Vat)) {
                return false;
            }
            Vat vat = (Vat) other;
            return this.included == vat.included && Double.compare(this.vatRate, vat.vatRate) == 0;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.included) * 31) + Double.hashCode(this.vatRate);
        }

        public String toString() {
            return "Vat(included=" + this.included + ", vatRate=" + this.vatRate + ")";
        }

        /* compiled from: StaticFeesData.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Vat$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData$Vat;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Vat> serializer() {
                return StaticFeesData$Vat$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Vat(int i, boolean z, double d, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, StaticFeesData$Vat$$serializer.INSTANCE.getDescriptor());
            }
            this.included = z;
            this.vatRate = d;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Vat self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeBooleanElement(serialDesc, 0, self.included);
            output.encodeDoubleElement(serialDesc, 1, self.vatRate);
        }

        public Vat(boolean z, double d) {
            this.included = z;
            this.vatRate = d;
        }

        public final boolean getIncluded() {
            return this.included;
        }

        public final double getVatRate() {
            return this.vatRate;
        }
    }

    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\rHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Fee;", "", "investmentStyle", "", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "allocationStrategy", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "brackets", "", "Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket;", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/Set;Ljava/util/Set;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvestmentStyle$annotations", "()V", "getInvestmentStyle", "()Ljava/util/Set;", "getAllocationStrategy$annotations", "getAllocationStrategy", "getBrackets$annotations", "getBrackets", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Fee {

        @SerializedName("allocationStrategy")
        private final Set<InvestmentAllocation> allocationStrategy;

        @SerializedName("feeBrackets")
        private final List<Bracket> brackets;

        @SerializedName("investmentStyle")
        private final Set<InvestmentStyle> investmentStyle;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$Fee$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = StaticFeesData.Fee._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$Fee$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = StaticFeesData.Fee._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$Fee$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = StaticFeesData.Fee._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new LinkedHashSetSerializer(InvestmentStyle.INSTANCE.serializer());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new LinkedHashSetSerializer(EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.InvestmentAllocation", InvestmentAllocation.values(), new String[]{InvestmentAllocationKt.FIXED_KEY, InvestmentAllocationKt.MANAGED_KEY, InvestmentAllocationKt.MANAGED_COMPONENTS_KEY}, new Annotation[][]{null, null, null}, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ArrayListSerializer(StaticFeesData$Bracket$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Fee copy$default(Fee fee, Set set, Set set2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                set = fee.investmentStyle;
            }
            if ((i & 2) != 0) {
                set2 = fee.allocationStrategy;
            }
            if ((i & 4) != 0) {
                list = fee.brackets;
            }
            return fee.copy(set, set2, list);
        }

        @SerialName("allocationStrategy")
        public static /* synthetic */ void getAllocationStrategy$annotations() {
        }

        @SerialName("feeBrackets")
        public static /* synthetic */ void getBrackets$annotations() {
        }

        @SerialName("investmentStyle")
        public static /* synthetic */ void getInvestmentStyle$annotations() {
        }

        public final Set<InvestmentStyle> component1() {
            return this.investmentStyle;
        }

        public final Set<InvestmentAllocation> component2() {
            return this.allocationStrategy;
        }

        public final List<Bracket> component3() {
            return this.brackets;
        }

        public final Fee copy(Set<? extends InvestmentStyle> investmentStyle, Set<? extends InvestmentAllocation> allocationStrategy, List<Bracket> brackets) {
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(allocationStrategy, "allocationStrategy");
            Intrinsics.checkNotNullParameter(brackets, "brackets");
            return new Fee(investmentStyle, allocationStrategy, brackets);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fee)) {
                return false;
            }
            Fee fee = (Fee) other;
            return Intrinsics.areEqual(this.investmentStyle, fee.investmentStyle) && Intrinsics.areEqual(this.allocationStrategy, fee.allocationStrategy) && Intrinsics.areEqual(this.brackets, fee.brackets);
        }

        public int hashCode() {
            return (((this.investmentStyle.hashCode() * 31) + this.allocationStrategy.hashCode()) * 31) + this.brackets.hashCode();
        }

        public String toString() {
            return "Fee(investmentStyle=" + this.investmentStyle + ", allocationStrategy=" + this.allocationStrategy + ", brackets=" + this.brackets + ")";
        }

        /* compiled from: StaticFeesData.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Fee$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData$Fee;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Fee> serializer() {
                return StaticFeesData$Fee$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Fee(int i, Set set, Set set2, List list, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, StaticFeesData$Fee$$serializer.INSTANCE.getDescriptor());
            }
            this.investmentStyle = set;
            this.allocationStrategy = set2;
            this.brackets = list;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Fee self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.investmentStyle);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.allocationStrategy);
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.brackets);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Fee(Set<? extends InvestmentStyle> investmentStyle, Set<? extends InvestmentAllocation> allocationStrategy, List<Bracket> brackets) {
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(allocationStrategy, "allocationStrategy");
            Intrinsics.checkNotNullParameter(brackets, "brackets");
            this.investmentStyle = investmentStyle;
            this.allocationStrategy = allocationStrategy;
            this.brackets = brackets;
        }

        public final Set<InvestmentStyle> getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final Set<InvestmentAllocation> getAllocationStrategy() {
            return this.allocationStrategy;
        }

        public final List<Bracket> getBrackets() {
            return this.brackets;
        }
    }

    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0003%&'B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Custody;", "", "feeCalculationType", "Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;", "fee", "Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee;", "<init>", "(Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFeeCalculationType$annotations", "()V", "getFeeCalculationType", "()Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;", "getFee$annotations", "getFee", "()Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Fee", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Custody {

        @SerializedName("fee")
        private final Fee fee;

        @SerializedName("feeCalculationType")
        private final CalculationType feeCalculationType;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$Custody$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = StaticFeesData.Custody._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.legacy.StaticFeesData.CalculationType", CalculationType.values(), new String[]{"percentage", InvestmentAllocationKt.FIXED_KEY}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ Custody copy$default(Custody custody, CalculationType calculationType, Fee fee, int i, Object obj) {
            if ((i & 1) != 0) {
                calculationType = custody.feeCalculationType;
            }
            if ((i & 2) != 0) {
                fee = custody.fee;
            }
            return custody.copy(calculationType, fee);
        }

        @SerialName("fee")
        public static /* synthetic */ void getFee$annotations() {
        }

        @SerialName("feeCalculationType")
        public static /* synthetic */ void getFeeCalculationType$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final CalculationType getFeeCalculationType() {
            return this.feeCalculationType;
        }

        /* renamed from: component2, reason: from getter */
        public final Fee getFee() {
            return this.fee;
        }

        public final Custody copy(CalculationType feeCalculationType, Fee fee) {
            Intrinsics.checkNotNullParameter(feeCalculationType, "feeCalculationType");
            Intrinsics.checkNotNullParameter(fee, "fee");
            return new Custody(feeCalculationType, fee);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Custody)) {
                return false;
            }
            Custody custody = (Custody) other;
            return this.feeCalculationType == custody.feeCalculationType && Intrinsics.areEqual(this.fee, custody.fee);
        }

        public int hashCode() {
            return (this.feeCalculationType.hashCode() * 31) + this.fee.hashCode();
        }

        public String toString() {
            return "Custody(feeCalculationType=" + this.feeCalculationType + ", fee=" + this.fee + ")";
        }

        /* compiled from: StaticFeesData.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData$Custody;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Custody> serializer() {
                return StaticFeesData$Custody$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Custody(int i, CalculationType calculationType, Fee fee, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, StaticFeesData$Custody$$serializer.INSTANCE.getDescriptor());
            }
            this.feeCalculationType = calculationType;
            this.fee = fee;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Custody self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.feeCalculationType);
            output.encodeSerializableElement(serialDesc, 1, StaticFeesData$Custody$Fee$$serializer.INSTANCE, self.fee);
        }

        public Custody(CalculationType feeCalculationType, Fee fee) {
            Intrinsics.checkNotNullParameter(feeCalculationType, "feeCalculationType");
            Intrinsics.checkNotNullParameter(fee, "fee");
            this.feeCalculationType = feeCalculationType;
            this.fee = fee;
        }

        public final CalculationType getFeeCalculationType() {
            return this.feeCalculationType;
        }

        public final Fee getFee() {
            return this.fee;
        }

        /* compiled from: StaticFeesData.kt */
        @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J<\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\fHÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u001c¨\u00063"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee;", "", "frequency", "Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", "rate", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "minimumFlatAmount", "Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount;", "<init>", "(Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/legacy/StaticFeesData$Frequency;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFrequency$annotations", "()V", "getFrequency", "()Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", "getRate$annotations", "getRate", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAmount$annotations", "getAmount", "getMinimumFlatAmount$annotations", "getMinimumFlatAmount", "()Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount;", "component1", "component2", "component3", "component4", "copy", "(Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount;)Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class Fee {

            @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
            private final Double amount;

            @SerializedName("frequency")
            private final Frequency frequency;

            @SerializedName("minimumFlatAmount")
            private final MinimumFlatAmount minimumFlatAmount;

            @SerializedName("rate")
            private final Double rate;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$Custody$Fee$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = StaticFeesData.Custody.Fee._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), null, null, null};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.legacy.StaticFeesData.Frequency", Frequency.values(), new String[]{"monthly"}, new Annotation[][]{null}, null);
            }

            public static /* synthetic */ Fee copy$default(Fee fee, Frequency frequency, Double d, Double d2, MinimumFlatAmount minimumFlatAmount, int i, Object obj) {
                if ((i & 1) != 0) {
                    frequency = fee.frequency;
                }
                if ((i & 2) != 0) {
                    d = fee.rate;
                }
                if ((i & 4) != 0) {
                    d2 = fee.amount;
                }
                if ((i & 8) != 0) {
                    minimumFlatAmount = fee.minimumFlatAmount;
                }
                return fee.copy(frequency, d, d2, minimumFlatAmount);
            }

            @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
            public static /* synthetic */ void getAmount$annotations() {
            }

            @SerialName("frequency")
            public static /* synthetic */ void getFrequency$annotations() {
            }

            @SerialName("minimumFlatAmount")
            public static /* synthetic */ void getMinimumFlatAmount$annotations() {
            }

            @SerialName("rate")
            public static /* synthetic */ void getRate$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final Frequency getFrequency() {
                return this.frequency;
            }

            /* renamed from: component2, reason: from getter */
            public final Double getRate() {
                return this.rate;
            }

            /* renamed from: component3, reason: from getter */
            public final Double getAmount() {
                return this.amount;
            }

            /* renamed from: component4, reason: from getter */
            public final MinimumFlatAmount getMinimumFlatAmount() {
                return this.minimumFlatAmount;
            }

            public final Fee copy(Frequency frequency, Double rate, Double amount, MinimumFlatAmount minimumFlatAmount) {
                Intrinsics.checkNotNullParameter(frequency, "frequency");
                return new Fee(frequency, rate, amount, minimumFlatAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Fee)) {
                    return false;
                }
                Fee fee = (Fee) other;
                return this.frequency == fee.frequency && Intrinsics.areEqual((Object) this.rate, (Object) fee.rate) && Intrinsics.areEqual((Object) this.amount, (Object) fee.amount) && Intrinsics.areEqual(this.minimumFlatAmount, fee.minimumFlatAmount);
            }

            public int hashCode() {
                int hashCode = this.frequency.hashCode() * 31;
                Double d = this.rate;
                int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
                Double d2 = this.amount;
                int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
                MinimumFlatAmount minimumFlatAmount = this.minimumFlatAmount;
                return hashCode3 + (minimumFlatAmount != null ? minimumFlatAmount.hashCode() : 0);
            }

            public String toString() {
                return "Fee(frequency=" + this.frequency + ", rate=" + this.rate + ", amount=" + this.amount + ", minimumFlatAmount=" + this.minimumFlatAmount + ")";
            }

            /* compiled from: StaticFeesData.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData$Custody$Fee;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Fee> serializer() {
                    return StaticFeesData$Custody$Fee$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Fee(int i, Frequency frequency, Double d, Double d2, MinimumFlatAmount minimumFlatAmount, SerializationConstructorMarker serializationConstructorMarker) {
                if (15 != (i & 15)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 15, StaticFeesData$Custody$Fee$$serializer.INSTANCE.getDescriptor());
                }
                this.frequency = frequency;
                this.rate = d;
                this.amount = d2;
                this.minimumFlatAmount = minimumFlatAmount;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(Fee self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.frequency);
                output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.rate);
                output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.amount);
                output.encodeNullableSerializableElement(serialDesc, 3, StaticFeesData$MinimumFlatAmount$$serializer.INSTANCE, self.minimumFlatAmount);
            }

            public Fee(Frequency frequency, Double d, Double d2, MinimumFlatAmount minimumFlatAmount) {
                Intrinsics.checkNotNullParameter(frequency, "frequency");
                this.frequency = frequency;
                this.rate = d;
                this.amount = d2;
                this.minimumFlatAmount = minimumFlatAmount;
            }

            public final Frequency getFrequency() {
                return this.frequency;
            }

            public final Double getRate() {
                return this.rate;
            }

            public final Double getAmount() {
                return this.amount;
            }

            public final MinimumFlatAmount getMinimumFlatAmount() {
                return this.minimumFlatAmount;
            }
        }
    }

    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0003,-.B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J.\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0015\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0018¨\u0006/"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket;", "", "fromAmount", "", "toAmount", "tierFeeDetail", "Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail;", "<init>", "(DLjava/lang/Double;Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDLjava/lang/Double;Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFromAmount$annotations", "()V", "getFromAmount", "()D", "getToAmount$annotations", "getToAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTierFeeDetail$annotations", "getTierFeeDetail", "()Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail;", "component1", "component2", "component3", "copy", "(DLjava/lang/Double;Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail;)Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "TierFeeDetail", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Bracket {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("fromAmount")
        private final double fromAmount;

        @SerializedName("tierFeeDetail")
        private final TierFeeDetail tierFeeDetail;

        @SerializedName("toAmount")
        private final Double toAmount;

        public static /* synthetic */ Bracket copy$default(Bracket bracket, double d, Double d2, TierFeeDetail tierFeeDetail, int i, Object obj) {
            if ((i & 1) != 0) {
                d = bracket.fromAmount;
            }
            if ((i & 2) != 0) {
                d2 = bracket.toAmount;
            }
            if ((i & 4) != 0) {
                tierFeeDetail = bracket.tierFeeDetail;
            }
            return bracket.copy(d, d2, tierFeeDetail);
        }

        @SerialName("fromAmount")
        public static /* synthetic */ void getFromAmount$annotations() {
        }

        @SerialName("tierFeeDetail")
        public static /* synthetic */ void getTierFeeDetail$annotations() {
        }

        @SerialName("toAmount")
        public static /* synthetic */ void getToAmount$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final double getFromAmount() {
            return this.fromAmount;
        }

        /* renamed from: component2, reason: from getter */
        public final Double getToAmount() {
            return this.toAmount;
        }

        /* renamed from: component3, reason: from getter */
        public final TierFeeDetail getTierFeeDetail() {
            return this.tierFeeDetail;
        }

        public final Bracket copy(double fromAmount, Double toAmount, TierFeeDetail tierFeeDetail) {
            Intrinsics.checkNotNullParameter(tierFeeDetail, "tierFeeDetail");
            return new Bracket(fromAmount, toAmount, tierFeeDetail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bracket)) {
                return false;
            }
            Bracket bracket = (Bracket) other;
            return Double.compare(this.fromAmount, bracket.fromAmount) == 0 && Intrinsics.areEqual((Object) this.toAmount, (Object) bracket.toAmount) && Intrinsics.areEqual(this.tierFeeDetail, bracket.tierFeeDetail);
        }

        public int hashCode() {
            int hashCode = Double.hashCode(this.fromAmount) * 31;
            Double d = this.toAmount;
            return ((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.tierFeeDetail.hashCode();
        }

        public String toString() {
            return "Bracket(fromAmount=" + this.fromAmount + ", toAmount=" + this.toAmount + ", tierFeeDetail=" + this.tierFeeDetail + ")";
        }

        /* compiled from: StaticFeesData.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Bracket> serializer() {
                return StaticFeesData$Bracket$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Bracket(int i, double d, Double d2, TierFeeDetail tierFeeDetail, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, StaticFeesData$Bracket$$serializer.INSTANCE.getDescriptor());
            }
            this.fromAmount = d;
            this.toAmount = d2;
            this.tierFeeDetail = tierFeeDetail;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Bracket self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeDoubleElement(serialDesc, 0, self.fromAmount);
            output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.toAmount);
            output.encodeSerializableElement(serialDesc, 2, StaticFeesData$Bracket$TierFeeDetail$$serializer.INSTANCE, self.tierFeeDetail);
        }

        public Bracket(double d, Double d2, TierFeeDetail tierFeeDetail) {
            Intrinsics.checkNotNullParameter(tierFeeDetail, "tierFeeDetail");
            this.fromAmount = d;
            this.toAmount = d2;
            this.tierFeeDetail = tierFeeDetail;
        }

        public final double getFromAmount() {
            return this.fromAmount;
        }

        public final Double getToAmount() {
            return this.toAmount;
        }

        public final TierFeeDetail getTierFeeDetail() {
            return this.tierFeeDetail;
        }

        /* compiled from: StaticFeesData.kt */
        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J'\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail;", "", "tierFeeCalculationType", "Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;", "frequency", "Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", "rate", "", "<init>", "(Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;D)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;DLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTierFeeCalculationType$annotations", "()V", "getTierFeeCalculationType", "()Lcom/moneyfarm/data/legacy/StaticFeesData$CalculationType;", "getFrequency$annotations", "getFrequency", "()Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", "getRate$annotations", "getRate", "()D", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class TierFeeDetail {

            @SerializedName("frequency")
            private final Frequency frequency;

            @SerializedName("rate")
            private final double rate;

            @SerializedName("tierFeeCalculationType")
            private final CalculationType tierFeeCalculationType;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$Bracket$TierFeeDetail$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = StaticFeesData.Bracket.TierFeeDetail._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$Bracket$TierFeeDetail$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$0;
                    _childSerializers$_anonymous_$0 = StaticFeesData.Bracket.TierFeeDetail._childSerializers$_anonymous_$0();
                    return _childSerializers$_anonymous_$0;
                }
            }), null};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.legacy.StaticFeesData.CalculationType", CalculationType.values(), new String[]{"percentage", InvestmentAllocationKt.FIXED_KEY}, new Annotation[][]{null, null}, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.legacy.StaticFeesData.Frequency", Frequency.values(), new String[]{"monthly"}, new Annotation[][]{null}, null);
            }

            public static /* synthetic */ TierFeeDetail copy$default(TierFeeDetail tierFeeDetail, CalculationType calculationType, Frequency frequency, double d, int i, Object obj) {
                if ((i & 1) != 0) {
                    calculationType = tierFeeDetail.tierFeeCalculationType;
                }
                if ((i & 2) != 0) {
                    frequency = tierFeeDetail.frequency;
                }
                if ((i & 4) != 0) {
                    d = tierFeeDetail.rate;
                }
                return tierFeeDetail.copy(calculationType, frequency, d);
            }

            @SerialName("frequency")
            public static /* synthetic */ void getFrequency$annotations() {
            }

            @SerialName("rate")
            public static /* synthetic */ void getRate$annotations() {
            }

            @SerialName("tierFeeCalculationType")
            public static /* synthetic */ void getTierFeeCalculationType$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final CalculationType getTierFeeCalculationType() {
                return this.tierFeeCalculationType;
            }

            /* renamed from: component2, reason: from getter */
            public final Frequency getFrequency() {
                return this.frequency;
            }

            /* renamed from: component3, reason: from getter */
            public final double getRate() {
                return this.rate;
            }

            public final TierFeeDetail copy(CalculationType tierFeeCalculationType, Frequency frequency, double rate) {
                Intrinsics.checkNotNullParameter(tierFeeCalculationType, "tierFeeCalculationType");
                Intrinsics.checkNotNullParameter(frequency, "frequency");
                return new TierFeeDetail(tierFeeCalculationType, frequency, rate);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TierFeeDetail)) {
                    return false;
                }
                TierFeeDetail tierFeeDetail = (TierFeeDetail) other;
                return this.tierFeeCalculationType == tierFeeDetail.tierFeeCalculationType && this.frequency == tierFeeDetail.frequency && Double.compare(this.rate, tierFeeDetail.rate) == 0;
            }

            public int hashCode() {
                return (((this.tierFeeCalculationType.hashCode() * 31) + this.frequency.hashCode()) * 31) + Double.hashCode(this.rate);
            }

            public String toString() {
                return "TierFeeDetail(tierFeeCalculationType=" + this.tierFeeCalculationType + ", frequency=" + this.frequency + ", rate=" + this.rate + ")";
            }

            /* compiled from: StaticFeesData.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData$Bracket$TierFeeDetail;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<TierFeeDetail> serializer() {
                    return StaticFeesData$Bracket$TierFeeDetail$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ TierFeeDetail(int i, CalculationType calculationType, Frequency frequency, double d, SerializationConstructorMarker serializationConstructorMarker) {
                if (7 != (i & 7)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 7, StaticFeesData$Bracket$TierFeeDetail$$serializer.INSTANCE.getDescriptor());
                }
                this.tierFeeCalculationType = calculationType;
                this.frequency = frequency;
                this.rate = d;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(TierFeeDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.tierFeeCalculationType);
                output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.frequency);
                output.encodeDoubleElement(serialDesc, 2, self.rate);
            }

            public TierFeeDetail(CalculationType tierFeeCalculationType, Frequency frequency, double d) {
                Intrinsics.checkNotNullParameter(tierFeeCalculationType, "tierFeeCalculationType");
                Intrinsics.checkNotNullParameter(frequency, "frequency");
                this.tierFeeCalculationType = tierFeeCalculationType;
                this.frequency = frequency;
                this.rate = d;
            }

            public final CalculationType getTierFeeCalculationType() {
                return this.tierFeeCalculationType;
            }

            public final Frequency getFrequency() {
                return this.frequency;
            }

            public final double getRate() {
                return this.rate;
            }
        }
    }

    /* compiled from: StaticFeesData.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount;", "", "frequency", "Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;D)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/legacy/StaticFeesData$Frequency;DLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFrequency$annotations", "()V", "getFrequency", "()Lcom/moneyfarm/data/legacy/StaticFeesData$Frequency;", "getAmount$annotations", "getAmount", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class MinimumFlatAmount {

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final double amount;

        @SerializedName("frequency")
        private final Frequency frequency;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.StaticFeesData$MinimumFlatAmount$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = StaticFeesData.MinimumFlatAmount._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.legacy.StaticFeesData.Frequency", Frequency.values(), new String[]{"monthly"}, new Annotation[][]{null}, null);
        }

        public static /* synthetic */ MinimumFlatAmount copy$default(MinimumFlatAmount minimumFlatAmount, Frequency frequency, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                frequency = minimumFlatAmount.frequency;
            }
            if ((i & 2) != 0) {
                d = minimumFlatAmount.amount;
            }
            return minimumFlatAmount.copy(frequency, d);
        }

        @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        public static /* synthetic */ void getAmount$annotations() {
        }

        @SerialName("frequency")
        public static /* synthetic */ void getFrequency$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final Frequency getFrequency() {
            return this.frequency;
        }

        /* renamed from: component2, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        public final MinimumFlatAmount copy(Frequency frequency, double amount) {
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            return new MinimumFlatAmount(frequency, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MinimumFlatAmount)) {
                return false;
            }
            MinimumFlatAmount minimumFlatAmount = (MinimumFlatAmount) other;
            return this.frequency == minimumFlatAmount.frequency && Double.compare(this.amount, minimumFlatAmount.amount) == 0;
        }

        public int hashCode() {
            return (this.frequency.hashCode() * 31) + Double.hashCode(this.amount);
        }

        public String toString() {
            return "MinimumFlatAmount(frequency=" + this.frequency + ", amount=" + this.amount + ")";
        }

        /* compiled from: StaticFeesData.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/StaticFeesData$MinimumFlatAmount;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<MinimumFlatAmount> serializer() {
                return StaticFeesData$MinimumFlatAmount$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ MinimumFlatAmount(int i, Frequency frequency, double d, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, StaticFeesData$MinimumFlatAmount$$serializer.INSTANCE.getDescriptor());
            }
            this.frequency = frequency;
            this.amount = d;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(MinimumFlatAmount self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.frequency);
            output.encodeDoubleElement(serialDesc, 1, self.amount);
        }

        public MinimumFlatAmount(Frequency frequency, double d) {
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            this.frequency = frequency;
            this.amount = d;
        }

        public final Frequency getFrequency() {
            return this.frequency;
        }

        public final double getAmount() {
            return this.amount;
        }
    }
}
