package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioApplicationRequest.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0006$%&'()B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006*"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;", "", "portfolioName", "", "product", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$ProductRequest;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$ProductRequest;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$ProductRequest;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioName$annotations", "()V", "getPortfolioName", "()Ljava/lang/String;", "getProduct$annotations", "getProduct", "()Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$ProductRequest;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "ProductRequest", "DetailsRequest", "InitialOrder", "Target", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioApplicationRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("portfolioName")
    private final String portfolioName;

    @SerializedName("product")
    private final ProductRequest product;

    public static /* synthetic */ PortfolioApplicationRequest copy$default(PortfolioApplicationRequest portfolioApplicationRequest, String str, ProductRequest productRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioApplicationRequest.portfolioName;
        }
        if ((i & 2) != 0) {
            productRequest = portfolioApplicationRequest.product;
        }
        return portfolioApplicationRequest.copy(str, productRequest);
    }

    @SerialName("portfolioName")
    public static /* synthetic */ void getPortfolioName$annotations() {
    }

    @SerialName("product")
    public static /* synthetic */ void getProduct$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioName() {
        return this.portfolioName;
    }

    /* renamed from: component2, reason: from getter */
    public final ProductRequest getProduct() {
        return this.product;
    }

    public final PortfolioApplicationRequest copy(String portfolioName, ProductRequest product) {
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(product, "product");
        return new PortfolioApplicationRequest(portfolioName, product);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioApplicationRequest)) {
            return false;
        }
        PortfolioApplicationRequest portfolioApplicationRequest = (PortfolioApplicationRequest) other;
        return Intrinsics.areEqual(this.portfolioName, portfolioApplicationRequest.portfolioName) && Intrinsics.areEqual(this.product, portfolioApplicationRequest.product);
    }

    public int hashCode() {
        return (this.portfolioName.hashCode() * 31) + this.product.hashCode();
    }

    public String toString() {
        return "PortfolioApplicationRequest(portfolioName=" + this.portfolioName + ", product=" + this.product + ")";
    }

    /* compiled from: PortfolioApplicationRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioApplicationRequest> serializer() {
            return PortfolioApplicationRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioApplicationRequest(int i, String str, ProductRequest productRequest, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioApplicationRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.portfolioName = str;
        this.product = productRequest;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioApplicationRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.portfolioName);
        output.encodeSerializableElement(serialDesc, 1, PortfolioApplicationRequest$ProductRequest$$serializer.INSTANCE, self.product);
    }

    public PortfolioApplicationRequest(String portfolioName, ProductRequest product) {
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(product, "product");
        this.portfolioName = portfolioName;
        this.product = product;
    }

    public final String getPortfolioName() {
        return this.portfolioName;
    }

    public final ProductRequest getProduct() {
        return this.product;
    }

    /* compiled from: PortfolioApplicationRequest.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$ProductRequest;", "", "id", "", "details", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getDetails$annotations", "getDetails", "()Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class ProductRequest {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("details")
        private final DetailsRequest details;

        @SerializedName("id")
        private final String id;

        public static /* synthetic */ ProductRequest copy$default(ProductRequest productRequest, String str, DetailsRequest detailsRequest, int i, Object obj) {
            if ((i & 1) != 0) {
                str = productRequest.id;
            }
            if ((i & 2) != 0) {
                detailsRequest = productRequest.details;
            }
            return productRequest.copy(str, detailsRequest);
        }

        @SerialName("details")
        public static /* synthetic */ void getDetails$annotations() {
        }

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final DetailsRequest getDetails() {
            return this.details;
        }

        public final ProductRequest copy(String id, DetailsRequest details) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new ProductRequest(id, details);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductRequest)) {
                return false;
            }
            ProductRequest productRequest = (ProductRequest) other;
            return Intrinsics.areEqual(this.id, productRequest.id) && Intrinsics.areEqual(this.details, productRequest.details);
        }

        public int hashCode() {
            int hashCode = this.id.hashCode() * 31;
            DetailsRequest detailsRequest = this.details;
            return hashCode + (detailsRequest == null ? 0 : detailsRequest.hashCode());
        }

        public String toString() {
            return "ProductRequest(id=" + this.id + ", details=" + this.details + ")";
        }

        /* compiled from: PortfolioApplicationRequest.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$ProductRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$ProductRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ProductRequest> serializer() {
                return PortfolioApplicationRequest$ProductRequest$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ProductRequest(int i, String str, DetailsRequest detailsRequest, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioApplicationRequest$ProductRequest$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.details = detailsRequest;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(ProductRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeNullableSerializableElement(serialDesc, 1, PortfolioApplicationRequest$DetailsRequest$$serializer.INSTANCE, self.details);
        }

        public ProductRequest(String id, DetailsRequest detailsRequest) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.details = detailsRequest;
        }

        public final String getId() {
            return this.id;
        }

        public final DetailsRequest getDetails() {
            return this.details;
        }
    }

    /* compiled from: PortfolioApplicationRequest.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\nHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0002\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0004\u0010\u0010R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest;", "", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "", ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "initialOrder", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "isTransfer$annotations", "()V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isFindCheckTransfer$annotations", "getInitialOrder$annotations", "getInitialOrder", "()Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder;)Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class DetailsRequest {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("initialOrder")
        private final InitialOrder initialOrder;

        @SerializedName(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER)
        private final Boolean isFindCheckTransfer;

        @SerializedName(ProductIntroRoute.ProductIntroName.IS_TRANSFER)
        private final Boolean isTransfer;

        public static /* synthetic */ DetailsRequest copy$default(DetailsRequest detailsRequest, Boolean bool, Boolean bool2, InitialOrder initialOrder, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = detailsRequest.isTransfer;
            }
            if ((i & 2) != 0) {
                bool2 = detailsRequest.isFindCheckTransfer;
            }
            if ((i & 4) != 0) {
                initialOrder = detailsRequest.initialOrder;
            }
            return detailsRequest.copy(bool, bool2, initialOrder);
        }

        @SerialName("initialOrder")
        public static /* synthetic */ void getInitialOrder$annotations() {
        }

        @SerialName(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER)
        public static /* synthetic */ void isFindCheckTransfer$annotations() {
        }

        @SerialName(ProductIntroRoute.ProductIntroName.IS_TRANSFER)
        public static /* synthetic */ void isTransfer$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final Boolean getIsTransfer() {
            return this.isTransfer;
        }

        /* renamed from: component2, reason: from getter */
        public final Boolean getIsFindCheckTransfer() {
            return this.isFindCheckTransfer;
        }

        /* renamed from: component3, reason: from getter */
        public final InitialOrder getInitialOrder() {
            return this.initialOrder;
        }

        public final DetailsRequest copy(Boolean isTransfer, Boolean isFindCheckTransfer, InitialOrder initialOrder) {
            return new DetailsRequest(isTransfer, isFindCheckTransfer, initialOrder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsRequest)) {
                return false;
            }
            DetailsRequest detailsRequest = (DetailsRequest) other;
            return Intrinsics.areEqual(this.isTransfer, detailsRequest.isTransfer) && Intrinsics.areEqual(this.isFindCheckTransfer, detailsRequest.isFindCheckTransfer) && Intrinsics.areEqual(this.initialOrder, detailsRequest.initialOrder);
        }

        public int hashCode() {
            Boolean bool = this.isTransfer;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.isFindCheckTransfer;
            int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            InitialOrder initialOrder = this.initialOrder;
            return hashCode2 + (initialOrder != null ? initialOrder.hashCode() : 0);
        }

        public String toString() {
            return "DetailsRequest(isTransfer=" + this.isTransfer + ", isFindCheckTransfer=" + this.isFindCheckTransfer + ", initialOrder=" + this.initialOrder + ")";
        }

        /* compiled from: PortfolioApplicationRequest.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$DetailsRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<DetailsRequest> serializer() {
                return PortfolioApplicationRequest$DetailsRequest$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ DetailsRequest(int i, Boolean bool, Boolean bool2, InitialOrder initialOrder, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, PortfolioApplicationRequest$DetailsRequest$$serializer.INSTANCE.getDescriptor());
            }
            this.isTransfer = bool;
            this.isFindCheckTransfer = bool2;
            this.initialOrder = initialOrder;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(DetailsRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, BooleanSerializer.INSTANCE, self.isTransfer);
            output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.isFindCheckTransfer);
            output.encodeNullableSerializableElement(serialDesc, 2, PortfolioApplicationRequest$InitialOrder$$serializer.INSTANCE, self.initialOrder);
        }

        public DetailsRequest(Boolean bool, Boolean bool2, InitialOrder initialOrder) {
            this.isTransfer = bool;
            this.isFindCheckTransfer = bool2;
            this.initialOrder = initialOrder;
        }

        public final Boolean isTransfer() {
            return this.isTransfer;
        }

        public final Boolean isFindCheckTransfer() {
            return this.isFindCheckTransfer;
        }

        public final InitialOrder getInitialOrder() {
            return this.initialOrder;
        }
    }

    /* compiled from: PortfolioApplicationRequest.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder;", "", "cadence", "", TypedValues.AttributesType.S_TARGET, "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Target;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Target;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Target;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCadence$annotations", "()V", "getCadence", "()Ljava/lang/String;", "getTarget$annotations", "getTarget", "()Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Target;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class InitialOrder {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("cadence")
        private final String cadence;

        @SerializedName(TypedValues.AttributesType.S_TARGET)
        private final Target target;

        public static /* synthetic */ InitialOrder copy$default(InitialOrder initialOrder, String str, Target target, int i, Object obj) {
            if ((i & 1) != 0) {
                str = initialOrder.cadence;
            }
            if ((i & 2) != 0) {
                target = initialOrder.target;
            }
            return initialOrder.copy(str, target);
        }

        @SerialName("cadence")
        public static /* synthetic */ void getCadence$annotations() {
        }

        @SerialName(TypedValues.AttributesType.S_TARGET)
        public static /* synthetic */ void getTarget$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getCadence() {
            return this.cadence;
        }

        /* renamed from: component2, reason: from getter */
        public final Target getTarget() {
            return this.target;
        }

        public final InitialOrder copy(String cadence, Target target) {
            Intrinsics.checkNotNullParameter(cadence, "cadence");
            return new InitialOrder(cadence, target);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitialOrder)) {
                return false;
            }
            InitialOrder initialOrder = (InitialOrder) other;
            return Intrinsics.areEqual(this.cadence, initialOrder.cadence) && Intrinsics.areEqual(this.target, initialOrder.target);
        }

        public int hashCode() {
            int hashCode = this.cadence.hashCode() * 31;
            Target target = this.target;
            return hashCode + (target == null ? 0 : target.hashCode());
        }

        public String toString() {
            return "InitialOrder(cadence=" + this.cadence + ", target=" + this.target + ")";
        }

        /* compiled from: PortfolioApplicationRequest.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$InitialOrder;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<InitialOrder> serializer() {
                return PortfolioApplicationRequest$InitialOrder$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InitialOrder(int i, String str, Target target, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioApplicationRequest$InitialOrder$$serializer.INSTANCE.getDescriptor());
            }
            this.cadence = str;
            this.target = target;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(InitialOrder self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.cadence);
            output.encodeNullableSerializableElement(serialDesc, 1, PortfolioApplicationRequest$Target$$serializer.INSTANCE, self.target);
        }

        public InitialOrder(String cadence, Target target) {
            Intrinsics.checkNotNullParameter(cadence, "cadence");
            this.cadence = cadence;
            this.target = target;
        }

        public final String getCadence() {
            return this.cadence;
        }

        public final Target getTarget() {
            return this.target;
        }
    }

    /* compiled from: PortfolioApplicationRequest.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Target;", "", "type", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Ljava/lang/String;", "getValue$annotations", "getValue", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Target {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("type")
        private final String type;

        @SerializedName("value")
        private final String value;

        public static /* synthetic */ Target copy$default(Target target, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = target.type;
            }
            if ((i & 2) != 0) {
                str2 = target.value;
            }
            return target.copy(str, str2);
        }

        @SerialName("type")
        public static /* synthetic */ void getType$annotations() {
        }

        @SerialName("value")
        public static /* synthetic */ void getValue$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Target copy(String type, String value) {
            return new Target(type, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Target)) {
                return false;
            }
            Target target = (Target) other;
            return Intrinsics.areEqual(this.type, target.type) && Intrinsics.areEqual(this.value, target.value);
        }

        public int hashCode() {
            String str = this.type;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.value;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Target(type=" + this.type + ", value=" + this.value + ")";
        }

        /* compiled from: PortfolioApplicationRequest.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Target$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest$Target;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Target> serializer() {
                return PortfolioApplicationRequest$Target$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Target(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioApplicationRequest$Target$$serializer.INSTANCE.getDescriptor());
            }
            this.type = str;
            this.value = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Target self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.type);
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.value);
        }

        public Target(String str, String str2) {
            this.type = str;
            this.value = str2;
        }

        public final String getType() {
            return this.type;
        }

        public final String getValue() {
            return this.value;
        }
    }
}
