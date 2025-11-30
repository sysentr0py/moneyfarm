package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.trading.TradingOrderDetail;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TradingOrder.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0003DEFB[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bo\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0013\u00103\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jr\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0012HÖ\u0001J\t\u0010;\u001a\u00020\u0007HÖ\u0001J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001f\u0012\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\"R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\"R&\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010)R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010,¨\u0006G"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;", "", "filledAmount", "", "filledQuantity", "filledPrice", "filledDate", "", "settlementDate", "rejectionReason", "missingResources", "", "Lcom/moneyfarm/data/publicApi/trading/MissingResource;", "accruedInterest", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest;", "<init>", "(DDLjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDDLjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFilledAmount$annotations", "()V", "getFilledAmount", "()D", "getFilledQuantity$annotations", "getFilledQuantity", "getFilledPrice$annotations", "getFilledPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getFilledDate$annotations", "getFilledDate", "()Ljava/lang/String;", "getSettlementDate$annotations", "getSettlementDate", "getRejectionReason$annotations", "getRejectionReason", "getMissingResources$annotations", "getMissingResources", "()Ljava/util/List;", "getAccruedInterest$annotations", "getAccruedInterest", "()Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(DDLjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest;)Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "AccruedInterest", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class TradingOrderDetail {

    @SerializedName("accruedInterest")
    private final AccruedInterest accruedInterest;

    @SerializedName("filledAmount")
    private final double filledAmount;

    @SerializedName("filledDate")
    private final String filledDate;

    @SerializedName("filledPrice")
    private final Double filledPrice;

    @SerializedName("filledQuantity")
    private final double filledQuantity;

    @SerializedName("missingResources")
    private final List<MissingResource> missingResources;

    @SerializedName("rejectionReason")
    private final String rejectionReason;

    @SerializedName("settlementDate")
    private final String settlementDate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderDetail$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = TradingOrderDetail._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(BuiltinSerializersKt.getNullable(EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.MissingResource", MissingResource.values(), new String[]{"ex-ante-report"}, new Annotation[][]{null}, null)));
    }

    public static /* synthetic */ TradingOrderDetail copy$default(TradingOrderDetail tradingOrderDetail, double d, double d2, Double d3, String str, String str2, String str3, List list, AccruedInterest accruedInterest, int i, Object obj) {
        if ((i & 1) != 0) {
            d = tradingOrderDetail.filledAmount;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = tradingOrderDetail.filledQuantity;
        }
        return tradingOrderDetail.copy(d4, d2, (i & 4) != 0 ? tradingOrderDetail.filledPrice : d3, (i & 8) != 0 ? tradingOrderDetail.filledDate : str, (i & 16) != 0 ? tradingOrderDetail.settlementDate : str2, (i & 32) != 0 ? tradingOrderDetail.rejectionReason : str3, (i & 64) != 0 ? tradingOrderDetail.missingResources : list, (i & 128) != 0 ? tradingOrderDetail.accruedInterest : accruedInterest);
    }

    @SerialName("accruedInterest")
    public static /* synthetic */ void getAccruedInterest$annotations() {
    }

    @SerialName("filledAmount")
    public static /* synthetic */ void getFilledAmount$annotations() {
    }

    @SerialName("filledDate")
    public static /* synthetic */ void getFilledDate$annotations() {
    }

    @SerialName("filledPrice")
    public static /* synthetic */ void getFilledPrice$annotations() {
    }

    @SerialName("filledQuantity")
    public static /* synthetic */ void getFilledQuantity$annotations() {
    }

    @SerialName("missingResources")
    public static /* synthetic */ void getMissingResources$annotations() {
    }

    @SerialName("rejectionReason")
    public static /* synthetic */ void getRejectionReason$annotations() {
    }

    @SerialName("settlementDate")
    public static /* synthetic */ void getSettlementDate$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final double getFilledAmount() {
        return this.filledAmount;
    }

    /* renamed from: component2, reason: from getter */
    public final double getFilledQuantity() {
        return this.filledQuantity;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getFilledPrice() {
        return this.filledPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFilledDate() {
        return this.filledDate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSettlementDate() {
        return this.settlementDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRejectionReason() {
        return this.rejectionReason;
    }

    public final List<MissingResource> component7() {
        return this.missingResources;
    }

    /* renamed from: component8, reason: from getter */
    public final AccruedInterest getAccruedInterest() {
        return this.accruedInterest;
    }

    public final TradingOrderDetail copy(double filledAmount, double filledQuantity, Double filledPrice, String filledDate, String settlementDate, String rejectionReason, List<? extends MissingResource> missingResources, AccruedInterest accruedInterest) {
        return new TradingOrderDetail(filledAmount, filledQuantity, filledPrice, filledDate, settlementDate, rejectionReason, missingResources, accruedInterest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderDetail)) {
            return false;
        }
        TradingOrderDetail tradingOrderDetail = (TradingOrderDetail) other;
        return Double.compare(this.filledAmount, tradingOrderDetail.filledAmount) == 0 && Double.compare(this.filledQuantity, tradingOrderDetail.filledQuantity) == 0 && Intrinsics.areEqual((Object) this.filledPrice, (Object) tradingOrderDetail.filledPrice) && Intrinsics.areEqual(this.filledDate, tradingOrderDetail.filledDate) && Intrinsics.areEqual(this.settlementDate, tradingOrderDetail.settlementDate) && Intrinsics.areEqual(this.rejectionReason, tradingOrderDetail.rejectionReason) && Intrinsics.areEqual(this.missingResources, tradingOrderDetail.missingResources) && Intrinsics.areEqual(this.accruedInterest, tradingOrderDetail.accruedInterest);
    }

    public int hashCode() {
        int hashCode = ((Double.hashCode(this.filledAmount) * 31) + Double.hashCode(this.filledQuantity)) * 31;
        Double d = this.filledPrice;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.filledDate;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.settlementDate;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rejectionReason;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<MissingResource> list = this.missingResources;
        int hashCode6 = (hashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        AccruedInterest accruedInterest = this.accruedInterest;
        return hashCode6 + (accruedInterest != null ? accruedInterest.hashCode() : 0);
    }

    public String toString() {
        return "TradingOrderDetail(filledAmount=" + this.filledAmount + ", filledQuantity=" + this.filledQuantity + ", filledPrice=" + this.filledPrice + ", filledDate=" + this.filledDate + ", settlementDate=" + this.settlementDate + ", rejectionReason=" + this.rejectionReason + ", missingResources=" + this.missingResources + ", accruedInterest=" + this.accruedInterest + ")";
    }

    /* compiled from: TradingOrder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TradingOrderDetail> serializer() {
            return TradingOrderDetail$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TradingOrderDetail(int i, double d, double d2, Double d3, String str, String str2, String str3, List list, AccruedInterest accruedInterest, SerializationConstructorMarker serializationConstructorMarker) {
        if (255 != (i & 255)) {
            PluginExceptionsKt.throwMissingFieldException(i, 255, TradingOrderDetail$$serializer.INSTANCE.getDescriptor());
        }
        this.filledAmount = d;
        this.filledQuantity = d2;
        this.filledPrice = d3;
        this.filledDate = str;
        this.settlementDate = str2;
        this.rejectionReason = str3;
        this.missingResources = list;
        this.accruedInterest = accruedInterest;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(TradingOrderDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeDoubleElement(serialDesc, 0, self.filledAmount);
        output.encodeDoubleElement(serialDesc, 1, self.filledQuantity);
        output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.filledPrice);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.filledDate);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.settlementDate);
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.rejectionReason);
        output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.missingResources);
        output.encodeNullableSerializableElement(serialDesc, 7, TradingOrderDetail$AccruedInterest$$serializer.INSTANCE, self.accruedInterest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TradingOrderDetail(double d, double d2, Double d3, String str, String str2, String str3, List<? extends MissingResource> list, AccruedInterest accruedInterest) {
        this.filledAmount = d;
        this.filledQuantity = d2;
        this.filledPrice = d3;
        this.filledDate = str;
        this.settlementDate = str2;
        this.rejectionReason = str3;
        this.missingResources = list;
        this.accruedInterest = accruedInterest;
    }

    public final double getFilledAmount() {
        return this.filledAmount;
    }

    public final double getFilledQuantity() {
        return this.filledQuantity;
    }

    public final Double getFilledPrice() {
        return this.filledPrice;
    }

    public final String getFilledDate() {
        return this.filledDate;
    }

    public final String getSettlementDate() {
        return this.settlementDate;
    }

    public final String getRejectionReason() {
        return this.rejectionReason;
    }

    public final List<MissingResource> getMissingResources() {
        return this.missingResources;
    }

    public final AccruedInterest getAccruedInterest() {
        return this.accruedInterest;
    }

    /* compiled from: TradingOrder.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0003%&'B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "type", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest$Type;", "<init>", "(Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest$Type;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest$Type;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAmount$annotations", "()V", "getAmount", "()Ljava/math/BigDecimal;", "getType$annotations", "getType", "()Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest$Type;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Type", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class AccruedInterest {

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final BigDecimal amount;

        @SerializedName("type")
        private final Type type;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderDetail$AccruedInterest$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = TradingOrderDetail.AccruedInterest._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.trading.TradingOrderDetail$AccruedInterest$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = TradingOrderDetail.AccruedInterest._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingOrderDetail.AccruedInterest.Type", Type.values(), new String[]{"loss", "gain"}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ AccruedInterest copy$default(AccruedInterest accruedInterest, BigDecimal bigDecimal, Type type, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = accruedInterest.amount;
            }
            if ((i & 2) != 0) {
                type = accruedInterest.type;
            }
            return accruedInterest.copy(bigDecimal, type);
        }

        @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        public static /* synthetic */ void getAmount$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getType$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component2, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        public final AccruedInterest copy(BigDecimal amount, Type type) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(type, "type");
            return new AccruedInterest(amount, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccruedInterest)) {
                return false;
            }
            AccruedInterest accruedInterest = (AccruedInterest) other;
            return Intrinsics.areEqual(this.amount, accruedInterest.amount) && this.type == accruedInterest.type;
        }

        public int hashCode() {
            return (this.amount.hashCode() * 31) + this.type.hashCode();
        }

        public String toString() {
            return "AccruedInterest(amount=" + this.amount + ", type=" + this.type + ")";
        }

        /* compiled from: TradingOrder.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AccruedInterest> serializer() {
                return TradingOrderDetail$AccruedInterest$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AccruedInterest(int i, BigDecimal bigDecimal, Type type, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, TradingOrderDetail$AccruedInterest$$serializer.INSTANCE.getDescriptor());
            }
            this.amount = bigDecimal;
            this.type = type;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(AccruedInterest self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.amount);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.type);
        }

        public AccruedInterest(BigDecimal amount, Type type) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(type, "type");
            this.amount = amount;
            this.type = type;
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final Type getType() {
            return this.type;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: TradingOrder.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingOrderDetail$AccruedInterest$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Loss", "Gain", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;

            @SerializedName("loss")
            @SerialName("loss")
            public static final Type Loss = new Type("Loss", 0);

            @SerializedName("gain")
            @SerialName("gain")
            public static final Type Gain = new Type("Gain", 1);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{Loss, Gain};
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

            private Type(String str, int i) {
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }
}
