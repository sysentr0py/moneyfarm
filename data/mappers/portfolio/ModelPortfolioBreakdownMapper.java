package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelPortfolioBreakdownMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/ModelPortfolioBreakdownMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ModelPortfolioBreakdownMapper implements Mapper<ModelPortfolioBreakdownEntity, PortfolioCompositionEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioCompositionEntity mapFrom(ModelPortfolioBreakdownEntity from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<ModelPortfolioBreakdownEntity.Instrument> instruments = from.getInstruments();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : instruments) {
            String assetClassId = ((ModelPortfolioBreakdownEntity.Instrument) obj).getAssetClassId();
            Object obj2 = linkedHashMap.get(assetClassId);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(assetClassId, obj2);
            }
            ((List) obj2).add(obj);
        }
        PortfolioCommons portfolioCommons = PortfolioCommons.INSTANCE;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List<ModelPortfolioBreakdownEntity.Instrument> list = (List) entry.getValue();
            Iterator it = list.iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                d += ((ModelPortfolioBreakdownEntity.Instrument) it.next()).getWeight();
            }
            float f = (float) d;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ModelPortfolioBreakdownEntity.Instrument instrument : list) {
                String displayName = instrument.getDisplayName();
                String displayName2 = instrument.getDisplayName();
                BigDecimal ZERO = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                BigDecimal bigDecimal = ZERO;
                BigDecimal ZERO2 = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
                BigDecimal bigDecimal2 = ZERO2;
                BigDecimal ZERO3 = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO3, "ZERO");
                BigDecimal bigDecimal3 = ZERO3;
                BigDecimal ZERO4 = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO4, "ZERO");
                BigDecimal bigDecimal4 = ZERO4;
                BigDecimal ZERO5 = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO5, "ZERO");
                arrayList2.add(new PortfolioCompositionEntity.Asset.Instrument("", "", displayName, displayName2, bigDecimal, 0.0d, 0.0d, bigDecimal2, bigDecimal3, bigDecimal4, ZERO5, instrument.getKidUrl()));
            }
            String mapFrom = new AssetClassPublicIdMapper().mapFrom(str);
            BigDecimal ZERO6 = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO6, "ZERO");
            arrayList.add(new PortfolioCompositionEntity.Asset(str, mapFrom, f, ZERO6, PortfolioCommons.INSTANCE.sortByShares(arrayList2)));
        }
        List<PortfolioCompositionEntity.Asset> sortById = portfolioCommons.sortById(arrayList);
        BigDecimal ZERO7 = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO7, "ZERO");
        return new PortfolioCompositionEntity(ZERO7, sortById);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public ModelPortfolioBreakdownEntity mapTo(PortfolioCompositionEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Not implemented");
    }
}
