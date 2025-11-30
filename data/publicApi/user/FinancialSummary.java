package com.moneyfarm.data.publicApi.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: FinancialSummary.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J=\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u00061"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "", "availableCash", "", "investibleCash", "settledAvailableCash", "netContribution", "totalMarketValue", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAvailableCash$annotations", "()V", "getAvailableCash", "()Ljava/lang/Number;", "getInvestibleCash$annotations", "getInvestibleCash", "getSettledAvailableCash$annotations", "getSettledAvailableCash", "getNetContribution$annotations", "getNetContribution", "getTotalMarketValue$annotations", "getTotalMarketValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class FinancialSummary {

    @SerializedName("availableCash")
    private final Number availableCash;

    @SerializedName("investibleCash")
    private final Number investibleCash;

    @SerializedName("netContribution")
    private final Number netContribution;

    @SerializedName("settledAvailableCash")
    private final Number settledAvailableCash;

    @SerializedName("totalMarketValue")
    private final Number totalMarketValue;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.FinancialSummary$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = FinancialSummary._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.FinancialSummary$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = FinancialSummary._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.FinancialSummary$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = FinancialSummary._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.FinancialSummary$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = FinancialSummary._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.FinancialSummary$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = FinancialSummary._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ FinancialSummary copy$default(FinancialSummary financialSummary, Number number, Number number2, Number number3, Number number4, Number number5, int i, Object obj) {
        if ((i & 1) != 0) {
            number = financialSummary.availableCash;
        }
        if ((i & 2) != 0) {
            number2 = financialSummary.investibleCash;
        }
        if ((i & 4) != 0) {
            number3 = financialSummary.settledAvailableCash;
        }
        if ((i & 8) != 0) {
            number4 = financialSummary.netContribution;
        }
        if ((i & 16) != 0) {
            number5 = financialSummary.totalMarketValue;
        }
        Number number6 = number5;
        Number number7 = number3;
        return financialSummary.copy(number, number2, number7, number4, number6);
    }

    @SerialName("availableCash")
    public static /* synthetic */ void getAvailableCash$annotations() {
    }

    @SerialName("investibleCash")
    public static /* synthetic */ void getInvestibleCash$annotations() {
    }

    @SerialName("netContribution")
    public static /* synthetic */ void getNetContribution$annotations() {
    }

    @SerialName("settledAvailableCash")
    public static /* synthetic */ void getSettledAvailableCash$annotations() {
    }

    @SerialName("totalMarketValue")
    public static /* synthetic */ void getTotalMarketValue$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Number getAvailableCash() {
        return this.availableCash;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getInvestibleCash() {
        return this.investibleCash;
    }

    /* renamed from: component3, reason: from getter */
    public final Number getSettledAvailableCash() {
        return this.settledAvailableCash;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getNetContribution() {
        return this.netContribution;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getTotalMarketValue() {
        return this.totalMarketValue;
    }

    public final FinancialSummary copy(Number availableCash, Number investibleCash, Number settledAvailableCash, Number netContribution, Number totalMarketValue) {
        Intrinsics.checkNotNullParameter(availableCash, "availableCash");
        Intrinsics.checkNotNullParameter(investibleCash, "investibleCash");
        Intrinsics.checkNotNullParameter(netContribution, "netContribution");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        return new FinancialSummary(availableCash, investibleCash, settledAvailableCash, netContribution, totalMarketValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinancialSummary)) {
            return false;
        }
        FinancialSummary financialSummary = (FinancialSummary) other;
        return Intrinsics.areEqual(this.availableCash, financialSummary.availableCash) && Intrinsics.areEqual(this.investibleCash, financialSummary.investibleCash) && Intrinsics.areEqual(this.settledAvailableCash, financialSummary.settledAvailableCash) && Intrinsics.areEqual(this.netContribution, financialSummary.netContribution) && Intrinsics.areEqual(this.totalMarketValue, financialSummary.totalMarketValue);
    }

    public int hashCode() {
        int hashCode = ((this.availableCash.hashCode() * 31) + this.investibleCash.hashCode()) * 31;
        Number number = this.settledAvailableCash;
        return ((((hashCode + (number == null ? 0 : number.hashCode())) * 31) + this.netContribution.hashCode()) * 31) + this.totalMarketValue.hashCode();
    }

    public String toString() {
        return "FinancialSummary(availableCash=" + this.availableCash + ", investibleCash=" + this.investibleCash + ", settledAvailableCash=" + this.settledAvailableCash + ", netContribution=" + this.netContribution + ", totalMarketValue=" + this.totalMarketValue + ")";
    }

    /* compiled from: FinancialSummary.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/FinancialSummary$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<FinancialSummary> serializer() {
            return FinancialSummary$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FinancialSummary(int i, Number number, Number number2, Number number3, Number number4, Number number5, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, FinancialSummary$$serializer.INSTANCE.getDescriptor());
        }
        this.availableCash = number;
        this.investibleCash = number2;
        this.settledAvailableCash = number3;
        this.netContribution = number4;
        this.totalMarketValue = number5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(FinancialSummary self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.availableCash);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.investibleCash);
        output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.settledAvailableCash);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.netContribution);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.totalMarketValue);
    }

    public FinancialSummary(Number availableCash, Number investibleCash, Number number, Number netContribution, Number totalMarketValue) {
        Intrinsics.checkNotNullParameter(availableCash, "availableCash");
        Intrinsics.checkNotNullParameter(investibleCash, "investibleCash");
        Intrinsics.checkNotNullParameter(netContribution, "netContribution");
        Intrinsics.checkNotNullParameter(totalMarketValue, "totalMarketValue");
        this.availableCash = availableCash;
        this.investibleCash = investibleCash;
        this.settledAvailableCash = number;
        this.netContribution = netContribution;
        this.totalMarketValue = totalMarketValue;
    }

    public final Number getAvailableCash() {
        return this.availableCash;
    }

    public final Number getInvestibleCash() {
        return this.investibleCash;
    }

    public final Number getSettledAvailableCash() {
        return this.settledAvailableCash;
    }

    public final Number getNetContribution() {
        return this.netContribution;
    }

    public final Number getTotalMarketValue() {
        return this.totalMarketValue;
    }
}
