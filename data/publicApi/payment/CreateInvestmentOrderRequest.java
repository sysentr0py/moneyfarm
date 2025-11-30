package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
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

/* compiled from: CreateInvestmentOrderRequest.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J'\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;", "", FirebaseAnalytics.Param.DESTINATION, "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "frequency", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDestination$annotations", "()V", "getDestination", "()Ljava/lang/String;", "getAmount$annotations", "getAmount", "()Ljava/math/BigDecimal;", "getFrequency$annotations", "getFrequency", "()Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class CreateInvestmentOrderRequest {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final BigDecimal amount;

    @SerializedName(FirebaseAnalytics.Param.DESTINATION)
    private final String destination;

    @SerializedName("frequency")
    private final InvestmentOrderFrequency frequency;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.CreateInvestmentOrderRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = CreateInvestmentOrderRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ CreateInvestmentOrderRequest copy$default(CreateInvestmentOrderRequest createInvestmentOrderRequest, String str, BigDecimal bigDecimal, InvestmentOrderFrequency investmentOrderFrequency, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createInvestmentOrderRequest.destination;
        }
        if ((i & 2) != 0) {
            bigDecimal = createInvestmentOrderRequest.amount;
        }
        if ((i & 4) != 0) {
            investmentOrderFrequency = createInvestmentOrderRequest.frequency;
        }
        return createInvestmentOrderRequest.copy(str, bigDecimal, investmentOrderFrequency);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName(FirebaseAnalytics.Param.DESTINATION)
    public static /* synthetic */ void getDestination$annotations() {
    }

    @SerialName("frequency")
    public static /* synthetic */ void getFrequency$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final InvestmentOrderFrequency getFrequency() {
        return this.frequency;
    }

    public final CreateInvestmentOrderRequest copy(String destination, BigDecimal amount, InvestmentOrderFrequency frequency) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        return new CreateInvestmentOrderRequest(destination, amount, frequency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateInvestmentOrderRequest)) {
            return false;
        }
        CreateInvestmentOrderRequest createInvestmentOrderRequest = (CreateInvestmentOrderRequest) other;
        return Intrinsics.areEqual(this.destination, createInvestmentOrderRequest.destination) && Intrinsics.areEqual(this.amount, createInvestmentOrderRequest.amount) && Intrinsics.areEqual(this.frequency, createInvestmentOrderRequest.frequency);
    }

    public int hashCode() {
        return (((this.destination.hashCode() * 31) + this.amount.hashCode()) * 31) + this.frequency.hashCode();
    }

    public String toString() {
        return "CreateInvestmentOrderRequest(destination=" + this.destination + ", amount=" + this.amount + ", frequency=" + this.frequency + ")";
    }

    /* compiled from: CreateInvestmentOrderRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CreateInvestmentOrderRequest> serializer() {
            return CreateInvestmentOrderRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CreateInvestmentOrderRequest(int i, String str, BigDecimal bigDecimal, InvestmentOrderFrequency investmentOrderFrequency, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, CreateInvestmentOrderRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.destination = str;
        this.amount = bigDecimal;
        this.frequency = investmentOrderFrequency;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(CreateInvestmentOrderRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.destination);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.amount);
        output.encodeSerializableElement(serialDesc, 2, InvestmentOrderFrequency$$serializer.INSTANCE, self.frequency);
    }

    public CreateInvestmentOrderRequest(String destination, BigDecimal amount, InvestmentOrderFrequency frequency) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        this.destination = destination;
        this.amount = amount;
        this.frequency = frequency;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final InvestmentOrderFrequency getFrequency() {
        return this.frequency;
    }
}
