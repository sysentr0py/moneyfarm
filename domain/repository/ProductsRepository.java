package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: ProductsRepository.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H¦@¢\u0006\u0002\u0010\u0006J(\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00032\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/ProductsRepository;", "", "getProducts", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/products/ProductsEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portfolioSuggestionRules", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "product", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ProductsRepository {
    Object getProducts(Continuation<? super Either<? extends MfErrorEntity, ProductsEntity>> continuation);

    Object portfolioSuggestionRules(PortfolioProductType portfolioProductType, Continuation<? super Either<? extends MfErrorEntity, PortfolioConstraintCreation[]>> continuation);
}
