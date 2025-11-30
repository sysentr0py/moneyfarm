package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.BenchmarkMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.publicApi.Benchmark;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.product.ProductEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getBenchmarks$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {339}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getBenchmarks$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends BenchmarkEntity>>, Object> {
    final /* synthetic */ Currency $currency;
    final /* synthetic */ List<ProductEntity> $products;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioRepositoryImpl$getBenchmarks$2(PortfolioRepositoryImpl portfolioRepositoryImpl, List<? extends ProductEntity> list, Currency currency, Continuation<? super PortfolioRepositoryImpl$getBenchmarks$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$products = list;
        this.$currency = currency;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getBenchmarks$2(this.this$0, this.$products, this.$currency, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends BenchmarkEntity>> continuation) {
        return invoke2((Continuation<? super List<BenchmarkEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<BenchmarkEntity>> continuation) {
        return ((PortfolioRepositoryImpl$getBenchmarks$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        BenchmarkMapper benchmarkMapper;
        ProductMapper productMapper;
        BenchmarkMapper benchmarkMapper2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            List<ProductEntity> list = this.$products;
            PortfolioRepositoryImpl portfolioRepositoryImpl = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (ProductEntity productEntity : list) {
                productMapper = portfolioRepositoryImpl.productMapper;
                Product mapTo = productMapper.mapTo(productEntity);
                if (mapTo != null) {
                    arrayList.add(mapTo);
                }
            }
            benchmarkMapper = this.this$0.benchmarkMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.getBenchmarks(arrayList, benchmarkMapper.mapCurrency(this.$currency), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable<Benchmark> iterable = (Iterable) obj;
        PortfolioRepositoryImpl portfolioRepositoryImpl2 = this.this$0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (Benchmark benchmark : iterable) {
            benchmarkMapper2 = portfolioRepositoryImpl2.benchmarkMapper;
            arrayList2.add(benchmarkMapper2.mapFrom(benchmark));
        }
        return arrayList2;
    }
}
