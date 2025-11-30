package com.moneyfarm.data.repositories;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionDecisionStatusMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionElectRequestMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionElectionOptionMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.CorporateActionStatusMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.DetailedInstrumentMapper;
import com.moneyfarm.data.mappers.portfolioInstrument.InstrumentTickSizeMapper;
import com.moneyfarm.data.publicApi.instruments.CorporateAction;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectRequestEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionSortFieldEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.rudderstack.android.sdk.core.MessageType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J*\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00170)2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0096@¢\u0006\u0002\u0010/J(\u00100\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00190)2\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u00102JX\u00103\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190)2\u0006\u0010+\u001a\u00020,2\u000e\u00104\u001a\n\u0018\u000105j\u0004\u0018\u0001`62\u000e\u00107\u001a\n\u0018\u000105j\u0004\u0018\u0001`62\u0006\u00108\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0096@¢\u0006\u0002\u00109J\\\u0010:\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100;0)2\u0006\u0010<\u001a\u00020,2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u0019H\u0096@¢\u0006\u0002\u0010EJ*\u0010F\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00100)2\u0006\u0010<\u001a\u00020,2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010GJ8\u0010H\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\u00190)2\u0006\u0010<\u001a\u00020,2\u0006\u0010+\u001a\u00020,2\u0006\u0010J\u001a\u00020,H\u0096@¢\u0006\u0002\u0010KJ2\u0010L\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020M0)2\u0006\u0010<\u001a\u00020,2\u0006\u0010+\u001a\u00020,2\u0006\u0010N\u001a\u00020OH\u0096@¢\u0006\u0002\u0010PJJ\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u0002HR0)\"\b\b\u0000\u0010R*\u00020S2\u0006\u0010T\u001a\u00020U2\u001c\u0010V\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HR0X\u0012\u0006\u0012\u0004\u0018\u00010S0WH\u0096A¢\u0006\u0002\u0010YJh\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u0002HR0)\"\b\b\u0000\u0010R*\u00020S2\u0006\u0010-\u001a\u00020.2\u0006\u0010T\u001a\u00020U2\u0006\u0010[\u001a\u00020,2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002HR0\u00162\u001c\u0010V\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HR0X\u0012\u0006\u0012\u0004\u0018\u00010S0WH\u0096A¢\u0006\u0002\u0010\\R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0016¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&¨\u0006]"}, d2 = {"Lcom/moneyfarm/data/repositories/InstrumentRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "detailedInstrumentMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/DetailedInstrumentMapper;", "instrumentTickSizeMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentTickSizeMapper;", "corporateActionStatusMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionStatusMapper;", "corporateActionMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionMapper;", "paginateMapper", "Lcom/moneyfarm/data/mappers/PaginateMapper;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "corporateActionElectionOptionMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionElectionOptionMapper;", "corporateActionElectRequestMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionElectRequestMapper;", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "cacheServiceHistory", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/portfolioInstrument/DetailedInstrumentMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentTickSizeMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionStatusMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionElectionOptionMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionElectRequestMapper;Lcom/moneyfarm/domain/cache/CacheService;Lcom/moneyfarm/domain/cache/CacheService;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;)V", "getMfClientManager", "()Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "getDetailedInstrumentMapper", "()Lcom/moneyfarm/data/mappers/portfolioInstrument/DetailedInstrumentMapper;", "getCacheService", "()Lcom/moneyfarm/domain/cache/CacheService;", "getCacheServiceHistory", "getInstrumentDetails", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "id", "", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/lang/String;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstrumentTickSize", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentTickSize;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSeriesOfHistoryMarketPrice", "from", "", "Lcom/moneyfarm/domain/entities/DateTime;", TypedValues.TransitionType.S_TO, "frequency", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateActions", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "instrumentId", MessageType.PAGE, "", "pageSize", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionSortFieldEntity;", "statuses", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/SortTypeEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateAction", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateElectionOptions", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity;", "portfolioId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "electCorporateAction", "", "request", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectRequestEntity;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cacheKey", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentRepositoryImpl implements BaseRepository, InstrumentRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final CacheService<DetailedInstrumentEntity> cacheService;
    private final CacheService<List<HistoryMarketPriceEntity>> cacheServiceHistory;
    private final CorporateActionElectRequestMapper corporateActionElectRequestMapper;
    private final CorporateActionElectionOptionMapper corporateActionElectionOptionMapper;
    private final CorporateActionMapper corporateActionMapper;
    private final CorporateActionStatusMapper corporateActionStatusMapper;
    private final DetailedInstrumentMapper detailedInstrumentMapper;
    private final InstrumentTickSizeMapper instrumentTickSizeMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final PaginateMapper<CorporateAction, CorporateActionEntity> paginateMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public InstrumentRepositoryImpl(MfClientManagerDelegate mfClientManager, DetailedInstrumentMapper detailedInstrumentMapper, InstrumentTickSizeMapper instrumentTickSizeMapper, CorporateActionStatusMapper corporateActionStatusMapper, CorporateActionMapper corporateActionMapper, PaginateMapper<CorporateAction, CorporateActionEntity> paginateMapper, CorporateActionElectionOptionMapper corporateActionElectionOptionMapper, CorporateActionElectRequestMapper corporateActionElectRequestMapper, CacheService<DetailedInstrumentEntity> cacheService, CacheService<List<HistoryMarketPriceEntity>> cacheServiceHistory, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(detailedInstrumentMapper, "detailedInstrumentMapper");
        Intrinsics.checkNotNullParameter(instrumentTickSizeMapper, "instrumentTickSizeMapper");
        Intrinsics.checkNotNullParameter(corporateActionStatusMapper, "corporateActionStatusMapper");
        Intrinsics.checkNotNullParameter(corporateActionMapper, "corporateActionMapper");
        Intrinsics.checkNotNullParameter(paginateMapper, "paginateMapper");
        Intrinsics.checkNotNullParameter(corporateActionElectionOptionMapper, "corporateActionElectionOptionMapper");
        Intrinsics.checkNotNullParameter(corporateActionElectRequestMapper, "corporateActionElectRequestMapper");
        Intrinsics.checkNotNullParameter(cacheService, "cacheService");
        Intrinsics.checkNotNullParameter(cacheServiceHistory, "cacheServiceHistory");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.detailedInstrumentMapper = detailedInstrumentMapper;
        this.instrumentTickSizeMapper = instrumentTickSizeMapper;
        this.corporateActionStatusMapper = corporateActionStatusMapper;
        this.corporateActionMapper = corporateActionMapper;
        this.paginateMapper = paginateMapper;
        this.corporateActionElectionOptionMapper = corporateActionElectionOptionMapper;
        this.corporateActionElectRequestMapper = corporateActionElectRequestMapper;
        this.cacheService = cacheService;
        this.cacheServiceHistory = cacheServiceHistory;
    }

    public final MfClientManagerDelegate getMfClientManager() {
        return this.mfClientManager;
    }

    public final DetailedInstrumentMapper getDetailedInstrumentMapper() {
        return this.detailedInstrumentMapper;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ InstrumentRepositoryImpl(MfClientManagerDelegate mfClientManagerDelegate, DetailedInstrumentMapper detailedInstrumentMapper, InstrumentTickSizeMapper instrumentTickSizeMapper, CorporateActionStatusMapper corporateActionStatusMapper, CorporateActionMapper corporateActionMapper, PaginateMapper paginateMapper, CorporateActionElectionOptionMapper corporateActionElectionOptionMapper, CorporateActionElectRequestMapper corporateActionElectRequestMapper, CacheService cacheService, CacheService cacheService2, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mfClientManagerDelegate, detailedInstrumentMapper, r5, r6, r7, (i & 32) != 0 ? new PaginateMapper(r7) : paginateMapper, (i & 64) != 0 ? new CorporateActionElectionOptionMapper() : corporateActionElectionOptionMapper, (i & 128) != 0 ? new CorporateActionElectRequestMapper() : corporateActionElectRequestMapper, cacheService, cacheService2, apiExceptionMapper, errorTracker);
        InstrumentTickSizeMapper instrumentTickSizeMapper2 = (i & 4) != 0 ? new InstrumentTickSizeMapper() : instrumentTickSizeMapper;
        CorporateActionStatusMapper corporateActionStatusMapper2 = (i & 8) != 0 ? new CorporateActionStatusMapper() : corporateActionStatusMapper;
        CorporateActionMapper corporateActionMapper2 = (i & 16) != 0 ? new CorporateActionMapper(corporateActionStatusMapper2, new CorporateActionDecisionStatusMapper()) : corporateActionMapper;
    }

    public final CacheService<DetailedInstrumentEntity> getCacheService() {
        return this.cacheService;
    }

    public final CacheService<List<HistoryMarketPriceEntity>> getCacheServiceHistory() {
        return this.cacheServiceHistory;
    }

    @Override // com.moneyfarm.domain.repository.InstrumentRepository
    public Object getInstrumentDetails(String str, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, DetailedInstrumentEntity>> continuation) {
        return BaseRepository.handleCachedApiCall$default(this, cachePolicy, null, str, this.cacheService, new InstrumentRepositoryImpl$getInstrumentDetails$2(this, str, null), continuation, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getInstrumentTickSize(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<InstrumentTickSize>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new InstrumentRepositoryImpl$getInstrumentTickSize$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentRepository
    public Object getSeriesOfHistoryMarketPrice(String str, Long l, Long l2, String str2, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, ? extends List<HistoryMarketPriceEntity>>> continuation) {
        return BaseRepository.handleCachedApiCall$default(this, cachePolicy, null, str + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + l + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + l2 + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + str2, this.cacheServiceHistory, new InstrumentRepositoryImpl$getSeriesOfHistoryMarketPrice$2(this, str, l, l2, str2, null), continuation, 2, null);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentRepository
    public Object getCorporateActions(String str, Integer num, Integer num2, SortTypeEntity<CorporateActionSortFieldEntity> sortTypeEntity, List<? extends CorporateActionEntity.Status> list, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<CorporateActionEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new InstrumentRepositoryImpl$getCorporateActions$2(this, str, num, num2, sortTypeEntity, list, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentRepository
    public Object getCorporateAction(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, CorporateActionEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new InstrumentRepositoryImpl$getCorporateAction$2(this, str, str2, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentRepository
    public Object calculateElectionOptions(String str, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, ? extends List<CorporateActionElectionOptionEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new InstrumentRepositoryImpl$calculateElectionOptions$2(this, str, str2, str3, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.InstrumentRepository
    public Object electCorporateAction(String str, String str2, CorporateActionElectRequestEntity corporateActionElectRequestEntity, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new InstrumentRepositoryImpl$electCorporateAction$2(this, str, str2, corporateActionElectRequestEntity, null), continuation, 1, null);
    }
}
