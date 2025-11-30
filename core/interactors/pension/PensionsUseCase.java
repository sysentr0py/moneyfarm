package com.moneyfarm.core.interactors.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.pension.GetOrCreateSippResult;
import com.moneyfarm.core.interactors.pension.GetSippResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionsUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/core/interactors/pension/PensionsUseCase;", "", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "getOrCreateSippApplicationId", "Lcom/moneyfarm/core/interactors/pension/GetOrCreateSippResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSippApplication", "Lcom/moneyfarm/core/interactors/pension/GetSippResult;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PensionsUseCase {
    public static final int $stable = 8;
    private final UserDataSource userDataSource;

    public PensionsUseCase(UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x017c, code lost:
    
        if (r14 == r0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0087, code lost:
    
        if (r14 == r0) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getOrCreateSippApplicationId(Continuation<? super GetOrCreateSippResult> continuation) {
        PensionsUseCase$getOrCreateSippApplicationId$1 pensionsUseCase$getOrCreateSippApplicationId$1;
        int i;
        ProductEntity productEntity;
        ProductEntity productEntity2;
        List list;
        Object obj;
        String str;
        String applicationId;
        String applicationId2;
        if (continuation instanceof PensionsUseCase$getOrCreateSippApplicationId$1) {
            pensionsUseCase$getOrCreateSippApplicationId$1 = (PensionsUseCase$getOrCreateSippApplicationId$1) continuation;
            if ((pensionsUseCase$getOrCreateSippApplicationId$1.label & Integer.MIN_VALUE) != 0) {
                pensionsUseCase$getOrCreateSippApplicationId$1.label -= Integer.MIN_VALUE;
                PensionsUseCase$getOrCreateSippApplicationId$1 pensionsUseCase$getOrCreateSippApplicationId$12 = pensionsUseCase$getOrCreateSippApplicationId$1;
                Object obj2 = pensionsUseCase$getOrCreateSippApplicationId$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = pensionsUseCase$getOrCreateSippApplicationId$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                        productEntity = ProductEntity.SIPPDiscretionaryV2;
                    } else {
                        productEntity = ProductEntity.SIPPDiscretionary;
                    }
                    productEntity2 = productEntity;
                    UserDataSource userDataSource = this.userDataSource;
                    List<? extends ProductEntity> listOf = CollectionsKt.listOf(productEntity2);
                    pensionsUseCase$getOrCreateSippApplicationId$12.L$0 = productEntity2;
                    pensionsUseCase$getOrCreateSippApplicationId$12.label = 1;
                    obj2 = userDataSource.getActivePortfolioApplications(listOf, pensionsUseCase$getOrCreateSippApplicationId$12);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            int i2 = pensionsUseCase$getOrCreateSippApplicationId$12.I$0;
                            str = (String) pensionsUseCase$getOrCreateSippApplicationId$12.L$3;
                            ResultKt.throwOnFailure(obj2);
                            return new GetOrCreateSippResult.Success(str);
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                        PortfolioApplicationEntity portfolioApplicationEntity = (PortfolioApplicationEntity) ((Either) obj2).getOrNull();
                        if (portfolioApplicationEntity != null && (applicationId2 = portfolioApplicationEntity.getApplicationId()) != null) {
                            return new GetOrCreateSippResult.Success(applicationId2);
                        }
                        return GetOrCreateSippResult.CreateApplicationFailed.INSTANCE;
                    }
                    productEntity2 = (ProductEntity) pensionsUseCase$getOrCreateSippApplicationId$12.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                list = (List) ((Either) obj2).getOrNull();
                if (list != null) {
                    return GetOrCreateSippResult.GetOrUpdateApplicationFailed.INSTANCE;
                }
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    PortfolioApplicationEntity portfolioApplicationEntity2 = (PortfolioApplicationEntity) obj;
                    if (Intrinsics.areEqual(portfolioApplicationEntity2.getProduct().isTransfer(), Boxing.boxBoolean(true)) && Intrinsics.areEqual(portfolioApplicationEntity2.getProduct().isFindCheckTransfer(), Boxing.boxBoolean(true))) {
                        break;
                    }
                }
                PortfolioApplicationEntity portfolioApplicationEntity3 = (PortfolioApplicationEntity) obj;
                if (portfolioApplicationEntity3 != null && (applicationId = portfolioApplicationEntity3.getApplicationId()) != null) {
                    return new GetOrCreateSippResult.Success(applicationId);
                }
                if (!list.isEmpty()) {
                    PortfolioApplicationEntity portfolioApplicationEntity4 = (PortfolioApplicationEntity) CollectionsKt.first(list);
                    String applicationId3 = portfolioApplicationEntity4.getApplicationId();
                    if (applicationId3 != null) {
                        ProductEntity productEntity3 = productEntity2;
                        UserDataSource userDataSource2 = this.userDataSource;
                        ProductEntity type = portfolioApplicationEntity4.getProduct().getType();
                        String portfolioName = portfolioApplicationEntity4.getPortfolioName();
                        Boolean boxBoolean = Boxing.boxBoolean(true);
                        Boolean boxBoolean2 = Boxing.boxBoolean(true);
                        pensionsUseCase$getOrCreateSippApplicationId$12.L$0 = SpillingKt.nullOutSpilledVariable(productEntity3);
                        pensionsUseCase$getOrCreateSippApplicationId$12.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        pensionsUseCase$getOrCreateSippApplicationId$12.L$2 = SpillingKt.nullOutSpilledVariable(portfolioApplicationEntity4);
                        pensionsUseCase$getOrCreateSippApplicationId$12.L$3 = applicationId3;
                        pensionsUseCase$getOrCreateSippApplicationId$12.I$0 = 0;
                        pensionsUseCase$getOrCreateSippApplicationId$12.label = 2;
                        if (userDataSource2.patchPortfolioApplications(applicationId3, type, portfolioName, boxBoolean, boxBoolean2, pensionsUseCase$getOrCreateSippApplicationId$12) != coroutine_suspended) {
                            str = applicationId3;
                            return new GetOrCreateSippResult.Success(str);
                        }
                    } else {
                        return GetOrCreateSippResult.GetOrUpdateApplicationFailed.INSTANCE;
                    }
                } else {
                    ProductEntity productEntity4 = productEntity2;
                    UserDataSource userDataSource3 = this.userDataSource;
                    String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16684getProductIntroSippApplicationDefaultNameJxLJQgU(), new MfSParam[0]);
                    Boolean boxBoolean3 = Boxing.boxBoolean(true);
                    Boolean boxBoolean4 = Boxing.boxBoolean(true);
                    pensionsUseCase$getOrCreateSippApplicationId$12.L$0 = SpillingKt.nullOutSpilledVariable(productEntity4);
                    pensionsUseCase$getOrCreateSippApplicationId$12.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    pensionsUseCase$getOrCreateSippApplicationId$12.label = 3;
                    obj2 = PortfolioRepository.postPortfolioApplications$default(userDataSource3, m12700smithersCeaDx_A, productEntity4, boxBoolean3, boxBoolean4, null, null, null, pensionsUseCase$getOrCreateSippApplicationId$12, b.p, null);
                }
                return coroutine_suspended;
            }
        }
        pensionsUseCase$getOrCreateSippApplicationId$1 = new PensionsUseCase$getOrCreateSippApplicationId$1(this, continuation);
        PensionsUseCase$getOrCreateSippApplicationId$1 pensionsUseCase$getOrCreateSippApplicationId$122 = pensionsUseCase$getOrCreateSippApplicationId$1;
        Object obj22 = pensionsUseCase$getOrCreateSippApplicationId$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = pensionsUseCase$getOrCreateSippApplicationId$122.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj22).getOrNull();
        if (list != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getSippApplication(Continuation<? super GetSippResult> continuation) {
        PensionsUseCase$getSippApplication$1 pensionsUseCase$getSippApplication$1;
        int i;
        ProductEntity productEntity;
        List list;
        String applicationId;
        if (continuation instanceof PensionsUseCase$getSippApplication$1) {
            pensionsUseCase$getSippApplication$1 = (PensionsUseCase$getSippApplication$1) continuation;
            if ((pensionsUseCase$getSippApplication$1.label & Integer.MIN_VALUE) != 0) {
                pensionsUseCase$getSippApplication$1.label -= Integer.MIN_VALUE;
                Object obj = pensionsUseCase$getSippApplication$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = pensionsUseCase$getSippApplication$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                        productEntity = ProductEntity.SIPPDiscretionaryV2;
                    } else {
                        productEntity = ProductEntity.SIPPDiscretionary;
                    }
                    UserDataSource userDataSource = this.userDataSource;
                    List<? extends ProductEntity> listOf = CollectionsKt.listOf(productEntity);
                    pensionsUseCase$getSippApplication$1.L$0 = SpillingKt.nullOutSpilledVariable(productEntity);
                    pensionsUseCase$getSippApplication$1.label = 1;
                    obj = userDataSource.getActivePortfolioApplications(listOf, pensionsUseCase$getSippApplication$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) ((Either) obj).getOrNull();
                if (list != null) {
                    return GetSippResult.Failed.INSTANCE;
                }
                PortfolioApplicationEntity portfolioApplicationEntity = (PortfolioApplicationEntity) CollectionsKt.lastOrNull(list);
                if (portfolioApplicationEntity != null && (applicationId = portfolioApplicationEntity.getApplicationId()) != null) {
                    return new GetSippResult.Success(applicationId);
                }
                return GetSippResult.NoApplication.INSTANCE;
            }
        }
        pensionsUseCase$getSippApplication$1 = new PensionsUseCase$getSippApplication$1(this, continuation);
        Object obj2 = pensionsUseCase$getSippApplication$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = pensionsUseCase$getSippApplication$1.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj2).getOrNull();
        if (list != null) {
        }
    }
}
