package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.ManagementFees;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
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
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: ManagementFees.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0003ABCBK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011Bg\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003JY\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0013HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001J%\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0001¢\u0006\u0002\b@R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010#R\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010&R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010)R\u001c\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010)¨\u0006D"}, d2 = {"Lcom/moneyfarm/data/publicApi/ManagementFees;", "", "product", "Lcom/moneyfarm/data/publicApi/Product;", "distributionChannel", "", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "brackets", "", "Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket;", "freeAmount", "", "vatRate", "<init>", "(Lcom/moneyfarm/data/publicApi/Product;Ljava/lang/String;Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/Product;Ljava/lang/String;Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProduct$annotations", "()V", "getProduct", "()Lcom/moneyfarm/data/publicApi/Product;", "getDistributionChannel$annotations", "getDistributionChannel", "()Ljava/lang/String;", "getInvestmentStyle$annotations", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "getInvestmentAllocation$annotations", "getInvestmentAllocation", "()Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "getBrackets$annotations", "getBrackets", "()Ljava/util/List;", "getFreeAmount$annotations", "getFreeAmount", "()Ljava/lang/Number;", "getVatRate$annotations", "getVatRate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Bracket", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ManagementFees {

    @SerializedName("brackets")
    private final List<Bracket> brackets;

    @SerializedName("distributionChannel")
    private final String distributionChannel;

    @SerializedName("freeAmount")
    private final Number freeAmount;

    @SerializedName("investmentAllocation")
    private final InvestmentAllocation investmentAllocation;

    @SerializedName("investmentStyle")
    private final InvestmentStyle investmentStyle;

    @SerializedName("product")
    private final Product product;

    @SerializedName("vatRate")
    private final Number vatRate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = ManagementFees._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = ManagementFees._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = ManagementFees._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = ManagementFees._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = ManagementFees._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = ManagementFees._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return Product.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return InvestmentStyle.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.InvestmentAllocation", InvestmentAllocation.values(), new String[]{InvestmentAllocationKt.FIXED_KEY, InvestmentAllocationKt.MANAGED_KEY, InvestmentAllocationKt.MANAGED_COMPONENTS_KEY}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(ManagementFees$Bracket$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ ManagementFees copy$default(ManagementFees managementFees, Product product, String str, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List list, Number number, Number number2, int i, Object obj) {
        if ((i & 1) != 0) {
            product = managementFees.product;
        }
        if ((i & 2) != 0) {
            str = managementFees.distributionChannel;
        }
        if ((i & 4) != 0) {
            investmentStyle = managementFees.investmentStyle;
        }
        if ((i & 8) != 0) {
            investmentAllocation = managementFees.investmentAllocation;
        }
        if ((i & 16) != 0) {
            list = managementFees.brackets;
        }
        if ((i & 32) != 0) {
            number = managementFees.freeAmount;
        }
        if ((i & 64) != 0) {
            number2 = managementFees.vatRate;
        }
        Number number3 = number;
        Number number4 = number2;
        List list2 = list;
        InvestmentStyle investmentStyle2 = investmentStyle;
        return managementFees.copy(product, str, investmentStyle2, investmentAllocation, list2, number3, number4);
    }

    @SerialName("brackets")
    public static /* synthetic */ void getBrackets$annotations() {
    }

    @SerialName("distributionChannel")
    public static /* synthetic */ void getDistributionChannel$annotations() {
    }

    @SerialName("freeAmount")
    public static /* synthetic */ void getFreeAmount$annotations() {
    }

    @SerialName("investmentAllocation")
    public static /* synthetic */ void getInvestmentAllocation$annotations() {
    }

    @SerialName("investmentStyle")
    public static /* synthetic */ void getInvestmentStyle$annotations() {
    }

    @SerialName("product")
    public static /* synthetic */ void getProduct$annotations() {
    }

    @SerialName("vatRate")
    public static /* synthetic */ void getVatRate$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDistributionChannel() {
        return this.distributionChannel;
    }

    /* renamed from: component3, reason: from getter */
    public final InvestmentStyle getInvestmentStyle() {
        return this.investmentStyle;
    }

    /* renamed from: component4, reason: from getter */
    public final InvestmentAllocation getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    public final List<Bracket> component5() {
        return this.brackets;
    }

    /* renamed from: component6, reason: from getter */
    public final Number getFreeAmount() {
        return this.freeAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final Number getVatRate() {
        return this.vatRate;
    }

    public final ManagementFees copy(Product product, String distributionChannel, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List<Bracket> brackets, Number freeAmount, Number vatRate) {
        Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(brackets, "brackets");
        Intrinsics.checkNotNullParameter(vatRate, "vatRate");
        return new ManagementFees(product, distributionChannel, investmentStyle, investmentAllocation, brackets, freeAmount, vatRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManagementFees)) {
            return false;
        }
        ManagementFees managementFees = (ManagementFees) other;
        return this.product == managementFees.product && Intrinsics.areEqual(this.distributionChannel, managementFees.distributionChannel) && this.investmentStyle == managementFees.investmentStyle && this.investmentAllocation == managementFees.investmentAllocation && Intrinsics.areEqual(this.brackets, managementFees.brackets) && Intrinsics.areEqual(this.freeAmount, managementFees.freeAmount) && Intrinsics.areEqual(this.vatRate, managementFees.vatRate);
    }

    public int hashCode() {
        Product product = this.product;
        int hashCode = (((((((((product == null ? 0 : product.hashCode()) * 31) + this.distributionChannel.hashCode()) * 31) + this.investmentStyle.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31) + this.brackets.hashCode()) * 31;
        Number number = this.freeAmount;
        return ((hashCode + (number != null ? number.hashCode() : 0)) * 31) + this.vatRate.hashCode();
    }

    public String toString() {
        return "ManagementFees(product=" + this.product + ", distributionChannel=" + this.distributionChannel + ", investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", brackets=" + this.brackets + ", freeAmount=" + this.freeAmount + ", vatRate=" + this.vatRate + ")";
    }

    /* compiled from: ManagementFees.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ManagementFees$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ManagementFees;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ManagementFees> serializer() {
            return ManagementFees$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ManagementFees(int i, Product product, String str, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List list, Number number, Number number2, SerializationConstructorMarker serializationConstructorMarker) {
        if (95 != (i & 95)) {
            PluginExceptionsKt.throwMissingFieldException(i, 95, ManagementFees$$serializer.INSTANCE.getDescriptor());
        }
        this.product = product;
        this.distributionChannel = str;
        this.investmentStyle = investmentStyle;
        this.investmentAllocation = investmentAllocation;
        this.brackets = list;
        if ((i & 32) == 0) {
            this.freeAmount = null;
        } else {
            this.freeAmount = number;
        }
        this.vatRate = number2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(ManagementFees self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.product);
        output.encodeStringElement(serialDesc, 1, self.distributionChannel);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.investmentStyle);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.investmentAllocation);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.brackets);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.freeAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.freeAmount);
        }
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.vatRate);
    }

    public ManagementFees(Product product, String distributionChannel, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List<Bracket> brackets, Number number, Number vatRate) {
        Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(brackets, "brackets");
        Intrinsics.checkNotNullParameter(vatRate, "vatRate");
        this.product = product;
        this.distributionChannel = distributionChannel;
        this.investmentStyle = investmentStyle;
        this.investmentAllocation = investmentAllocation;
        this.brackets = brackets;
        this.freeAmount = number;
        this.vatRate = vatRate;
    }

    public /* synthetic */ ManagementFees(Product product, String str, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List list, Number number, Number number2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(product, str, investmentStyle, investmentAllocation, list, (i & 32) != 0 ? null : number, number2);
    }

    public final Product getProduct() {
        return this.product;
    }

    public final String getDistributionChannel() {
        return this.distributionChannel;
    }

    public final InvestmentStyle getInvestmentStyle() {
        return this.investmentStyle;
    }

    public final InvestmentAllocation getInvestmentAllocation() {
        return this.investmentAllocation;
    }

    public final List<Bracket> getBrackets() {
        return this.brackets;
    }

    public final Number getFreeAmount() {
        return this.freeAmount;
    }

    public final Number getVatRate() {
        return this.vatRate;
    }

    /* compiled from: ManagementFees.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 82\u00020\u0001:\u0003678B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003JD\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\rHÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001b\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u001e¨\u00069"}, d2 = {"Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket;", "", "type", "Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket$ValueType;", "fee", "", "discountedFee", "from", "", TypedValues.TransitionType.S_TO, "<init>", "(Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket$ValueType;DLjava/lang/Double;Ljava/lang/Number;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/ManagementFees$Bracket$ValueType;DLjava/lang/Double;Ljava/lang/Number;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket$ValueType;", "getFee$annotations", "getFee", "()D", "getDiscountedFee$annotations", "getDiscountedFee", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getFrom$annotations", "getFrom", "()Ljava/lang/Number;", "getTo$annotations", "getTo", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket$ValueType;DLjava/lang/Double;Ljava/lang/Number;Ljava/lang/Number;)Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "ValueType", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Bracket {

        @SerializedName("discountedFee")
        private final Double discountedFee;

        @SerializedName("fee")
        private final double fee;

        @SerializedName("from")
        private final Number from;

        @SerializedName(TypedValues.TransitionType.S_TO)
        private final Number to;

        @SerializedName("type")
        private final ValueType type;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$Bracket$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = ManagementFees.Bracket._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$Bracket$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = ManagementFees.Bracket._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ManagementFees$Bracket$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = ManagementFees.Bracket._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.ManagementFees.Bracket.ValueType", ValueType.values(), new String[]{"percentage", InvestmentAllocationKt.FIXED_KEY}, new Annotation[][]{null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ Bracket copy$default(Bracket bracket, ValueType valueType, double d, Double d2, Number number, Number number2, int i, Object obj) {
            if ((i & 1) != 0) {
                valueType = bracket.type;
            }
            if ((i & 2) != 0) {
                d = bracket.fee;
            }
            if ((i & 4) != 0) {
                d2 = bracket.discountedFee;
            }
            if ((i & 8) != 0) {
                number = bracket.from;
            }
            if ((i & 16) != 0) {
                number2 = bracket.to;
            }
            Number number3 = number2;
            Double d3 = d2;
            return bracket.copy(valueType, d, d3, number, number3);
        }

        @SerialName("discountedFee")
        public static /* synthetic */ void getDiscountedFee$annotations() {
        }

        @SerialName("fee")
        public static /* synthetic */ void getFee$annotations() {
        }

        @SerialName("from")
        public static /* synthetic */ void getFrom$annotations() {
        }

        @SerialName(TypedValues.TransitionType.S_TO)
        public static /* synthetic */ void getTo$annotations() {
        }

        @SerialName("type")
        public static /* synthetic */ void getType$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final ValueType getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final double getFee() {
            return this.fee;
        }

        /* renamed from: component3, reason: from getter */
        public final Double getDiscountedFee() {
            return this.discountedFee;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getFrom() {
            return this.from;
        }

        /* renamed from: component5, reason: from getter */
        public final Number getTo() {
            return this.to;
        }

        public final Bracket copy(ValueType type, double fee, Double discountedFee, Number from, Number to) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(from, "from");
            return new Bracket(type, fee, discountedFee, from, to);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bracket)) {
                return false;
            }
            Bracket bracket = (Bracket) other;
            return this.type == bracket.type && Double.compare(this.fee, bracket.fee) == 0 && Intrinsics.areEqual((Object) this.discountedFee, (Object) bracket.discountedFee) && Intrinsics.areEqual(this.from, bracket.from) && Intrinsics.areEqual(this.to, bracket.to);
        }

        public int hashCode() {
            int hashCode = ((this.type.hashCode() * 31) + Double.hashCode(this.fee)) * 31;
            Double d = this.discountedFee;
            int hashCode2 = (((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.from.hashCode()) * 31;
            Number number = this.to;
            return hashCode2 + (number != null ? number.hashCode() : 0);
        }

        public String toString() {
            return "Bracket(type=" + this.type + ", fee=" + this.fee + ", discountedFee=" + this.discountedFee + ", from=" + this.from + ", to=" + this.to + ")";
        }

        /* compiled from: ManagementFees.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Bracket> serializer() {
                return ManagementFees$Bracket$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Bracket(int i, ValueType valueType, double d, Double d2, Number number, Number number2, SerializationConstructorMarker serializationConstructorMarker) {
            if (11 != (i & 11)) {
                PluginExceptionsKt.throwMissingFieldException(i, 11, ManagementFees$Bracket$$serializer.INSTANCE.getDescriptor());
            }
            this.type = valueType;
            this.fee = d;
            if ((i & 4) == 0) {
                this.discountedFee = null;
            } else {
                this.discountedFee = d2;
            }
            this.from = number;
            if ((i & 16) == 0) {
                this.to = null;
            } else {
                this.to = number2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Bracket self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
            output.encodeDoubleElement(serialDesc, 1, self.fee);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.discountedFee != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.discountedFee);
            }
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.from);
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.to == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.to);
        }

        public Bracket(ValueType type, double d, Double d2, Number from, Number number) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(from, "from");
            this.type = type;
            this.fee = d;
            this.discountedFee = d2;
            this.from = from;
            this.to = number;
        }

        public /* synthetic */ Bracket(ValueType valueType, double d, Double d2, Number number, Number number2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(valueType, d, (i & 4) != 0 ? null : d2, number, (i & 16) != 0 ? null : number2);
        }

        public final ValueType getType() {
            return this.type;
        }

        public final double getFee() {
            return this.fee;
        }

        public final Double getDiscountedFee() {
            return this.discountedFee;
        }

        public final Number getFrom() {
            return this.from;
        }

        public final Number getTo() {
            return this.to;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: ManagementFees.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/ManagementFees$Bracket$ValueType;", "", "<init>", "(Ljava/lang/String;I)V", "Percentage", "Fixed", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class ValueType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ValueType[] $VALUES;

            @SerializedName("percentage")
            @SerialName("percentage")
            public static final ValueType Percentage = new ValueType("Percentage", 0);

            @SerializedName(InvestmentAllocationKt.FIXED_KEY)
            @SerialName(InvestmentAllocationKt.FIXED_KEY)
            public static final ValueType Fixed = new ValueType("Fixed", 1);

            private static final /* synthetic */ ValueType[] $values() {
                return new ValueType[]{Percentage, Fixed};
            }

            public static EnumEntries<ValueType> getEntries() {
                return $ENTRIES;
            }

            public static ValueType valueOf(String str) {
                return (ValueType) Enum.valueOf(ValueType.class, str);
            }

            public static ValueType[] values() {
                return (ValueType[]) $VALUES.clone();
            }

            private ValueType(String str, int i) {
            }

            static {
                ValueType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }
}
