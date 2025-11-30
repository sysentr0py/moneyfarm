package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.InstrumentTradingRules;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingRulesMapper.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/InstrumentTradingRulesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules;", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;", "marketFeeTypeMapper", "Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "mapAmountRuleFrom", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule;", "mapVolatilityReserveFrom", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$VolatilityReserve;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$VolatilityReserve;", "mapCostsBreakdownListFrom", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity$AmountRule$FeeBreakdownList;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules$AmountRule$CostsBreakdownList;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTradingRulesMapper implements Mapper<InstrumentTradingRules, InstrumentTradingRulesEntity> {
    private final MarketFeeTypeMapper marketFeeTypeMapper;

    public InstrumentTradingRulesMapper(MarketFeeTypeMapper marketFeeTypeMapper) {
        Intrinsics.checkNotNullParameter(marketFeeTypeMapper, "marketFeeTypeMapper");
        this.marketFeeTypeMapper = marketFeeTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentTradingRulesEntity mapFrom(InstrumentTradingRules from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return new InstrumentTradingRulesEntity(from.getCurrency(), from.getTradableCash(), from.getUnsettledCash(), mapAmountRuleFrom(from.getAmountRule()));
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InstrumentTradingRules mapTo(InstrumentTradingRulesEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedOperationException("Mapping to API model is not currently supported.");
    }

    private final InstrumentTradingRulesEntity.AmountRule mapAmountRuleFrom(InstrumentTradingRules.AmountRule from) {
        InstrumentTradingRules.AmountRule.VolatilityReserve volatilityReserve = from.getVolatilityReserve();
        ArrayList arrayList = null;
        InstrumentTradingRulesEntity.AmountRule.VolatilityReserve mapVolatilityReserveFrom = volatilityReserve != null ? mapVolatilityReserveFrom(volatilityReserve) : null;
        List<InstrumentTradingRules.AmountRule.CostsBreakdownList> costsBreakdown = from.getCostsBreakdown();
        if (costsBreakdown != null) {
            List<InstrumentTradingRules.AmountRule.CostsBreakdownList> list = costsBreakdown;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(mapCostsBreakdownListFrom((InstrumentTradingRules.AmountRule.CostsBreakdownList) it.next()));
            }
            arrayList = arrayList2;
        }
        return new InstrumentTradingRulesEntity.AmountRule(from.getMinimum(), from.getMaximum(), from.getFractionalPrecision(), mapVolatilityReserveFrom, arrayList, from.getAvailableCashToInvest(), from.getMaximumAllowedInvestment(), from.getMaximumSuitableInvestment());
    }

    private final InstrumentTradingRulesEntity.AmountRule.VolatilityReserve mapVolatilityReserveFrom(InstrumentTradingRules.AmountRule.VolatilityReserve from) {
        return new InstrumentTradingRulesEntity.AmountRule.VolatilityReserve(from.getAdjustmentPercentage(), from.getMaximumAmount());
    }

    private final InstrumentTradingRulesEntity.AmountRule.FeeBreakdownList mapCostsBreakdownListFrom(InstrumentTradingRules.AmountRule.CostsBreakdownList from) {
        return new InstrumentTradingRulesEntity.AmountRule.FeeBreakdownList(this.marketFeeTypeMapper.mapFrom(from.getType()), from.getMaximumAmount());
    }
}
