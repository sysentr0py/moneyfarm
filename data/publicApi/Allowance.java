package com.moneyfarm.data.publicApi;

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

/* compiled from: Allowance.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/moneyfarm/data/publicApi/Allowance;", "", "taxYearAllowance", "", "remainingAllowance", "taxYear", "", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Number;Ljava/lang/Number;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTaxYearAllowance$annotations", "()V", "getTaxYearAllowance", "()Ljava/lang/Number;", "getRemainingAllowance$annotations", "getRemainingAllowance", "getTaxYear$annotations", "getTaxYear", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Allowance {

    @SerializedName("remainingAllowance")
    private final Number remainingAllowance;

    @SerializedName("taxYear")
    private final int taxYear;

    @SerializedName("taxYearAllowance")
    private final Number taxYearAllowance;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Allowance$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Allowance._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Allowance$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = Allowance._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ Allowance copy$default(Allowance allowance, Number number, Number number2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            number = allowance.taxYearAllowance;
        }
        if ((i2 & 2) != 0) {
            number2 = allowance.remainingAllowance;
        }
        if ((i2 & 4) != 0) {
            i = allowance.taxYear;
        }
        return allowance.copy(number, number2, i);
    }

    @SerialName("remainingAllowance")
    public static /* synthetic */ void getRemainingAllowance$annotations() {
    }

    @SerialName("taxYear")
    public static /* synthetic */ void getTaxYear$annotations() {
    }

    @SerialName("taxYearAllowance")
    public static /* synthetic */ void getTaxYearAllowance$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Number getTaxYearAllowance() {
        return this.taxYearAllowance;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getRemainingAllowance() {
        return this.remainingAllowance;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTaxYear() {
        return this.taxYear;
    }

    public final Allowance copy(Number taxYearAllowance, Number remainingAllowance, int taxYear) {
        Intrinsics.checkNotNullParameter(taxYearAllowance, "taxYearAllowance");
        Intrinsics.checkNotNullParameter(remainingAllowance, "remainingAllowance");
        return new Allowance(taxYearAllowance, remainingAllowance, taxYear);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Allowance)) {
            return false;
        }
        Allowance allowance = (Allowance) other;
        return Intrinsics.areEqual(this.taxYearAllowance, allowance.taxYearAllowance) && Intrinsics.areEqual(this.remainingAllowance, allowance.remainingAllowance) && this.taxYear == allowance.taxYear;
    }

    public int hashCode() {
        return (((this.taxYearAllowance.hashCode() * 31) + this.remainingAllowance.hashCode()) * 31) + Integer.hashCode(this.taxYear);
    }

    public String toString() {
        return "Allowance(taxYearAllowance=" + this.taxYearAllowance + ", remainingAllowance=" + this.remainingAllowance + ", taxYear=" + this.taxYear + ")";
    }

    /* compiled from: Allowance.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Allowance$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Allowance;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Allowance> serializer() {
            return Allowance$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Allowance(int i, Number number, Number number2, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, Allowance$$serializer.INSTANCE.getDescriptor());
        }
        this.taxYearAllowance = number;
        this.remainingAllowance = number2;
        this.taxYear = i2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(Allowance self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.taxYearAllowance);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.remainingAllowance);
        output.encodeIntElement(serialDesc, 2, self.taxYear);
    }

    public Allowance(Number taxYearAllowance, Number remainingAllowance, int i) {
        Intrinsics.checkNotNullParameter(taxYearAllowance, "taxYearAllowance");
        Intrinsics.checkNotNullParameter(remainingAllowance, "remainingAllowance");
        this.taxYearAllowance = taxYearAllowance;
        this.remainingAllowance = remainingAllowance;
        this.taxYear = i;
    }

    public final Number getTaxYearAllowance() {
        return this.taxYearAllowance;
    }

    public final Number getRemainingAllowance() {
        return this.remainingAllowance;
    }

    public final int getTaxYear() {
        return this.taxYear;
    }
}
