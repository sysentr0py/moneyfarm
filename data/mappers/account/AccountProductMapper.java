package com.moneyfarm.data.mappers.account;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.AccountProduct;
import com.moneyfarm.data.publicApi.InvestmentType;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountProductMapper.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/mappers/account/AccountProductMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/AccountProduct;", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "investmentStrategyMapper", "Lcom/moneyfarm/data/mappers/account/InvestmentStrategyMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/account/InvestmentStrategyMapper;)V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AccountProductMapper implements Mapper<AccountProduct, AccountProductEntity> {
    private final InvestmentStrategyMapper investmentStrategyMapper;

    /* compiled from: AccountProductMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    public AccountProductMapper(InvestmentStrategyMapper investmentStrategyMapper) {
        Intrinsics.checkNotNullParameter(investmentStrategyMapper, "investmentStrategyMapper");
        this.investmentStrategyMapper = investmentStrategyMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public AccountProductEntity mapFrom(AccountProduct from) {
        PortfolioTypeEntity portfolioTypeEntity;
        Intrinsics.checkNotNullParameter(from, "from");
        InvestmentStrategyEntity mapFrom = this.investmentStrategyMapper.mapFrom(from.getInvestmentStrategy());
        if (mapFrom == null) {
            throw new IllegalArgumentException("Unsupported investmentStrategy");
        }
        String id = from.getId();
        String name = from.getName();
        switch (WhenMappings.$EnumSwitchMapping$0[from.getInvestmentType().ordinal()]) {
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
        return new AccountProductEntity(id, name, mapFrom, portfolioTypeEntity);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(AccountProductEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
