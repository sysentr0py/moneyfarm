package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.pension.FindCheckTransferMapper;
import com.moneyfarm.data.mappers.pension.FindCheckTransferRequestMapper;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferRequestEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.PensionRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00012BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00160\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\"\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001f0\u00142\u0006\u0010 \u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\"\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010 \u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019JJ\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H#0\u0014\"\b\b\u0000\u0010#*\u00020$2\u0006\u0010%\u001a\u00020&2\u001c\u0010'\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H#0)\u0012\u0006\u0012\u0004\u0018\u00010$0(H\u0096A¢\u0006\u0002\u0010*Jh\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H#0\u0014\"\b\b\u0000\u0010#*\u00020$2\u0006\u0010,\u001a\u00020-2\u0006\u0010%\u001a\u00020&2\u0006\u0010.\u001a\u00020\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H#002\u001c\u0010'\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H#0)\u0012\u0006\u0012\u0004\u0018\u00010$0(H\u0096A¢\u0006\u0002\u00101R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/moneyfarm/data/repositories/PensionRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/PensionRepository;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "findCheckTransferMapper", "Lcom/moneyfarm/data/mappers/pension/FindCheckTransferMapper;", "findCheckTransferRequestMapper", "Lcom/moneyfarm/data/mappers/pension/FindCheckTransferRequestMapper;", "paginateMapper", "Lcom/moneyfarm/data/mappers/PaginateMapper;", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "<init>", "(Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/pension/FindCheckTransferMapper;Lcom/moneyfarm/data/mappers/pension/FindCheckTransferRequestMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;)V", "getFindCheckAndTransferRequests", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "status", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFindCheckAndTransferRequest", "request", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity;", "(Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFindCheckAndTransferRequest", "", "findCheckTransferId", "confirmFindCheckAndTransferRequest", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PensionRepositoryImpl implements BaseRepository, PensionRepository {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PORTFOLIO_NAME = "name";
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final FindCheckTransferMapper findCheckTransferMapper;
    private final FindCheckTransferRequestMapper findCheckTransferRequestMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final PaginateMapper<FindCheckTransferResponse, FindCheckTransferEntity> paginateMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public PensionRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManager, FindCheckTransferMapper findCheckTransferMapper, FindCheckTransferRequestMapper findCheckTransferRequestMapper, PaginateMapper<FindCheckTransferResponse, FindCheckTransferEntity> paginateMapper) {
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(findCheckTransferMapper, "findCheckTransferMapper");
        Intrinsics.checkNotNullParameter(findCheckTransferRequestMapper, "findCheckTransferRequestMapper");
        Intrinsics.checkNotNullParameter(paginateMapper, "paginateMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.findCheckTransferMapper = findCheckTransferMapper;
        this.findCheckTransferRequestMapper = findCheckTransferRequestMapper;
        this.paginateMapper = paginateMapper;
    }

    public /* synthetic */ PensionRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManagerDelegate, FindCheckTransferMapper findCheckTransferMapper, FindCheckTransferRequestMapper findCheckTransferRequestMapper, PaginateMapper paginateMapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiExceptionMapper, errorTracker, mfClientManagerDelegate, (i & 8) != 0 ? new FindCheckTransferMapper() : findCheckTransferMapper, (i & 16) != 0 ? new FindCheckTransferRequestMapper() : findCheckTransferRequestMapper, (i & 32) != 0 ? new PaginateMapper(new FindCheckTransferMapper()) : paginateMapper);
    }

    /* compiled from: PensionRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/repositories/PensionRepositoryImpl$Companion;", "", "<init>", "()V", "PORTFOLIO_NAME", "", "getPORTFOLIO_NAME$annotations", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPORTFOLIO_NAME$annotations() {
        }

        private Companion() {
        }
    }

    @Override // com.moneyfarm.domain.repository.PensionRepository
    public Object getFindCheckAndTransferRequests(String str, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<FindCheckTransferEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionRepositoryImpl$getFindCheckAndTransferRequests$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PensionRepository
    public Object postFindCheckAndTransferRequest(FindCheckTransferRequestEntity findCheckTransferRequestEntity, Continuation<? super Either<? extends MfErrorEntity, FindCheckTransferEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionRepositoryImpl$postFindCheckAndTransferRequest$2(this, findCheckTransferRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PensionRepository
    public Object deleteFindCheckAndTransferRequest(String str, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionRepositoryImpl$deleteFindCheckAndTransferRequest$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PensionRepository
    public Object confirmFindCheckAndTransferRequest(String str, Continuation<? super Either<? extends MfErrorEntity, FindCheckTransferEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionRepositoryImpl$confirmFindCheckAndTransferRequest$2(this, str, null), continuation, 1, null);
    }
}
