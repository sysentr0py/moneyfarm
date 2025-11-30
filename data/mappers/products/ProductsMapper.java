package com.moneyfarm.data.mappers.products;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.account.InvestmentStrategyMapper;
import com.moneyfarm.data.publicApi.InvestmentType;
import com.moneyfarm.data.publicApi.Products;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductsMapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/products/ProductsMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Products;", "Lcom/moneyfarm/domain/entities/products/ProductsEntity;", "<init>", "()V", "investmentStrategyMapper", "Lcom/moneyfarm/data/mappers/account/InvestmentStrategyMapper;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ProductsMapper implements Mapper<Products, ProductsEntity> {
    private final InvestmentStrategyMapper investmentStrategyMapper = new InvestmentStrategyMapper();

    /* compiled from: ProductsMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Products.Product.LegalEntity.values().length];
            try {
                iArr[Products.Product.LegalEntity.MoneyfarmGB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Products.Product.LegalEntity.MoneyfarmIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentType.values().length];
            try {
                iArr2[InvestmentType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InvestmentType.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InvestmentType.JISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InvestmentType.PIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InvestmentType.SIPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InvestmentType.LIFE_INSURANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bf, code lost:
    
        r1.add(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0062  */
    @Override // com.moneyfarm.domain.mapper.Mapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ProductsEntity mapFrom(Products from) {
        ProductsEntity.Product.LegalEntity legalEntity;
        ProductsEntity.Product.LegalEntity legalEntity2;
        InvestmentStrategyEntity mapFrom;
        InvestmentType investmentType;
        PortfolioTypeEntity portfolioTypeEntity;
        PortfolioTypeEntity portfolioTypeEntity2;
        Intrinsics.checkNotNullParameter(from, "from");
        List<Products.Product> products = from.getProducts();
        ArrayList arrayList = new ArrayList();
        for (Products.Product product : products) {
            Products.Product.LegalEntity legalEntity3 = product.getLegalEntity();
            int i = legalEntity3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[legalEntity3.ordinal()];
            ProductsEntity.Product product2 = null;
            if (i == 1) {
                legalEntity = ProductsEntity.Product.LegalEntity.MoneyfarmGB;
            } else if (i != 2) {
                legalEntity2 = null;
                if (legalEntity2 != null && (mapFrom = this.investmentStrategyMapper.mapFrom(product.getInvestmentStrategy())) != null) {
                    investmentType = product.getInvestmentType();
                    switch (investmentType != null ? -1 : WhenMappings.$EnumSwitchMapping$1[investmentType.ordinal()]) {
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
                            portfolioTypeEntity2 = null;
                            break;
                    }
                    portfolioTypeEntity2 = portfolioTypeEntity;
                    if (portfolioTypeEntity2 != null) {
                        String id = product.getId();
                        String name = product.getName();
                        Integer minNumberOfPortfolios = product.getMinNumberOfPortfolios();
                        int intValue = minNumberOfPortfolios != null ? minNumberOfPortfolios.intValue() : 0;
                        Integer maxNumberOfPortfolios = product.getMaxNumberOfPortfolios();
                        int intValue2 = maxNumberOfPortfolios != null ? maxNumberOfPortfolios.intValue() : -1;
                        Integer maxNumberOfAccounts = product.getMaxNumberOfAccounts();
                        product2 = new ProductsEntity.Product(id, name, legalEntity2, intValue, intValue2, maxNumberOfAccounts != null ? maxNumberOfAccounts.intValue() : -1, mapFrom, portfolioTypeEntity2, false, 256, null);
                    }
                }
            } else {
                legalEntity = ProductsEntity.Product.LegalEntity.MoneyfarmIT;
            }
            legalEntity2 = legalEntity;
            if (legalEntity2 != null) {
                investmentType = product.getInvestmentType();
                switch (investmentType != null ? -1 : WhenMappings.$EnumSwitchMapping$1[investmentType.ordinal()]) {
                }
                portfolioTypeEntity2 = portfolioTypeEntity;
                if (portfolioTypeEntity2 != null) {
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((ProductsEntity.Product) it.next()).getInvestmentStrategy());
        }
        return new ProductsEntity(arrayList2, CollectionsKt.toSet(arrayList4));
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Products mapTo(ProductsEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The ProductsMapper doesn't support this mapping direction");
    }
}
