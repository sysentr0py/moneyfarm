package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.account.AccountMapper;
import com.moneyfarm.data.mappers.account.AccountSeriesMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.AccountRepository;
import com.moneyfarm.domain.repository.BaseRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountRepositoryImpl.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00170\u0010H\u0096@¢\u0006\u0002\u0010\u0018J\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00170\u0010H\u0096@¢\u0006\u0002\u0010\u0018J$\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00170\u0010*\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00170\u0010H\u0002JJ\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H\u001c0\u0010\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d0!H\u0096A¢\u0006\u0002\u0010#Jh\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H\u001c0\u0010\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00142\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u001c0)2\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d0!H\u0096A¢\u0006\u0002\u0010*R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/repositories/AccountRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/AccountRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "accountMapper", "Lcom/moneyfarm/data/mappers/account/AccountMapper;", "seriesMapper", "Lcom/moneyfarm/data/mappers/account/AccountSeriesMapper;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/mappers/account/AccountMapper;Lcom/moneyfarm/data/mappers/account/AccountSeriesMapper;)V", "getAccount", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "accountId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHistoricalMarketValueSeries", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHistoricalNetContributionSeries", "handle404", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AccountRepositoryImpl implements BaseRepository, AccountRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final AccountMapper accountMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final AccountSeriesMapper seriesMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public AccountRepositoryImpl(MfClientManagerDelegate mfClientManager, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, AccountMapper accountMapper, AccountSeriesMapper seriesMapper) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(accountMapper, "accountMapper");
        Intrinsics.checkNotNullParameter(seriesMapper, "seriesMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.accountMapper = accountMapper;
        this.seriesMapper = seriesMapper;
    }

    @Override // com.moneyfarm.domain.repository.AccountRepository
    public Object getAccount(String str, Continuation<? super Either<? extends MfErrorEntity, AccountEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new AccountRepositoryImpl$getAccount$2(this, str, null), continuation, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.AccountRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getHistoricalMarketValueSeries(Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        AccountRepositoryImpl$getHistoricalMarketValueSeries$1 accountRepositoryImpl$getHistoricalMarketValueSeries$1;
        int i;
        AccountRepositoryImpl accountRepositoryImpl;
        if (continuation instanceof AccountRepositoryImpl$getHistoricalMarketValueSeries$1) {
            accountRepositoryImpl$getHistoricalMarketValueSeries$1 = (AccountRepositoryImpl$getHistoricalMarketValueSeries$1) continuation;
            if ((accountRepositoryImpl$getHistoricalMarketValueSeries$1.label & Integer.MIN_VALUE) != 0) {
                accountRepositoryImpl$getHistoricalMarketValueSeries$1.label -= Integer.MIN_VALUE;
                AccountRepositoryImpl$getHistoricalMarketValueSeries$1 accountRepositoryImpl$getHistoricalMarketValueSeries$12 = accountRepositoryImpl$getHistoricalMarketValueSeries$1;
                Object obj = accountRepositoryImpl$getHistoricalMarketValueSeries$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = accountRepositoryImpl$getHistoricalMarketValueSeries$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AccountRepositoryImpl$getHistoricalMarketValueSeries$2 accountRepositoryImpl$getHistoricalMarketValueSeries$2 = new AccountRepositoryImpl$getHistoricalMarketValueSeries$2(this, null);
                    accountRepositoryImpl$getHistoricalMarketValueSeries$12.L$0 = this;
                    accountRepositoryImpl$getHistoricalMarketValueSeries$12.label = 1;
                    obj = BaseRepository.handleApiCall$default(this, null, accountRepositoryImpl$getHistoricalMarketValueSeries$2, accountRepositoryImpl$getHistoricalMarketValueSeries$12, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    accountRepositoryImpl = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    accountRepositoryImpl = (AccountRepositoryImpl) accountRepositoryImpl$getHistoricalMarketValueSeries$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return accountRepositoryImpl.handle404((Either) obj);
            }
        }
        accountRepositoryImpl$getHistoricalMarketValueSeries$1 = new AccountRepositoryImpl$getHistoricalMarketValueSeries$1(this, continuation);
        AccountRepositoryImpl$getHistoricalMarketValueSeries$1 accountRepositoryImpl$getHistoricalMarketValueSeries$122 = accountRepositoryImpl$getHistoricalMarketValueSeries$1;
        Object obj2 = accountRepositoryImpl$getHistoricalMarketValueSeries$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = accountRepositoryImpl$getHistoricalMarketValueSeries$122.label;
        if (i != 0) {
        }
        return accountRepositoryImpl.handle404((Either) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.AccountRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getHistoricalNetContributionSeries(Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        AccountRepositoryImpl$getHistoricalNetContributionSeries$1 accountRepositoryImpl$getHistoricalNetContributionSeries$1;
        int i;
        AccountRepositoryImpl accountRepositoryImpl;
        if (continuation instanceof AccountRepositoryImpl$getHistoricalNetContributionSeries$1) {
            accountRepositoryImpl$getHistoricalNetContributionSeries$1 = (AccountRepositoryImpl$getHistoricalNetContributionSeries$1) continuation;
            if ((accountRepositoryImpl$getHistoricalNetContributionSeries$1.label & Integer.MIN_VALUE) != 0) {
                accountRepositoryImpl$getHistoricalNetContributionSeries$1.label -= Integer.MIN_VALUE;
                AccountRepositoryImpl$getHistoricalNetContributionSeries$1 accountRepositoryImpl$getHistoricalNetContributionSeries$12 = accountRepositoryImpl$getHistoricalNetContributionSeries$1;
                Object obj = accountRepositoryImpl$getHistoricalNetContributionSeries$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = accountRepositoryImpl$getHistoricalNetContributionSeries$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AccountRepositoryImpl$getHistoricalNetContributionSeries$2 accountRepositoryImpl$getHistoricalNetContributionSeries$2 = new AccountRepositoryImpl$getHistoricalNetContributionSeries$2(this, null);
                    accountRepositoryImpl$getHistoricalNetContributionSeries$12.L$0 = this;
                    accountRepositoryImpl$getHistoricalNetContributionSeries$12.label = 1;
                    obj = BaseRepository.handleApiCall$default(this, null, accountRepositoryImpl$getHistoricalNetContributionSeries$2, accountRepositoryImpl$getHistoricalNetContributionSeries$12, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    accountRepositoryImpl = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    accountRepositoryImpl = (AccountRepositoryImpl) accountRepositoryImpl$getHistoricalNetContributionSeries$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return accountRepositoryImpl.handle404((Either) obj);
            }
        }
        accountRepositoryImpl$getHistoricalNetContributionSeries$1 = new AccountRepositoryImpl$getHistoricalNetContributionSeries$1(this, continuation);
        AccountRepositoryImpl$getHistoricalNetContributionSeries$1 accountRepositoryImpl$getHistoricalNetContributionSeries$122 = accountRepositoryImpl$getHistoricalNetContributionSeries$1;
        Object obj2 = accountRepositoryImpl$getHistoricalNetContributionSeries$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = accountRepositoryImpl$getHistoricalNetContributionSeries$122.label;
        if (i != 0) {
        }
        return accountRepositoryImpl.handle404((Either) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Either<MfErrorEntity, SeriesEntity> handle404(Either<? extends MfErrorEntity, SeriesEntity> either) {
        return either.leftOrNull() instanceof MfErrorEntity.NotFound ? new Either.Right(new SeriesEntity("", "", CollectionsKt.emptyList())) : either;
    }
}
