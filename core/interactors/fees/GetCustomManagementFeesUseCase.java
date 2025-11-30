package com.moneyfarm.core.interactors.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.PeriodicWorkRequest;
import arrow.core.Either;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.repository.PaymentRepository;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetCustomManagementFeesUseCase.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005Jf\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0086B¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/GetCustomManagementFeesUseCase;", "", "paymentRepository", "Lcom/moneyfarm/domain/repository/PaymentRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/PaymentRepository;)V", "getPaymentRepository", "()Lcom/moneyfarm/domain/repository/PaymentRepository;", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocationList", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "distributionChannel", "", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/entities/product/ProductEntity;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetCustomManagementFeesUseCase {
    public static final int $stable = 8;
    private final PaymentRepository paymentRepository;

    public GetCustomManagementFeesUseCase(PaymentRepository paymentRepository) {
        Intrinsics.checkNotNullParameter(paymentRepository, "paymentRepository");
        this.paymentRepository = paymentRepository;
    }

    public final PaymentRepository getPaymentRepository() {
        return this.paymentRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(PlatformEntity platformEntity, CachePolicy cachePolicy, ProductEntity productEntity, InvestmentStyleEntity investmentStyleEntity, List<? extends InvestmentAllocationEntity> list, String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<ManagementFeesEntity>>> continuation) {
        GetCustomManagementFeesUseCase$invoke$1 getCustomManagementFeesUseCase$invoke$1;
        int i;
        ProductEntity productEntity2;
        InvestmentStyleEntity investmentStyleEntity2;
        List<? extends InvestmentAllocationEntity> list2;
        String str2;
        Either either;
        if (continuation instanceof GetCustomManagementFeesUseCase$invoke$1) {
            getCustomManagementFeesUseCase$invoke$1 = (GetCustomManagementFeesUseCase$invoke$1) continuation;
            if ((getCustomManagementFeesUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                getCustomManagementFeesUseCase$invoke$1.label -= Integer.MIN_VALUE;
                Object obj = getCustomManagementFeesUseCase$invoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getCustomManagementFeesUseCase$invoke$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PaymentRepository paymentRepository = this.paymentRepository;
                    getCustomManagementFeesUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(platformEntity);
                    getCustomManagementFeesUseCase$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(cachePolicy);
                    getCustomManagementFeesUseCase$invoke$1.L$2 = productEntity;
                    getCustomManagementFeesUseCase$invoke$1.L$3 = investmentStyleEntity;
                    getCustomManagementFeesUseCase$invoke$1.L$4 = list;
                    getCustomManagementFeesUseCase$invoke$1.L$5 = str;
                    getCustomManagementFeesUseCase$invoke$1.label = 1;
                    obj = paymentRepository.getManagementFees(cachePolicy, platformEntity, getCustomManagementFeesUseCase$invoke$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    productEntity2 = productEntity;
                    investmentStyleEntity2 = investmentStyleEntity;
                    list2 = list;
                    str2 = str;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) getCustomManagementFeesUseCase$invoke$1.L$5;
                    list2 = (List) getCustomManagementFeesUseCase$invoke$1.L$4;
                    investmentStyleEntity2 = (InvestmentStyleEntity) getCustomManagementFeesUseCase$invoke$1.L$3;
                    productEntity2 = (ProductEntity) getCustomManagementFeesUseCase$invoke$1.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    List list3 = (List) ((Either.Right) either).getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        ManagementFeesEntity managementFeesEntity = (ManagementFeesEntity) obj2;
                        if (productEntity2 == null || managementFeesEntity.getProduct() == productEntity2) {
                            if (investmentStyleEntity2 == null || managementFeesEntity.getInvestmentStyle() == investmentStyleEntity2) {
                                if ((list2 != null ? list2.contains(managementFeesEntity.getInvestmentAllocation()) : true) && Intrinsics.areEqual(managementFeesEntity.getDistributionChannel(), str2)) {
                                    arrayList.add(obj2);
                                }
                            }
                        }
                    }
                    ArrayList<ManagementFeesEntity> arrayList2 = arrayList;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                    for (ManagementFeesEntity managementFeesEntity2 : arrayList2) {
                        arrayList3.add(ManagementFeesEntity.copy$default(managementFeesEntity2, null, null, null, null, CollectionsKt.sortedWith(managementFeesEntity2.getBrackets(), new Comparator() { // from class: com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase$invoke$lambda$7$lambda$5$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Double.valueOf(((ManagementFeesEntity.BracketEntity) t).getFrom().doubleValue()), Double.valueOf(((ManagementFeesEntity.BracketEntity) t2).getFrom().doubleValue()));
                            }
                        }), null, null, b.o, null));
                    }
                    return new Either.Right(arrayList3);
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        getCustomManagementFeesUseCase$invoke$1 = new GetCustomManagementFeesUseCase$invoke$1(this, continuation);
        Object obj3 = getCustomManagementFeesUseCase$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getCustomManagementFeesUseCase$invoke$1.label;
        if (i != 0) {
        }
        either = (Either) obj3;
        if (!(either instanceof Either.Right)) {
        }
    }

    public static /* synthetic */ Object invoke$default(GetCustomManagementFeesUseCase getCustomManagementFeesUseCase, PlatformEntity platformEntity, CachePolicy cachePolicy, ProductEntity productEntity, InvestmentStyleEntity investmentStyleEntity, List list, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            cachePolicy = new CachePolicy.ExpireIn(PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS);
        }
        CachePolicy cachePolicy2 = cachePolicy;
        ProductEntity productEntity2 = (i & 4) != 0 ? null : productEntity;
        InvestmentStyleEntity investmentStyleEntity2 = (i & 8) != 0 ? null : investmentStyleEntity;
        List list2 = (i & 16) != 0 ? null : list;
        if ((i & 32) != 0) {
            str = "default";
        }
        return getCustomManagementFeesUseCase.invoke(platformEntity, cachePolicy2, productEntity2, investmentStyleEntity2, list2, str, continuation);
    }
}
