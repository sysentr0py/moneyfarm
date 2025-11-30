package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioApplicationEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004&'()BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006*"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "", "applicationId", "", "recommendationId", "modelPortfolioId", "portfolioName", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Status;", "product", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Product;", "createdAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Status;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Product;Ljava/lang/String;)V", "getApplicationId", "()Ljava/lang/String;", "getRecommendationId", "getModelPortfolioId", "getPortfolioName", "getStatus", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Status;", "getProduct", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Product;", "getCreatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "OrderType", "TargetType", "Status", "Product", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioApplicationEntity {
    private final String applicationId;
    private final String createdAt;
    private final String modelPortfolioId;
    private final String portfolioName;
    private final Product product;
    private final String recommendationId;
    private final Status status;

    public static /* synthetic */ PortfolioApplicationEntity copy$default(PortfolioApplicationEntity portfolioApplicationEntity, String str, String str2, String str3, String str4, Status status, Product product, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioApplicationEntity.applicationId;
        }
        if ((i & 2) != 0) {
            str2 = portfolioApplicationEntity.recommendationId;
        }
        if ((i & 4) != 0) {
            str3 = portfolioApplicationEntity.modelPortfolioId;
        }
        if ((i & 8) != 0) {
            str4 = portfolioApplicationEntity.portfolioName;
        }
        if ((i & 16) != 0) {
            status = portfolioApplicationEntity.status;
        }
        if ((i & 32) != 0) {
            product = portfolioApplicationEntity.product;
        }
        if ((i & 64) != 0) {
            str5 = portfolioApplicationEntity.createdAt;
        }
        Product product2 = product;
        String str6 = str5;
        Status status2 = status;
        String str7 = str3;
        return portfolioApplicationEntity.copy(str, str2, str7, str4, status2, product2, str6);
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

    public final PortfolioApplicationEntity copy(String applicationId, String recommendationId, String modelPortfolioId, String portfolioName, Status status, Product product, String createdAt) {
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new PortfolioApplicationEntity(applicationId, recommendationId, modelPortfolioId, portfolioName, status, product, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioApplicationEntity)) {
            return false;
        }
        PortfolioApplicationEntity portfolioApplicationEntity = (PortfolioApplicationEntity) other;
        return Intrinsics.areEqual(this.applicationId, portfolioApplicationEntity.applicationId) && Intrinsics.areEqual(this.recommendationId, portfolioApplicationEntity.recommendationId) && Intrinsics.areEqual(this.modelPortfolioId, portfolioApplicationEntity.modelPortfolioId) && Intrinsics.areEqual(this.portfolioName, portfolioApplicationEntity.portfolioName) && this.status == portfolioApplicationEntity.status && Intrinsics.areEqual(this.product, portfolioApplicationEntity.product) && Intrinsics.areEqual(this.createdAt, portfolioApplicationEntity.createdAt);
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
        return "PortfolioApplicationEntity(applicationId=" + this.applicationId + ", recommendationId=" + this.recommendationId + ", modelPortfolioId=" + this.modelPortfolioId + ", portfolioName=" + this.portfolioName + ", status=" + this.status + ", product=" + this.product + ", createdAt=" + this.createdAt + ")";
    }

    public PortfolioApplicationEntity(String str, String str2, String str3, String portfolioName, Status status, Product product, String createdAt) {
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
    /* compiled from: PortfolioApplicationEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "OneOff", "Recurring", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class OrderType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OrderType[] $VALUES;
        public static final OrderType OneOff = new OrderType("OneOff", 0, "one-off");
        public static final OrderType Recurring = new OrderType("Recurring", 1, "recurring");
        private final String key;

        private static final /* synthetic */ OrderType[] $values() {
            return new OrderType[]{OneOff, Recurring};
        }

        public static EnumEntries<OrderType> getEntries() {
            return $ENTRIES;
        }

        public static OrderType valueOf(String str) {
            return (OrderType) Enum.valueOf(OrderType.class, str);
        }

        public static OrderType[] values() {
            return (OrderType[]) $VALUES.clone();
        }

        private OrderType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            OrderType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioApplicationEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Instrument", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TargetType implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TargetType[] $VALUES;
        public static final TargetType Instrument = new TargetType("Instrument", 0, "instrument");
        private final String key;

        private static final /* synthetic */ TargetType[] $values() {
            return new TargetType[]{Instrument};
        }

        public static EnumEntries<TargetType> getEntries() {
            return $ENTRIES;
        }

        public static TargetType valueOf(String str) {
            return (TargetType) Enum.valueOf(TargetType.class, str);
        }

        public static TargetType[] values() {
            return (TargetType[]) $VALUES.clone();
        }

        private TargetType(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            TargetType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioApplicationEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Draft", "Confirmed", "Converted", "Cancelled", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status Undefined = new Status("Undefined", 0);
        public static final Status Draft = new Status("Draft", 1);
        public static final Status Confirmed = new Status("Confirmed", 2);
        public static final Status Converted = new Status("Converted", 3);
        public static final Status Cancelled = new Status("Cancelled", 4);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{Undefined, Draft, Confirmed, Converted, Cancelled};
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

        private Status(String str, int i) {
        }

        static {
            Status[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: PortfolioApplicationEntity.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u00101\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010&J\u0084\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u000eHÖ\u0001J\t\u00107\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u0011\u0010&R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u0013\u0010&¨\u00068"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Product;", "", "type", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "initialInvestment", "Ljava/math/BigDecimal;", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "", "", "riskLevel", "", "maxPortfolioLevels", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "<init>", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/math/BigDecimal;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getType", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "getInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "getInvestmentAllocation", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getInitialInvestment", "()Ljava/math/BigDecimal;", "getSatellites", "()Ljava/util/List;", "getRiskLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxPortfolioLevels", "getLifeInsuranceId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/math/BigDecimal;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$Product;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Product {
        private final BigDecimal initialInvestment;
        private final InvestmentAllocationEntity investmentAllocation;
        private final InvestmentStyleEntity investmentStyle;
        private final Boolean isFindCheckTransfer;
        private final Boolean isTransfer;
        private final String lifeInsuranceId;
        private final Integer maxPortfolioLevels;
        private final Integer riskLevel;
        private final List<String> satellites;
        private final ProductEntity type;

        public static /* synthetic */ Product copy$default(Product product, ProductEntity productEntity, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, BigDecimal bigDecimal, List list, Integer num, Integer num2, String str, Boolean bool, Boolean bool2, int i, Object obj) {
            if ((i & 1) != 0) {
                productEntity = product.type;
            }
            if ((i & 2) != 0) {
                investmentStyleEntity = product.investmentStyle;
            }
            if ((i & 4) != 0) {
                investmentAllocationEntity = product.investmentAllocation;
            }
            if ((i & 8) != 0) {
                bigDecimal = product.initialInvestment;
            }
            if ((i & 16) != 0) {
                list = product.satellites;
            }
            if ((i & 32) != 0) {
                num = product.riskLevel;
            }
            if ((i & 64) != 0) {
                num2 = product.maxPortfolioLevels;
            }
            if ((i & 128) != 0) {
                str = product.lifeInsuranceId;
            }
            if ((i & 256) != 0) {
                bool = product.isFindCheckTransfer;
            }
            if ((i & 512) != 0) {
                bool2 = product.isTransfer;
            }
            Boolean bool3 = bool;
            Boolean bool4 = bool2;
            Integer num3 = num2;
            String str2 = str;
            List list2 = list;
            Integer num4 = num;
            return product.copy(productEntity, investmentStyleEntity, investmentAllocationEntity, bigDecimal, list2, num4, num3, str2, bool3, bool4);
        }

        /* renamed from: component1, reason: from getter */
        public final ProductEntity getType() {
            return this.type;
        }

        /* renamed from: component10, reason: from getter */
        public final Boolean getIsTransfer() {
            return this.isTransfer;
        }

        /* renamed from: component2, reason: from getter */
        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        /* renamed from: component3, reason: from getter */
        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        /* renamed from: component4, reason: from getter */
        public final BigDecimal getInitialInvestment() {
            return this.initialInvestment;
        }

        public final List<String> component5() {
            return this.satellites;
        }

        /* renamed from: component6, reason: from getter */
        public final Integer getRiskLevel() {
            return this.riskLevel;
        }

        /* renamed from: component7, reason: from getter */
        public final Integer getMaxPortfolioLevels() {
            return this.maxPortfolioLevels;
        }

        /* renamed from: component8, reason: from getter */
        public final String getLifeInsuranceId() {
            return this.lifeInsuranceId;
        }

        /* renamed from: component9, reason: from getter */
        public final Boolean getIsFindCheckTransfer() {
            return this.isFindCheckTransfer;
        }

        public final Product copy(ProductEntity type, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, BigDecimal initialInvestment, List<String> satellites, Integer riskLevel, Integer maxPortfolioLevels, String lifeInsuranceId, Boolean isFindCheckTransfer, Boolean isTransfer) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(satellites, "satellites");
            return new Product(type, investmentStyle, investmentAllocation, initialInvestment, satellites, riskLevel, maxPortfolioLevels, lifeInsuranceId, isFindCheckTransfer, isTransfer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return this.type == product.type && this.investmentStyle == product.investmentStyle && this.investmentAllocation == product.investmentAllocation && Intrinsics.areEqual(this.initialInvestment, product.initialInvestment) && Intrinsics.areEqual(this.satellites, product.satellites) && Intrinsics.areEqual(this.riskLevel, product.riskLevel) && Intrinsics.areEqual(this.maxPortfolioLevels, product.maxPortfolioLevels) && Intrinsics.areEqual(this.lifeInsuranceId, product.lifeInsuranceId) && Intrinsics.areEqual(this.isFindCheckTransfer, product.isFindCheckTransfer) && Intrinsics.areEqual(this.isTransfer, product.isTransfer);
        }

        public int hashCode() {
            int hashCode = ((((this.type.hashCode() * 31) + this.investmentStyle.hashCode()) * 31) + this.investmentAllocation.hashCode()) * 31;
            BigDecimal bigDecimal = this.initialInvestment;
            int hashCode2 = (((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.satellites.hashCode()) * 31;
            Integer num = this.riskLevel;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.maxPortfolioLevels;
            int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str = this.lifeInsuranceId;
            int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.isFindCheckTransfer;
            int hashCode6 = (hashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isTransfer;
            return hashCode6 + (bool2 != null ? bool2.hashCode() : 0);
        }

        public String toString() {
            return "Product(type=" + this.type + ", investmentStyle=" + this.investmentStyle + ", investmentAllocation=" + this.investmentAllocation + ", initialInvestment=" + this.initialInvestment + ", satellites=" + this.satellites + ", riskLevel=" + this.riskLevel + ", maxPortfolioLevels=" + this.maxPortfolioLevels + ", lifeInsuranceId=" + this.lifeInsuranceId + ", isFindCheckTransfer=" + this.isFindCheckTransfer + ", isTransfer=" + this.isTransfer + ")";
        }

        public Product(ProductEntity type, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, BigDecimal bigDecimal, List<String> satellites, Integer num, Integer num2, String str, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
            Intrinsics.checkNotNullParameter(satellites, "satellites");
            this.type = type;
            this.investmentStyle = investmentStyle;
            this.investmentAllocation = investmentAllocation;
            this.initialInvestment = bigDecimal;
            this.satellites = satellites;
            this.riskLevel = num;
            this.maxPortfolioLevels = num2;
            this.lifeInsuranceId = str;
            this.isFindCheckTransfer = bool;
            this.isTransfer = bool2;
        }

        public final ProductEntity getType() {
            return this.type;
        }

        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final InvestmentAllocationEntity getInvestmentAllocation() {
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
