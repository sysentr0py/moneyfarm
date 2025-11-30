package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioApplicationMapper.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioApplication;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "productMapper", "Lcom/moneyfarm/data/mappers/product/ProductMapper;", "portfolioApplicationStatus", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationStatusMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;Lcom/moneyfarm/data/mappers/product/ProductMapper;Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationStatusMapper;)V", "getInvestmentAllocationMapper", "()Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "getInvestmentStyleMapper", "()Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "getProductMapper", "()Lcom/moneyfarm/data/mappers/product/ProductMapper;", "getPortfolioApplicationStatus", "()Lcom/moneyfarm/data/mappers/portfolio/PortfolioApplicationStatusMapper;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioApplicationMapper implements Mapper<PortfolioApplication, PortfolioApplicationEntity> {
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStyleMapper investmentStyleMapper;
    private final PortfolioApplicationStatusMapper portfolioApplicationStatus;
    private final ProductMapper productMapper;

    public PortfolioApplicationMapper(InvestmentAllocationMapper investmentAllocationMapper, InvestmentStyleMapper investmentStyleMapper, ProductMapper productMapper, PortfolioApplicationStatusMapper portfolioApplicationStatus) {
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        Intrinsics.checkNotNullParameter(portfolioApplicationStatus, "portfolioApplicationStatus");
        this.investmentAllocationMapper = investmentAllocationMapper;
        this.investmentStyleMapper = investmentStyleMapper;
        this.productMapper = productMapper;
        this.portfolioApplicationStatus = portfolioApplicationStatus;
    }

    public final InvestmentAllocationMapper getInvestmentAllocationMapper() {
        return this.investmentAllocationMapper;
    }

    public final InvestmentStyleMapper getInvestmentStyleMapper() {
        return this.investmentStyleMapper;
    }

    public final ProductMapper getProductMapper() {
        return this.productMapper;
    }

    public final PortfolioApplicationStatusMapper getPortfolioApplicationStatus() {
        return this.portfolioApplicationStatus;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioApplicationEntity mapFrom(PortfolioApplication from) {
        List<String> emptyList;
        Intrinsics.checkNotNullParameter(from, "from");
        String applicationId = from.getApplicationId();
        String recommendationId = from.getRecommendationId();
        String modelPortfolioId = from.getModelPortfolioId();
        String portfolioName = from.getPortfolioName();
        PortfolioApplicationEntity.Status mapFrom = this.portfolioApplicationStatus.mapFrom(from.getStatus());
        PortfolioApplication.Product product = from.getProduct();
        ProductEntity mapFrom2 = this.productMapper.mapFrom(product.getType());
        InvestmentStyleMapper investmentStyleMapper = this.investmentStyleMapper;
        PortfolioApplication.Product.Details details = product.getDetails();
        InvestmentStyleEntity mapFrom3 = investmentStyleMapper.mapFrom(details != null ? details.getInvestmentStyle() : null);
        InvestmentAllocationMapper investmentAllocationMapper = this.investmentAllocationMapper;
        PortfolioApplication.Product.Details details2 = product.getDetails();
        InvestmentAllocationEntity mapFrom4 = investmentAllocationMapper.mapFrom(details2 != null ? details2.getInvestmentAllocation() : null);
        PortfolioApplication.Product.Details details3 = product.getDetails();
        BigDecimal initialInvestment = details3 != null ? details3.getInitialInvestment() : null;
        PortfolioApplication.Product.Details details4 = product.getDetails();
        if (details4 == null || (emptyList = details4.getSatellites()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        PortfolioApplication.Product.Details details5 = product.getDetails();
        Integer riskLevel = details5 != null ? details5.getRiskLevel() : null;
        PortfolioApplication.Product.Details details6 = product.getDetails();
        Integer maxPortfolioLevels = details6 != null ? details6.getMaxPortfolioLevels() : null;
        PortfolioApplication.Product.Details details7 = product.getDetails();
        String lifeInsuranceId = details7 != null ? details7.getLifeInsuranceId() : null;
        PortfolioApplication.Product.Details details8 = product.getDetails();
        Boolean isFindCheckTransfer = details8 != null ? details8.isFindCheckTransfer() : null;
        PortfolioApplication.Product.Details details9 = product.getDetails();
        return new PortfolioApplicationEntity(applicationId, recommendationId, modelPortfolioId, portfolioName, mapFrom, new PortfolioApplicationEntity.Product(mapFrom2, mapFrom3, mapFrom4, initialInvestment, emptyList, riskLevel, maxPortfolioLevels, lifeInsuranceId, isFindCheckTransfer, details9 != null ? details9.isTransfer() : null), from.getCreatedAt());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioApplication mapTo(PortfolioApplicationEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The PortfolioApplicationMapper doesn't support this mapping direction");
    }
}
