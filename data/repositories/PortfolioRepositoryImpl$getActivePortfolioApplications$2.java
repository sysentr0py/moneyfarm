package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationStatusMapper;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import java.util.ArrayList;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getActivePortfolioApplications$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getActivePortfolioApplications$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends PortfolioApplicationEntity>>, Object> {
    final /* synthetic */ List<ProductEntity> $products;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioRepositoryImpl$getActivePortfolioApplications$2(PortfolioRepositoryImpl portfolioRepositoryImpl, List<? extends ProductEntity> list, Continuation<? super PortfolioRepositoryImpl$getActivePortfolioApplications$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$products = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getActivePortfolioApplications$2(this.this$0, this.$products, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends PortfolioApplicationEntity>> continuation) {
        return invoke2((Continuation<? super List<PortfolioApplicationEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<PortfolioApplicationEntity>> continuation) {
        return ((PortfolioRepositoryImpl$getActivePortfolioApplications$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioApplicationEntity.Status[] statusArr;
        PortfolioApplicationStatusMapper portfolioApplicationStatusMapper;
        ProductMapper productMapper;
        PortfolioApplicationMapper portfolioApplicationMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            List<ProductEntity> list = this.$products;
            PortfolioRepositoryImpl portfolioRepositoryImpl = this.this$0;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ProductEntity productEntity = (ProductEntity) it.next();
                productMapper = portfolioRepositoryImpl.productMapper;
                Product mapTo = productMapper.mapTo(productEntity);
                String key = mapTo != null ? mapTo.getKey() : null;
                if (key != null) {
                    arrayList.add(key);
                }
            }
            ArrayList arrayList2 = arrayList;
            statusArr = PortfolioRepositoryImpl.ActivePortfolioApplicationStatues;
            PortfolioRepositoryImpl portfolioRepositoryImpl2 = this.this$0;
            ArrayList arrayList3 = new ArrayList();
            for (PortfolioApplicationEntity.Status status : statusArr) {
                portfolioApplicationStatusMapper = portfolioRepositoryImpl2.portfolioApplicationStatusMapper;
                PortfolioApplication.Status mapTo2 = portfolioApplicationStatusMapper.mapTo(status);
                String key2 = mapTo2 != null ? mapTo2.getKey() : null;
                if (key2 != null) {
                    arrayList3.add(key2);
                }
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getActivePortfolioApplications(arrayList2, arrayList3, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable iterable = (Iterable) obj;
        portfolioApplicationMapper = this.this$0.portfolioApplicationMapper;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList4.add(portfolioApplicationMapper.mapFrom((PortfolioApplication) it2.next()));
        }
        return arrayList4;
    }
}
