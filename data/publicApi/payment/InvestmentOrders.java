package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.payment.InvestmentOrders;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InvestmentOrders.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0003 !\"B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders;", "", "investmentOrders", "", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders$InvestmentOrder;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvestmentOrders$annotations", "()V", "getInvestmentOrders", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "InvestmentOrder", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class InvestmentOrders {

    @SerializedName("items")
    private final List<InvestmentOrder> investmentOrders;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.InvestmentOrders$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = InvestmentOrders._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(InvestmentOrders$InvestmentOrder$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvestmentOrders copy$default(InvestmentOrders investmentOrders, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = investmentOrders.investmentOrders;
        }
        return investmentOrders.copy(list);
    }

    @SerialName("items")
    public static /* synthetic */ void getInvestmentOrders$annotations() {
    }

    public final List<InvestmentOrder> component1() {
        return this.investmentOrders;
    }

    public final InvestmentOrders copy(List<InvestmentOrder> investmentOrders) {
        Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
        return new InvestmentOrders(investmentOrders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InvestmentOrders) && Intrinsics.areEqual(this.investmentOrders, ((InvestmentOrders) other).investmentOrders);
    }

    public int hashCode() {
        return this.investmentOrders.hashCode();
    }

    public String toString() {
        return "InvestmentOrders(investmentOrders=" + this.investmentOrders + ")";
    }

    /* compiled from: InvestmentOrders.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InvestmentOrders> serializer() {
            return InvestmentOrders$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvestmentOrders(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, InvestmentOrders$$serializer.INSTANCE.getDescriptor());
        }
        this.investmentOrders = list;
    }

    public InvestmentOrders(List<InvestmentOrder> investmentOrders) {
        Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
        this.investmentOrders = investmentOrders;
    }

    public final List<InvestmentOrder> getInvestmentOrders() {
        return this.investmentOrders;
    }

    /* compiled from: InvestmentOrders.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBK\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J;\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000eHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010 ¨\u00065"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders$InvestmentOrder;", "", "id", "", FirebaseAnalytics.Param.DESTINATION, LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "frequency", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ZLcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ZLcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getDestination$annotations", "getDestination", "getAmount$annotations", "getAmount", "()Ljava/math/BigDecimal;", "getActive$annotations", "getActive", "()Z", "getFrequency$annotations", "getFrequency", "()Lcom/moneyfarm/data/publicApi/payment/InvestmentOrderFrequency;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class InvestmentOrder {

        @SerializedName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
        private final boolean active;

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final BigDecimal amount;

        @SerializedName(FirebaseAnalytics.Param.DESTINATION)
        private final String destination;

        @SerializedName("frequency")
        private final InvestmentOrderFrequency frequency;

        @SerializedName("id")
        private final String id;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.payment.InvestmentOrders$InvestmentOrder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = InvestmentOrders.InvestmentOrder._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null, null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ InvestmentOrder copy$default(InvestmentOrder investmentOrder, String str, String str2, BigDecimal bigDecimal, boolean z, InvestmentOrderFrequency investmentOrderFrequency, int i, Object obj) {
            if ((i & 1) != 0) {
                str = investmentOrder.id;
            }
            if ((i & 2) != 0) {
                str2 = investmentOrder.destination;
            }
            if ((i & 4) != 0) {
                bigDecimal = investmentOrder.amount;
            }
            if ((i & 8) != 0) {
                z = investmentOrder.active;
            }
            if ((i & 16) != 0) {
                investmentOrderFrequency = investmentOrder.frequency;
            }
            InvestmentOrderFrequency investmentOrderFrequency2 = investmentOrderFrequency;
            BigDecimal bigDecimal2 = bigDecimal;
            return investmentOrder.copy(str, str2, bigDecimal2, z, investmentOrderFrequency2);
        }

        @SerialName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
        public static /* synthetic */ void getActive$annotations() {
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

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDestination() {
            return this.destination;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        /* renamed from: component5, reason: from getter */
        public final InvestmentOrderFrequency getFrequency() {
            return this.frequency;
        }

        public final InvestmentOrder copy(String id, String destination, BigDecimal amount, boolean active, InvestmentOrderFrequency frequency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            return new InvestmentOrder(id, destination, amount, active, frequency);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvestmentOrder)) {
                return false;
            }
            InvestmentOrder investmentOrder = (InvestmentOrder) other;
            return Intrinsics.areEqual(this.id, investmentOrder.id) && Intrinsics.areEqual(this.destination, investmentOrder.destination) && Intrinsics.areEqual(this.amount, investmentOrder.amount) && this.active == investmentOrder.active && Intrinsics.areEqual(this.frequency, investmentOrder.frequency);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.destination.hashCode()) * 31) + this.amount.hashCode()) * 31) + Boolean.hashCode(this.active)) * 31) + this.frequency.hashCode();
        }

        public String toString() {
            return "InvestmentOrder(id=" + this.id + ", destination=" + this.destination + ", amount=" + this.amount + ", active=" + this.active + ", frequency=" + this.frequency + ")";
        }

        /* compiled from: InvestmentOrders.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders$InvestmentOrder$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders$InvestmentOrder;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<InvestmentOrder> serializer() {
                return InvestmentOrders$InvestmentOrder$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InvestmentOrder(int i, String str, String str2, BigDecimal bigDecimal, boolean z, InvestmentOrderFrequency investmentOrderFrequency, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (i & 31)) {
                PluginExceptionsKt.throwMissingFieldException(i, 31, InvestmentOrders$InvestmentOrder$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.destination = str2;
            this.amount = bigDecimal;
            this.active = z;
            this.frequency = investmentOrderFrequency;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(InvestmentOrder self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeStringElement(serialDesc, 1, self.destination);
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.amount);
            output.encodeBooleanElement(serialDesc, 3, self.active);
            output.encodeSerializableElement(serialDesc, 4, InvestmentOrderFrequency$$serializer.INSTANCE, self.frequency);
        }

        public InvestmentOrder(String id, String destination, BigDecimal amount, boolean z, InvestmentOrderFrequency frequency) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(frequency, "frequency");
            this.id = id;
            this.destination = destination;
            this.amount = amount;
            this.active = z;
            this.frequency = frequency;
        }

        public final String getId() {
            return this.id;
        }

        public final String getDestination() {
            return this.destination;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final boolean getActive() {
            return this.active;
        }

        public final InvestmentOrderFrequency getFrequency() {
            return this.frequency;
        }
    }
}
