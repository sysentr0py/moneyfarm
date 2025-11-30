package com.moneyfarm.domain.entities.recommendations;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelPortfolioComponentsEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity;", "", "components", "", "Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity$Component;", "<init>", "(Ljava/util/List;)V", "getComponents", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Component", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ModelPortfolioComponentsEntity {
    private final List<Component> components;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelPortfolioComponentsEntity copy$default(ModelPortfolioComponentsEntity modelPortfolioComponentsEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = modelPortfolioComponentsEntity.components;
        }
        return modelPortfolioComponentsEntity.copy(list);
    }

    public final List<Component> component1() {
        return this.components;
    }

    public final ModelPortfolioComponentsEntity copy(List<Component> components) {
        Intrinsics.checkNotNullParameter(components, "components");
        return new ModelPortfolioComponentsEntity(components);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ModelPortfolioComponentsEntity) && Intrinsics.areEqual(this.components, ((ModelPortfolioComponentsEntity) other).components);
    }

    public int hashCode() {
        return this.components.hashCode();
    }

    public String toString() {
        return "ModelPortfolioComponentsEntity(components=" + this.components + ")";
    }

    /* compiled from: ModelPortfolioComponentsEntity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity$Component;", "", "id", "", "category", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "productDistributionChannels", "", "Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity$Component$ProductDistributionChannel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getCategory", "getInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "getInvestmentAllocation", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getProductDistributionChannels", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ProductDistributionChannel", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Component {
        private final String category;
        private final String id;
        private final InvestmentAllocationEntity investmentAllocation;
        private final InvestmentStyleEntity investmentStyle;
        private final List<ProductDistributionChannel> productDistributionChannels;

        public static /* synthetic */ Component copy$default(Component component, String str, String str2, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = component.id;
            }
            if ((i & 2) != 0) {
                str2 = component.category;
            }
            if ((i & 4) != 0) {
                investmentStyleEntity = component.investmentStyle;
            }
            if ((i & 8) != 0) {
                investmentAllocationEntity = component.investmentAllocation;
            }
            if ((i & 16) != 0) {
                list = component.productDistributionChannels;
            }
            List list2 = list;
            InvestmentStyleEntity investmentStyleEntity2 = investmentStyleEntity;
            return component.copy(str, str2, investmentStyleEntity2, investmentAllocationEntity, list2);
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
        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        /* renamed from: component4, reason: from getter */
        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final List<ProductDistributionChannel> component5() {
            return this.productDistributionChannels;
        }

        public final Component copy(String id, String category, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<ProductDistributionChannel> productDistributionChannels) {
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

        public Component(String id, String category, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<ProductDistributionChannel> productDistributionChannels) {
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

        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final InvestmentAllocationEntity getInvestmentAllocation() {
            return this.investmentAllocation;
        }

        public final List<ProductDistributionChannel> getProductDistributionChannels() {
            return this.productDistributionChannels;
        }

        /* compiled from: ModelPortfolioComponentsEntity.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/ModelPortfolioComponentsEntity$Component$ProductDistributionChannel;", "", "productId", "", "distributionId", "distributionChannel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getDistributionId", "getDistributionChannel", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class ProductDistributionChannel {
            private final String distributionChannel;
            private final String distributionId;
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

            public ProductDistributionChannel(String productId, String distributionId, String distributionChannel) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(distributionId, "distributionId");
                Intrinsics.checkNotNullParameter(distributionChannel, "distributionChannel");
                this.productId = productId;
                this.distributionId = distributionId;
                this.distributionChannel = distributionChannel;
            }

            public final String getDistributionChannel() {
                return this.distributionChannel;
            }

            public final String getDistributionId() {
                return this.distributionId;
            }

            public final String getProductId() {
                return this.productId;
            }
        }
    }

    public ModelPortfolioComponentsEntity(List<Component> components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.components = components;
    }

    public final List<Component> getComponents() {
        return this.components;
    }
}
