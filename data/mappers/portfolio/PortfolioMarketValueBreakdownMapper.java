package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown;
import com.moneyfarm.domain.entities.portfolio.PortfolioMarketValueBreakdownEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioMarketValueBreakdownMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioMarketValueBreakdownMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioMarketValueBreakdownMapper implements Mapper<PortfolioMarketValueBreakdown, PortfolioMarketValueBreakdownEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioMarketValueBreakdownEntity mapFrom(PortfolioMarketValueBreakdown from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String startDate = from.getPeriod().getStartDate();
        String endDate = from.getPeriod().getEndDate();
        Number startValue = from.getMarketValue().getStartValue();
        Number endValue = from.getMarketValue().getEndValue();
        Number marketImpact = from.getMarketImpact();
        Number investments = from.getInvestments();
        Number disinvestments = from.getDisinvestments();
        Number dividends = from.getDividends();
        Number coupons = from.getCoupons();
        List<PortfolioMarketValueBreakdown.Fee> fees = from.getFees();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fees, 10));
        for (PortfolioMarketValueBreakdown.Fee fee : fees) {
            arrayList.add(new PortfolioMarketValueBreakdownEntity.Fee(fee.getType(), fee.getAmount()));
        }
        return new PortfolioMarketValueBreakdownEntity(startDate, endDate, startValue, endValue, marketImpact, investments, disinvestments, dividends, coupons, arrayList, from.getTaxes());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioMarketValueBreakdown mapTo(PortfolioMarketValueBreakdownEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        PortfolioMarketValueBreakdown.Period period = new PortfolioMarketValueBreakdown.Period(to.getStartDate(), to.getEndDate());
        PortfolioMarketValueBreakdown.MarketValue marketValue = new PortfolioMarketValueBreakdown.MarketValue(to.getStartMarketValue(), to.getEndMarketValue());
        Number marketImpact = to.getMarketImpact();
        Number investments = to.getInvestments();
        Number disinvestments = to.getDisinvestments();
        Number dividends = to.getDividends();
        Number coupons = to.getCoupons();
        List<PortfolioMarketValueBreakdownEntity.Fee> fees = to.getFees();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fees, 10));
        for (PortfolioMarketValueBreakdownEntity.Fee fee : fees) {
            arrayList.add(new PortfolioMarketValueBreakdown.Fee(fee.getType(), fee.getAmount()));
        }
        return new PortfolioMarketValueBreakdown(period, marketValue, marketImpact, investments, disinvestments, dividends, coupons, arrayList, to.getTaxes());
    }
}
