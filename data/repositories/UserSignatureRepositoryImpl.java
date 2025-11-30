package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.user.UserSignatureMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import io.sentry.protocol.App;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserSignatureRepositoryImpl.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0096@¢\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0014\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0015J(\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0096@¢\u0006\u0002\u0010\u001aJJ\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u001c0\u000e\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d0!H\u0096A¢\u0006\u0002\u0010#Jh\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u001c0\u000e\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00192\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u001c0)2\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d0!H\u0096A¢\u0006\u0002\u0010*R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/repositories/UserSignatureRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/UserSignatureRepository;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "userSignatureMapper", "Lcom/moneyfarm/data/mappers/user/UserSignatureMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/user/UserSignatureMapper;)V", "getUserSignature", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postUserSignature", "", "request", "(Lcom/moneyfarm/domain/entities/user/UserSignatureEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postUserSignatureAddPermissions", App.JsonKeys.APP_PERMISSIONS, "", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UserSignatureRepositoryImpl implements BaseRepository, UserSignatureRepository {
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final MfClientManagerDelegate mfClientManager;
    private final UserSignatureMapper userSignatureMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public UserSignatureRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManager, UserSignatureMapper userSignatureMapper) {
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(userSignatureMapper, "userSignatureMapper");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.userSignatureMapper = userSignatureMapper;
    }

    public /* synthetic */ UserSignatureRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, MfClientManagerDelegate mfClientManagerDelegate, UserSignatureMapper userSignatureMapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiExceptionMapper, errorTracker, mfClientManagerDelegate, (i & 8) != 0 ? new UserSignatureMapper() : userSignatureMapper);
    }

    @Override // com.moneyfarm.domain.repository.UserSignatureRepository
    public Object getUserSignature(Continuation<? super Either<? extends MfErrorEntity, UserSignatureEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new UserSignatureRepositoryImpl$getUserSignature$2(this, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.UserSignatureRepository
    public Object postUserSignature(UserSignatureEntity userSignatureEntity, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new UserSignatureRepositoryImpl$postUserSignature$2(this, userSignatureEntity, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.UserSignatureRepository
    public Object postUserSignatureAddPermissions(List<String> list, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new UserSignatureRepositoryImpl$postUserSignatureAddPermissions$2(this, list, null), continuation, 1, null);
    }
}
