package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetClassPublicIdMapper.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/AssetClassPublicIdMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AssetClassPublicIdMapper implements Mapper<String, String> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public String mapFrom(String from) {
        return Intrinsics.areEqual(from, PortfolioCommons.Asset.CashAndShortTermGovernmentBonds.getId()) ? "01" : Intrinsics.areEqual(from, PortfolioCommons.Asset.DevelopedMarketsGovernmentBonds.getId()) ? "02" : Intrinsics.areEqual(from, PortfolioCommons.Asset.InvestmentGradeCorporateBonds.getId()) ? "03" : Intrinsics.areEqual(from, PortfolioCommons.Asset.InflationLinkedBonds.getId()) ? "04" : Intrinsics.areEqual(from, PortfolioCommons.Asset.HighYieldAndEmergingMarketsBonds.getId()) ? "05" : Intrinsics.areEqual(from, PortfolioCommons.Asset.DevelopedMarketsEquity.getId()) ? "06" : Intrinsics.areEqual(from, PortfolioCommons.Asset.EmergingMarketsEquity.getId()) ? "07" : Intrinsics.areEqual(from, PortfolioCommons.Asset.CommoditiesAndRealEstate.getId()) ? "08" : Intrinsics.areEqual(from, PortfolioCommons.Asset.Cash.getId()) ? "09" : Intrinsics.areEqual(from, PortfolioCommons.Asset.Other.getId()) ? "10" : Intrinsics.areEqual(from, PortfolioCommons.Asset.MultiAsset.getId()) ? "11" : Intrinsics.areEqual(from, PortfolioCommons.Asset.Certificate.getId()) ? "12" : Intrinsics.areEqual(from, PortfolioCommons.Asset.IndividualBonds.getId()) ? "13" : "10";
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public String mapTo(String to) {
        if (to != null) {
            int hashCode = to.hashCode();
            switch (hashCode) {
                case 1537:
                    if (to.equals("01")) {
                        return PortfolioCommons.Asset.CashAndShortTermGovernmentBonds.getId();
                    }
                    break;
                case 1538:
                    if (to.equals("02")) {
                        return PortfolioCommons.Asset.DevelopedMarketsGovernmentBonds.getId();
                    }
                    break;
                case 1539:
                    if (to.equals("03")) {
                        return PortfolioCommons.Asset.InvestmentGradeCorporateBonds.getId();
                    }
                    break;
                case 1540:
                    if (to.equals("04")) {
                        return PortfolioCommons.Asset.InflationLinkedBonds.getId();
                    }
                    break;
                case 1541:
                    if (to.equals("05")) {
                        return PortfolioCommons.Asset.HighYieldAndEmergingMarketsBonds.getId();
                    }
                    break;
                case 1542:
                    if (to.equals("06")) {
                        return PortfolioCommons.Asset.DevelopedMarketsEquity.getId();
                    }
                    break;
                case 1543:
                    if (to.equals("07")) {
                        return PortfolioCommons.Asset.EmergingMarketsEquity.getId();
                    }
                    break;
                case 1544:
                    if (to.equals("08")) {
                        return PortfolioCommons.Asset.CommoditiesAndRealEstate.getId();
                    }
                    break;
                case 1545:
                    if (to.equals("09")) {
                        return PortfolioCommons.Asset.Cash.getId();
                    }
                    break;
                default:
                    switch (hashCode) {
                        case 1567:
                            if (to.equals("10")) {
                                return PortfolioCommons.Asset.Other.getId();
                            }
                            break;
                        case 1568:
                            if (to.equals("11")) {
                                return PortfolioCommons.Asset.MultiAsset.getId();
                            }
                            break;
                        case 1569:
                            if (to.equals("12")) {
                                return PortfolioCommons.Asset.Certificate.getId();
                            }
                            break;
                        case 1570:
                            if (to.equals("13")) {
                                return PortfolioCommons.Asset.IndividualBonds.getId();
                            }
                            break;
                    }
            }
        }
        return PortfolioCommons.Asset.Other.getId();
    }
}
