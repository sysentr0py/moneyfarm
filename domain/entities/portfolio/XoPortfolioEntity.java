package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDefinition.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/XoPortfolioEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "id", "", "name", "account", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;", "canBeClosed", "", "marketValue", "", InvestmentStyleKt.CASH_KEY, "Ljava/math/BigDecimal;", "tradableCash", "reservedCash", "unsettledCash", "withdrawableCash", "netContribution", "assetClasses", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$AssetClass;", "holdings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "status", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "firstInvestmentOn", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Account;ZLjava/lang/Number;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Number;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Status;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class XoPortfolioEntity extends PortfolioDefinition {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XoPortfolioEntity(String id, String name, PortfolioDefinition.Account account, boolean z, Number marketValue, BigDecimal cash, BigDecimal tradableCash, BigDecimal reservedCash, BigDecimal unsettledCash, BigDecimal withdrawableCash, Number netContribution, List<PortfolioDefinition.AssetClass> assetClasses, List<PortfolioDefinition.Holding> holdings, PortfolioDefinition.Status status, PortfolioTypeEntity portfolioType, String str, InvestmentStrategyEntity investmentStrategy) {
        super(id, name, account, z, marketValue, cash, tradableCash, reservedCash, unsettledCash, withdrawableCash, netContribution, assetClasses, holdings, status, portfolioType, str, investmentStrategy, null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(marketValue, "marketValue");
        Intrinsics.checkNotNullParameter(cash, "cash");
        Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
        Intrinsics.checkNotNullParameter(reservedCash, "reservedCash");
        Intrinsics.checkNotNullParameter(unsettledCash, "unsettledCash");
        Intrinsics.checkNotNullParameter(withdrawableCash, "withdrawableCash");
        Intrinsics.checkNotNullParameter(netContribution, "netContribution");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(holdings, "holdings");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
    }
}
