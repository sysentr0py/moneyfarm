package com.moneyfarm.domain.entities.account;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountProductEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "", "id", "", "name", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "investmentType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;)V", "getId", "()Ljava/lang/String;", "getName", "getInvestmentStrategy", "()Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "getInvestmentType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class AccountProductEntity {
    private final String id;
    private final InvestmentStrategyEntity investmentStrategy;
    private final PortfolioTypeEntity investmentType;
    private final String name;

    public static /* synthetic */ AccountProductEntity copy$default(AccountProductEntity accountProductEntity, String str, String str2, InvestmentStrategyEntity investmentStrategyEntity, PortfolioTypeEntity portfolioTypeEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = accountProductEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = accountProductEntity.name;
        }
        if ((i & 4) != 0) {
            investmentStrategyEntity = accountProductEntity.investmentStrategy;
        }
        if ((i & 8) != 0) {
            portfolioTypeEntity = accountProductEntity.investmentType;
        }
        return accountProductEntity.copy(str, str2, investmentStrategyEntity, portfolioTypeEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final InvestmentStrategyEntity getInvestmentStrategy() {
        return this.investmentStrategy;
    }

    /* renamed from: component4, reason: from getter */
    public final PortfolioTypeEntity getInvestmentType() {
        return this.investmentType;
    }

    public final AccountProductEntity copy(String id, String name, InvestmentStrategyEntity investmentStrategy, PortfolioTypeEntity investmentType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
        Intrinsics.checkNotNullParameter(investmentType, "investmentType");
        return new AccountProductEntity(id, name, investmentStrategy, investmentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountProductEntity)) {
            return false;
        }
        AccountProductEntity accountProductEntity = (AccountProductEntity) other;
        return Intrinsics.areEqual(this.id, accountProductEntity.id) && Intrinsics.areEqual(this.name, accountProductEntity.name) && this.investmentStrategy == accountProductEntity.investmentStrategy && this.investmentType == accountProductEntity.investmentType;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.investmentStrategy.hashCode()) * 31) + this.investmentType.hashCode();
    }

    public String toString() {
        return "AccountProductEntity(id=" + this.id + ", name=" + this.name + ", investmentStrategy=" + this.investmentStrategy + ", investmentType=" + this.investmentType + ")";
    }

    public AccountProductEntity(String id, String name, InvestmentStrategyEntity investmentStrategy, PortfolioTypeEntity investmentType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
        Intrinsics.checkNotNullParameter(investmentType, "investmentType");
        this.id = id;
        this.name = name;
        this.investmentStrategy = investmentStrategy;
        this.investmentType = investmentType;
    }

    public final String getId() {
        return this.id;
    }

    public final InvestmentStrategyEntity getInvestmentStrategy() {
        return this.investmentStrategy;
    }

    public final PortfolioTypeEntity getInvestmentType() {
        return this.investmentType;
    }

    public final String getName() {
        return this.name;
    }
}
