package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.ModelPortfolio;
import com.moneyfarm.data.publicApi.Portfolio;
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
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: ModelPortfolio.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \\2\u00020\u0001:\u0004YZ[\\B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f¢\u0006\u0004\b\u0019\u0010\u001aB§\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000f\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001eJ\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\t\u0010E\u001a\u00020\rHÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fHÆ\u0003J\t\u0010I\u001a\u00020\u0016HÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fHÆ\u0003J\u0099\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fHÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020\u0005HÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001J%\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00002\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0001¢\u0006\u0002\bXR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010 \u001a\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010 \u001a\u0004\b'\u0010%R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010 \u001a\u0004\b)\u0010*R\u001c\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010 \u001a\u0004\b,\u0010*R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010 \u001a\u0004\b.\u0010/R\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010 \u001a\u0004\b1\u00102R\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010 \u001a\u0004\b4\u00105R\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b6\u0010 \u001a\u0004\b7\u00105R\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010 \u001a\u0004\b9\u00105R\u001c\u0010\u0015\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b:\u0010 \u001a\u0004\b;\u0010<R\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b=\u0010 \u001a\u0004\b>\u00105¨\u0006]"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "", "id", "", "riskLevel", "", "complexityLevel", "expectedAnnualReturn", "", "expectedAnnualVolatility", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "assetClasses", "", "Lcom/moneyfarm/data/publicApi/Portfolio$AssetClass;", "components", "Lcom/moneyfarm/data/publicApi/Portfolio$Component;", "instruments", "Lcom/moneyfarm/data/publicApi/Portfolio$Holding$Instrument;", "expectedPerformance", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "historicalPerformance", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$HistoricalPerformance;", "<init>", "(Ljava/lang/String;IILjava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Lcom/moneyfarm/data/enum/InvestmentStyle;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;IILjava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Lcom/moneyfarm/data/enum/InvestmentStyle;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getRiskLevel$annotations", "getRiskLevel", "()I", "getComplexityLevel$annotations", "getComplexityLevel", "getExpectedAnnualReturn$annotations", "getExpectedAnnualReturn", "()Ljava/lang/Number;", "getExpectedAnnualVolatility$annotations", "getExpectedAnnualVolatility", "getInvestmentAllocation$annotations", "getInvestmentAllocation", "()Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "getInvestmentStyle$annotations", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "getAssetClasses$annotations", "getAssetClasses", "()Ljava/util/List;", "getComponents$annotations", "getComponents", "getInstruments$annotations", "getInstruments", "getExpectedPerformance$annotations", "getExpectedPerformance", "()Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "getHistoricalPerformance$annotations", "getHistoricalPerformance", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "ExpectedPerformances", "HistoricalPerformance", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ModelPortfolio {

    @SerializedName("assetClasses")
    private final List<Portfolio.AssetClass> assetClasses;

    @SerializedName("complexityLevel")
    private final int complexityLevel;

    @SerializedName("components")
    private final List<Portfolio.Component> components;

    @SerializedName("expectedAnnualReturn")
    private final Number expectedAnnualReturn;

    @SerializedName("expectedAnnualVolatility")
    private final Number expectedAnnualVolatility;

    @SerializedName("expectedPerformance")
    private final ExpectedPerformances expectedPerformance;

    @SerializedName("historicalPerformance")
    private final List<HistoricalPerformance> historicalPerformance;

    @SerializedName("id")
    private final String id;

    @SerializedName("instruments")
    private final List<Portfolio.Holding.Instrument> instruments;

    @SerializedName("investmentAllocation")
    private final InvestmentAllocation investmentAllocation;

    @SerializedName("investmentStyle")
    private final InvestmentStyle investmentStyle;

    @SerializedName("riskLevel")
    private final int riskLevel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = ModelPortfolio._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = ModelPortfolio._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = ModelPortfolio._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = ModelPortfolio._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = ModelPortfolio._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = ModelPortfolio._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$5;
            _childSerializers$_anonymous_$5 = ModelPortfolio._childSerializers$_anonymous_$5();
            return _childSerializers$_anonymous_$5;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$6;
            _childSerializers$_anonymous_$6 = ModelPortfolio._childSerializers$_anonymous_$6();
            return _childSerializers$_anonymous_$6;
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
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.InvestmentAllocation", InvestmentAllocation.values(), new String[]{InvestmentAllocationKt.FIXED_KEY, InvestmentAllocationKt.MANAGED_KEY, InvestmentAllocationKt.MANAGED_COMPONENTS_KEY}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return InvestmentStyle.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(Portfolio$AssetClass$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(Portfolio$Component$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ArrayListSerializer(Portfolio$Holding$Instrument$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ArrayListSerializer(ModelPortfolio$HistoricalPerformance$$serializer.INSTANCE);
    }

    public static /* synthetic */ ModelPortfolio copy$default(ModelPortfolio modelPortfolio, String str, int i, int i2, Number number, Number number2, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, List list, List list2, List list3, ExpectedPerformances expectedPerformances, List list4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = modelPortfolio.id;
        }
        if ((i3 & 2) != 0) {
            i = modelPortfolio.riskLevel;
        }
        if ((i3 & 4) != 0) {
            i2 = modelPortfolio.complexityLevel;
        }
        if ((i3 & 8) != 0) {
            number = modelPortfolio.expectedAnnualReturn;
        }
        if ((i3 & 16) != 0) {
            number2 = modelPortfolio.expectedAnnualVolatility;
        }
        if ((i3 & 32) != 0) {
            investmentAllocation = modelPortfolio.investmentAllocation;
        }
        if ((i3 & 64) != 0) {
            investmentStyle = modelPortfolio.investmentStyle;
        }
        if ((i3 & 128) != 0) {
            list = modelPortfolio.assetClasses;
        }
        if ((i3 & 256) != 0) {
            list2 = modelPortfolio.components;
        }
        if ((i3 & 512) != 0) {
            list3 = modelPortfolio.instruments;
        }
        if ((i3 & 1024) != 0) {
            expectedPerformances = modelPortfolio.expectedPerformance;
        }
        if ((i3 & 2048) != 0) {
            list4 = modelPortfolio.historicalPerformance;
        }
        ExpectedPerformances expectedPerformances2 = expectedPerformances;
        List list5 = list4;
        List list6 = list2;
        List list7 = list3;
        InvestmentStyle investmentStyle2 = investmentStyle;
        List list8 = list;
        Number number3 = number2;
        InvestmentAllocation investmentAllocation2 = investmentAllocation;
        return modelPortfolio.copy(str, i, i2, number, number3, investmentAllocation2, investmentStyle2, list8, list6, list7, expectedPerformances2, list5);
    }

    @SerialName("assetClasses")
    public static /* synthetic */ void getAssetClasses$annotations() {
    }

    @SerialName("complexityLevel")
    public static /* synthetic */ void getComplexityLevel$annotations() {
    }

    @SerialName("components")
    public static /* synthetic */ void getComponents$annotations() {
    }

    @SerialName("expectedAnnualReturn")
    public static /* synthetic */ void getExpectedAnnualReturn$annotations() {
    }

    @SerialName("expectedAnnualVolatility")
    public static /* synthetic */ void getExpectedAnnualVolatility$annotations() {
    }

    @SerialName("expectedPerformance")
    public static /* synthetic */ void getExpectedPerformance$annotations() {
    }

    @SerialName("historicalPerformance")
    public static /* synthetic */ void getHistoricalPerformance$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("instruments")
    public static /* synthetic */ void getInstruments$annotations() {
    }

    @SerialName("investmentAllocation")
    public static /* synthetic */ void getInvestmentAllocation$annotations() {
    }

    @SerialName("investmentStyle")
    public static /* synthetic */ void getInvestmentStyle$annotations() {
    }

    @SerialName("riskLevel")
    public static /* synthetic */ void getRiskLevel$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<Portfolio.Holding.Instrument> component10() {
        return this.instruments;
    }

    /* renamed from: component11, reason: from getter */
    public final ExpectedPerformances getExpectedPerformance() {
        return this.expectedPerformance;
    }

    public final List<HistoricalPerformance> component12() {
        return this.historicalPerformance;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRiskLevel() {
        return this.riskLevel;
    }

    /* renamed from: component3, reason: from getter */
    public final int getComplexityLevel() {
        return this.complexityLevel;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getExpectedAnnualReturn() {
        return this.expectedAnnualReturn;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getExpectedAnnualVolatility() {
        return this.expectedAnnualVolatility;
    }

    /* renamed from: component6, reason: from getter */
    public final InvestmentAllocation getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    /* renamed from: component7, reason: from getter */
    public final InvestmentStyle getInvestmentStyle() {
        return this.investmentStyle;
    }

    public final List<Portfolio.AssetClass> component8() {
        return this.assetClasses;
    }

    public final List<Portfolio.Component> component9() {
        return this.components;
    }

    public final ModelPortfolio copy(String id, int riskLevel, int complexityLevel, Number expectedAnnualReturn, Number expectedAnnualVolatility, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, List<Portfolio.AssetClass> assetClasses, List<Portfolio.Component> components, List<Portfolio.Holding.Instrument> instruments, ExpectedPerformances expectedPerformance, List<HistoricalPerformance> historicalPerformance) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(expectedAnnualReturn, "expectedAnnualReturn");
        Intrinsics.checkNotNullParameter(expectedAnnualVolatility, "expectedAnnualVolatility");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Intrinsics.checkNotNullParameter(expectedPerformance, "expectedPerformance");
        Intrinsics.checkNotNullParameter(historicalPerformance, "historicalPerformance");
        return new ModelPortfolio(id, riskLevel, complexityLevel, expectedAnnualReturn, expectedAnnualVolatility, investmentAllocation, investmentStyle, assetClasses, components, instruments, expectedPerformance, historicalPerformance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelPortfolio)) {
            return false;
        }
        ModelPortfolio modelPortfolio = (ModelPortfolio) other;
        return Intrinsics.areEqual(this.id, modelPortfolio.id) && this.riskLevel == modelPortfolio.riskLevel && this.complexityLevel == modelPortfolio.complexityLevel && Intrinsics.areEqual(this.expectedAnnualReturn, modelPortfolio.expectedAnnualReturn) && Intrinsics.areEqual(this.expectedAnnualVolatility, modelPortfolio.expectedAnnualVolatility) && this.investmentAllocation == modelPortfolio.investmentAllocation && this.investmentStyle == modelPortfolio.investmentStyle && Intrinsics.areEqual(this.assetClasses, modelPortfolio.assetClasses) && Intrinsics.areEqual(this.components, modelPortfolio.components) && Intrinsics.areEqual(this.instruments, modelPortfolio.instruments) && Intrinsics.areEqual(this.expectedPerformance, modelPortfolio.expectedPerformance) && Intrinsics.areEqual(this.historicalPerformance, modelPortfolio.historicalPerformance);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.riskLevel)) * 31) + Integer.hashCode(this.complexityLevel)) * 31) + this.expectedAnnualReturn.hashCode()) * 31) + this.expectedAnnualVolatility.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31) + this.investmentStyle.hashCode()) * 31) + this.assetClasses.hashCode()) * 31) + this.components.hashCode()) * 31) + this.instruments.hashCode()) * 31) + this.expectedPerformance.hashCode()) * 31) + this.historicalPerformance.hashCode();
    }

    public String toString() {
        return "ModelPortfolio(id=" + this.id + ", riskLevel=" + this.riskLevel + ", complexityLevel=" + this.complexityLevel + ", expectedAnnualReturn=" + this.expectedAnnualReturn + ", expectedAnnualVolatility=" + this.expectedAnnualVolatility + ", investmentAllocation=" + this.investmentAllocation + ", investmentStyle=" + this.investmentStyle + ", assetClasses=" + this.assetClasses + ", components=" + this.components + ", instruments=" + this.instruments + ", expectedPerformance=" + this.expectedPerformance + ", historicalPerformance=" + this.historicalPerformance + ")";
    }

    /* compiled from: ModelPortfolio.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ModelPortfolio> serializer() {
            return ModelPortfolio$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ModelPortfolio(int i, String str, int i2, int i3, Number number, Number number2, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, List list, List list2, List list3, ExpectedPerformances expectedPerformances, List list4, SerializationConstructorMarker serializationConstructorMarker) {
        if (4095 != (i & 4095)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4095, ModelPortfolio$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.riskLevel = i2;
        this.complexityLevel = i3;
        this.expectedAnnualReturn = number;
        this.expectedAnnualVolatility = number2;
        this.investmentAllocation = investmentAllocation;
        this.investmentStyle = investmentStyle;
        this.assetClasses = list;
        this.components = list2;
        this.instruments = list3;
        this.expectedPerformance = expectedPerformances;
        this.historicalPerformance = list4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ModelPortfolio self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeIntElement(serialDesc, 1, self.riskLevel);
        output.encodeIntElement(serialDesc, 2, self.complexityLevel);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.expectedAnnualReturn);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.expectedAnnualVolatility);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.investmentAllocation);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.investmentStyle);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.assetClasses);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.components);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.instruments);
        output.encodeSerializableElement(serialDesc, 10, ModelPortfolio$ExpectedPerformances$$serializer.INSTANCE, self.expectedPerformance);
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.historicalPerformance);
    }

    public ModelPortfolio(String id, int i, int i2, Number expectedAnnualReturn, Number expectedAnnualVolatility, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, List<Portfolio.AssetClass> assetClasses, List<Portfolio.Component> components, List<Portfolio.Holding.Instrument> instruments, ExpectedPerformances expectedPerformance, List<HistoricalPerformance> historicalPerformance) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(expectedAnnualReturn, "expectedAnnualReturn");
        Intrinsics.checkNotNullParameter(expectedAnnualVolatility, "expectedAnnualVolatility");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Intrinsics.checkNotNullParameter(expectedPerformance, "expectedPerformance");
        Intrinsics.checkNotNullParameter(historicalPerformance, "historicalPerformance");
        this.id = id;
        this.riskLevel = i;
        this.complexityLevel = i2;
        this.expectedAnnualReturn = expectedAnnualReturn;
        this.expectedAnnualVolatility = expectedAnnualVolatility;
        this.investmentAllocation = investmentAllocation;
        this.investmentStyle = investmentStyle;
        this.assetClasses = assetClasses;
        this.components = components;
        this.instruments = instruments;
        this.expectedPerformance = expectedPerformance;
        this.historicalPerformance = historicalPerformance;
    }

    public final String getId() {
        return this.id;
    }

    public final int getRiskLevel() {
        return this.riskLevel;
    }

    public final int getComplexityLevel() {
        return this.complexityLevel;
    }

    public final Number getExpectedAnnualReturn() {
        return this.expectedAnnualReturn;
    }

    public final Number getExpectedAnnualVolatility() {
        return this.expectedAnnualVolatility;
    }

    public final InvestmentAllocation getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    public final InvestmentStyle getInvestmentStyle() {
        return this.investmentStyle;
    }

    public final List<Portfolio.AssetClass> getAssetClasses() {
        return this.assetClasses;
    }

    public final List<Portfolio.Component> getComponents() {
        return this.components;
    }

    public final List<Portfolio.Holding.Instrument> getInstruments() {
        return this.instruments;
    }

    public final ExpectedPerformances getExpectedPerformance() {
        return this.expectedPerformance;
    }

    public final List<HistoricalPerformance> getHistoricalPerformance() {
        return this.historicalPerformance;
    }

    /* compiled from: ModelPortfolio.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0003012BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nBk\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JY\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\fHÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013¨\u00063"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "", "mean", "", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances$ExpectedPerformance;", "percentage0025", "percentage0275", "percentage0725", "percentage0975", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMean$annotations", "()V", "getMean", "()Ljava/util/List;", "getPercentage0025$annotations", "getPercentage0025", "getPercentage0275$annotations", "getPercentage0275", "getPercentage0725$annotations", "getPercentage0725", "getPercentage0975$annotations", "getPercentage0975", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "ExpectedPerformance", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class ExpectedPerformances {

        @SerializedName("mean")
        private final List<ExpectedPerformance> mean;

        @SerializedName("perc0025")
        private final List<ExpectedPerformance> percentage0025;

        @SerializedName("perc0275")
        private final List<ExpectedPerformance> percentage0275;

        @SerializedName("perc0725")
        private final List<ExpectedPerformance> percentage0725;

        @SerializedName("perc0975")
        private final List<ExpectedPerformance> percentage0975;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$ExpectedPerformances$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = ModelPortfolio.ExpectedPerformances._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$ExpectedPerformances$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = ModelPortfolio.ExpectedPerformances._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$ExpectedPerformances$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = ModelPortfolio.ExpectedPerformances._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$ExpectedPerformances$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$2;
                _childSerializers$_anonymous_$2 = ModelPortfolio.ExpectedPerformances._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$ExpectedPerformances$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$3;
                _childSerializers$_anonymous_$3 = ModelPortfolio.ExpectedPerformances._childSerializers$_anonymous_$3();
                return _childSerializers$_anonymous_$3;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ArrayListSerializer(ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ArrayListSerializer(ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
            return new ArrayListSerializer(ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$serializer.INSTANCE);
        }

        public static /* synthetic */ ExpectedPerformances copy$default(ExpectedPerformances expectedPerformances, List list, List list2, List list3, List list4, List list5, int i, Object obj) {
            if ((i & 1) != 0) {
                list = expectedPerformances.mean;
            }
            if ((i & 2) != 0) {
                list2 = expectedPerformances.percentage0025;
            }
            if ((i & 4) != 0) {
                list3 = expectedPerformances.percentage0275;
            }
            if ((i & 8) != 0) {
                list4 = expectedPerformances.percentage0725;
            }
            if ((i & 16) != 0) {
                list5 = expectedPerformances.percentage0975;
            }
            List list6 = list5;
            List list7 = list3;
            return expectedPerformances.copy(list, list2, list7, list4, list6);
        }

        @SerialName("mean")
        public static /* synthetic */ void getMean$annotations() {
        }

        @SerialName("perc0025")
        public static /* synthetic */ void getPercentage0025$annotations() {
        }

        @SerialName("perc0275")
        public static /* synthetic */ void getPercentage0275$annotations() {
        }

        @SerialName("perc0725")
        public static /* synthetic */ void getPercentage0725$annotations() {
        }

        @SerialName("perc0975")
        public static /* synthetic */ void getPercentage0975$annotations() {
        }

        public final List<ExpectedPerformance> component1() {
            return this.mean;
        }

        public final List<ExpectedPerformance> component2() {
            return this.percentage0025;
        }

        public final List<ExpectedPerformance> component3() {
            return this.percentage0275;
        }

        public final List<ExpectedPerformance> component4() {
            return this.percentage0725;
        }

        public final List<ExpectedPerformance> component5() {
            return this.percentage0975;
        }

        public final ExpectedPerformances copy(List<ExpectedPerformance> mean, List<ExpectedPerformance> percentage0025, List<ExpectedPerformance> percentage0275, List<ExpectedPerformance> percentage0725, List<ExpectedPerformance> percentage0975) {
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(percentage0025, "percentage0025");
            Intrinsics.checkNotNullParameter(percentage0275, "percentage0275");
            Intrinsics.checkNotNullParameter(percentage0725, "percentage0725");
            Intrinsics.checkNotNullParameter(percentage0975, "percentage0975");
            return new ExpectedPerformances(mean, percentage0025, percentage0275, percentage0725, percentage0975);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpectedPerformances)) {
                return false;
            }
            ExpectedPerformances expectedPerformances = (ExpectedPerformances) other;
            return Intrinsics.areEqual(this.mean, expectedPerformances.mean) && Intrinsics.areEqual(this.percentage0025, expectedPerformances.percentage0025) && Intrinsics.areEqual(this.percentage0275, expectedPerformances.percentage0275) && Intrinsics.areEqual(this.percentage0725, expectedPerformances.percentage0725) && Intrinsics.areEqual(this.percentage0975, expectedPerformances.percentage0975);
        }

        public int hashCode() {
            return (((((((this.mean.hashCode() * 31) + this.percentage0025.hashCode()) * 31) + this.percentage0275.hashCode()) * 31) + this.percentage0725.hashCode()) * 31) + this.percentage0975.hashCode();
        }

        public String toString() {
            return "ExpectedPerformances(mean=" + this.mean + ", percentage0025=" + this.percentage0025 + ", percentage0275=" + this.percentage0275 + ", percentage0725=" + this.percentage0725 + ", percentage0975=" + this.percentage0975 + ")";
        }

        /* compiled from: ModelPortfolio.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ExpectedPerformances> serializer() {
                return ModelPortfolio$ExpectedPerformances$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ExpectedPerformances(int i, List list, List list2, List list3, List list4, List list5, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (i & 31)) {
                PluginExceptionsKt.throwMissingFieldException(i, 31, ModelPortfolio$ExpectedPerformances$$serializer.INSTANCE.getDescriptor());
            }
            this.mean = list;
            this.percentage0025 = list2;
            this.percentage0275 = list3;
            this.percentage0725 = list4;
            this.percentage0975 = list5;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(ExpectedPerformances self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.mean);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.percentage0025);
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.percentage0275);
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.percentage0725);
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.percentage0975);
        }

        public ExpectedPerformances(List<ExpectedPerformance> mean, List<ExpectedPerformance> percentage0025, List<ExpectedPerformance> percentage0275, List<ExpectedPerformance> percentage0725, List<ExpectedPerformance> percentage0975) {
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(percentage0025, "percentage0025");
            Intrinsics.checkNotNullParameter(percentage0275, "percentage0275");
            Intrinsics.checkNotNullParameter(percentage0725, "percentage0725");
            Intrinsics.checkNotNullParameter(percentage0975, "percentage0975");
            this.mean = mean;
            this.percentage0025 = percentage0025;
            this.percentage0275 = percentage0275;
            this.percentage0725 = percentage0725;
            this.percentage0975 = percentage0975;
        }

        public final List<ExpectedPerformance> getMean() {
            return this.mean;
        }

        public final List<ExpectedPerformance> getPercentage0025() {
            return this.percentage0025;
        }

        public final List<ExpectedPerformance> getPercentage0275() {
            return this.percentage0275;
        }

        public final List<ExpectedPerformance> getPercentage0725() {
            return this.percentage0725;
        }

        public final List<ExpectedPerformance> getPercentage0975() {
            return this.percentage0975;
        }

        /* compiled from: ModelPortfolio.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances$ExpectedPerformance;", "", "year", "", "expectedValue", "", "<init>", "(ILjava/lang/Number;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getYear$annotations", "()V", "getYear", "()I", "getExpectedValue$annotations", "getExpectedValue", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class ExpectedPerformance {

            @SerializedName("expectedValue")
            private final Number expectedValue;

            @SerializedName("year")
            private final int year;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = ModelPortfolio.ExpectedPerformances.ExpectedPerformance._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            })};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
            }

            public static /* synthetic */ ExpectedPerformance copy$default(ExpectedPerformance expectedPerformance, int i, Number number, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = expectedPerformance.year;
                }
                if ((i2 & 2) != 0) {
                    number = expectedPerformance.expectedValue;
                }
                return expectedPerformance.copy(i, number);
            }

            @SerialName("expectedValue")
            public static /* synthetic */ void getExpectedValue$annotations() {
            }

            @SerialName("year")
            public static /* synthetic */ void getYear$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final int getYear() {
                return this.year;
            }

            /* renamed from: component2, reason: from getter */
            public final Number getExpectedValue() {
                return this.expectedValue;
            }

            public final ExpectedPerformance copy(int year, Number expectedValue) {
                Intrinsics.checkNotNullParameter(expectedValue, "expectedValue");
                return new ExpectedPerformance(year, expectedValue);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExpectedPerformance)) {
                    return false;
                }
                ExpectedPerformance expectedPerformance = (ExpectedPerformance) other;
                return this.year == expectedPerformance.year && Intrinsics.areEqual(this.expectedValue, expectedPerformance.expectedValue);
            }

            public int hashCode() {
                return (Integer.hashCode(this.year) * 31) + this.expectedValue.hashCode();
            }

            public String toString() {
                return "ExpectedPerformance(year=" + this.year + ", expectedValue=" + this.expectedValue + ")";
            }

            /* compiled from: ModelPortfolio.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances$ExpectedPerformance$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances$ExpectedPerformance;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<ExpectedPerformance> serializer() {
                    return ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ ExpectedPerformance(int i, int i2, Number number, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, ModelPortfolio$ExpectedPerformances$ExpectedPerformance$$serializer.INSTANCE.getDescriptor());
                }
                this.year = i2;
                this.expectedValue = number;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(ExpectedPerformance self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeIntElement(serialDesc, 0, self.year);
                output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.expectedValue);
            }

            public ExpectedPerformance(int i, Number expectedValue) {
                Intrinsics.checkNotNullParameter(expectedValue, "expectedValue");
                this.year = i;
                this.expectedValue = expectedValue;
            }

            public final int getYear() {
                return this.year;
            }

            public final Number getExpectedValue() {
                return this.expectedValue;
            }
        }
    }

    /* compiled from: ModelPortfolio.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio$HistoricalPerformance;", "", StringLookupFactory.KEY_DATE, "", "performance", "", "<init>", "(Ljava/lang/String;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDate$annotations", "()V", "getDate", "()Ljava/lang/String;", "getPerformance$annotations", "getPerformance", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class HistoricalPerformance {

        @SerializedName(StringLookupFactory.KEY_DATE)
        private final String date;

        @SerializedName("performance")
        private final Number performance;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolio$HistoricalPerformance$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = ModelPortfolio.HistoricalPerformance._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ HistoricalPerformance copy$default(HistoricalPerformance historicalPerformance, String str, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = historicalPerformance.date;
            }
            if ((i & 2) != 0) {
                number = historicalPerformance.performance;
            }
            return historicalPerformance.copy(str, number);
        }

        @SerialName(StringLookupFactory.KEY_DATE)
        public static /* synthetic */ void getDate$annotations() {
        }

        @SerialName("performance")
        public static /* synthetic */ void getPerformance$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getPerformance() {
            return this.performance;
        }

        public final HistoricalPerformance copy(String date, Number performance) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(performance, "performance");
            return new HistoricalPerformance(date, performance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoricalPerformance)) {
                return false;
            }
            HistoricalPerformance historicalPerformance = (HistoricalPerformance) other;
            return Intrinsics.areEqual(this.date, historicalPerformance.date) && Intrinsics.areEqual(this.performance, historicalPerformance.performance);
        }

        public int hashCode() {
            return (this.date.hashCode() * 31) + this.performance.hashCode();
        }

        public String toString() {
            return "HistoricalPerformance(date=" + this.date + ", performance=" + this.performance + ")";
        }

        /* compiled from: ModelPortfolio.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolio$HistoricalPerformance$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$HistoricalPerformance;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<HistoricalPerformance> serializer() {
                return ModelPortfolio$HistoricalPerformance$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ HistoricalPerformance(int i, String str, Number number, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, ModelPortfolio$HistoricalPerformance$$serializer.INSTANCE.getDescriptor());
            }
            this.date = str;
            this.performance = number;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(HistoricalPerformance self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.date);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.performance);
        }

        public HistoricalPerformance(String date, Number performance) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(performance, "performance");
            this.date = date;
            this.performance = performance;
        }

        public final String getDate() {
            return this.date;
        }

        public final Number getPerformance() {
            return this.performance;
        }
    }
}
