package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.mappers.pension.PensionConversationMapper;
import com.moneyfarm.data.mappers.pension.PensionConversationMessageMapper;
import com.moneyfarm.data.publicApi.pension.PensionConversation;
import com.moneyfarm.data.publicApi.pension.PensionConversationMessage;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.pension.NewPensionConversationMessageEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationMessageEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionInboxRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00190\u0017H\u0096@¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ(\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ*\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010#JJ\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u0002H%0\u0017\"\b\b\u0000\u0010%*\u00020&2\u0006\u0010'\u001a\u00020(2\u001c\u0010)\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010&0*H\u0096A¢\u0006\u0002\u0010,Jh\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u0002H%0\u0017\"\b\b\u0000\u0010%*\u00020&2\u0006\u0010.\u001a\u00020/2\u0006\u0010'\u001a\u00020(2\u0006\u00100\u001a\u00020\u001d2\f\u00101\u001a\b\u0012\u0004\u0012\u0002H%022\u001c\u0010)\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0+\u0012\u0006\u0012\u0004\u0018\u00010&0*H\u0096A¢\u0006\u0002\u00103R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/moneyfarm/data/repositories/PensionInboxRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/PensionInboxRepository;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "pensionConversationMapper", "Lcom/moneyfarm/data/mappers/pension/PensionConversationMapper;", "pensionConversationMessageMapper", "Lcom/moneyfarm/data/mappers/pension/PensionConversationMessageMapper;", "paginateConversionMapper", "Lcom/moneyfarm/data/mappers/PaginateMapper;", "Lcom/moneyfarm/data/publicApi/pension/PensionConversation;", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "paginateConversationMessageMapper", "Lcom/moneyfarm/data/publicApi/pension/PensionConversationMessage;", "Lcom/moneyfarm/domain/entities/pension/PensionConversationMessageEntity;", "<init>", "(Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/pension/PensionConversationMapper;Lcom/moneyfarm/data/mappers/pension/PensionConversationMessageMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;Lcom/moneyfarm/data/mappers/PaginateMapper;)V", "getFindCheckAndTransferConversations", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFindCheckAndTransferConversationMarkAsRead", "conversationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferConversationMessages", "postFindCheckAndTransferConversationMessage", "newPensionConversationMessage", "Lcom/moneyfarm/domain/entities/pension/NewPensionConversationMessageEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/pension/NewPensionConversationMessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PensionInboxRepositoryImpl implements BaseRepository, PensionInboxRepository {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PORTFOLIO_NAME = "name";
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final MfClientManagerDelegate mfClientManager;
    private final PaginateMapper<PensionConversationMessage, PensionConversationMessageEntity> paginateConversationMessageMapper;
    private final PaginateMapper<PensionConversation, PensionConversationEntity> paginateConversionMapper;
    private final PensionConversationMapper pensionConversationMapper;
    private final PensionConversationMessageMapper pensionConversationMessageMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public PensionInboxRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManager, PensionConversationMapper pensionConversationMapper, PensionConversationMessageMapper pensionConversationMessageMapper, PaginateMapper<PensionConversation, PensionConversationEntity> paginateConversionMapper, PaginateMapper<PensionConversationMessage, PensionConversationMessageEntity> paginateConversationMessageMapper) {
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(pensionConversationMapper, "pensionConversationMapper");
        Intrinsics.checkNotNullParameter(pensionConversationMessageMapper, "pensionConversationMessageMapper");
        Intrinsics.checkNotNullParameter(paginateConversionMapper, "paginateConversionMapper");
        Intrinsics.checkNotNullParameter(paginateConversationMessageMapper, "paginateConversationMessageMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.pensionConversationMapper = pensionConversationMapper;
        this.pensionConversationMessageMapper = pensionConversationMessageMapper;
        this.paginateConversionMapper = paginateConversionMapper;
        this.paginateConversationMessageMapper = paginateConversationMessageMapper;
    }

    public /* synthetic */ PensionInboxRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManagerDelegate, PensionConversationMapper pensionConversationMapper, PensionConversationMessageMapper pensionConversationMessageMapper, PaginateMapper paginateMapper, PaginateMapper paginateMapper2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiExceptionMapper, errorTracker, mfClientManagerDelegate, (i & 8) != 0 ? new PensionConversationMapper() : pensionConversationMapper, (i & 16) != 0 ? new PensionConversationMessageMapper() : pensionConversationMessageMapper, (i & 32) != 0 ? new PaginateMapper(new PensionConversationMapper()) : paginateMapper, (i & 64) != 0 ? new PaginateMapper(new PensionConversationMessageMapper()) : paginateMapper2);
    }

    /* compiled from: PensionInboxRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/repositories/PensionInboxRepositoryImpl$Companion;", "", "<init>", "()V", "PORTFOLIO_NAME", "", "getPORTFOLIO_NAME$annotations", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

    @Override // com.moneyfarm.domain.repository.PensionInboxRepository
    public Object getFindCheckAndTransferConversations(Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PensionConversationEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionInboxRepositoryImpl$getFindCheckAndTransferConversations$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PensionInboxRepository
    public Object postFindCheckAndTransferConversationMarkAsRead(String str, Continuation<? super Either<? extends MfErrorEntity, PensionConversationEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMarkAsRead$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PensionInboxRepository
    public Object getFindCheckAndTransferConversationMessages(String str, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PensionConversationMessageEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionInboxRepositoryImpl$getFindCheckAndTransferConversationMessages$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.PensionInboxRepository
    public Object postFindCheckAndTransferConversationMessage(String str, NewPensionConversationMessageEntity newPensionConversationMessageEntity, Continuation<? super Either<? extends MfErrorEntity, PensionConversationMessageEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMessage$2(this, str, newPensionConversationMessageEntity, null), continuation, 1, null);
    }
}
