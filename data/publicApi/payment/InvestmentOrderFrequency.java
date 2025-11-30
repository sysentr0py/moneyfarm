package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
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
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InvestmentOrderFrequency.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J$\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0013\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "", "type", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequencyType;", "day", "", "<init>", "(Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequencyType;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequencyType;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequencyType;", "getDay$annotations", "getDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/moneyfarm/data/publicApi/payment/PaymentOrderFrequencyType;Ljava/lang/Integer;)Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InvestmentOrderFrequency {

    @SerializedName("day")
    private final Integer day;

    @SerializedName("type")
    private final PaymentOrderFrequencyType type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.InvestmentOrderFrequency$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InvestmentOrderFrequency._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.payment.PaymentOrderFrequencyType", PaymentOrderFrequencyType.values(), new String[]{"monthly", "one-off"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ InvestmentOrderFrequency copy$default(InvestmentOrderFrequency investmentOrderFrequency, PaymentOrderFrequencyType paymentOrderFrequencyType, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            paymentOrderFrequencyType = investmentOrderFrequency.type;
        }
        if ((i & 2) != 0) {
            num = investmentOrderFrequency.day;
        }
        return investmentOrderFrequency.copy(paymentOrderFrequencyType, num);
    }

    @SerialName("day")
    public static /* synthetic */ void getDay$annotations() {
    }

    @SerialName("type")
    public static /* synthetic */ void getType$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final PaymentOrderFrequencyType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getDay() {
        return this.day;
    }

    public final InvestmentOrderFrequency copy(PaymentOrderFrequencyType type, Integer day) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InvestmentOrderFrequency(type, day);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentOrderFrequency)) {
            return false;
        }
        InvestmentOrderFrequency investmentOrderFrequency = (InvestmentOrderFrequency) other;
        return this.type == investmentOrderFrequency.type && Intrinsics.areEqual(this.day, investmentOrderFrequency.day);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        Integer num = this.day;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "InvestmentOrderFrequency(type=" + this.type + ", day=" + this.day + ")";
    }

    /* compiled from: InvestmentOrderFrequency.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InvestmentOrderFrequency> serializer() {
            return InvestmentOrderFrequency$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvestmentOrderFrequency(int i, PaymentOrderFrequencyType paymentOrderFrequencyType, Integer num, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, InvestmentOrderFrequency$$serializer.INSTANCE.getDescriptor());
        }
        this.type = paymentOrderFrequencyType;
        if ((i & 2) == 0) {
            this.day = null;
        } else {
            this.day = num;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(InvestmentOrderFrequency self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.type);
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.day == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.day);
    }

    public InvestmentOrderFrequency(PaymentOrderFrequencyType type, Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.day = num;
    }

    public /* synthetic */ InvestmentOrderFrequency(PaymentOrderFrequencyType paymentOrderFrequencyType, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(paymentOrderFrequencyType, (i & 2) != 0 ? null : num);
    }

    public final PaymentOrderFrequencyType getType() {
        return this.type;
    }

    public final Integer getDay() {
        return this.day;
    }
}
