package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.payment.NewTransferMapper;
import com.moneyfarm.data.mappers.payment.TransferMapper;
import com.moneyfarm.data.mappers.provider.ProviderMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.NewTransferEntity;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.SippRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SippRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0012H\u0096@¢\u0006\u0002\u0010\u0016J\"\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00180\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0012H\u0096@¢\u0006\u0002\u0010\u0016J\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00180\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J \u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0012H\u0096@¢\u0006\u0002\u0010\u0016J*\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00140\u00122\b\u0010$\u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0002\u0010 JJ\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002H&0\u0012\"\b\b\u0000\u0010&*\u00020'2\u0006\u0010(\u001a\u00020)2\u001c\u0010*\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H&0,\u0012\u0006\u0012\u0004\u0018\u00010'0+H\u0096A¢\u0006\u0002\u0010-Jh\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002H&0\u0012\"\b\b\u0000\u0010&*\u00020'2\u0006\u0010/\u001a\u0002002\u0006\u0010(\u001a\u00020)2\u0006\u00101\u001a\u00020\u001f2\f\u00102\u001a\b\u0012\u0004\u0012\u0002H&032\u001c\u0010*\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H&0,\u0012\u0006\u0012\u0004\u0018\u00010'0+H\u0096A¢\u0006\u0002\u00104R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/moneyfarm/data/repositories/SippRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/SippRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "transferMapper", "Lcom/moneyfarm/data/mappers/payment/TransferMapper;", "newTransferMapper", "Lcom/moneyfarm/data/mappers/payment/NewTransferMapper;", "providerMapper", "Lcom/moneyfarm/data/mappers/provider/ProviderMapper;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/mappers/payment/TransferMapper;Lcom/moneyfarm/data/mappers/payment/NewTransferMapper;Lcom/moneyfarm/data/mappers/provider/ProviderMapper;)V", "getSippTransfers", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSippTransfer", "Lcom/moneyfarm/domain/entities/Success;", "transferEntity", "Lcom/moneyfarm/domain/entities/payment/NewTransferEntity;", "(Lcom/moneyfarm/domain/entities/payment/NewTransferEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSippTransfersInCurrentSession", "deleteSippTransferIn", "transferId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitSippTransfersIn", "getProviders", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "searchByName", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SippRepositoryImpl implements BaseRepository, SippRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final MfClientManagerDelegate mfClientManager;
    private final NewTransferMapper newTransferMapper;
    private final ProviderMapper providerMapper;
    private final TransferMapper transferMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public SippRepositoryImpl(MfClientManagerDelegate mfClientManager, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, TransferMapper transferMapper, NewTransferMapper newTransferMapper, ProviderMapper providerMapper) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(transferMapper, "transferMapper");
        Intrinsics.checkNotNullParameter(newTransferMapper, "newTransferMapper");
        Intrinsics.checkNotNullParameter(providerMapper, "providerMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.transferMapper = transferMapper;
        this.newTransferMapper = newTransferMapper;
        this.providerMapper = providerMapper;
    }

    @Override // com.moneyfarm.domain.repository.SippRepository
    public Object getSippTransfers(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new SippRepositoryImpl$getSippTransfers$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.SippRepository
    public Object addSippTransfer(NewTransferEntity newTransferEntity, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new SippRepositoryImpl$addSippTransfer$2(this, newTransferEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.SippRepository
    public Object getSippTransfersInCurrentSession(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new SippRepositoryImpl$getSippTransfersInCurrentSession$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.SippRepository
    public Object deleteSippTransferIn(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new SippRepositoryImpl$deleteSippTransferIn$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.SippRepository
    public Object submitSippTransfersIn(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new SippRepositoryImpl$submitSippTransfersIn$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.SippRepository
    public Object getProviders(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<ProviderEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new SippRepositoryImpl$getProviders$2(this, str, null), continuation, 1, null);
    }
}
