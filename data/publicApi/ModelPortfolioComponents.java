package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.ModelPortfolioComponents;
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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: ModelPortfolioComponents.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0003 !\"B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents;", "", "items", "", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItems$annotations", "()V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Component", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class ModelPortfolioComponents {

    @SerializedName("items")
    private final List<Component> items;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolioComponents$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = ModelPortfolioComponents._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ModelPortfolioComponents$Component$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelPortfolioComponents copy$default(ModelPortfolioComponents modelPortfolioComponents, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = modelPortfolioComponents.items;
        }
        return modelPortfolioComponents.copy(list);
    }

    @SerialName("items")
    public static /* synthetic */ void getItems$annotations() {
    }

    public final List<Component> component1() {
        return this.items;
    }

    public final ModelPortfolioComponents copy(List<Component> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new ModelPortfolioComponents(items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ModelPortfolioComponents) && Intrinsics.areEqual(this.items, ((ModelPortfolioComponents) other).items);
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        return "ModelPortfolioComponents(items=" + this.items + ")";
    }

    /* compiled from: ModelPortfolioComponents.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ModelPortfolioComponents> serializer() {
            return ModelPortfolioComponents$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ModelPortfolioComponents(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, ModelPortfolioComponents$$serializer.INSTANCE.getDescriptor());
        }
        this.items = list;
    }

    public ModelPortfolioComponents(List<Component> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    public final List<Component> getItems() {
        return this.items;
    }

    /* compiled from: ModelPortfolioComponents.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 72\u00020\u0001:\u0003567B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rBS\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000fHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!¨\u00068"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component;", "", "id", "", "category", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "productDistributionChannels", "", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component$ProductDistributionChannel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getCategory$annotations", "getCategory", "getInvestmentStyle$annotations", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "getInvestmentAllocation$annotations", "getInvestmentAllocation", "()Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "getProductDistributionChannels$annotations", "getProductDistributionChannels", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "ProductDistributionChannel", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Component {

        @SerializedName("category")
        private final String category;

        @SerializedName("id")
        private final String id;

        @SerializedName("investmentAllocation")
        private final InvestmentAllocation investmentAllocation;

        @SerializedName("investmentStyle")
        private final InvestmentStyle investmentStyle;

        @SerializedName("productDistributionChannels")
        private final List<ProductDistributionChannel> productDistributionChannels;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolioComponents$Component$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = ModelPortfolioComponents.Component._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolioComponents$Component$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = ModelPortfolioComponents.Component._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.ModelPortfolioComponents$Component$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = ModelPortfolioComponents.Component._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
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
            return new ArrayListSerializer(ModelPortfolioComponents$Component$ProductDistributionChannel$$serializer.INSTANCE);
        }

        public static /* synthetic */ Component copy$default(Component component, String str, String str2, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = component.id;
            }
            if ((i & 2) != 0) {
                str2 = component.category;
            }
            if ((i & 4) != 0) {
                investmentStyle = component.investmentStyle;
            }
            if ((i & 8) != 0) {
                investmentAllocation = component.investmentAllocation;
            }
            if ((i & 16) != 0) {
                list = component.productDistributionChannels;
            }
            List list2 = list;
            InvestmentStyle investmentStyle2 = investmentStyle;
            return component.copy(str, str2, investmentStyle2, investmentAllocation, list2);
        }

        @SerialName("category")
        public static /* synthetic */ void getCategory$annotations() {
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("investmentAllocation")
        public static /* synthetic */ void getInvestmentAllocation$annotations() {
        }

        @SerialName("investmentStyle")
        public static /* synthetic */ void getInvestmentStyle$annotations() {
        }

        @SerialName("productDistributionChannels")
        public static /* synthetic */ void getProductDistributionChannels$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* renamed from: component3, reason: from getter */
        public final InvestmentStyle getInvestmentStyle() {
            return this.investmentStyle;
        }

        /* renamed from: component4, reason: from getter */
        public final InvestmentAllocation getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final List<ProductDistributionChannel> component5() {
            return this.productDistributionChannels;
        }

        public final Component copy(String id, String category, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List<ProductDistributionChannel> productDistributionChannels) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(productDistributionChannels, "productDistributionChannels");
            return new Component(id, category, investmentStyle, investmentAllocation, productDistributionChannels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Component)) {
                return false;
            }
            Component component = (Component) other;
            return Intrinsics.areEqual(this.id, component.id) && Intrinsics.areEqual(this.category, component.category) && this.investmentStyle == component.investmentStyle && this.investmentAllocation == component.investmentAllocation && Intrinsics.areEqual(this.productDistributionChannels, component.productDistributionChannels);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.category.hashCode()) * 31) + this.investmentStyle.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31) + this.productDistributionChannels.hashCode();
        }

        public String toString() {
            return "Component(id=" + this.id + ", category=" + this.category + ", investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", productDistributionChannels=" + this.productDistributionChannels + ")";
        }

        /* compiled from: ModelPortfolioComponents.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Component> serializer() {
                return ModelPortfolioComponents$Component$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Component(int i, String str, String str2, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List list, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (i & 31)) {
                PluginExceptionsKt.throwMissingFieldException(i, 31, ModelPortfolioComponents$Component$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.category = str2;
            this.investmentStyle = investmentStyle;
            this.investmentAllocation = investmentAllocation;
            this.productDistributionChannels = list;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Component self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeStringElement(serialDesc, 1, self.category);
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.investmentStyle);
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.investmentAllocation);
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.productDistributionChannels);
        }

        public Component(String id, String category, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, List<ProductDistributionChannel> productDistributionChannels) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(productDistributionChannels, "productDistributionChannels");
            this.id = id;
            this.category = category;
            this.investmentStyle = investmentStyle;
            this.investmentAllocation = investmentAllocation;
            this.productDistributionChannels = productDistributionChannels;
        }

        public final String getId() {
            return this.id;
        }

        public final String getCategory() {
            return this.category;
        }

        public final InvestmentStyle getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final InvestmentAllocation getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final List<ProductDistributionChannel> getProductDistributionChannels() {
            return this.productDistributionChannels;
        }

        /* compiled from: ModelPortfolioComponents.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006("}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component$ProductDistributionChannel;", "", "productId", "", "distributionId", "distributionChannel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProductId$annotations", "()V", "getProductId", "()Ljava/lang/String;", "getDistributionId$annotations", "getDistributionId", "getDistributionChannel$annotations", "getDistributionChannel", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class ProductDistributionChannel {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @SerializedName("distributionChannel")
            private final String distributionChannel;

            @SerializedName("distributionId")
            private final String distributionId;

            @SerializedName("productId")
            private final String productId;

            public static /* synthetic */ ProductDistributionChannel copy$default(ProductDistributionChannel productDistributionChannel, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = productDistributionChannel.productId;
                }
                if ((i & 2) != 0) {
                    str2 = productDistributionChannel.distributionId;
                }
                if ((i & 4) != 0) {
                    str3 = productDistributionChannel.distributionChannel;
                }
                return productDistributionChannel.copy(str, str2, str3);
            }

            @SerialName("distributionChannel")
            public static /* synthetic */ void getDistributionChannel$annotations() {
            }

            @SerialName("distributionId")
            public static /* synthetic */ void getDistributionId$annotations() {
            }

            @SerialName("productId")
            public static /* synthetic */ void getProductId$annotations() {
            }

            /* renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDistributionId() {
                return this.distributionId;
            }

            /* renamed from: component3, reason: from getter */
            public final String getDistributionChannel() {
                return this.distributionChannel;
            }

            public final ProductDistributionChannel copy(String productId, String distributionId, String distributionChannel) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(distributionId, "distributionId");
                Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
                return new ProductDistributionChannel(productId, distributionId, distributionChannel);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductDistributionChannel)) {
                    return false;
                }
                ProductDistributionChannel productDistributionChannel = (ProductDistributionChannel) other;
                return Intrinsics.areEqual(this.productId, productDistributionChannel.productId) && Intrinsics.areEqual(this.distributionId, productDistributionChannel.distributionId) && Intrinsics.areEqual(this.distributionChannel, productDistributionChannel.distributionChannel);
            }

            public int hashCode() {
                return (((this.productId.hashCode() * 31) + this.distributionId.hashCode()) * 31) + this.distributionChannel.hashCode();
            }

            public String toString() {
                return "ProductDistributionChannel(productId=" + this.productId + ", distributionId=" + this.distributionId + ", distributionChannel=" + this.distributionChannel + ")";
            }

            /* compiled from: ModelPortfolioComponents.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component$ProductDistributionChannel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents$Component$ProductDistributionChannel;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<ProductDistributionChannel> serializer() {
                    return ModelPortfolioComponents$Component$ProductDistributionChannel$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ ProductDistributionChannel(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
                if (7 != (i & 7)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 7, ModelPortfolioComponents$Component$ProductDistributionChannel$$serializer.INSTANCE.getDescriptor());
                }
                this.productId = str;
                this.distributionId = str2;
                this.distributionChannel = str3;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(ProductDistributionChannel self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.productId);
                output.encodeStringElement(serialDesc, 1, self.distributionId);
                output.encodeStringElement(serialDesc, 2, self.distributionChannel);
            }

            public ProductDistributionChannel(String productId, String distributionId, String distributionChannel) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(distributionId, "distributionId");
                Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
                this.productId = productId;
                this.distributionId = distributionId;
                this.distributionChannel = distributionChannel;
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getDistributionId() {
                return this.distributionId;
            }

            public final String getDistributionChannel() {
                return this.distributionChannel;
            }
        }
    }
}
