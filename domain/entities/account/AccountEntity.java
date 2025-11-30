package com.moneyfarm.domain.entities.account;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountEntity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JC\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0019\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011¨\u0006&"}, d2 = {"Lcom/moneyfarm/domain/entities/account/AccountEntity;", "", "id", "", "canCreatePortfolio", "", "beneficiaryId", "product", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "portfolioPreviews", "", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/moneyfarm/domain/entities/account/AccountProductEntity;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getCanCreatePortfolio", "()Z", "getBeneficiaryId", "getProduct", "()Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "getPortfolioPreviews", "()Ljava/util/List;", "supportsInsights", "getSupportsInsights", "isEditable", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "PortfolioPreview", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class AccountEntity {
    private final String beneficiaryId;
    private final boolean canCreatePortfolio;
    private final String id;
    private final List<PortfolioPreview> portfolioPreviews;
    private final AccountProductEntity product;

    public static /* synthetic */ AccountEntity copy$default(AccountEntity accountEntity, String str, boolean z, String str2, AccountProductEntity accountProductEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = accountEntity.id;
        }
        if ((i & 2) != 0) {
            z = accountEntity.canCreatePortfolio;
        }
        if ((i & 4) != 0) {
            str2 = accountEntity.beneficiaryId;
        }
        if ((i & 8) != 0) {
            accountProductEntity = accountEntity.product;
        }
        if ((i & 16) != 0) {
            list = accountEntity.portfolioPreviews;
        }
        List list2 = list;
        String str3 = str2;
        return accountEntity.copy(str, z, str3, accountProductEntity, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCanCreatePortfolio() {
        return this.canCreatePortfolio;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBeneficiaryId() {
        return this.beneficiaryId;
    }

    /* renamed from: component4, reason: from getter */
    public final AccountProductEntity getProduct() {
        return this.product;
    }

    public final List<PortfolioPreview> component5() {
        return this.portfolioPreviews;
    }

    public final AccountEntity copy(String id, boolean canCreatePortfolio, String beneficiaryId, AccountProductEntity product, List<PortfolioPreview> portfolioPreviews) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(portfolioPreviews, "portfolioPreviews");
        return new AccountEntity(id, canCreatePortfolio, beneficiaryId, product, portfolioPreviews);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountEntity)) {
            return false;
        }
        AccountEntity accountEntity = (AccountEntity) other;
        return Intrinsics.areEqual(this.id, accountEntity.id) && this.canCreatePortfolio == accountEntity.canCreatePortfolio && Intrinsics.areEqual(this.beneficiaryId, accountEntity.beneficiaryId) && Intrinsics.areEqual(this.product, accountEntity.product) && Intrinsics.areEqual(this.portfolioPreviews, accountEntity.portfolioPreviews);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.canCreatePortfolio)) * 31;
        String str = this.beneficiaryId;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.product.hashCode()) * 31) + this.portfolioPreviews.hashCode();
    }

    public String toString() {
        return "AccountEntity(id=" + this.id + ", canCreatePortfolio=" + this.canCreatePortfolio + ", beneficiaryId=" + this.beneficiaryId + ", product=" + this.product + ", portfolioPreviews=" + this.portfolioPreviews + ")";
    }

    public AccountEntity(String id, boolean z, String str, AccountProductEntity product, List<PortfolioPreview> portfolioPreviews) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(portfolioPreviews, "portfolioPreviews");
        this.id = id;
        this.canCreatePortfolio = z;
        this.beneficiaryId = str;
        this.product = product;
        this.portfolioPreviews = portfolioPreviews;
    }

    public final String getBeneficiaryId() {
        return this.beneficiaryId;
    }

    public final boolean getCanCreatePortfolio() {
        return this.canCreatePortfolio;
    }

    public final String getId() {
        return this.id;
    }

    public final List<PortfolioPreview> getPortfolioPreviews() {
        return this.portfolioPreviews;
    }

    public final AccountProductEntity getProduct() {
        return this.product;
    }

    /* compiled from: AccountEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PortfolioPreview {
        private final String id;
        private final String name;

        public static /* synthetic */ PortfolioPreview copy$default(PortfolioPreview portfolioPreview, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = portfolioPreview.id;
            }
            if ((i & 2) != 0) {
                str2 = portfolioPreview.name;
            }
            return portfolioPreview.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final PortfolioPreview copy(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new PortfolioPreview(id, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioPreview)) {
                return false;
            }
            PortfolioPreview portfolioPreview = (PortfolioPreview) other;
            return Intrinsics.areEqual(this.id, portfolioPreview.id) && Intrinsics.areEqual(this.name, portfolioPreview.name);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.name.hashCode();
        }

        public String toString() {
            return "PortfolioPreview(id=" + this.id + ", name=" + this.name + ")";
        }

        public PortfolioPreview(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }
    }

    public final boolean getSupportsInsights() {
        return !ArraysKt.contains(new PortfolioTypeEntity[]{PortfolioTypeEntity.LIFE_INSURANCE, PortfolioTypeEntity.PIP}, this.product.getInvestmentType());
    }

    public final boolean isEditable() {
        return ArraysKt.contains(new InvestmentStrategyEntity[]{InvestmentStrategyEntity.Advisory, InvestmentStrategyEntity.Discretionary}, this.product.getInvestmentStrategy()) && !ArraysKt.contains(new PortfolioTypeEntity[]{PortfolioTypeEntity.LIFE_INSURANCE, PortfolioTypeEntity.PIP}, this.product.getInvestmentType());
    }
}
