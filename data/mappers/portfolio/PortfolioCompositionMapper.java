package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCompositionMapper.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioCompositionMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "<init>", "()V", "mapFrom", "from", "getInstrument", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset$Instrument;", "holding", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioCompositionMapper implements Mapper<PortfolioDefinition, PortfolioCompositionEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioCompositionEntity mapFrom(PortfolioDefinition from) {
        BigDecimal valueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        BigDecimal cash = from.getCash();
        PortfolioCommons portfolioCommons = PortfolioCommons.INSTANCE;
        List<PortfolioDefinition.AssetClass> assetClasses = from.getAssetClasses();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assetClasses, 10));
        for (PortfolioDefinition.AssetClass assetClass : assetClasses) {
            String id = assetClass.getId();
            List<PortfolioDefinition.Holding> holdings = from.getHoldings();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : holdings) {
                if (Intrinsics.areEqual(((PortfolioDefinition.Holding) obj).getInstrument().getAssetClassId(), id)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(getInstrument((PortfolioDefinition.Holding) it.next()));
            }
            ArrayList<PortfolioCompositionEntity.Asset.Instrument> arrayList5 = arrayList4;
            String mapFrom = new AssetClassPublicIdMapper().mapFrom(id);
            float floatValue = assetClass.getWeight().floatValue();
            List<PortfolioCompositionEntity.Asset.Instrument> sortByShares = PortfolioCommons.INSTANCE.sortByShares(arrayList5);
            if (Intrinsics.areEqual(id, InvestmentStyleKt.CASH_KEY)) {
                valueOf = from.getCash();
            } else {
                valueOf = BigDecimal.valueOf(0L);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                for (PortfolioCompositionEntity.Asset.Instrument instrument : arrayList5) {
                    BigDecimal multiply = new BigDecimal(String.valueOf(instrument.getPrice().doubleValue())).multiply(new BigDecimal(String.valueOf(instrument.getQuantity().doubleValue())));
                    Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                    valueOf = valueOf.add(multiply);
                    Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
                }
            }
            arrayList.add(new PortfolioCompositionEntity.Asset(id, mapFrom, floatValue, valueOf, sortByShares));
        }
        return new PortfolioCompositionEntity(cash, portfolioCommons.sortById(arrayList));
    }

    private final PortfolioCompositionEntity.Asset.Instrument getInstrument(PortfolioDefinition.Holding holding) {
        String id = holding.getInstrument().getId();
        String isin = holding.getInstrument().getIsin();
        String name = holding.getInstrument().getName();
        String displayName = holding.getInstrument().getDisplayName();
        if (displayName == null) {
            displayName = holding.getInstrument().getName();
        }
        return new PortfolioCompositionEntity.Asset.Instrument(id, isin, name, displayName, holding.getQuantity(), holding.getPerformanceGross().doubleValue(), holding.getPerformanceNet().doubleValue(), holding.getVolumeWeightedAveragePriceGross(), holding.getVolumeWeightedAveragePriceNet(), holding.getPrice(), holding.getMarketValue(), null, 2048, null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioDefinition mapTo(PortfolioCompositionEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not implemented");
    }
}
