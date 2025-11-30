package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: TradingOrder.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eB_\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003JM\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0010HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u001dR\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u001d¨\u00067"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus;", "", "status", "", "details", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;", "costs", "", "Lcom/moneyfarm/data/publicApi/trading/TradingCost;", "credits", "Lcom/moneyfarm/data/publicApi/trading/TradingCredit;", "reservations", "Lcom/moneyfarm/data/publicApi/trading/TradingReservation;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStatus$annotations", "()V", "getStatus", "()Ljava/lang/String;", "getDetails$annotations", "getDetails", "()Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;", "getCosts$annotations", "getCosts", "()Ljava/util/List;", "getCredits$annotations", "getCredits", "getReservations$annotations", "getReservations", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderStatus {

    @SerializedName("costs")
    private final List<TradingCost> costs;

    @SerializedName("credits")
    private final List<TradingCredit> credits;

    @SerializedName("details")
    private final TradingOrderDetail details;

    @SerializedName("reservations")
    private final List<TradingReservation> reservations;

    @SerializedName("status")
    private final String status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderStatus$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TradingOrderStatus._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderStatus$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = TradingOrderStatus._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderStatus$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = TradingOrderStatus._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TradingCost$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TradingCredit$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(TradingReservation$$serializer.INSTANCE);
    }

    public static /* synthetic */ TradingOrderStatus copy$default(TradingOrderStatus tradingOrderStatus, String str, TradingOrderDetail tradingOrderDetail, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingOrderStatus.status;
        }
        if ((i & 2) != 0) {
            tradingOrderDetail = tradingOrderStatus.details;
        }
        if ((i & 4) != 0) {
            list = tradingOrderStatus.costs;
        }
        if ((i & 8) != 0) {
            list2 = tradingOrderStatus.credits;
        }
        if ((i & 16) != 0) {
            list3 = tradingOrderStatus.reservations;
        }
        List list4 = list3;
        List list5 = list;
        return tradingOrderStatus.copy(str, tradingOrderDetail, list5, list2, list4);
    }

    @SerialName("costs")
    public static /* synthetic */ void getCosts$annotations() {
    }

    @SerialName("credits")
    public static /* synthetic */ void getCredits$annotations() {
    }

    @SerialName("details")
    public static /* synthetic */ void getDetails$annotations() {
    }

    @SerialName("reservations")
    public static /* synthetic */ void getReservations$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final TradingOrderDetail getDetails() {
        return this.details;
    }

    public final List<TradingCost> component3() {
        return this.costs;
    }

    public final List<TradingCredit> component4() {
        return this.credits;
    }

    public final List<TradingReservation> component5() {
        return this.reservations;
    }

    public final TradingOrderStatus copy(String status, TradingOrderDetail details, List<TradingCost> costs, List<TradingCredit> credits, List<TradingReservation> reservations) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(costs, "costs");
        Intrinsics.checkNotNullParameter(credits, "credits");
        Intrinsics.checkNotNullParameter(reservations, "reservations");
        return new TradingOrderStatus(status, details, costs, credits, reservations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderStatus)) {
            return false;
        }
        TradingOrderStatus tradingOrderStatus = (TradingOrderStatus) other;
        return Intrinsics.areEqual(this.status, tradingOrderStatus.status) && Intrinsics.areEqual(this.details, tradingOrderStatus.details) && Intrinsics.areEqual(this.costs, tradingOrderStatus.costs) && Intrinsics.areEqual(this.credits, tradingOrderStatus.credits) && Intrinsics.areEqual(this.reservations, tradingOrderStatus.reservations);
    }

    public int hashCode() {
        return (((((((this.status.hashCode() * 31) + this.details.hashCode()) * 31) + this.costs.hashCode()) * 31) + this.credits.hashCode()) * 31) + this.reservations.hashCode();
    }

    public String toString() {
        return "TradingOrderStatus(status=" + this.status + ", details=" + this.details + ", costs=" + this.costs + ", credits=" + this.credits + ", reservations=" + this.reservations + ")";
    }

    /* compiled from: TradingOrder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderStatus;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingOrderStatus> serializer() {
            return TradingOrderStatus$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingOrderStatus(int i, String str, TradingOrderDetail tradingOrderDetail, List list, List list2, List list3, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, TradingOrderStatus$$serializer.INSTANCE.getDescriptor());
        }
        this.status = str;
        this.details = tradingOrderDetail;
        this.costs = list;
        this.credits = list2;
        this.reservations = list3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingOrderStatus self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.status);
        output.encodeSerializableElement(serialDesc, 1, TradingOrderDetail$$serializer.INSTANCE, self.details);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.costs);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.credits);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.reservations);
    }

    public TradingOrderStatus(String status, TradingOrderDetail details, List<TradingCost> costs, List<TradingCredit> credits, List<TradingReservation> reservations) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(costs, "costs");
        Intrinsics.checkNotNullParameter(credits, "credits");
        Intrinsics.checkNotNullParameter(reservations, "reservations");
        this.status = status;
        this.details = details;
        this.costs = costs;
        this.credits = credits;
        this.reservations = reservations;
    }

    public final String getStatus() {
        return this.status;
    }

    public final TradingOrderDetail getDetails() {
        return this.details;
    }

    public final List<TradingCost> getCosts() {
        return this.costs;
    }

    public final List<TradingCredit> getCredits() {
        return this.credits;
    }

    public final List<TradingReservation> getReservations() {
        return this.reservations;
    }
}
