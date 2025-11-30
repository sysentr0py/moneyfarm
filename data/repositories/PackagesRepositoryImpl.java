package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.packages.PackagesMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.packages.PackageEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.PackagesRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PackagesRepositoryImpl.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000eH\u0096@¢\u0006\u0002\u0010\u0012JJ\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u00140\u000e\"\b\b\u0000\u0010\u0014*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u001c\u0010\u0018\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0019H\u0096A¢\u0006\u0002\u0010\u001bJh\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u00140\u000e\"\b\b\u0000\u0010\u0014*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00140\"2\u001c\u0010\u0018\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0019H\u0096A¢\u0006\u0002\u0010#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/data/repositories/PackagesRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/PackagesRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "mapper", "Lcom/moneyfarm/data/mappers/packages/PackagesMapper;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/packages/PackagesMapper;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;)V", "getPackages", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/packages/PackageEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PackagesRepositoryImpl implements BaseRepository, PackagesRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final PackagesMapper mapper;
    private final MfClientManagerDelegate mfClientManager;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public PackagesRepositoryImpl(MfClientManagerDelegate mfClientManager, PackagesMapper mapper, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.mapper = mapper;
    }

    @Override // com.moneyfarm.domain.repository.PackagesRepository
    public Object getPackages(Continuation<? super Either<? extends MfErrorEntity, ? extends List<PackageEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PackagesRepositoryImpl$getPackages$2(this, null), continuation, 1, null);
    }
}
