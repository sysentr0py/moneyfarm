package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.promotions.ApplyPromoResponseEntity;
import com.moneyfarm.domain.entities.promotions.PromotionEntity;
import com.moneyfarm.domain.entities.promotions.ReferralCodesResponseEntity;
import com.moneyfarm.domain.entities.promotions.VerifyCodeResponseEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.PromotionsRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PromotionsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\fH\u0096@¢\u0006\u0002\u0010\u0010J\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\fH\u0096@¢\u0006\u0002\u0010\u0010J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J*\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00190\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJJ\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u001e0\f\"\b\b\u0000\u0010\u001e*\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u001c\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0$\u0012\u0006\u0012\u0004\u0018\u00010\u001f0#H\u0096A¢\u0006\u0002\u0010%Jh\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u001e0\f\"\b\b\u0000\u0010\u001e*\u00020\u001f2\u0006\u0010'\u001a\u00020(2\u0006\u0010 \u001a\u00020!2\u0006\u0010)\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u001e0+2\u001c\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0$\u0012\u0006\u0012\u0004\u0018\u00010\u001f0#H\u0096A¢\u0006\u0002\u0010,R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/moneyfarm/data/repositories/PromotionsRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/PromotionsRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;)V", "getPromotions", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/promotions/PromotionEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromotionsReferralCodes", "Lcom/moneyfarm/domain/entities/promotions/ReferralCodesResponseEntity;", "postPromotionsApplyCode", "Lcom/moneyfarm/domain/entities/promotions/ApplyPromoResponseEntity;", "code", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postPromotionsVerifyCode", "Lcom/moneyfarm/domain/entities/promotions/VerifyCodeResponseEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PromotionsRepositoryImpl implements BaseRepository, PromotionsRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final MfClientManagerDelegate mfClientManager;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public PromotionsRepositoryImpl(MfClientManagerDelegate mfClientManager, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
    }

    @Override // com.moneyfarm.domain.repository.PromotionsRepository
    public Object getPromotions(Continuation<? super Either<? extends MfErrorEntity, ? extends List<PromotionEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PromotionsRepositoryImpl$getPromotions$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PromotionsRepository
    public Object getPromotionsReferralCodes(Continuation<? super Either<? extends MfErrorEntity, ReferralCodesResponseEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PromotionsRepositoryImpl$getPromotionsReferralCodes$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PromotionsRepository
    public Object postPromotionsApplyCode(String str, Continuation<? super Either<? extends MfErrorEntity, ApplyPromoResponseEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PromotionsRepositoryImpl$postPromotionsApplyCode$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PromotionsRepository
    public Object postPromotionsVerifyCode(String str, PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, VerifyCodeResponseEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PromotionsRepositoryImpl$postPromotionsVerifyCode$2(this, str, platformEntity, null), continuation, 1, null);
    }
}
