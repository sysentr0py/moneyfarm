package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Asset;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCompositionLegacyMapper.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0018\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u001f\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioCompositionLegacyMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "", "Lcom/moneyfarm/data/legacy/Asset;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "<init>", "()V", "mapFrom", "from", "([Lcom/moneyfarm/data/legacy/Asset;)Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "getInstrument", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset$Instrument;", "instrument", "Lcom/moneyfarm/data/legacy/Asset$Instrument;", "mapTo", TypedValues.TransitionType.S_TO, "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;)[Lcom/moneyfarm/data/legacy/Asset;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioCompositionLegacyMapper implements Mapper<Asset[], PortfolioCompositionEntity> {
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        if (r0 != null) goto L45;
     */
    @Override // com.moneyfarm.domain.mapper.Mapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioCompositionEntity mapFrom(Asset[] from) {
        ArrayList emptyList;
        BigDecimal bigDecimal;
        Asset asset;
        PortfolioCompositionEntity.Asset asset2;
        String id;
        ArrayList emptyList2;
        PortfolioCommons portfolioCommons = PortfolioCommons.INSTANCE;
        if (from == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Asset asset3 : from) {
                if (asset3 == null || (id = asset3.getId()) == null) {
                    asset2 = null;
                } else {
                    String mapTo = new AssetClassPublicIdMapper().mapTo(asset3.getId());
                    float weight = asset3.getWeight();
                    PortfolioCommons portfolioCommons2 = PortfolioCommons.INSTANCE;
                    Asset.Instrument[] instruments = asset3.getInstruments();
                    if (instruments == null) {
                        emptyList2 = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Asset.Instrument instrument : instruments) {
                            PortfolioCompositionEntity.Asset.Instrument instrument2 = getInstrument(instrument);
                            if (instrument2 != null) {
                                arrayList2.add(instrument2);
                            }
                        }
                        emptyList2 = arrayList2;
                    }
                    asset2 = new PortfolioCompositionEntity.Asset(mapTo, id, weight, asset3.getMarketValue(), portfolioCommons2.sortByShares(emptyList2));
                }
                if (asset2 != null) {
                    arrayList.add(asset2);
                }
            }
            emptyList = arrayList;
        }
        List<PortfolioCompositionEntity.Asset> sortById = portfolioCommons.sortById(emptyList);
        if (from != null) {
            int length = from.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    asset = null;
                    break;
                }
                Asset asset4 = from[i];
                if (Intrinsics.areEqual(asset4 != null ? asset4.getId() : null, "09")) {
                    asset = asset4;
                    break;
                }
                i++;
            }
            if (asset != null) {
                bigDecimal = asset.getMarketValue();
            }
        }
        bigDecimal = BigDecimal.ZERO;
        Intrinsics.checkNotNull(bigDecimal);
        return new PortfolioCompositionEntity(bigDecimal, sortById);
    }

    private final PortfolioCompositionEntity.Asset.Instrument getInstrument(Asset.Instrument instrument) {
        String isin;
        String name;
        Double performance;
        if (instrument == null || (isin = instrument.getIsin()) == null || (name = instrument.getName()) == null || (performance = instrument.getPerformance()) == null) {
            return null;
        }
        double doubleValue = performance.doubleValue();
        double quantity = instrument.getQuantity();
        return new PortfolioCompositionEntity.Asset.Instrument(isin, isin, name, name, Double.valueOf(quantity), doubleValue, doubleValue, instrument.getAveragePrice(), instrument.getAveragePrice(), instrument.getMarketPrice(), instrument.getMarketPrice(), null, 2048, null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Asset[] mapTo(PortfolioCompositionEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not implemented");
    }
}
