package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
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
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioApplication.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0004:;<=BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rBa\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003JU\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u000fHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\"R\u001c\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016¨\u0006>"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplication;", "", "applicationId", "", "recommendationId", "modelPortfolioId", "portfolioName", "status", "Lcom/moneyfarm/data/publicApi/PortfolioApplication$Status;", "product", "Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product;", "createdAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplication$Status;Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioApplication$Status;Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getApplicationId$annotations", "()V", "getApplicationId", "()Ljava/lang/String;", "getRecommendationId$annotations", "getRecommendationId", "getModelPortfolioId$annotations", "getModelPortfolioId", "getPortfolioName$annotations", "getPortfolioName", "getStatus$annotations", "getStatus", "()Lcom/moneyfarm/data/publicApi/PortfolioApplication$Status;", "getProduct$annotations", "getProduct", "()Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product;", "getCreatedAt$annotations", "getCreatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Status", "Product", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioApplication {

    @SerializedName("applicationId")
    private final String applicationId;

    @SerializedName("createdAt")
    private final String createdAt;

    @SerializedName("modelPortfolioId")
    private final String modelPortfolioId;

    @SerializedName("portfolioName")
    private final String portfolioName;

    @SerializedName("product")
    private final Product product;

    @SerializedName("recommendationId")
    private final String recommendationId;

    @SerializedName("status")
    private final Status status;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioApplication$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioApplication._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.PortfolioApplication.Status", Status.values(), new String[]{"draft", "confirmed", "converted", "cancelled"}, new Annotation[][]{null, null, null, null}, null);
    }

    public static /* synthetic */ PortfolioApplication copy$default(PortfolioApplication portfolioApplication, String str, String str2, String str3, String str4, Status status, Product product, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioApplication.applicationId;
        }
        if ((i & 2) != 0) {
            str2 = portfolioApplication.recommendationId;
        }
        if ((i & 4) != 0) {
            str3 = portfolioApplication.modelPortfolioId;
        }
        if ((i & 8) != 0) {
            str4 = portfolioApplication.portfolioName;
        }
        if ((i & 16) != 0) {
            status = portfolioApplication.status;
        }
        if ((i & 32) != 0) {
            product = portfolioApplication.product;
        }
        if ((i & 64) != 0) {
            str5 = portfolioApplication.createdAt;
        }
        Product product2 = product;
        String str6 = str5;
        Status status2 = status;
        String str7 = str3;
        return portfolioApplication.copy(str, str2, str7, str4, status2, product2, str6);
    }

    @SerialName("applicationId")
    public static /* synthetic */ void getApplicationId$annotations() {
    }

    @SerialName("createdAt")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @SerialName("modelPortfolioId")
    public static /* synthetic */ void getModelPortfolioId$annotations() {
    }

    @SerialName("portfolioName")
    public static /* synthetic */ void getPortfolioName$annotations() {
    }

    @SerialName("product")
    public static /* synthetic */ void getProduct$annotations() {
    }

    @SerialName("recommendationId")
    public static /* synthetic */ void getRecommendationId$annotations() {
    }

    @SerialName("status")
    public static /* synthetic */ void getStatus$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPortfolioName() {
        return this.portfolioName;
    }

    /* renamed from: component5, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* renamed from: component6, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final PortfolioApplication copy(String applicationId, String recommendationId, String modelPortfolioId, String portfolioName, Status status, Product product, String createdAt) {
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new PortfolioApplication(applicationId, recommendationId, modelPortfolioId, portfolioName, status, product, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioApplication)) {
            return false;
        }
        PortfolioApplication portfolioApplication = (PortfolioApplication) other;
        return Intrinsics.areEqual(this.applicationId, portfolioApplication.applicationId) && Intrinsics.areEqual(this.recommendationId, portfolioApplication.recommendationId) && Intrinsics.areEqual(this.modelPortfolioId, portfolioApplication.modelPortfolioId) && Intrinsics.areEqual(this.portfolioName, portfolioApplication.portfolioName) && this.status == portfolioApplication.status && Intrinsics.areEqual(this.product, portfolioApplication.product) && Intrinsics.areEqual(this.createdAt, portfolioApplication.createdAt);
    }

    public int hashCode() {
        String str = this.applicationId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.recommendationId;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.modelPortfolioId;
        return ((((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.portfolioName.hashCode()) * 31) + this.status.hashCode()) * 31) + this.product.hashCode()) * 31) + this.createdAt.hashCode();
    }

    public String toString() {
        return "PortfolioApplication(applicationId=" + this.applicationId + ", recommendationId=" + this.recommendationId + ", modelPortfolioId=" + this.modelPortfolioId + ", portfolioName=" + this.portfolioName + ", status=" + this.status + ", product=" + this.product + ", createdAt=" + this.createdAt + ")";
    }

    /* compiled from: PortfolioApplication.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplication$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplication;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioApplication> serializer() {
            return PortfolioApplication$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioApplication(int i, String str, String str2, String str3, String str4, Status status, Product product, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i, 127, PortfolioApplication$$serializer.INSTANCE.getDescriptor());
        }
        this.applicationId = str;
        this.recommendationId = str2;
        this.modelPortfolioId = str3;
        this.portfolioName = str4;
        this.status = status;
        this.product = product;
        this.createdAt = str5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioApplication self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.applicationId);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.recommendationId);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.modelPortfolioId);
        output.encodeStringElement(serialDesc, 3, self.portfolioName);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.status);
        output.encodeSerializableElement(serialDesc, 5, PortfolioApplication$Product$$serializer.INSTANCE, self.product);
        output.encodeStringElement(serialDesc, 6, self.createdAt);
    }

    public PortfolioApplication(String str, String str2, String str3, String portfolioName, Status status, Product product, String createdAt) {
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.applicationId = str;
        this.recommendationId = str2;
        this.modelPortfolioId = str3;
        this.portfolioName = portfolioName;
        this.status = status;
        this.product = product;
        this.createdAt = createdAt;
    }

    public final String getApplicationId() {
        return this.applicationId;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final String getModelPortfolioId() {
        return this.modelPortfolioId;
    }

    public final String getPortfolioName() {
        return this.portfolioName;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioApplication.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplication$Status;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Draft", "Confirmed", "Converted", "Cancelled", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        private final String key;

        @SerializedName("draft")
        @SerialName("draft")
        public static final Status Draft = new Status("Draft", 0, "draft");

        @SerializedName("confirmed")
        @SerialName("confirmed")
        public static final Status Confirmed = new Status("Confirmed", 1, "confirmed");

        @SerializedName("converted")
        @SerialName("converted")
        public static final Status Converted = new Status("Converted", 2, "converted");

        @SerializedName("cancelled")
        @SerialName("cancelled")
        public static final Status Cancelled = new Status("Cancelled", 3, "cancelled");

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Draft, Confirmed, Converted, Cancelled};
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        private Status(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: PortfolioApplication.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0003%&'B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product;", "", "type", "Lcom/moneyfarm/data/publicApi/Product;", "details", "Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;", "<init>", "(Lcom/moneyfarm/data/publicApi/Product;Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/Product;Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()Lcom/moneyfarm/data/publicApi/Product;", "getDetails$annotations", "getDetails", "()Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "Details", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class Product {

        @SerializedName("details")
        private final Details details;

        @SerializedName("id")
        private final com.moneyfarm.data.publicApi.Product type;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioApplication$Product$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PortfolioApplication.Product._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return com.moneyfarm.data.publicApi.Product.INSTANCE.serializer();
        }

        public static /* synthetic */ Product copy$default(Product product, com.moneyfarm.data.publicApi.Product product2, Details details, int i, Object obj) {
            if ((i & 1) != 0) {
                product2 = product.type;
            }
            if ((i & 2) != 0) {
                details = product.details;
            }
            return product.copy(product2, details);
        }

        @SerialName("details")
        public static /* synthetic */ void getDetails$annotations() {
        }

        @SerialName("id")
        public static /* synthetic */ void getType$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final com.moneyfarm.data.publicApi.Product getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final Details getDetails() {
            return this.details;
        }

        public final Product copy(com.moneyfarm.data.publicApi.Product type, Details details) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new Product(type, details);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return this.type == product.type && Intrinsics.areEqual(this.details, product.details);
        }

        public int hashCode() {
            int hashCode = this.type.hashCode() * 31;
            Details details = this.details;
            return hashCode + (details == null ? 0 : details.hashCode());
        }

        public String toString() {
            return "Product(type=" + this.type + ", details=" + this.details + ")";
        }

        /* compiled from: PortfolioApplication.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Product> serializer() {
                return PortfolioApplication$Product$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Product(int i, com.moneyfarm.data.publicApi.Product product, Details details, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, PortfolioApplication$Product$$serializer.INSTANCE.getDescriptor());
            }
            this.type = product;
            this.details = details;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(Product self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.type);
            output.encodeNullableSerializableElement(serialDesc, 1, PortfolioApplication$Product$Details$$serializer.INSTANCE, self.details);
        }

        public Product(com.moneyfarm.data.publicApi.Product type, Details details) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.details = details;
        }

        public final com.moneyfarm.data.publicApi.Product getType() {
            return this.type;
        }

        public final Details getDetails() {
            return this.details;
        }

        /* compiled from: PortfolioApplication.kt */
        @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 J2\u00020\u0001:\u0002IJBs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013B{\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010:\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010/J\u0080\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u00102\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\fHÖ\u0001J\t\u0010@\u001a\u00020\nHÖ\u0001J%\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00002\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0001¢\u0006\u0002\bHR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010!R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010$R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010(\u0012\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010'R \u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010(\u0012\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010'R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0019\u001a\u0004\b,\u0010-R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u00100\u0012\u0004\b.\u0010\u0019\u001a\u0004\b\u000f\u0010/R \u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u00100\u0012\u0004\b1\u0010\u0019\u001a\u0004\b\u0011\u0010/¨\u0006K"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;", "", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "investmentAllocation", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "initialInvestment", "Ljava/math/BigDecimal;", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "", "", "riskLevel", "", "maxPortfolioLevels", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "<init>", "(Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Ljava/math/BigDecimal;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Ljava/math/BigDecimal;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvestmentStyle$annotations", "()V", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "getInvestmentAllocation$annotations", "getInvestmentAllocation", "()Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "getInitialInvestment$annotations", "getInitialInvestment", "()Ljava/math/BigDecimal;", "getSatellites$annotations", "getSatellites", "()Ljava/util/List;", "getRiskLevel$annotations", "getRiskLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxPortfolioLevels$annotations", "getMaxPortfolioLevels", "getLifeInsuranceId$annotations", "getLifeInsuranceId", "()Ljava/lang/String;", "isFindCheckTransfer$annotations", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isTransfer$annotations", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/moneyfarm/data/enum/InvestmentStyle;Lcom/moneyfarm/data/publicApi/InvestmentAllocation;Ljava/math/BigDecimal;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @Serializable
        /* loaded from: classes9.dex */
        public static final /* data */ class Details {

            @SerializedName("initialInvestment")
            private final BigDecimal initialInvestment;

            @SerializedName("investmentAllocation")
            private final InvestmentAllocation investmentAllocation;

            @SerializedName("investmentStyle")
            private final InvestmentStyle investmentStyle;

            @SerializedName(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER)
            private final Boolean isFindCheckTransfer;

            @SerializedName(ProductIntroRoute.ProductIntroName.IS_TRANSFER)
            private final Boolean isTransfer;

            @SerializedName(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID)
            private final String lifeInsuranceId;

            @SerializedName("maxPortfolioLevels")
            private final Integer maxPortfolioLevels;

            @SerializedName("riskLevel")
            private final Integer riskLevel;

            @SerializedName(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID)
            private final List<String> satellites;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioApplication$Product$Details$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_;
                    _childSerializers$_anonymous_ = PortfolioApplication.Product.Details._childSerializers$_anonymous_();
                    return _childSerializers$_anonymous_;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioApplication$Product$Details$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$0;
                    _childSerializers$_anonymous_$0 = PortfolioApplication.Product.Details._childSerializers$_anonymous_$0();
                    return _childSerializers$_anonymous_$0;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioApplication$Product$Details$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$1;
                    _childSerializers$_anonymous_$1 = PortfolioApplication.Product.Details._childSerializers$_anonymous_$1();
                    return _childSerializers$_anonymous_$1;
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioApplication$Product$Details$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KSerializer _childSerializers$_anonymous_$2;
                    _childSerializers$_anonymous_$2 = PortfolioApplication.Product.Details._childSerializers$_anonymous_$2();
                    return _childSerializers$_anonymous_$2;
                }
            }), null, null, null, null, null};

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
                return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
                return new ArrayListSerializer(StringSerializer.INSTANCE);
            }

            public static /* synthetic */ Details copy$default(Details details, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, BigDecimal bigDecimal, List list, Integer num, Integer num2, String str, Boolean bool, Boolean bool2, int i, Object obj) {
                if ((i & 1) != 0) {
                    investmentStyle = details.investmentStyle;
                }
                if ((i & 2) != 0) {
                    investmentAllocation = details.investmentAllocation;
                }
                if ((i & 4) != 0) {
                    bigDecimal = details.initialInvestment;
                }
                if ((i & 8) != 0) {
                    list = details.satellites;
                }
                if ((i & 16) != 0) {
                    num = details.riskLevel;
                }
                if ((i & 32) != 0) {
                    num2 = details.maxPortfolioLevels;
                }
                if ((i & 64) != 0) {
                    str = details.lifeInsuranceId;
                }
                if ((i & 128) != 0) {
                    bool = details.isFindCheckTransfer;
                }
                if ((i & 256) != 0) {
                    bool2 = details.isTransfer;
                }
                Boolean bool3 = bool;
                Boolean bool4 = bool2;
                Integer num3 = num2;
                String str2 = str;
                Integer num4 = num;
                BigDecimal bigDecimal2 = bigDecimal;
                return details.copy(investmentStyle, investmentAllocation, bigDecimal2, list, num4, num3, str2, bool3, bool4);
            }

            @SerialName("initialInvestment")
            public static /* synthetic */ void getInitialInvestment$annotations() {
            }

            @SerialName("investmentAllocation")
            public static /* synthetic */ void getInvestmentAllocation$annotations() {
            }

            @SerialName("investmentStyle")
            public static /* synthetic */ void getInvestmentStyle$annotations() {
            }

            @SerialName(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID)
            public static /* synthetic */ void getLifeInsuranceId$annotations() {
            }

            @SerialName("maxPortfolioLevels")
            public static /* synthetic */ void getMaxPortfolioLevels$annotations() {
            }

            @SerialName("riskLevel")
            public static /* synthetic */ void getRiskLevel$annotations() {
            }

            @SerialName(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID)
            public static /* synthetic */ void getSatellites$annotations() {
            }

            @SerialName(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER)
            public static /* synthetic */ void isFindCheckTransfer$annotations() {
            }

            @SerialName(ProductIntroRoute.ProductIntroName.IS_TRANSFER)
            public static /* synthetic */ void isTransfer$annotations() {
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
            public final BigDecimal getInitialInvestment() {
                return this.initialInvestment;
            }

            public final List<String> component4() {
                return this.satellites;
            }

            /* renamed from: component5, reason: from getter */
            public final Integer getRiskLevel() {
                return this.riskLevel;
            }

            /* renamed from: component6, reason: from getter */
            public final Integer getMaxPortfolioLevels() {
                return this.maxPortfolioLevels;
            }

            /* renamed from: component7, reason: from getter */
            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            /* renamed from: component8, reason: from getter */
            public final Boolean getIsFindCheckTransfer() {
                return this.isFindCheckTransfer;
            }

            /* renamed from: component9, reason: from getter */
            public final Boolean getIsTransfer() {
                return this.isTransfer;
            }

            public final Details copy(InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, BigDecimal initialInvestment, List<String> satellites, Integer riskLevel, Integer maxPortfolioLevels, String lifeInsuranceId, Boolean isFindCheckTransfer, Boolean isTransfer) {
                return new Details(investmentStyle, investmentAllocation, initialInvestment, satellites, riskLevel, maxPortfolioLevels, lifeInsuranceId, isFindCheckTransfer, isTransfer);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Details)) {
                    return false;
                }
                Details details = (Details) other;
                return this.investmentStyle == details.investmentStyle && this.investmentAllocation == details.investmentAllocation && Intrinsics.areEqual(this.initialInvestment, details.initialInvestment) && Intrinsics.areEqual(this.satellites, details.satellites) && Intrinsics.areEqual(this.riskLevel, details.riskLevel) && Intrinsics.areEqual(this.maxPortfolioLevels, details.maxPortfolioLevels) && Intrinsics.areEqual(this.lifeInsuranceId, details.lifeInsuranceId) && Intrinsics.areEqual(this.isFindCheckTransfer, details.isFindCheckTransfer) && Intrinsics.areEqual(this.isTransfer, details.isTransfer);
            }

            public int hashCode() {
                InvestmentStyle investmentStyle = this.investmentStyle;
                int hashCode = (investmentStyle == null ? 0 : investmentStyle.hashCode()) * 31;
                InvestmentAllocation investmentAllocation = this.investmentAllocation;
                int hashCode2 = (hashCode + (investmentAllocation == null ? 0 : investmentAllocation.hashCode())) * 31;
                BigDecimal bigDecimal = this.initialInvestment;
                int hashCode3 = (hashCode2 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
                List<String> list = this.satellites;
                int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.riskLevel;
                int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.maxPortfolioLevels;
                int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str = this.lifeInsuranceId;
                int hashCode7 = (hashCode6 + (str == null ? 0 : str.hashCode())) * 31;
                Boolean bool = this.isFindCheckTransfer;
                int hashCode8 = (hashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
                Boolean bool2 = this.isTransfer;
                return hashCode8 + (bool2 != null ? bool2.hashCode() : 0);
            }

            public String toString() {
                return "Details(investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", initialInvestment=" + this.initialInvestment + ", satellites=" + this.satellites + ", riskLevel=" + this.riskLevel + ", maxPortfolioLevels=" + this.maxPortfolioLevels + ", lifeInsuranceId=" + this.lifeInsuranceId + ", isFindCheckTransfer=" + this.isFindCheckTransfer + ", isTransfer=" + this.isTransfer + ")";
            }

            /* compiled from: PortfolioApplication.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Details> serializer() {
                    return PortfolioApplication$Product$Details$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Details(int i, InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, BigDecimal bigDecimal, List list, Integer num, Integer num2, String str, Boolean bool, Boolean bool2, SerializationConstructorMarker serializationConstructorMarker) {
                if (7 != (i & 7)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 7, PortfolioApplication$Product$Details$$serializer.INSTANCE.getDescriptor());
                }
                this.investmentStyle = investmentStyle;
                this.investmentAllocation = investmentAllocation;
                this.initialInvestment = bigDecimal;
                if ((i & 8) == 0) {
                    this.satellites = null;
                } else {
                    this.satellites = list;
                }
                if ((i & 16) == 0) {
                    this.riskLevel = null;
                } else {
                    this.riskLevel = num;
                }
                if ((i & 32) == 0) {
                    this.maxPortfolioLevels = null;
                } else {
                    this.maxPortfolioLevels = num2;
                }
                if ((i & 64) == 0) {
                    this.lifeInsuranceId = null;
                } else {
                    this.lifeInsuranceId = str;
                }
                if ((i & 128) == 0) {
                    this.isFindCheckTransfer = null;
                } else {
                    this.isFindCheckTransfer = bool;
                }
                if ((i & 256) == 0) {
                    this.isTransfer = null;
                } else {
                    this.isTransfer = bool2;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$data_playStoreRelease(Details self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.investmentStyle);
                output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.investmentAllocation);
                output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.initialInvestment);
                if (output.shouldEncodeElementDefault(serialDesc, 3) || self.satellites != null) {
                    output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.satellites);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 4) || self.riskLevel != null) {
                    output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.riskLevel);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 5) || self.maxPortfolioLevels != null) {
                    output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.maxPortfolioLevels);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 6) || self.lifeInsuranceId != null) {
                    output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.lifeInsuranceId);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isFindCheckTransfer != null) {
                    output.encodeNullableSerializableElement(serialDesc, 7, BooleanSerializer.INSTANCE, self.isFindCheckTransfer);
                }
                if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.isTransfer == null) {
                    return;
                }
                output.encodeNullableSerializableElement(serialDesc, 8, BooleanSerializer.INSTANCE, self.isTransfer);
            }

            public Details(InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, BigDecimal bigDecimal, List<String> list, Integer num, Integer num2, String str, Boolean bool, Boolean bool2) {
                this.investmentStyle = investmentStyle;
                this.investmentAllocation = investmentAllocation;
                this.initialInvestment = bigDecimal;
                this.satellites = list;
                this.riskLevel = num;
                this.maxPortfolioLevels = num2;
                this.lifeInsuranceId = str;
                this.isFindCheckTransfer = bool;
                this.isTransfer = bool2;
            }

            public /* synthetic */ Details(InvestmentStyle investmentStyle, InvestmentAllocation investmentAllocation, BigDecimal bigDecimal, List list, Integer num, Integer num2, String str, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(investmentStyle, investmentAllocation, bigDecimal, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : str, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? null : bool2);
            }

            public final InvestmentStyle getInvestmentStyle() {
                return this.investmentStyle;
            }

            public final InvestmentAllocation getInvestmentAllocation() {
                return this.investmentAllocation;
            }

            public final BigDecimal getInitialInvestment() {
                return this.initialInvestment;
            }

            public final List<String> getSatellites() {
                return this.satellites;
            }

            public final Integer getRiskLevel() {
                return this.riskLevel;
            }

            public final Integer getMaxPortfolioLevels() {
                return this.maxPortfolioLevels;
            }

            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            public final Boolean isFindCheckTransfer() {
                return this.isFindCheckTransfer;
            }

            public final Boolean isTransfer() {
                return this.isTransfer;
            }
        }
    }
}
