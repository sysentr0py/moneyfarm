package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.publicApi.ModelPortfolio;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioAssetClassEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioComponentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioInstrumentEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelPortfolioMapper.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/ModelPortfolioMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ModelPortfolioMapper implements Mapper<ModelPortfolio, ModelPortfolioEntity> {
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStyleMapper investmentStyleMapper;

    public ModelPortfolioMapper(InvestmentAllocationMapper investmentAllocationMapper, InvestmentStyleMapper investmentStyleMapper) {
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        this.investmentAllocationMapper = investmentAllocationMapper;
        this.investmentStyleMapper = investmentStyleMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public ModelPortfolioEntity mapFrom(ModelPortfolio from) {
        ModelPortfolioMapper modelPortfolioMapper = this;
        ModelPortfolio from2 = from;
        Intrinsics.checkNotNullParameter(from2, "from");
        Iterator<T> it = from2.getComponents().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            float floatValue = ((Portfolio.Component) next).getWeight().floatValue();
            while (true) {
                Object next2 = it.next();
                float floatValue2 = ((Portfolio.Component) next2).getWeight().floatValue();
                if (Float.compare(floatValue, floatValue2) < 0) {
                    next = next2;
                    floatValue = floatValue2;
                }
                if (!it.hasNext()) {
                    break;
                }
                modelPortfolioMapper = this;
                from2 = from;
            }
        }
        String id = ((Portfolio.Component) next).getId();
        String id2 = from2.getId();
        int riskLevel = from2.getRiskLevel();
        int complexityLevel = from2.getComplexityLevel();
        Number expectedAnnualReturn = from2.getExpectedAnnualReturn();
        Number expectedAnnualVolatility = from2.getExpectedAnnualVolatility();
        InvestmentAllocationEntity mapFrom = modelPortfolioMapper.investmentAllocationMapper.mapFrom(from2.getInvestmentAllocation());
        InvestmentStyleEntity mapFrom2 = modelPortfolioMapper.investmentStyleMapper.mapFrom(from2.getInvestmentStyle());
        PortfolioCommons portfolioCommons = PortfolioCommons.INSTANCE;
        List<Portfolio.AssetClass> assetClasses = from2.getAssetClasses();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assetClasses, 10));
        for (Portfolio.AssetClass assetClass : assetClasses) {
            arrayList.add(new PortfolioAssetClassEntity(assetClass.getId(), assetClass.getWeight(), PortfolioCommons.Asset.INSTANCE.asset(assetClass.getId()).getCategory()));
        }
        List<PortfolioAssetClassEntity> sortByIdPortfolioAssetClassEntity = portfolioCommons.sortByIdPortfolioAssetClassEntity(arrayList);
        List<Portfolio.Component> components = from.getComponents();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(components, 10));
        for (Portfolio.Component component : components) {
            arrayList2.add(new PortfolioComponentEntity(component.getId(), component.getWeight().floatValue(), Intrinsics.areEqual(component.getId(), id) ? PortfolioComponentEntity.ComponentType.Core : PortfolioComponentEntity.ComponentType.Satellite));
        }
        ArrayList arrayList3 = arrayList2;
        List<Portfolio.Holding.Instrument> instruments = from.getInstruments();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(instruments, 10));
        for (Portfolio.Holding.Instrument instrument : instruments) {
            arrayList4.add(new PortfolioInstrumentEntity(instrument.getId(), instrument.getName(), null, instrument.getIsin(), instrument.getAssetClassId(), 4, null));
        }
        ArrayList arrayList5 = arrayList4;
        List<ModelPortfolio.HistoricalPerformance> historicalPerformance = from.getHistoricalPerformance();
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(historicalPerformance, 10));
        for (ModelPortfolio.HistoricalPerformance historicalPerformance2 : historicalPerformance) {
            arrayList6.add(new ModelPortfolioEntity.HistoricalPerformance(historicalPerformance2.getDate(), historicalPerformance2.getPerformance()));
        }
        return new ModelPortfolioEntity(id2, riskLevel, complexityLevel, expectedAnnualReturn, expectedAnnualVolatility, mapFrom, mapFrom2, sortByIdPortfolioAssetClassEntity, arrayList5, arrayList3, arrayList6);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public ModelPortfolio mapTo(ModelPortfolioEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not implemented");
    }
}
