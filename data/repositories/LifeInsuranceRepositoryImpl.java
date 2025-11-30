package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceLegalRequirementsResponseMapper;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceResponseMapper;
import com.moneyfarm.data.mappers.lifeinsurance.PatchLifeInsuranceEntityMapper;
import com.moneyfarm.data.mappers.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntityMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.entities.lifeinsurance.PatchLifeInsuranceEntity;
import com.moneyfarm.domain.entities.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J*\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\"0\u0014H\u0096@¢\u0006\u0002\u0010#J\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\"0\u00142\u0006\u0010%\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\"\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\"\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020+0\u00142\u0006\u0010,\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019JJ\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H.0\u0014\"\b\b\u0000\u0010.*\u00020/2\u0006\u00100\u001a\u0002012\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H.04\u0012\u0006\u0012\u0004\u0018\u00010/03H\u0096A¢\u0006\u0002\u00105Jh\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H.0\u0014\"\b\b\u0000\u0010.*\u00020/2\u0006\u00107\u001a\u0002082\u0006\u00100\u001a\u0002012\u0006\u00109\u001a\u00020\u00182\f\u0010:\u001a\b\u0012\u0004\u0012\u0002H.0;2\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H.04\u0012\u0006\u0012\u0004\u0018\u00010/03H\u0096A¢\u0006\u0002\u0010<R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/moneyfarm/data/repositories/LifeInsuranceRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "lifeInsuranceResponseMapper", "Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponseMapper;", "patchLifeInsuranceEntityMapper", "Lcom/moneyfarm/data/mappers/lifeinsurance/PatchLifeInsuranceEntityMapper;", "lifeInsuranceLegalRequirementsResponseMapper", "Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceLegalRequirementsResponseMapper;", "updateLifeInsuranceLegalRequirementsEntityMapper", "Lcom/moneyfarm/data/mappers/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntityMapper;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceResponseMapper;Lcom/moneyfarm/data/mappers/lifeinsurance/PatchLifeInsuranceEntityMapper;Lcom/moneyfarm/data/mappers/lifeinsurance/LifeInsuranceLegalRequirementsResponseMapper;Lcom/moneyfarm/data/mappers/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntityMapper;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;)V", "createLifeInsurance", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "portfolioApplicationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLifeInsurance", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "patchLifeInsurance", "requestEntity", "Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/lifeinsurance/PatchLifeInsuranceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFillLifeInsurance", "getLifeInsuranceLegalRequirements", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLifeInsuranceLegalRequirements", "update", "Lcom/moneyfarm/domain/entities/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntity;", "(Lcom/moneyfarm/domain/entities/lifeinsurance/UpdateLifeInsuranceLegalRequirementsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postAcceptLifeInsuranceProposal", "postSignLifeInsuranceApplication", "signBrokerageMandate", "Lcom/moneyfarm/domain/entities/Success;", "otp", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LifeInsuranceRepositoryImpl implements BaseRepository, LifeInsuranceRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final LifeInsuranceLegalRequirementsResponseMapper lifeInsuranceLegalRequirementsResponseMapper;
    private final LifeInsuranceResponseMapper lifeInsuranceResponseMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final PatchLifeInsuranceEntityMapper patchLifeInsuranceEntityMapper;
    private final UpdateLifeInsuranceLegalRequirementsEntityMapper updateLifeInsuranceLegalRequirementsEntityMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public LifeInsuranceRepositoryImpl(MfClientManagerDelegate mfClientManager, LifeInsuranceResponseMapper lifeInsuranceResponseMapper, PatchLifeInsuranceEntityMapper patchLifeInsuranceEntityMapper, LifeInsuranceLegalRequirementsResponseMapper lifeInsuranceLegalRequirementsResponseMapper, UpdateLifeInsuranceLegalRequirementsEntityMapper updateLifeInsuranceLegalRequirementsEntityMapper, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(lifeInsuranceResponseMapper, "lifeInsuranceResponseMapper");
        Intrinsics.checkNotNullParameter(patchLifeInsuranceEntityMapper, "patchLifeInsuranceEntityMapper");
        Intrinsics.checkNotNullParameter(lifeInsuranceLegalRequirementsResponseMapper, "lifeInsuranceLegalRequirementsResponseMapper");
        Intrinsics.checkNotNullParameter(updateLifeInsuranceLegalRequirementsEntityMapper, "updateLifeInsuranceLegalRequirementsEntityMapper");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.lifeInsuranceResponseMapper = lifeInsuranceResponseMapper;
        this.patchLifeInsuranceEntityMapper = patchLifeInsuranceEntityMapper;
        this.lifeInsuranceLegalRequirementsResponseMapper = lifeInsuranceLegalRequirementsResponseMapper;
        this.updateLifeInsuranceLegalRequirementsEntityMapper = updateLifeInsuranceLegalRequirementsEntityMapper;
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object createLifeInsurance(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$createLifeInsurance$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object getLifeInsurance(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$getLifeInsurance$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object patchLifeInsurance(String str, PatchLifeInsuranceEntity patchLifeInsuranceEntity, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$patchLifeInsurance$2(this, str, patchLifeInsuranceEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object postFillLifeInsurance(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$postFillLifeInsurance$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object getLifeInsuranceLegalRequirements(Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceLegalRequirementsEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$getLifeInsuranceLegalRequirements$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object updateLifeInsuranceLegalRequirements(UpdateLifeInsuranceLegalRequirementsEntity updateLifeInsuranceLegalRequirementsEntity, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceLegalRequirementsEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$updateLifeInsuranceLegalRequirements$2(this, updateLifeInsuranceLegalRequirementsEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object postAcceptLifeInsuranceProposal(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$postAcceptLifeInsuranceProposal$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    public Object postSignLifeInsuranceApplication(String str, Continuation<? super Either<? extends MfErrorEntity, LifeInsuranceEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new LifeInsuranceRepositoryImpl$postSignLifeInsuranceApplication$2(this, str, null), continuation, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.LifeInsuranceRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object signBrokerageMandate(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        LifeInsuranceRepositoryImpl$signBrokerageMandate$1 lifeInsuranceRepositoryImpl$signBrokerageMandate$1;
        int i;
        Either either;
        if (continuation instanceof LifeInsuranceRepositoryImpl$signBrokerageMandate$1) {
            lifeInsuranceRepositoryImpl$signBrokerageMandate$1 = (LifeInsuranceRepositoryImpl$signBrokerageMandate$1) continuation;
            if ((lifeInsuranceRepositoryImpl$signBrokerageMandate$1.label & Integer.MIN_VALUE) != 0) {
                lifeInsuranceRepositoryImpl$signBrokerageMandate$1.label -= Integer.MIN_VALUE;
                LifeInsuranceRepositoryImpl$signBrokerageMandate$1 lifeInsuranceRepositoryImpl$signBrokerageMandate$12 = lifeInsuranceRepositoryImpl$signBrokerageMandate$1;
                Object obj = lifeInsuranceRepositoryImpl$signBrokerageMandate$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = lifeInsuranceRepositoryImpl$signBrokerageMandate$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LifeInsuranceRepositoryImpl$signBrokerageMandate$2 lifeInsuranceRepositoryImpl$signBrokerageMandate$2 = new LifeInsuranceRepositoryImpl$signBrokerageMandate$2(this, str, null);
                    lifeInsuranceRepositoryImpl$signBrokerageMandate$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    lifeInsuranceRepositoryImpl$signBrokerageMandate$12.label = 1;
                    obj = BaseRepository.handleApiCall$default(this, null, lifeInsuranceRepositoryImpl$signBrokerageMandate$2, lifeInsuranceRepositoryImpl$signBrokerageMandate$12, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    return new Either.Right(Success.INSTANCE);
                }
                if (either instanceof Either.Left) {
                    return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        lifeInsuranceRepositoryImpl$signBrokerageMandate$1 = new LifeInsuranceRepositoryImpl$signBrokerageMandate$1(this, continuation);
        LifeInsuranceRepositoryImpl$signBrokerageMandate$1 lifeInsuranceRepositoryImpl$signBrokerageMandate$122 = lifeInsuranceRepositoryImpl$signBrokerageMandate$1;
        Object obj2 = lifeInsuranceRepositoryImpl$signBrokerageMandate$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = lifeInsuranceRepositoryImpl$signBrokerageMandate$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }
}
