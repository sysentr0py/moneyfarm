package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.provider.ProviderMapper;
import com.moneyfarm.data.mappers.transferisa.TransferIsaRequestMapper;
import com.moneyfarm.data.mappers.transferisa.TransferIsaResponseMapper;
import com.moneyfarm.data.publicApi.Provider;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaRequestEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.TransferIsaRepository;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryLogEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a0\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0002\u0010 J\"\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\"0\u00182\u0006\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%J \u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0'0\u0018H\u0096@¢\u0006\u0002\u0010(JJ\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002H*0\u0018\"\b\b\u0000\u0010**\u00020+2\u0006\u0010,\u001a\u00020-2\u001c\u0010.\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H*00\u0012\u0006\u0012\u0004\u0018\u00010+0/H\u0096A¢\u0006\u0002\u00101Jh\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002H*0\u0018\"\b\b\u0000\u0010**\u00020+2\u0006\u00103\u001a\u0002042\u0006\u0010,\u001a\u00020-2\u0006\u00105\u001a\u00020\u001f2\f\u00106\u001a\b\u0012\u0004\u0012\u0002H*072\u001c\u0010.\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H*00\u0012\u0006\u0012\u0004\u0018\u00010+0/H\u0096A¢\u0006\u0002\u00108R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/moneyfarm/data/repositories/TransferIsaRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/TransferIsaRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "providerMapper", "Lcom/moneyfarm/data/mappers/provider/ProviderMapper;", "transferIsaRequestMapper", "Lcom/moneyfarm/data/mappers/transferisa/TransferIsaRequestMapper;", "transferIsaResponseMapper", "Lcom/moneyfarm/data/mappers/transferisa/TransferIsaResponseMapper;", "paginateMapper", "Lcom/moneyfarm/data/mappers/PaginateMapper;", "Lcom/moneyfarm/data/publicApi/Provider;", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/provider/ProviderMapper;Lcom/moneyfarm/data/mappers/transferisa/TransferIsaRequestMapper;Lcom/moneyfarm/data/mappers/transferisa/TransferIsaResponseMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;)V", "getMfClientManager", "()Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "getProviders", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", MessageType.PAGE, "", "pageSize", "searchByName", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTransfer", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;", SentryLogEvent.JsonKeys.BODY, "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaRequestEntity;", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransfers", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TransferIsaRepositoryImpl implements BaseRepository, TransferIsaRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final MfClientManagerDelegate mfClientManager;
    private final PaginateMapper<Provider, ProviderEntity> paginateMapper;
    private final ProviderMapper providerMapper;
    private final TransferIsaRequestMapper transferIsaRequestMapper;
    private final TransferIsaResponseMapper transferIsaResponseMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public TransferIsaRepositoryImpl(MfClientManagerDelegate mfClientManager, ProviderMapper providerMapper, TransferIsaRequestMapper transferIsaRequestMapper, TransferIsaResponseMapper transferIsaResponseMapper, PaginateMapper<Provider, ProviderEntity> paginateMapper, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(providerMapper, "providerMapper");
        Intrinsics.checkNotNullParameter(transferIsaRequestMapper, "transferIsaRequestMapper");
        Intrinsics.checkNotNullParameter(transferIsaResponseMapper, "transferIsaResponseMapper");
        Intrinsics.checkNotNullParameter(paginateMapper, "paginateMapper");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.providerMapper = providerMapper;
        this.transferIsaRequestMapper = transferIsaRequestMapper;
        this.transferIsaResponseMapper = transferIsaResponseMapper;
        this.paginateMapper = paginateMapper;
    }

    public final MfClientManagerDelegate getMfClientManager() {
        return this.mfClientManager;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ TransferIsaRepositoryImpl(MfClientManagerDelegate mfClientManagerDelegate, ProviderMapper providerMapper, TransferIsaRequestMapper transferIsaRequestMapper, TransferIsaResponseMapper transferIsaResponseMapper, PaginateMapper paginateMapper, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mfClientManagerDelegate, r2, (i & 4) != 0 ? new TransferIsaRequestMapper() : transferIsaRequestMapper, (i & 8) != 0 ? new TransferIsaResponseMapper() : transferIsaResponseMapper, (i & 16) != 0 ? new PaginateMapper(r2) : paginateMapper, apiExceptionMapper, errorTracker);
        ProviderMapper providerMapper2 = (i & 2) != 0 ? new ProviderMapper() : providerMapper;
    }

    @Override // com.moneyfarm.domain.repository.TransferIsaRepository
    public Object getProviders(Integer num, Integer num2, String str, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<ProviderEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TransferIsaRepositoryImpl$getProviders$2(this, num, num2, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TransferIsaRepository
    public Object postTransfer(TransferIsaRequestEntity transferIsaRequestEntity, Continuation<? super Either<? extends MfErrorEntity, TransferIsaResponseEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TransferIsaRepositoryImpl$postTransfer$2(this, transferIsaRequestEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.TransferIsaRepository
    public Object getTransfers(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferIsaResponseEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new TransferIsaRepositoryImpl$getTransfers$2(this, null), continuation, 1, null);
    }
}
