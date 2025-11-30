package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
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
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioRecommendationsRequest.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fB[\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003JO\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0007HÖ\u0001J\t\u00101\u001a\u00020\nHÖ\u0001J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010 R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010#R\u001e\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010#¨\u0006<"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;", "", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "timeHorizonYears", "", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "", "", "contributionOneOffAmount", "", "contributionMonthlyAmount", "<init>", "(Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;ILjava/util/List;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;ILjava/util/List;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvestmentStyle$annotations", "()V", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "getInvestmentAllocation$annotations", "getInvestmentAllocation", "()Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "getTimeHorizonYears$annotations", "getTimeHorizonYears", "()I", "getSatellites$annotations", "getSatellites", "()Ljava/util/List;", "getContributionOneOffAmount$annotations", "getContributionOneOffAmount", "()Ljava/lang/Number;", "getContributionMonthlyAmount$annotations", "getContributionMonthlyAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioRecommendationsRequest {

    @SerializedName("contributionMonthlyAmount")
    private final Number contributionMonthlyAmount;

    @SerializedName("contributionOneOffAmount")
    private final Number contributionOneOffAmount;

    @SerializedName("investmentAllocation")
    private final InvestmentAllocation investmentAllocation;

    @SerializedName("investmentStyle")
    private final InvestmentStyle investmentStyle;

    @SerializedName(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID)
    private final List<String> satellites;

    @SerializedName("timeHorizonYears")
    private final int timeHorizonYears;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioRecommendationsRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = PortfolioRecommendationsRequest._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsRequest$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = PortfolioRecommendationsRequest._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsRequest$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = PortfolioRecommendationsRequest._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioRecommendationsRequest$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = PortfolioRecommendationsRequest._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvestmentStyle.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.InvestmentAllocation", InvestmentAllocation.values(), new String[]{InvestmentAllocationKt.FIXED_KEY, InvestmentAllocationKt.MANAGED_KEY, InvestmentAllocationKt.MANAGED_COMPONENTS_KEY}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ PortfolioRecommendationsRequest copy$default(PortfolioRecommendationsRequest portfolioRecommendationsRequest, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int i, List list, Number number, Number number2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            investmentStyle = portfolioRecommendationsRequest.investmentStyle;
        }
        if ((i2 & 2) != 0) {
            investmentAllocation = portfolioRecommendationsRequest.investmentAllocation;
        }
        if ((i2 & 4) != 0) {
            i = portfolioRecommendationsRequest.timeHorizonYears;
        }
        if ((i2 & 8) != 0) {
            list = portfolioRecommendationsRequest.satellites;
        }
        if ((i2 & 16) != 0) {
            number = portfolioRecommendationsRequest.contributionOneOffAmount;
        }
        if ((i2 & 32) != 0) {
            number2 = portfolioRecommendationsRequest.contributionMonthlyAmount;
        }
        Number number3 = number;
        Number number4 = number2;
        return portfolioRecommendationsRequest.copy(investmentStyle, investmentAllocation, i, list, number3, number4);
    }

    @SerialName("contributionMonthlyAmount")
    public static /* synthetic */ void getContributionMonthlyAmount$annotations() {
    }

    @SerialName("contributionOneOffAmount")
    public static /* synthetic */ void getContributionOneOffAmount$annotations() {
    }

    @SerialName("investmentAllocation")
    public static /* synthetic */ void getInvestmentAllocation$annotations() {
    }

    @SerialName("investmentStyle")
    public static /* synthetic */ void getInvestmentStyle$annotations() {
    }

    @SerialName(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID)
    public static /* synthetic */ void getSatellites$annotations() {
    }

    @SerialName("timeHorizonYears")
    public static /* synthetic */ void getTimeHorizonYears$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final InvestmentStyle getInvestmentStyle() {
        return this.investmentStyle;
    }

    /* renamed from: component2, reason: from getter */
    public final InvestmentAllocation getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTimeHorizonYears() {
        return this.timeHorizonYears;
    }

    public final List<String> component4() {
        return this.satellites;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getContributionOneOffAmount() {
        return this.contributionOneOffAmount;
    }

    /* renamed from: component6, reason: from getter */
    public final Number getContributionMonthlyAmount() {
        return this.contributionMonthlyAmount;
    }

    public final PortfolioRecommendationsRequest copy(InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int timeHorizonYears, List<String> satellites, Number contributionOneOffAmount, Number contributionMonthlyAmount) {
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(satellites, "satellites");
        return new PortfolioRecommendationsRequest(investmentStyle, investmentAllocation, timeHorizonYears, satellites, contributionOneOffAmount, contributionMonthlyAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioRecommendationsRequest)) {
            return false;
        }
        PortfolioRecommendationsRequest portfolioRecommendationsRequest = (PortfolioRecommendationsRequest) other;
        return this.investmentStyle == portfolioRecommendationsRequest.investmentStyle && this.investmentAllocation == portfolioRecommendationsRequest.investmentAllocation && this.timeHorizonYears == portfolioRecommendationsRequest.timeHorizonYears && Intrinsics.areEqual(this.satellites, portfolioRecommendationsRequest.satellites) && Intrinsics.areEqual(this.contributionOneOffAmount, portfolioRecommendationsRequest.contributionOneOffAmount) && Intrinsics.areEqual(this.contributionMonthlyAmount, portfolioRecommendationsRequest.contributionMonthlyAmount);
    }

    public int hashCode() {
        int hashCode = ((((((this.investmentStyle.hashCode() * 31) + this.investmentAllocation.hashCode()) * 31) + Integer.hashCode(this.timeHorizonYears)) * 31) + this.satellites.hashCode()) * 31;
        Number number = this.contributionOneOffAmount;
        int hashCode2 = (hashCode + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.contributionMonthlyAmount;
        return hashCode2 + (number2 != null ? number2.hashCode() : 0);
    }

    public String toString() {
        return "PortfolioRecommendationsRequest(investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", timeHorizonYears=" + this.timeHorizonYears + ", satellites=" + this.satellites + ", contributionOneOffAmount=" + this.contributionOneOffAmount + ", contributionMonthlyAmount=" + this.contributionMonthlyAmount + ")";
    }

    /* compiled from: PortfolioRecommendationsRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioRecommendationsRequest> serializer() {
            return PortfolioRecommendationsRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioRecommendationsRequest(int i, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int i2, List list, Number number, Number number2, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, PortfolioRecommendationsRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.investmentStyle = investmentStyle;
        this.investmentAllocation = investmentAllocation;
        this.timeHorizonYears = i2;
        this.satellites = list;
        this.contributionOneOffAmount = number;
        this.contributionMonthlyAmount = number2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioRecommendationsRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.investmentStyle);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.investmentAllocation);
        output.encodeIntElement(serialDesc, 2, self.timeHorizonYears);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.satellites);
        output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.contributionOneOffAmount);
        output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.contributionMonthlyAmount);
    }

    public PortfolioRecommendationsRequest(InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, int i, List<String> satellites, Number number, Number number2) {
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(satellites, "satellites");
        this.investmentStyle = investmentStyle;
        this.investmentAllocation = investmentAllocation;
        this.timeHorizonYears = i;
        this.satellites = satellites;
        this.contributionOneOffAmount = number;
        this.contributionMonthlyAmount = number2;
    }

    public final InvestmentStyle getInvestmentStyle() {
        return this.investmentStyle;
    }

    public final InvestmentAllocation getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    public final int getTimeHorizonYears() {
        return this.timeHorizonYears;
    }

    public final List<String> getSatellites() {
        return this.satellites;
    }

    public final Number getContributionOneOffAmount() {
        return this.contributionOneOffAmount;
    }

    public final Number getContributionMonthlyAmount() {
        return this.contributionMonthlyAmount;
    }
}
