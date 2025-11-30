package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.publicApi.Breakdown;
import com.moneyfarm.data.publicApi.BreakdownItem;
import com.moneyfarm.data.publicApi.Detail;
import com.moneyfarm.data.publicApi.PortfolioBreakdown;
import com.moneyfarm.domain.entities.portfolio.BreakdownDetail;
import com.moneyfarm.domain.entities.portfolio.BreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.BreakdownIdType;
import com.moneyfarm.domain.entities.portfolio.BreakdownInstrument;
import com.moneyfarm.domain.entities.portfolio.BreakdownItemEntity;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.domain.entities.portfolio.PortfolioBreakdownEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PortfolioBreakdownMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioBreakdownMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioBreakdown;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioBreakdownEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioBreakdownMapper implements Mapper<PortfolioBreakdown, PortfolioBreakdownEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioBreakdownEntity mapFrom(PortfolioBreakdown from) {
        int i;
        Criteria criteria;
        BreakdownIdType breakdownIdType;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(from, "from");
        InstrumentAssetTypeMapper instrumentAssetTypeMapper = new InstrumentAssetTypeMapper();
        Number availableToInvest = from.getAvailableToInvest();
        List<Breakdown> breakdowns = from.getBreakdowns();
        int i2 = 10;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(breakdowns, 10));
        for (Breakdown breakdown : breakdowns) {
            List<BreakdownItem> breakdown2 = breakdown.getBreakdown();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(breakdown2, i2));
            Iterator<T> it = breakdown2.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                BreakdownItem breakdownItem = (BreakdownItem) it.next();
                String id = breakdownItem.getId();
                BreakdownIdType[] values = BreakdownIdType.values();
                int length = values.length;
                while (true) {
                    if (i >= length) {
                        breakdownIdType = null;
                        break;
                    }
                    breakdownIdType = values[i];
                    BreakdownIdType breakdownIdType2 = breakdownIdType;
                    if (id != null && StringsKt.equals(id, breakdownIdType2.getKey(), true)) {
                        break;
                    }
                    i++;
                }
                BreakdownIdType breakdownIdType3 = breakdownIdType;
                if (breakdownIdType3 == null) {
                    breakdownIdType3 = BreakdownIdType.Unknown;
                }
                BreakdownIdType breakdownIdType4 = breakdownIdType3;
                Number marketValue = breakdownItem.getMarketValue();
                Number marketValuePercentage = breakdownItem.getMarketValuePercentage();
                Number profitOrLoss = breakdownItem.getProfitOrLoss();
                Number profitOrLossPerformance = breakdownItem.getProfitOrLossPerformance();
                List<Detail> details = breakdownItem.getDetails();
                if (details != null) {
                    List<Detail> list = details;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, i2));
                    for (Detail detail : list) {
                        arrayList4.add(new BreakdownDetail(new BreakdownInstrument(detail.getInstrument().getId(), detail.getInstrument().getLogo(), detail.getInstrument().getName(), instrumentAssetTypeMapper.mapFrom(detail.getInstrument().getAssetType())), detail.getWeight()));
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                arrayList3.add(new BreakdownItemEntity(breakdownIdType4, marketValue, marketValuePercentage, profitOrLoss, profitOrLossPerformance, arrayList));
                i2 = 10;
            }
            ArrayList arrayList5 = arrayList3;
            String criteriaId = breakdown.getCriteriaId();
            Criteria[] values2 = Criteria.values();
            int length2 = values2.length;
            while (true) {
                if (i >= length2) {
                    criteria = null;
                    break;
                }
                Criteria criteria2 = values2[i];
                Criteria criteria3 = criteria2;
                if (criteriaId != null && StringsKt.equals(criteriaId, criteria3.getKey(), true)) {
                    criteria = criteria2;
                    break;
                }
                i++;
            }
            Criteria criteria4 = criteria;
            if (criteria4 == null) {
                criteria4 = Criteria.Unknown;
            }
            arrayList2.add(new BreakdownEntity(arrayList5, criteria4));
            i2 = 10;
        }
        return new PortfolioBreakdownEntity(availableToInvest, arrayList2, from.getPortfolios(), from.getProfitOrLoss(), from.getTotalMarketValue());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioBreakdown mapTo(PortfolioBreakdownEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
