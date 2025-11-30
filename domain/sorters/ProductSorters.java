package com.moneyfarm.domain.sorters;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSorters.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0006H\u0002J\f\u0010\u0012\u001a\u00020\u0013*\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR!\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00100\nj\b\u0012\u0004\u0012\u00020\u0010`\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/sorters/ProductSorters;", "", "<init>", "()V", "sortingByPortfolioType", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "sortingByInvestmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "SorterByAccount", "Ljava/util/Comparator;", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "Lkotlin/Comparator;", "getSorterByAccount", "()Ljava/util/Comparator;", "SorterByProduct", "Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product;", "getSorterByProduct", "order", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ProductSorters {
    public static final ProductSorters INSTANCE = new ProductSorters();
    private static final List<PortfolioTypeEntity> sortingByPortfolioType = CollectionsKt.listOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.ISA, PortfolioTypeEntity.SIPP, PortfolioTypeEntity.JISA, PortfolioTypeEntity.GIA, PortfolioTypeEntity.PIP, PortfolioTypeEntity.LIFE_INSURANCE});
    private static final List<InvestmentStrategyEntity> sortingByInvestmentStrategy = CollectionsKt.listOf((Object[]) new InvestmentStrategyEntity[]{InvestmentStrategyEntity.Discretionary, InvestmentStrategyEntity.Advisory, InvestmentStrategyEntity.XO, InvestmentStrategyEntity.AdviceAndExecution});
    private static final Comparator<AccountEntity> SorterByAccount = ComparisonsKt.compareBy(new Function1() { // from class: com.moneyfarm.domain.sorters.ProductSorters$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Comparable SorterByAccount$lambda$0;
            SorterByAccount$lambda$0 = ProductSorters.SorterByAccount$lambda$0((AccountEntity) obj);
            return SorterByAccount$lambda$0;
        }
    }, new Function1() { // from class: com.moneyfarm.domain.sorters.ProductSorters$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Comparable SorterByAccount$lambda$1;
            SorterByAccount$lambda$1 = ProductSorters.SorterByAccount$lambda$1((AccountEntity) obj);
            return SorterByAccount$lambda$1;
        }
    });
    private static final Comparator<ProductsEntity.Product> SorterByProduct = ComparisonsKt.compareBy(new Function1() { // from class: com.moneyfarm.domain.sorters.ProductSorters$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Comparable SorterByProduct$lambda$2;
            SorterByProduct$lambda$2 = ProductSorters.SorterByProduct$lambda$2((ProductsEntity.Product) obj);
            return SorterByProduct$lambda$2;
        }
    }, new Function1() { // from class: com.moneyfarm.domain.sorters.ProductSorters$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Comparable SorterByProduct$lambda$3;
            SorterByProduct$lambda$3 = ProductSorters.SorterByProduct$lambda$3((ProductsEntity.Product) obj);
            return SorterByProduct$lambda$3;
        }
    });
    public static final int $stable = 8;

    private ProductSorters() {
    }

    public final Comparator<AccountEntity> getSorterByAccount() {
        return SorterByAccount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable SorterByAccount$lambda$0(AccountEntity account) {
        Intrinsics.checkNotNullParameter(account, "account");
        return Integer.valueOf(INSTANCE.order(account.getProduct().getInvestmentType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable SorterByAccount$lambda$1(AccountEntity account) {
        Intrinsics.checkNotNullParameter(account, "account");
        return Integer.valueOf(INSTANCE.order(account.getProduct().getInvestmentStrategy()));
    }

    public final Comparator<ProductsEntity.Product> getSorterByProduct() {
        return SorterByProduct;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable SorterByProduct$lambda$2(ProductsEntity.Product product) {
        Intrinsics.checkNotNullParameter(product, "product");
        return Integer.valueOf(INSTANCE.order(product.getInvestmentType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable SorterByProduct$lambda$3(ProductsEntity.Product product) {
        Intrinsics.checkNotNullParameter(product, "product");
        return Integer.valueOf(INSTANCE.order(product.getInvestmentStrategy()));
    }

    private final int order(PortfolioTypeEntity portfolioTypeEntity) {
        List<PortfolioTypeEntity> list = sortingByPortfolioType;
        Integer valueOf = Integer.valueOf(list.indexOf(portfolioTypeEntity));
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : list.size();
    }

    private final int order(InvestmentStrategyEntity investmentStrategyEntity) {
        List<InvestmentStrategyEntity> list = sortingByInvestmentStrategy;
        Integer valueOf = Integer.valueOf(list.indexOf(investmentStrategyEntity));
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : list.size();
    }
}
