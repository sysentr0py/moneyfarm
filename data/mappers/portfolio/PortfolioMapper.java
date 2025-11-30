package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.account.AccountProductMapper;
import com.moneyfarm.data.mappers.account.InvestmentStrategyMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentAssetTypeMapper;
import com.moneyfarm.data.mappers.product.InvestmentAllocationMapper;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.publicApi.InvestmentType;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.domain.entities.MalformedContractException;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioMapper.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Portfolio;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "suitabilityMapper", "Lcom/moneyfarm/data/mappers/portfolio/PortfolioSuitabilityMapper;", "investmentAllocationMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "instrumentAssetTypeMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;", "accountProductMapper", "Lcom/moneyfarm/data/mappers/account/AccountProductMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/portfolio/PortfolioSuitabilityMapper;Lcom/moneyfarm/data/mappers/product/InvestmentAllocationMapper;Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;Lcom/moneyfarm/data/mappers/account/AccountProductMapper;)V", "investmentStrategyMapper", "Lcom/moneyfarm/data/mappers/account/InvestmentStrategyMapper;", "mapFrom", "from", "mapHolding", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "holding", "Lcom/moneyfarm/data/publicApi/Portfolio$Holding;", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioMapper implements Mapper<Portfolio, PortfolioDefinition> {
    private final AccountProductMapper accountProductMapper;
    private final InstrumentAssetTypeMapper instrumentAssetTypeMapper;
    private final InvestmentAllocationMapper investmentAllocationMapper;
    private final InvestmentStrategyMapper investmentStrategyMapper;
    private final InvestmentStyleMapper investmentStyleMapper;
    private final PortfolioSuitabilityMapper suitabilityMapper;

    /* compiled from: PortfolioMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[InvestmentType.values().length];
            try {
                iArr[InvestmentType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvestmentType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvestmentType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvestmentType.PIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InvestmentType.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InvestmentType.LIFE_INSURANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Portfolio.Status.values().length];
            try {
                iArr2[Portfolio.Status.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Portfolio.Status.Inactive.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr3[InvestmentStrategyEntity.Discretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[InvestmentStrategyEntity.Advisory.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[InvestmentStrategyEntity.XO.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public PortfolioMapper(PortfolioSuitabilityMapper suitabilityMapper, InvestmentAllocationMapper investmentAllocationMapper, InvestmentStyleMapper investmentStyleMapper, InstrumentAssetTypeMapper instrumentAssetTypeMapper, AccountProductMapper accountProductMapper) {
        Intrinsics.checkNotNullParameter(suitabilityMapper, "suitabilityMapper");
        Intrinsics.checkNotNullParameter(investmentAllocationMapper, "investmentAllocationMapper");
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        Intrinsics.checkNotNullParameter(instrumentAssetTypeMapper, "instrumentAssetTypeMapper");
        Intrinsics.checkNotNullParameter(accountProductMapper, "accountProductMapper");
        this.suitabilityMapper = suitabilityMapper;
        this.investmentAllocationMapper = investmentAllocationMapper;
        this.investmentStyleMapper = investmentStyleMapper;
        this.instrumentAssetTypeMapper = instrumentAssetTypeMapper;
        this.accountProductMapper = accountProductMapper;
        this.investmentStrategyMapper = new InvestmentStrategyMapper();
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioDefinition mapFrom(Portfolio from) {
        PortfolioTypeEntity portfolioTypeEntity;
        PortfolioDefinition.Status status;
        PortfolioDefinition.Status status2;
        Intrinsics.checkNotNullParameter(from, "from");
        switch (WhenMappings.$EnumSwitchMapping$0[from.getAccount().getProduct().getInvestmentType().ordinal()]) {
            case 1:
                portfolioTypeEntity = PortfolioTypeEntity.GIA;
                break;
            case 2:
                portfolioTypeEntity = PortfolioTypeEntity.ISA;
                break;
            case 3:
                portfolioTypeEntity = PortfolioTypeEntity.JISA;
                break;
            case 4:
                portfolioTypeEntity = PortfolioTypeEntity.PIP;
                break;
            case 5:
                portfolioTypeEntity = PortfolioTypeEntity.SIPP;
                break;
            case 6:
                portfolioTypeEntity = PortfolioTypeEntity.LIFE_INSURANCE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        PortfolioTypeEntity portfolioTypeEntity2 = portfolioTypeEntity;
        InvestmentStrategyEntity mapFrom = this.investmentStrategyMapper.mapFrom(from.getAccount().getProduct().getInvestmentStrategy());
        int i = mapFrom == null ? -1 : WhenMappings.$EnumSwitchMapping$2[mapFrom.ordinal()];
        if (i == -1) {
            throw new MalformedContractException(new Exception("Unsupported investmentStrategy"));
        }
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            String id = from.getId();
            String name = from.getName();
            PortfolioDefinition.Account account = new PortfolioDefinition.Account(from.getAccount().getId(), this.accountProductMapper.mapFrom(from.getAccount().getProduct()), from.getAccount().getCurrency());
            boolean canBeClosed = from.getCanBeClosed();
            Number marketValue = from.getMarketValue();
            BigDecimal cash = from.getCash();
            BigDecimal tradableCash = from.getTradableCash();
            BigDecimal reservedCash = from.getReservedCash();
            BigDecimal unsettledCash = from.getUnsettledCash();
            BigDecimal withdrawableCash = from.getWithdrawableCash();
            Number netContribution = from.getNetContribution();
            List<Portfolio.AssetClass> assetClasses = from.getAssetClasses();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(assetClasses, 10));
            for (Iterator it = assetClasses.iterator(); it.hasNext(); it = it) {
                Portfolio.AssetClass assetClass = (Portfolio.AssetClass) it.next();
                arrayList.add(new PortfolioDefinition.AssetClass(assetClass.getId(), assetClass.getWeight()));
            }
            ArrayList arrayList2 = arrayList;
            List<Portfolio.Holding> holdings = from.getHoldings();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(holdings, 10));
            Iterator<T> it2 = holdings.iterator();
            while (it2.hasNext()) {
                arrayList3.add(mapHolding((Portfolio.Holding) it2.next()));
            }
            ArrayList arrayList4 = arrayList3;
            Portfolio.Status status3 = from.getStatus();
            int i2 = status3 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[status3.ordinal()];
            if (i2 == -1) {
                status2 = PortfolioDefinition.Status.Undefined;
            } else if (i2 == 1) {
                status2 = PortfolioDefinition.Status.Active;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                status2 = PortfolioDefinition.Status.Inactive;
            }
            return new XoPortfolioEntity(id, name, account, canBeClosed, marketValue, cash, tradableCash, reservedCash, unsettledCash, withdrawableCash, netContribution, arrayList2, arrayList4, status2, portfolioTypeEntity2, from.getFirstInvestmentOn(), mapFrom);
        }
        Portfolio.Metadata metadata = from.getMetadata();
        if (metadata == null) {
            throw new MalformedContractException(new Exception("Unsupported portfolio"));
        }
        String id2 = from.getId();
        String name2 = from.getName();
        String modelPortfolioId = metadata.getModelPortfolioId();
        PortfolioDefinition.Account account2 = new PortfolioDefinition.Account(from.getAccount().getId(), this.accountProductMapper.mapFrom(from.getAccount().getProduct()), from.getAccount().getCurrency());
        boolean canBeClosed2 = from.getCanBeClosed();
        String id3 = metadata.getRecommendation().getId();
        int timeHorizonYears = metadata.getRecommendation().getTimeHorizonYears();
        InvestmentStyleEntity mapFrom2 = this.investmentStyleMapper.mapFrom(metadata.getRecommendation().getInvestmentStyle());
        InvestmentAllocationEntity mapFrom3 = this.investmentAllocationMapper.mapFrom(metadata.getRecommendation().getInvestmentAllocation());
        int riskLevel = metadata.getRecommendation().getRiskLevel();
        String modelPortfolioId2 = metadata.getRecommendation().getModelPortfolioId();
        PortfolioSuitabilityTypeEntity mapFrom4 = this.suitabilityMapper.mapFrom(metadata.getRecommendation().getSuitability());
        List<String> satellites = metadata.getRecommendation().getSatellites();
        if (satellites == null) {
            satellites = CollectionsKt.emptyList();
        }
        PortfolioEntity.Recommendation recommendation = new PortfolioEntity.Recommendation(id3, timeHorizonYears, mapFrom2, mapFrom3, riskLevel, modelPortfolioId2, mapFrom4, satellites);
        int timeHorizonYears2 = metadata.getTimeHorizonYears();
        PortfolioSuitabilityTypeEntity mapFrom5 = this.suitabilityMapper.mapFrom(metadata.getCurrentSuitability());
        Number marketValue2 = from.getMarketValue();
        BigDecimal cash2 = from.getCash();
        BigDecimal tradableCash2 = from.getTradableCash();
        BigDecimal reservedCash2 = from.getReservedCash();
        BigDecimal unsettledCash2 = from.getUnsettledCash();
        BigDecimal withdrawableCash2 = from.getWithdrawableCash();
        Number netContribution2 = from.getNetContribution();
        List<Portfolio.AssetClass> assetClasses2 = from.getAssetClasses();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(assetClasses2, 10));
        for (Iterator it3 = assetClasses2.iterator(); it3.hasNext(); it3 = it3) {
            Portfolio.AssetClass assetClass2 = (Portfolio.AssetClass) it3.next();
            arrayList5.add(new PortfolioDefinition.AssetClass(assetClass2.getId(), assetClass2.getWeight()));
        }
        ArrayList arrayList6 = arrayList5;
        List<Portfolio.Holding> holdings2 = from.getHoldings();
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(holdings2, 10));
        Iterator<T> it4 = holdings2.iterator();
        while (it4.hasNext()) {
            arrayList7.add(mapHolding((Portfolio.Holding) it4.next()));
        }
        ArrayList arrayList8 = arrayList7;
        Portfolio.Status status4 = from.getStatus();
        int i3 = status4 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[status4.ordinal()];
        if (i3 == -1) {
            status = PortfolioDefinition.Status.Undefined;
        } else if (i3 == 1) {
            status = PortfolioDefinition.Status.Active;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            status = PortfolioDefinition.Status.Inactive;
        }
        return new PortfolioEntity(id2, name2, account2, canBeClosed2, marketValue2, cash2, tradableCash2, reservedCash2, unsettledCash2, withdrawableCash2, netContribution2, arrayList6, arrayList8, status, portfolioTypeEntity2, from.getFirstInvestmentOn(), mapFrom, recommendation, timeHorizonYears2, mapFrom5, modelPortfolioId, Integer.valueOf(metadata.getMaxPortfolioLevels()));
    }

    public final PortfolioDefinition.Holding mapHolding(Portfolio.Holding holding) {
        Intrinsics.checkNotNullParameter(holding, "holding");
        PortfolioDefinition.Holding.Instrument instrument = new PortfolioDefinition.Holding.Instrument(holding.getInstrument().getId(), holding.getInstrument().getName(), holding.getInstrument().getDisplayName(), holding.getInstrument().getIsin(), holding.getInstrument().getAssetClassId(), holding.getInstrument().getLogo(), this.instrumentAssetTypeMapper.mapFrom(holding.getInstrument().getAssetType()), holding.getInstrument().getCurrency());
        Number quantity = holding.getQuantity();
        Double tradableQuantity = holding.getTradableQuantity();
        if (tradableQuantity == null) {
            tradableQuantity = Double.valueOf(0.0d);
        }
        return new PortfolioDefinition.Holding(instrument, quantity, tradableQuantity, holding.getPrice(), holding.getMarketValue(), holding.getVolumeWeightedAveragePriceNet(), holding.getVolumeWeightedAveragePriceGross(), holding.getPerformanceNet(), holding.getPerformanceGross(), holding.getProfitOrLossGross(), holding.getCurrency(), holding.getAccruedInterest(), holding.getAverageFxRate());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Portfolio mapTo(PortfolioDefinition to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The PortfolioMapper doesn't support this mapping direction");
    }
}
