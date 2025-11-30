package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.Products;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: Products.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0003 !\"B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/moneyfarm/data/publicApi/Products;", "", ECommerceParamNames.PRODUCTS, "", "Lcom/moneyfarm/data/publicApi/Products$Product;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProducts$annotations", "()V", "getProducts", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Product", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class Products {

    @SerializedName(ECommerceParamNames.PRODUCTS)
    private final List<Product> products;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Products$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Products._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(Products$Product$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Products copy$default(Products products, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = products.products;
        }
        return products.copy(list);
    }

    @SerialName(ECommerceParamNames.PRODUCTS)
    public static /* synthetic */ void getProducts$annotations() {
    }

    public final List<Product> component1() {
        return this.products;
    }

    public final Products copy(List<Product> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        return new Products(products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Products) && Intrinsics.areEqual(this.products, ((Products) other).products);
    }

    public int hashCode() {
        return this.products.hashCode();
    }

    public String toString() {
        return "Products(products=" + this.products + ")";
    }

    /* compiled from: Products.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Products$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Products;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Products> serializer() {
            return Products$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Products(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, Products$$serializer.INSTANCE.getDescriptor());
        }
        this.products = list;
    }

    public Products(List<Product> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        this.products = products;
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    /* compiled from: Products.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0003CDEBS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bk\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jj\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\bHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010!\u0012\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010 R \u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010!\u0012\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010 R \u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010!\u0012\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010 R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010(R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010+¨\u0006F"}, d2 = {"Lcom/moneyfarm/data/publicApi/Products$Product;", "", "id", "", "name", "legalEntity", "Lcom/moneyfarm/data/publicApi/Products$Product$LegalEntity;", "minNumberOfPortfolios", "", "maxNumberOfPortfolios", "maxNumberOfAccounts", "investmentStrategy", "Lcom/moneyfarm/data/publicApi/InvestmentStrategy;", "investmentType", "Lcom/moneyfarm/data/publicApi/InvestmentType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Products$Product$LegalEntity;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/InvestmentStrategy;Lcom/moneyfarm/data/publicApi/InvestmentType;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Products$Product$LegalEntity;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/InvestmentStrategy;Lcom/moneyfarm/data/publicApi/InvestmentType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getLegalEntity$annotations", "getLegalEntity", "()Lcom/moneyfarm/data/publicApi/Products$Product$LegalEntity;", "getMinNumberOfPortfolios$annotations", "getMinNumberOfPortfolios", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxNumberOfPortfolios$annotations", "getMaxNumberOfPortfolios", "getMaxNumberOfAccounts$annotations", "getMaxNumberOfAccounts", "getInvestmentStrategy$annotations", "getInvestmentStrategy", "()Lcom/moneyfarm/data/publicApi/InvestmentStrategy;", "getInvestmentType$annotations", "getInvestmentType", "()Lcom/moneyfarm/data/publicApi/InvestmentType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Products$Product$LegalEntity;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/data/publicApi/InvestmentStrategy;Lcom/moneyfarm/data/publicApi/InvestmentType;)Lcom/moneyfarm/data/publicApi/Products$Product;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "LegalEntity", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Product {

        @SerializedName("id")
        private final String id;

        @SerializedName("investmentStrategy")
        private final InvestmentStrategy investmentStrategy;

        @SerializedName("investmentType")
        private final InvestmentType investmentType;

        @SerializedName("legalEntityId")
        private final LegalEntity legalEntity;

        @SerializedName("maxNumberOfAccounts")
        private final Integer maxNumberOfAccounts;

        @SerializedName("maxNumberOfPortfolios")
        private final Integer maxNumberOfPortfolios;

        @SerializedName("minNumberOfPortfolios")
        private final Integer minNumberOfPortfolios;

        @SerializedName("name")
        private final String name;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Products$Product$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = Products.Product._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Products$Product$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = Products.Product._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.Products$Product$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = Products.Product._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.Products.Product.LegalEntity", LegalEntity.values(), new String[]{"moneyfarm-gb", "moneyfarm-it"}, new Annotation[][]{null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return InvestmentStrategy.INSTANCE.serializer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return InvestmentType.INSTANCE.serializer();
        }

        public static /* synthetic */ Product copy$default(Product product, String str, String str2, LegalEntity legalEntity, Integer num, Integer num2, Integer num3, InvestmentStrategy investmentStrategy, InvestmentType investmentType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = product.id;
            }
            if ((i & 2) != 0) {
                str2 = product.name;
            }
            if ((i & 4) != 0) {
                legalEntity = product.legalEntity;
            }
            if ((i & 8) != 0) {
                num = product.minNumberOfPortfolios;
            }
            if ((i & 16) != 0) {
                num2 = product.maxNumberOfPortfolios;
            }
            if ((i & 32) != 0) {
                num3 = product.maxNumberOfAccounts;
            }
            if ((i & 64) != 0) {
                investmentStrategy = product.investmentStrategy;
            }
            if ((i & 128) != 0) {
                investmentType = product.investmentType;
            }
            InvestmentStrategy investmentStrategy2 = investmentStrategy;
            InvestmentType investmentType2 = investmentType;
            Integer num4 = num2;
            Integer num5 = num3;
            return product.copy(str, str2, legalEntity, num, num4, num5, investmentStrategy2, investmentType2);
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("investmentStrategy")
        public static /* synthetic */ void getInvestmentStrategy$annotations() {
        }

        @SerialName("investmentType")
        public static /* synthetic */ void getInvestmentType$annotations() {
        }

        @SerialName("legalEntityId")
        public static /* synthetic */ void getLegalEntity$annotations() {
        }

        @SerialName("maxNumberOfAccounts")
        public static /* synthetic */ void getMaxNumberOfAccounts$annotations() {
        }

        @SerialName("maxNumberOfPortfolios")
        public static /* synthetic */ void getMaxNumberOfPortfolios$annotations() {
        }

        @SerialName("minNumberOfPortfolios")
        public static /* synthetic */ void getMinNumberOfPortfolios$annotations() {
        }

        @SerialName("name")
        public static /* synthetic */ void getName$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final LegalEntity getLegalEntity() {
            return this.legalEntity;
        }

        /* renamed from: component4, reason: from getter */
        public final Integer getMinNumberOfPortfolios() {
            return this.minNumberOfPortfolios;
        }

        /* renamed from: component5, reason: from getter */
        public final Integer getMaxNumberOfPortfolios() {
            return this.maxNumberOfPortfolios;
        }

        /* renamed from: component6, reason: from getter */
        public final Integer getMaxNumberOfAccounts() {
            return this.maxNumberOfAccounts;
        }

        /* renamed from: component7, reason: from getter */
        public final InvestmentStrategy getInvestmentStrategy() {
            return this.investmentStrategy;
        }

        /* renamed from: component8, reason: from getter */
        public final InvestmentType getInvestmentType() {
            return this.investmentType;
        }

        public final Product copy(String id, String name, LegalEntity legalEntity, Integer minNumberOfPortfolios, Integer maxNumberOfPortfolios, Integer maxNumberOfAccounts, InvestmentStrategy investmentStrategy, InvestmentType investmentType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Product(id, name, legalEntity, minNumberOfPortfolios, maxNumberOfPortfolios, maxNumberOfAccounts, investmentStrategy, investmentType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return Intrinsics.areEqual(this.id, product.id) && Intrinsics.areEqual(this.name, product.name) && this.legalEntity == product.legalEntity && Intrinsics.areEqual(this.minNumberOfPortfolios, product.minNumberOfPortfolios) && Intrinsics.areEqual(this.maxNumberOfPortfolios, product.maxNumberOfPortfolios) && Intrinsics.areEqual(this.maxNumberOfAccounts, product.maxNumberOfAccounts) && this.investmentStrategy == product.investmentStrategy && this.investmentType == product.investmentType;
        }

        public int hashCode() {
            int hashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
            LegalEntity legalEntity = this.legalEntity;
            int hashCode2 = (hashCode + (legalEntity == null ? 0 : legalEntity.hashCode())) * 31;
            Integer num = this.minNumberOfPortfolios;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.maxNumberOfPortfolios;
            int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.maxNumberOfAccounts;
            int hashCode5 = (hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
            InvestmentStrategy investmentStrategy = this.investmentStrategy;
            int hashCode6 = (hashCode5 + (investmentStrategy == null ? 0 : investmentStrategy.hashCode())) * 31;
            InvestmentType investmentType = this.investmentType;
            return hashCode6 + (investmentType != null ? investmentType.hashCode() : 0);
        }

        public String toString() {
            return "Product(id=" + this.id + ", name=" + this.name + ", legalEntity=" + this.legalEntity + ", minNumberOfPortfolios=" + this.minNumberOfPortfolios + ", maxNumberOfPortfolios=" + this.maxNumberOfPortfolios + ", maxNumberOfAccounts=" + this.maxNumberOfAccounts + ", investmentStrategy=" + this.investmentStrategy + ", investmentType=" + this.investmentType + ")";
        }

        /* compiled from: Products.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/Products$Product$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/Products$Product;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Product> serializer() {
                return Products$Product$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Product(int i, String str, String str2, LegalEntity legalEntity, Integer num, Integer num2, Integer num3, InvestmentStrategy investmentStrategy, InvestmentType investmentType, SerializationConstructorMarker serializationConstructorMarker) {
            if (255 != (i & 255)) {
                PluginExceptionsKt.throwMissingFieldException(i, 255, Products$Product$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.name = str2;
            this.legalEntity = legalEntity;
            this.minNumberOfPortfolios = num;
            this.maxNumberOfPortfolios = num2;
            this.maxNumberOfAccounts = num3;
            this.investmentStrategy = investmentStrategy;
            this.investmentType = investmentType;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Product self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeStringElement(serialDesc, 1, self.name);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.legalEntity);
            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.minNumberOfPortfolios);
            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.maxNumberOfPortfolios);
            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.maxNumberOfAccounts);
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.investmentStrategy);
            output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.investmentType);
        }

        public Product(String id, String name, LegalEntity legalEntity, Integer num, Integer num2, Integer num3, InvestmentStrategy investmentStrategy, InvestmentType investmentType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
            this.legalEntity = legalEntity;
            this.minNumberOfPortfolios = num;
            this.maxNumberOfPortfolios = num2;
            this.maxNumberOfAccounts = num3;
            this.investmentStrategy = investmentStrategy;
            this.investmentType = investmentType;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final LegalEntity getLegalEntity() {
            return this.legalEntity;
        }

        public final Integer getMinNumberOfPortfolios() {
            return this.minNumberOfPortfolios;
        }

        public final Integer getMaxNumberOfPortfolios() {
            return this.maxNumberOfPortfolios;
        }

        public final Integer getMaxNumberOfAccounts() {
            return this.maxNumberOfAccounts;
        }

        public final InvestmentStrategy getInvestmentStrategy() {
            return this.investmentStrategy;
        }

        public final InvestmentType getInvestmentType() {
            return this.investmentType;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: Products.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/Products$Product$LegalEntity;", "", "<init>", "(Ljava/lang/String;I)V", "MoneyfarmGB", "MoneyfarmIT", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class LegalEntity {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ LegalEntity[] $VALUES;

            @SerializedName("moneyfarm-gb")
            @SerialName("moneyfarm-gb")
            public static final LegalEntity MoneyfarmGB = new LegalEntity("MoneyfarmGB", 0);

            @SerializedName("moneyfarm-it")
            @SerialName("moneyfarm-it")
            public static final LegalEntity MoneyfarmIT = new LegalEntity("MoneyfarmIT", 1);

            private static final /* synthetic */ LegalEntity[] $values() {
                return new LegalEntity[]{MoneyfarmGB, MoneyfarmIT};
            }

            public static EnumEntries<LegalEntity> getEntries() {
                return $ENTRIES;
            }

            public static LegalEntity valueOf(String str) {
                return (LegalEntity) Enum.valueOf(LegalEntity.class, str);
            }

            public static LegalEntity[] values() {
                return (LegalEntity[]) $VALUES.clone();
            }

            private LegalEntity(String str, int i) {
            }

            static {
                LegalEntity[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }
}
