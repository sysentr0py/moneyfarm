package com.moneyfarm.data.repositories;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardFlow;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.user.ConsultantMapper;
import com.moneyfarm.data.mappers.user.DocumentTypeMapper;
import com.moneyfarm.data.mappers.user.DocumentsMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentRequestTypeMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentStatusMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentTypeMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentsResponseMapper;
import com.moneyfarm.data.mappers.user.TermsAndConditionsMapper;
import com.moneyfarm.data.mappers.user.UserMapper;
import com.moneyfarm.data.mappers.user.UserRequiredActionMapper;
import com.moneyfarm.data.mappers.wizard.PersonalDetailsStatusMapper;
import com.moneyfarm.data.publicApi.CustomerSegment;
import com.moneyfarm.data.publicApi.TermsAndConditionsStatus;
import com.moneyfarm.data.publicApi.user.Contacts;
import com.moneyfarm.data.publicApi.user.CustomerPackage;
import com.moneyfarm.data.publicApi.user.FinancialSummary;
import com.moneyfarm.data.publicApi.user.InvestorProfile;
import com.moneyfarm.data.publicApi.user.LoginDetails;
import com.moneyfarm.data.publicApi.user.PersonalDetails;
import com.moneyfarm.data.publicApi.user.RequiredAction;
import com.moneyfarm.data.publicApi.user.RequiredActionResponse;
import com.moneyfarm.data.publicApi.user.User;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.entities.user.DocumentEntity;
import com.moneyfarm.domain.entities.user.DocumentEntityType;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import com.moneyfarm.domain.entities.user.PersonalDetailsStatusEntity;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.TermsAndConditionsStatusEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.performance.PerformanceTraceKey;
import com.moneyfarm.performance.wrapper.PerformanceTracer;
import com.moneyfarm.performance.wrapper.Trace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: UserRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001^B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020,0+H\u0096@¢\u0006\u0002\u0010-J\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020/0+H\u0096@¢\u0006\u0002\u0010-J \u00100\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u000202010+H\u0096@¢\u0006\u0002\u0010-J\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u0002040+2\u0006\u00105\u001a\u00020/H\u0096@¢\u0006\u0002\u00106J\u000e\u00107\u001a\u000208H\u0096@¢\u0006\u0002\u0010-J0\u00109\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020:010+2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010<H\u0096@¢\u0006\u0002\u0010>JJ\u0010?\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020@010+2\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020B\u0018\u0001012\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020D\u0018\u0001012\b\u0010E\u001a\u0004\u0018\u00010FH\u0096@¢\u0006\u0002\u0010GJ\u001a\u0010H\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020I0+H\u0096@¢\u0006\u0002\u0010-J\u001a\u0010J\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020K0+H\u0096@¢\u0006\u0002\u0010-J\u001a\u0010L\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020M0+H\u0096@¢\u0006\u0002\u0010-JJ\u0010N\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u0002HO0+\"\b\b\u0000\u0010O*\u00020P2\u0006\u0010Q\u001a\u00020R2\u001c\u0010S\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HO0U\u0012\u0006\u0012\u0004\u0018\u00010P0TH\u0096A¢\u0006\u0002\u0010VJh\u0010W\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u0002HO0+\"\b\b\u0000\u0010O*\u00020P2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Q\u001a\u00020R2\u0006\u0010Z\u001a\u00020/2\f\u0010[\u001a\b\u0012\u0004\u0012\u0002HO0\\2\u001c\u0010S\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HO0U\u0012\u0006\u0012\u0004\u0018\u00010P0TH\u0096A¢\u0006\u0002\u0010]R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&*\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006_"}, d2 = {"Lcom/moneyfarm/data/repositories/UserRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/UserRepository;", "mfClientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "userMapper", "Lcom/moneyfarm/data/mappers/user/UserMapper;", "userRequiredActionMapper", "Lcom/moneyfarm/data/mappers/user/UserRequiredActionMapper;", "documentsMapper", "Lcom/moneyfarm/data/mappers/user/DocumentsMapper;", "documentTypeMapper", "Lcom/moneyfarm/data/mappers/user/DocumentTypeMapper;", "identificationDocumentsResponseMapper", "Lcom/moneyfarm/data/mappers/user/IdentificationDocumentsResponseMapper;", "identificationDocumentStatusMapper", "Lcom/moneyfarm/data/mappers/user/IdentificationDocumentStatusMapper;", "identificationDocumentTypeMapper", "Lcom/moneyfarm/data/mappers/user/IdentificationDocumentTypeMapper;", "identificationDocumentRequestTypeMapper", "Lcom/moneyfarm/data/mappers/user/IdentificationDocumentRequestTypeMapper;", "performanceTracer", "Lcom/moneyfarm/performance/wrapper/PerformanceTracer;", "personalDetailsStatusMapper", "Lcom/moneyfarm/data/mappers/wizard/PersonalDetailsStatusMapper;", "termsAndConditionsMapper", "Lcom/moneyfarm/data/mappers/user/TermsAndConditionsMapper;", "consultantMapper", "Lcom/moneyfarm/data/mappers/user/ConsultantMapper;", "networkDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/moneyfarm/data/http/MfClientManagerDelegate;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/mappers/user/UserMapper;Lcom/moneyfarm/data/mappers/user/UserRequiredActionMapper;Lcom/moneyfarm/data/mappers/user/DocumentsMapper;Lcom/moneyfarm/data/mappers/user/DocumentTypeMapper;Lcom/moneyfarm/data/mappers/user/IdentificationDocumentsResponseMapper;Lcom/moneyfarm/data/mappers/user/IdentificationDocumentStatusMapper;Lcom/moneyfarm/data/mappers/user/IdentificationDocumentTypeMapper;Lcom/moneyfarm/data/mappers/user/IdentificationDocumentRequestTypeMapper;Lcom/moneyfarm/performance/wrapper/PerformanceTracer;Lcom/moneyfarm/data/mappers/wizard/PersonalDetailsStatusMapper;Lcom/moneyfarm/data/mappers/user/TermsAndConditionsMapper;Lcom/moneyfarm/data/mappers/user/ConsultantMapper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "handle404", "Larrow/core/Either$Left;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "getHandle404", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)Larrow/core/Either$Left;", "getUser", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserJWT", "", "getRequiredActions", "", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity;", "setPhoneNumber", "Lcom/moneyfarm/domain/entities/Success;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isUserLoggedIn", "", "getDocuments", "Lcom/moneyfarm/domain/entities/user/DocumentEntity;", "types", "", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserIdentificationDocuments", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;", "status", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;", "documentTypes", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;", "requestType", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$RequestType;", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$RequestType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPersonalDetailsUpdateStatus", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity;", "getUserTermsAndConditionsStatus", "Lcom/moneyfarm/domain/entities/user/TermsAndConditionsStatusEntity;", "getUserConsultant", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UserRepositoryImpl implements BaseRepository, UserRepository {
    private static final String PIP_MIGRATION_WIZARD_FLOW = "pipDDMigrationFuture";
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final ConsultantMapper consultantMapper;
    private final DocumentTypeMapper documentTypeMapper;
    private final DocumentsMapper documentsMapper;
    private final IdentificationDocumentRequestTypeMapper identificationDocumentRequestTypeMapper;
    private final IdentificationDocumentStatusMapper identificationDocumentStatusMapper;
    private final IdentificationDocumentTypeMapper identificationDocumentTypeMapper;
    private final IdentificationDocumentsResponseMapper identificationDocumentsResponseMapper;
    private final MfClientManagerDelegate mfClientManager;
    private final CoroutineDispatcher networkDispatcher;
    private final PerformanceTracer performanceTracer;
    private final PersonalDetailsStatusMapper personalDetailsStatusMapper;
    private final TermsAndConditionsMapper termsAndConditionsMapper;
    private final UserMapper userMapper;
    private final UserRequiredActionMapper userRequiredActionMapper;

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public UserRepositoryImpl(MfClientManagerDelegate mfClientManager, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, UserMapper userMapper, UserRequiredActionMapper userRequiredActionMapper, DocumentsMapper documentsMapper, DocumentTypeMapper documentTypeMapper, IdentificationDocumentsResponseMapper identificationDocumentsResponseMapper, IdentificationDocumentStatusMapper identificationDocumentStatusMapper, IdentificationDocumentTypeMapper identificationDocumentTypeMapper, IdentificationDocumentRequestTypeMapper identificationDocumentRequestTypeMapper, PerformanceTracer performanceTracer, PersonalDetailsStatusMapper personalDetailsStatusMapper, TermsAndConditionsMapper termsAndConditionsMapper, ConsultantMapper consultantMapper, CoroutineDispatcher networkDispatcher) {
        Intrinsics.checkNotNullParameter(mfClientManager, "mfClientManager");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(userMapper, "userMapper");
        Intrinsics.checkNotNullParameter(userRequiredActionMapper, "userRequiredActionMapper");
        Intrinsics.checkNotNullParameter(documentsMapper, "documentsMapper");
        Intrinsics.checkNotNullParameter(documentTypeMapper, "documentTypeMapper");
        Intrinsics.checkNotNullParameter(identificationDocumentsResponseMapper, "identificationDocumentsResponseMapper");
        Intrinsics.checkNotNullParameter(identificationDocumentStatusMapper, "identificationDocumentStatusMapper");
        Intrinsics.checkNotNullParameter(identificationDocumentTypeMapper, "identificationDocumentTypeMapper");
        Intrinsics.checkNotNullParameter(identificationDocumentRequestTypeMapper, "identificationDocumentRequestTypeMapper");
        Intrinsics.checkNotNullParameter(performanceTracer, "performanceTracer");
        Intrinsics.checkNotNullParameter(personalDetailsStatusMapper, "personalDetailsStatusMapper");
        Intrinsics.checkNotNullParameter(termsAndConditionsMapper, "termsAndConditionsMapper");
        Intrinsics.checkNotNullParameter(consultantMapper, "consultantMapper");
        Intrinsics.checkNotNullParameter(networkDispatcher, "networkDispatcher");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.mfClientManager = mfClientManager;
        this.userMapper = userMapper;
        this.userRequiredActionMapper = userRequiredActionMapper;
        this.documentsMapper = documentsMapper;
        this.documentTypeMapper = documentTypeMapper;
        this.identificationDocumentsResponseMapper = identificationDocumentsResponseMapper;
        this.identificationDocumentStatusMapper = identificationDocumentStatusMapper;
        this.identificationDocumentTypeMapper = identificationDocumentTypeMapper;
        this.identificationDocumentRequestTypeMapper = identificationDocumentRequestTypeMapper;
        this.performanceTracer = performanceTracer;
        this.personalDetailsStatusMapper = personalDetailsStatusMapper;
        this.termsAndConditionsMapper = termsAndConditionsMapper;
        this.consultantMapper = consultantMapper;
        this.networkDispatcher = networkDispatcher;
    }

    private final Either.Left<MfErrorEntity> getHandle404(MfErrorEntity mfErrorEntity) {
        if (mfErrorEntity instanceof MfErrorEntity.NotFound) {
            return null;
        }
        return new Either.Left<>(mfErrorEntity);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0027. Please report as an issue. */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0466: MOVE (r2 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:244:0x0466 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x04f3: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:246:0x04f3 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0818 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0b88 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x07b4 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x07bd A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0761 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0ba6 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0b49 A[Catch: Exception -> 0x008c, TryCatch #1 {Exception -> 0x008c, blocks: (B:14:0x007e, B:16:0x0b3f, B:18:0x0b49, B:19:0x0b50), top: B:13:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0b4f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0b33  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0987 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0b64 A[Catch: Exception -> 0x0465, TRY_ENTER, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x08fe A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0908 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x087f A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0888 A[Catch: Exception -> 0x0465, TryCatch #7 {Exception -> 0x0465, blocks: (B:29:0x0acf, B:36:0x0a65, B:43:0x09f6, B:50:0x097f, B:52:0x0987, B:56:0x0b64, B:58:0x0b68, B:60:0x0b76, B:61:0x0b7b, B:65:0x08f6, B:67:0x08fe, B:68:0x091c, B:72:0x0908, B:74:0x090c, B:78:0x0b7c, B:79:0x0b81, B:83:0x0877, B:85:0x087f, B:86:0x089c, B:90:0x0888, B:92:0x088c, B:96:0x0b82, B:97:0x0b87, B:101:0x0810, B:103:0x0818, B:107:0x0b88, B:109:0x0b8c, B:111:0x0b9a, B:112:0x0b9f, B:117:0x07ac, B:119:0x07b4, B:120:0x07d1, B:124:0x07bd, B:126:0x07c1, B:130:0x0ba0, B:131:0x0ba5, B:136:0x03c6, B:137:0x075b, B:139:0x0761, B:143:0x0ba6, B:145:0x0baa, B:147:0x0bb8, B:148:0x0bbd, B:150:0x03f7, B:151:0x072d, B:157:0x06d9, B:162:0x0456, B:165:0x069f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getUser(Continuation<? super Either<? extends MfErrorEntity, UserEntity>> continuation) {
        UserRepositoryImpl$getUser$1 userRepositoryImpl$getUser$1;
        ?? r4;
        Trace trace;
        Trace trace2;
        Trace trace3;
        Trace newTrace;
        CompletableJob completableJob;
        CoroutineScope coroutineScope;
        CompletableJob completableJob2;
        Object user$callAsync;
        CoroutineScope coroutineScope2;
        Deferred deferred;
        CompletableJob completableJob3;
        CoroutineScope coroutineScope3;
        Object user$callAsync2;
        Deferred deferred2;
        Deferred deferred3;
        CompletableJob completableJob4;
        CoroutineScope coroutineScope4;
        Deferred deferred4;
        Object user$callAsync3;
        Deferred deferred5;
        Deferred deferred6;
        CompletableJob completableJob5;
        CoroutineScope coroutineScope5;
        Deferred deferred7;
        Deferred deferred8;
        Object user$callAsync4;
        Deferred deferred9;
        Deferred deferred10;
        CompletableJob completableJob6;
        CoroutineScope coroutineScope6;
        Deferred deferred11;
        Deferred deferred12;
        Deferred deferred13;
        Object user$callAsync5;
        Deferred deferred14;
        Deferred deferred15;
        CoroutineScope coroutineScope7;
        Deferred deferred16;
        Deferred deferred17;
        Deferred deferred18;
        Deferred deferred19;
        Object user$callAsync6;
        CompletableJob completableJob7;
        Deferred deferred20;
        Trace trace4;
        Deferred deferred21;
        CompletableJob completableJob8;
        Deferred deferred22;
        CoroutineScope coroutineScope8;
        Deferred deferred23;
        Deferred deferred24;
        char c;
        int i;
        Object user$callAsync7;
        Deferred deferred25;
        Deferred deferred26;
        Deferred[] deferredArr;
        Deferred deferred27;
        CoroutineScope coroutineScope9;
        Deferred deferred28;
        Deferred deferred29;
        Deferred deferred30;
        Deferred deferred31;
        Deferred deferred32;
        Deferred deferred33;
        CompletableJob completableJob9;
        Deferred deferred34;
        Either either;
        User user;
        CompletableJob completableJob10;
        Deferred deferred35;
        Deferred deferred36;
        Deferred deferred37;
        Deferred deferred38;
        CoroutineScope coroutineScope10;
        Deferred deferred39;
        Deferred deferred40;
        Deferred deferred41;
        Deferred deferred42;
        Either either2;
        CoroutineScope coroutineScope11;
        PersonalDetails personalDetails;
        Object await;
        PersonalDetails personalDetails2;
        Either either3;
        LoginDetails loginDetails;
        Deferred deferred43;
        Deferred deferred44;
        User user2;
        CompletableJob completableJob11;
        CoroutineScope coroutineScope12;
        Deferred deferred45;
        Deferred deferred46;
        Deferred deferred47;
        Deferred deferred48;
        PersonalDetails personalDetails3;
        Deferred deferred49;
        Deferred deferred50;
        Either either4;
        Contacts contacts;
        Object await2;
        Contacts contacts2;
        CompletableJob completableJob12;
        Deferred deferred51;
        Deferred deferred52;
        Deferred deferred53;
        Deferred deferred54;
        Deferred deferred55;
        Deferred deferred56;
        Deferred deferred57;
        User user3;
        PersonalDetails personalDetails4;
        LoginDetails loginDetails2;
        Either either5;
        InvestorProfile investorProfile;
        InvestorProfile investorProfile2;
        CompletableJob completableJob13;
        Deferred deferred58;
        Deferred deferred59;
        Deferred deferred60;
        User user4;
        PersonalDetails personalDetails5;
        Contacts contacts3;
        Deferred deferred61;
        Deferred deferred62;
        Deferred deferred63;
        Deferred deferred64;
        Deferred deferred65;
        LoginDetails loginDetails3;
        Either either6;
        FinancialSummary financialSummary;
        CompletableJob completableJob14;
        Deferred deferred66;
        Deferred deferred67;
        Deferred deferred68;
        Deferred deferred69;
        Deferred deferred70;
        User user5;
        PersonalDetails personalDetails6;
        LoginDetails loginDetails4;
        Contacts contacts4;
        InvestorProfile investorProfile3;
        Object userLegacyId;
        Deferred deferred71;
        CompletableJob completableJob15;
        CustomerPackage customerPackage;
        Deferred deferred72;
        Deferred deferred73;
        Deferred deferred74;
        Object userPlatform;
        String str;
        User user6;
        Deferred deferred75;
        Deferred deferred76;
        Deferred deferred77;
        Deferred deferred78;
        CustomerPackage customerPackage2;
        PersonalDetails personalDetails7;
        UserMapper.FromWrapper.JwtParams jwtParams;
        FinancialSummary financialSummary2;
        LoginDetails loginDetails5;
        InvestorProfile investorProfile4;
        Contacts contacts5;
        User user7;
        try {
            try {
                try {
                    if (continuation instanceof UserRepositoryImpl$getUser$1) {
                        userRepositoryImpl$getUser$1 = (UserRepositoryImpl$getUser$1) continuation;
                        if ((userRepositoryImpl$getUser$1.label & Integer.MIN_VALUE) != 0) {
                            userRepositoryImpl$getUser$1.label -= Integer.MIN_VALUE;
                            Object obj = userRepositoryImpl$getUser$1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            r4 = userRepositoryImpl$getUser$1.label;
                            switch (r4) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    newTrace = this.performanceTracer.newTrace(PerformanceTraceKey.DataDashboardLoading.INSTANCE);
                                    newTrace.start();
                                    CompletableJob SupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
                                    CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.networkDispatcher.plus(SupervisorJob$default));
                                    UserRepositoryImpl$getUser$userDeferred$1 userRepositoryImpl$getUser$userDeferred$1 = new UserRepositoryImpl$getUser$userDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(SupervisorJob$default);
                                    userRepositoryImpl$getUser$1.L$2 = CoroutineScope;
                                    userRepositoryImpl$getUser$1.label = 1;
                                    Object user$callAsync8 = getUser$callAsync(this, CoroutineScope, userRepositoryImpl$getUser$userDeferred$1, userRepositoryImpl$getUser$1);
                                    if (user$callAsync8 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    completableJob = SupervisorJob$default;
                                    coroutineScope = CoroutineScope;
                                    obj = user$callAsync8;
                                    completableJob2 = completableJob;
                                    Deferred deferred79 = (Deferred) obj;
                                    UserRepositoryImpl$getUser$personalDetailsDeferred$1 userRepositoryImpl$getUser$personalDetailsDeferred$1 = new UserRepositoryImpl$getUser$personalDetailsDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob2);
                                    userRepositoryImpl$getUser$1.L$2 = coroutineScope;
                                    userRepositoryImpl$getUser$1.L$3 = deferred79;
                                    userRepositoryImpl$getUser$1.label = 2;
                                    user$callAsync = getUser$callAsync(this, coroutineScope, userRepositoryImpl$getUser$personalDetailsDeferred$1, userRepositoryImpl$getUser$1);
                                    if (user$callAsync != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    coroutineScope2 = coroutineScope;
                                    deferred = deferred79;
                                    obj = user$callAsync;
                                    completableJob3 = completableJob2;
                                    coroutineScope3 = coroutineScope2;
                                    Deferred deferred80 = (Deferred) obj;
                                    UserRepositoryImpl$getUser$loginDetailsDeferred$1 userRepositoryImpl$getUser$loginDetailsDeferred$1 = new UserRepositoryImpl$getUser$loginDetailsDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob3);
                                    userRepositoryImpl$getUser$1.L$2 = coroutineScope3;
                                    userRepositoryImpl$getUser$1.L$3 = deferred;
                                    userRepositoryImpl$getUser$1.L$4 = deferred80;
                                    userRepositoryImpl$getUser$1.label = 3;
                                    user$callAsync2 = getUser$callAsync(this, coroutineScope3, userRepositoryImpl$getUser$loginDetailsDeferred$1, userRepositoryImpl$getUser$1);
                                    if (user$callAsync2 != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    deferred2 = deferred;
                                    deferred3 = deferred80;
                                    obj = user$callAsync2;
                                    completableJob4 = completableJob3;
                                    coroutineScope4 = coroutineScope3;
                                    deferred4 = deferred2;
                                    Deferred deferred81 = (Deferred) obj;
                                    UserRepositoryImpl$getUser$contactsDeferred$1 userRepositoryImpl$getUser$contactsDeferred$1 = new UserRepositoryImpl$getUser$contactsDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob4);
                                    userRepositoryImpl$getUser$1.L$2 = coroutineScope4;
                                    userRepositoryImpl$getUser$1.L$3 = deferred4;
                                    userRepositoryImpl$getUser$1.L$4 = deferred3;
                                    userRepositoryImpl$getUser$1.L$5 = deferred81;
                                    userRepositoryImpl$getUser$1.label = 4;
                                    user$callAsync3 = getUser$callAsync(this, coroutineScope4, userRepositoryImpl$getUser$contactsDeferred$1, userRepositoryImpl$getUser$1);
                                    if (user$callAsync3 != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    deferred5 = deferred3;
                                    deferred6 = deferred81;
                                    obj = user$callAsync3;
                                    completableJob5 = completableJob4;
                                    coroutineScope5 = coroutineScope4;
                                    deferred7 = deferred4;
                                    deferred8 = deferred5;
                                    Deferred deferred82 = (Deferred) obj;
                                    UserRepositoryImpl$getUser$investorProfileDeferred$1 userRepositoryImpl$getUser$investorProfileDeferred$1 = new UserRepositoryImpl$getUser$investorProfileDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob5);
                                    userRepositoryImpl$getUser$1.L$2 = coroutineScope5;
                                    userRepositoryImpl$getUser$1.L$3 = deferred7;
                                    userRepositoryImpl$getUser$1.L$4 = deferred8;
                                    userRepositoryImpl$getUser$1.L$5 = deferred6;
                                    userRepositoryImpl$getUser$1.L$6 = deferred82;
                                    userRepositoryImpl$getUser$1.label = 5;
                                    user$callAsync4 = getUser$callAsync(this, coroutineScope5, userRepositoryImpl$getUser$investorProfileDeferred$1, userRepositoryImpl$getUser$1);
                                    if (user$callAsync4 != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    deferred9 = deferred6;
                                    deferred10 = deferred82;
                                    obj = user$callAsync4;
                                    completableJob6 = completableJob5;
                                    coroutineScope6 = coroutineScope5;
                                    deferred11 = deferred7;
                                    deferred12 = deferred8;
                                    deferred13 = deferred9;
                                    Deferred deferred83 = (Deferred) obj;
                                    UserRepositoryImpl$getUser$financialSummaryDeferred$1 userRepositoryImpl$getUser$financialSummaryDeferred$1 = new UserRepositoryImpl$getUser$financialSummaryDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob6);
                                    userRepositoryImpl$getUser$1.L$2 = coroutineScope6;
                                    userRepositoryImpl$getUser$1.L$3 = deferred11;
                                    userRepositoryImpl$getUser$1.L$4 = deferred12;
                                    userRepositoryImpl$getUser$1.L$5 = deferred13;
                                    userRepositoryImpl$getUser$1.L$6 = deferred10;
                                    userRepositoryImpl$getUser$1.L$7 = deferred83;
                                    userRepositoryImpl$getUser$1.label = 6;
                                    user$callAsync5 = getUser$callAsync(this, coroutineScope6, userRepositoryImpl$getUser$financialSummaryDeferred$1, userRepositoryImpl$getUser$1);
                                    if (user$callAsync5 != coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    deferred14 = deferred10;
                                    deferred15 = deferred83;
                                    obj = user$callAsync5;
                                    CompletableJob completableJob16 = completableJob6;
                                    coroutineScope7 = coroutineScope6;
                                    deferred16 = deferred11;
                                    deferred17 = deferred12;
                                    deferred18 = deferred13;
                                    deferred19 = deferred14;
                                    Deferred deferred84 = (Deferred) obj;
                                    UserRepositoryImpl$getUser$customerSegmentDeferred$1 userRepositoryImpl$getUser$customerSegmentDeferred$1 = new UserRepositoryImpl$getUser$customerSegmentDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob16);
                                    userRepositoryImpl$getUser$1.L$2 = coroutineScope7;
                                    userRepositoryImpl$getUser$1.L$3 = deferred16;
                                    userRepositoryImpl$getUser$1.L$4 = deferred17;
                                    userRepositoryImpl$getUser$1.L$5 = deferred18;
                                    userRepositoryImpl$getUser$1.L$6 = deferred19;
                                    userRepositoryImpl$getUser$1.L$7 = deferred15;
                                    userRepositoryImpl$getUser$1.L$8 = deferred84;
                                    userRepositoryImpl$getUser$1.label = 7;
                                    user$callAsync6 = getUser$callAsync(this, coroutineScope7, userRepositoryImpl$getUser$customerSegmentDeferred$1, userRepositoryImpl$getUser$1);
                                    if (user$callAsync6 != coroutine_suspended) {
                                        completableJob7 = completableJob16;
                                        deferred20 = deferred84;
                                        obj = user$callAsync6;
                                        trace4 = newTrace;
                                        Deferred deferred85 = deferred15;
                                        deferred21 = deferred17;
                                        completableJob8 = completableJob7;
                                        CoroutineScope coroutineScope13 = coroutineScope7;
                                        deferred22 = deferred18;
                                        coroutineScope8 = coroutineScope13;
                                        deferred23 = deferred19;
                                        deferred24 = deferred16;
                                        Deferred deferred86 = (Deferred) obj;
                                        c = 2;
                                        UserRepositoryImpl$getUser$customerPackageDeferred$1 userRepositoryImpl$getUser$customerPackageDeferred$1 = new UserRepositoryImpl$getUser$customerPackageDeferred$1(this, null);
                                        userRepositoryImpl$getUser$1.L$0 = trace4;
                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob8);
                                        userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope8);
                                        userRepositoryImpl$getUser$1.L$3 = deferred24;
                                        userRepositoryImpl$getUser$1.L$4 = deferred21;
                                        userRepositoryImpl$getUser$1.L$5 = deferred22;
                                        userRepositoryImpl$getUser$1.L$6 = deferred23;
                                        userRepositoryImpl$getUser$1.L$7 = deferred85;
                                        userRepositoryImpl$getUser$1.L$8 = deferred20;
                                        userRepositoryImpl$getUser$1.L$9 = deferred86;
                                        i = 8;
                                        userRepositoryImpl$getUser$1.label = 8;
                                        user$callAsync7 = getUser$callAsync(this, coroutineScope8, userRepositoryImpl$getUser$customerPackageDeferred$1, userRepositoryImpl$getUser$1);
                                        if (user$callAsync7 == coroutine_suspended) {
                                            deferred25 = deferred86;
                                            obj = user$callAsync7;
                                            deferred26 = deferred85;
                                            Deferred deferred87 = (Deferred) obj;
                                            deferredArr = new Deferred[i];
                                            deferredArr[0] = deferred24;
                                            deferredArr[1] = deferred21;
                                            deferredArr[c] = deferred22;
                                            deferredArr[3] = deferred23;
                                            deferredArr[4] = deferred26;
                                            deferredArr[5] = deferred20;
                                            deferredArr[6] = deferred25;
                                            deferredArr[7] = deferred87;
                                            userRepositoryImpl$getUser$1.L$0 = trace4;
                                            userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob8);
                                            userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope8);
                                            userRepositoryImpl$getUser$1.L$3 = deferred24;
                                            userRepositoryImpl$getUser$1.L$4 = deferred21;
                                            userRepositoryImpl$getUser$1.L$5 = deferred22;
                                            userRepositoryImpl$getUser$1.L$6 = deferred23;
                                            userRepositoryImpl$getUser$1.L$7 = deferred26;
                                            userRepositoryImpl$getUser$1.L$8 = deferred20;
                                            userRepositoryImpl$getUser$1.L$9 = deferred25;
                                            userRepositoryImpl$getUser$1.L$10 = deferred87;
                                            userRepositoryImpl$getUser$1.label = 9;
                                            if (AwaitKt.awaitAll(deferredArr, userRepositoryImpl$getUser$1) == coroutine_suspended) {
                                                deferred27 = deferred21;
                                                coroutineScope9 = coroutineScope8;
                                                deferred28 = deferred26;
                                                deferred29 = deferred22;
                                                deferred30 = deferred25;
                                                deferred31 = deferred24;
                                                deferred32 = deferred20;
                                                deferred33 = deferred87;
                                                completableJob9 = completableJob8;
                                                deferred34 = deferred23;
                                                userRepositoryImpl$getUser$1.L$0 = trace4;
                                                userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob9);
                                                userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope9);
                                                userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred31);
                                                userRepositoryImpl$getUser$1.L$4 = deferred27;
                                                userRepositoryImpl$getUser$1.L$5 = deferred29;
                                                userRepositoryImpl$getUser$1.L$6 = deferred34;
                                                userRepositoryImpl$getUser$1.L$7 = deferred28;
                                                userRepositoryImpl$getUser$1.L$8 = deferred32;
                                                userRepositoryImpl$getUser$1.L$9 = deferred30;
                                                userRepositoryImpl$getUser$1.L$10 = deferred33;
                                                userRepositoryImpl$getUser$1.label = 10;
                                                obj = deferred31.await(userRepositoryImpl$getUser$1);
                                                if (obj == coroutine_suspended) {
                                                }
                                                either = (Either) obj;
                                                if (!(either instanceof Either.Right)) {
                                                    if (either instanceof Either.Left) {
                                                        return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                                                    }
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                User user8 = (User) ((Either.Right) either).getValue();
                                                userRepositoryImpl$getUser$1.L$0 = trace4;
                                                userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob9);
                                                userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope9);
                                                userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred31);
                                                userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred27);
                                                userRepositoryImpl$getUser$1.L$5 = deferred29;
                                                userRepositoryImpl$getUser$1.L$6 = deferred34;
                                                userRepositoryImpl$getUser$1.L$7 = deferred28;
                                                userRepositoryImpl$getUser$1.L$8 = deferred32;
                                                userRepositoryImpl$getUser$1.L$9 = deferred30;
                                                userRepositoryImpl$getUser$1.L$10 = deferred33;
                                                userRepositoryImpl$getUser$1.L$11 = user8;
                                                userRepositoryImpl$getUser$1.label = 11;
                                                Object await3 = deferred27.await(userRepositoryImpl$getUser$1);
                                                if (await3 != coroutine_suspended) {
                                                    Deferred deferred88 = deferred33;
                                                    user = user8;
                                                    obj = await3;
                                                    completableJob10 = completableJob9;
                                                    deferred35 = deferred31;
                                                    deferred36 = deferred29;
                                                    deferred37 = deferred28;
                                                    deferred38 = deferred30;
                                                    coroutineScope10 = coroutineScope9;
                                                    deferred39 = deferred27;
                                                    deferred40 = deferred34;
                                                    deferred41 = deferred32;
                                                    deferred42 = deferred88;
                                                    either2 = (Either) obj;
                                                    coroutineScope11 = coroutineScope10;
                                                    if (!(either2 instanceof Either.Right)) {
                                                        personalDetails = (PersonalDetails) ((Either.Right) either2).getValue();
                                                    } else {
                                                        if (!(either2 instanceof Either.Left)) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        Either.Left<MfErrorEntity> handle404 = getHandle404((MfErrorEntity) ((Either.Left) either2).getValue());
                                                        if (handle404 != null) {
                                                            return handle404;
                                                        }
                                                        personalDetails = null;
                                                    }
                                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob10);
                                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope11);
                                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred35);
                                                    userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred39);
                                                    userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                                                    userRepositoryImpl$getUser$1.L$6 = deferred40;
                                                    userRepositoryImpl$getUser$1.L$7 = deferred37;
                                                    userRepositoryImpl$getUser$1.L$8 = deferred41;
                                                    userRepositoryImpl$getUser$1.L$9 = deferred38;
                                                    userRepositoryImpl$getUser$1.L$10 = deferred42;
                                                    userRepositoryImpl$getUser$1.L$11 = user;
                                                    userRepositoryImpl$getUser$1.L$12 = personalDetails;
                                                    userRepositoryImpl$getUser$1.label = 12;
                                                    await = deferred36.await(userRepositoryImpl$getUser$1);
                                                    if (await == coroutine_suspended) {
                                                        personalDetails2 = personalDetails;
                                                        obj = await;
                                                        either3 = (Either) obj;
                                                        Deferred deferred89 = deferred36;
                                                        if (either3 instanceof Either.Right) {
                                                            if (either3 instanceof Either.Left) {
                                                                return new Either.Left((MfErrorEntity) ((Either.Left) either3).getValue());
                                                            }
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        LoginDetails loginDetails6 = (LoginDetails) ((Either.Right) either3).getValue();
                                                        userRepositoryImpl$getUser$1.L$0 = trace4;
                                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob10);
                                                        userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope11);
                                                        userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred35);
                                                        userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred39);
                                                        userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred89);
                                                        userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred40);
                                                        userRepositoryImpl$getUser$1.L$7 = deferred37;
                                                        userRepositoryImpl$getUser$1.L$8 = deferred41;
                                                        userRepositoryImpl$getUser$1.L$9 = deferred38;
                                                        userRepositoryImpl$getUser$1.L$10 = deferred42;
                                                        userRepositoryImpl$getUser$1.L$11 = user;
                                                        userRepositoryImpl$getUser$1.L$12 = personalDetails2;
                                                        userRepositoryImpl$getUser$1.L$13 = loginDetails6;
                                                        userRepositoryImpl$getUser$1.label = 13;
                                                        Object await4 = deferred40.await(userRepositoryImpl$getUser$1);
                                                        if (await4 != coroutine_suspended) {
                                                            PersonalDetails personalDetails8 = personalDetails2;
                                                            loginDetails = loginDetails6;
                                                            obj = await4;
                                                            deferred43 = deferred37;
                                                            deferred44 = deferred38;
                                                            user2 = user;
                                                            completableJob11 = completableJob10;
                                                            coroutineScope12 = coroutineScope11;
                                                            deferred45 = deferred39;
                                                            deferred46 = deferred40;
                                                            deferred47 = deferred41;
                                                            deferred48 = deferred42;
                                                            personalDetails3 = personalDetails8;
                                                            deferred49 = deferred35;
                                                            deferred50 = deferred89;
                                                            either4 = (Either) obj;
                                                            CompletableJob completableJob17 = completableJob11;
                                                            if (!(either4 instanceof Either.Right)) {
                                                                contacts = (Contacts) ((Either.Right) either4).getValue();
                                                            } else {
                                                                if (!(either4 instanceof Either.Left)) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                Either.Left<MfErrorEntity> handle4042 = getHandle404((MfErrorEntity) ((Either.Left) either4).getValue());
                                                                if (handle4042 != null) {
                                                                    return handle4042;
                                                                }
                                                                contacts = null;
                                                            }
                                                            userRepositoryImpl$getUser$1.L$0 = trace4;
                                                            userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob17);
                                                            userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                                            userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred49);
                                                            userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred45);
                                                            userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred50);
                                                            userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred46);
                                                            userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred43);
                                                            userRepositoryImpl$getUser$1.L$8 = deferred47;
                                                            userRepositoryImpl$getUser$1.L$9 = deferred44;
                                                            userRepositoryImpl$getUser$1.L$10 = deferred48;
                                                            userRepositoryImpl$getUser$1.L$11 = user2;
                                                            userRepositoryImpl$getUser$1.L$12 = personalDetails3;
                                                            userRepositoryImpl$getUser$1.L$13 = loginDetails;
                                                            userRepositoryImpl$getUser$1.L$14 = contacts;
                                                            userRepositoryImpl$getUser$1.label = 14;
                                                            await2 = deferred43.await(userRepositoryImpl$getUser$1);
                                                            if (await2 == coroutine_suspended) {
                                                                LoginDetails loginDetails7 = loginDetails;
                                                                contacts2 = contacts;
                                                                obj = await2;
                                                                completableJob12 = completableJob17;
                                                                deferred51 = deferred49;
                                                                deferred52 = deferred45;
                                                                deferred53 = deferred50;
                                                                deferred54 = deferred46;
                                                                deferred55 = deferred43;
                                                                deferred56 = deferred47;
                                                                deferred57 = deferred44;
                                                                user3 = user2;
                                                                personalDetails4 = personalDetails3;
                                                                loginDetails2 = loginDetails7;
                                                                either5 = (Either) obj;
                                                                CompletableJob completableJob18 = completableJob12;
                                                                if (!(either5 instanceof Either.Right)) {
                                                                    investorProfile = (InvestorProfile) ((Either.Right) either5).getValue();
                                                                } else {
                                                                    if (!(either5 instanceof Either.Left)) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    Either.Left<MfErrorEntity> handle4043 = getHandle404((MfErrorEntity) ((Either.Left) either5).getValue());
                                                                    if (handle4043 != null) {
                                                                        return handle4043;
                                                                    }
                                                                    investorProfile = null;
                                                                }
                                                                userRepositoryImpl$getUser$1.L$0 = trace4;
                                                                userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob18);
                                                                userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                                                userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred51);
                                                                userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred52);
                                                                userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred53);
                                                                userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred54);
                                                                userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred55);
                                                                userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred56);
                                                                userRepositoryImpl$getUser$1.L$9 = deferred57;
                                                                userRepositoryImpl$getUser$1.L$10 = deferred48;
                                                                userRepositoryImpl$getUser$1.L$11 = user3;
                                                                userRepositoryImpl$getUser$1.L$12 = personalDetails4;
                                                                userRepositoryImpl$getUser$1.L$13 = loginDetails2;
                                                                userRepositoryImpl$getUser$1.L$14 = contacts2;
                                                                userRepositoryImpl$getUser$1.L$15 = investorProfile;
                                                                userRepositoryImpl$getUser$1.label = 15;
                                                                obj = deferred56.await(userRepositoryImpl$getUser$1);
                                                                if (obj == coroutine_suspended) {
                                                                    LoginDetails loginDetails8 = loginDetails2;
                                                                    investorProfile2 = investorProfile;
                                                                    completableJob13 = completableJob18;
                                                                    deferred58 = deferred53;
                                                                    deferred59 = deferred55;
                                                                    deferred60 = deferred57;
                                                                    user4 = user3;
                                                                    personalDetails5 = personalDetails4;
                                                                    contacts3 = contacts2;
                                                                    deferred61 = deferred52;
                                                                    deferred62 = deferred51;
                                                                    deferred63 = deferred54;
                                                                    deferred64 = deferred56;
                                                                    deferred65 = deferred48;
                                                                    loginDetails3 = loginDetails8;
                                                                    either6 = (Either) obj;
                                                                    CompletableJob completableJob19 = completableJob13;
                                                                    if (either6 instanceof Either.Right) {
                                                                        if (either6 instanceof Either.Left) {
                                                                            return new Either.Left((MfErrorEntity) ((Either.Left) either6).getValue());
                                                                        }
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    FinancialSummary financialSummary3 = (FinancialSummary) ((Either.Right) either6).getValue();
                                                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob19);
                                                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred62);
                                                                    userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred61);
                                                                    userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred58);
                                                                    userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred63);
                                                                    userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred59);
                                                                    userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred64);
                                                                    userRepositoryImpl$getUser$1.L$9 = deferred60;
                                                                    userRepositoryImpl$getUser$1.L$10 = SpillingKt.nullOutSpilledVariable(deferred65);
                                                                    userRepositoryImpl$getUser$1.L$11 = user4;
                                                                    userRepositoryImpl$getUser$1.L$12 = personalDetails5;
                                                                    userRepositoryImpl$getUser$1.L$13 = loginDetails3;
                                                                    userRepositoryImpl$getUser$1.L$14 = contacts3;
                                                                    userRepositoryImpl$getUser$1.L$15 = investorProfile2;
                                                                    userRepositoryImpl$getUser$1.L$16 = financialSummary3;
                                                                    userRepositoryImpl$getUser$1.label = 16;
                                                                    Object await5 = deferred65.await(userRepositoryImpl$getUser$1);
                                                                    if (await5 != coroutine_suspended) {
                                                                        InvestorProfile investorProfile5 = investorProfile2;
                                                                        financialSummary = financialSummary3;
                                                                        obj = await5;
                                                                        completableJob14 = completableJob19;
                                                                        deferred66 = deferred58;
                                                                        deferred67 = deferred63;
                                                                        deferred68 = deferred59;
                                                                        deferred69 = deferred64;
                                                                        deferred70 = deferred60;
                                                                        user5 = user4;
                                                                        personalDetails6 = personalDetails5;
                                                                        loginDetails4 = loginDetails3;
                                                                        contacts4 = contacts3;
                                                                        investorProfile3 = investorProfile5;
                                                                        CustomerPackage customerPackage3 = (CustomerPackage) ((Either) obj).getOrNull();
                                                                        CompletableJob completableJob20 = completableJob14;
                                                                        MfClientManagerDelegate mfClientManagerDelegate = this.mfClientManager;
                                                                        userRepositoryImpl$getUser$1.L$0 = trace4;
                                                                        Deferred deferred90 = deferred61;
                                                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob20);
                                                                        userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                                                        userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred62);
                                                                        userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred90);
                                                                        userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred66);
                                                                        userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred67);
                                                                        userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred68);
                                                                        userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred69);
                                                                        userRepositoryImpl$getUser$1.L$9 = deferred70;
                                                                        userRepositoryImpl$getUser$1.L$10 = SpillingKt.nullOutSpilledVariable(deferred65);
                                                                        userRepositoryImpl$getUser$1.L$11 = user5;
                                                                        userRepositoryImpl$getUser$1.L$12 = personalDetails6;
                                                                        userRepositoryImpl$getUser$1.L$13 = loginDetails4;
                                                                        userRepositoryImpl$getUser$1.L$14 = contacts4;
                                                                        userRepositoryImpl$getUser$1.L$15 = investorProfile3;
                                                                        userRepositoryImpl$getUser$1.L$16 = financialSummary;
                                                                        userRepositoryImpl$getUser$1.L$17 = customerPackage3;
                                                                        userRepositoryImpl$getUser$1.label = 17;
                                                                        userLegacyId = mfClientManagerDelegate.getUserLegacyId(userRepositoryImpl$getUser$1);
                                                                        if (userLegacyId == coroutine_suspended) {
                                                                            deferred71 = deferred69;
                                                                            completableJob15 = completableJob20;
                                                                            customerPackage = customerPackage3;
                                                                            obj = userLegacyId;
                                                                            deferred72 = deferred70;
                                                                            deferred73 = deferred68;
                                                                            deferred74 = deferred90;
                                                                            String str2 = (String) obj;
                                                                            Deferred deferred91 = deferred65;
                                                                            MfClientManagerDelegate mfClientManagerDelegate2 = this.mfClientManager;
                                                                            userRepositoryImpl$getUser$1.L$0 = trace4;
                                                                            Deferred deferred92 = deferred73;
                                                                            userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob15);
                                                                            userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                                                            userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred62);
                                                                            userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred74);
                                                                            userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred66);
                                                                            userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred67);
                                                                            userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred92);
                                                                            userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred71);
                                                                            userRepositoryImpl$getUser$1.L$9 = deferred72;
                                                                            userRepositoryImpl$getUser$1.L$10 = SpillingKt.nullOutSpilledVariable(deferred91);
                                                                            userRepositoryImpl$getUser$1.L$11 = user5;
                                                                            userRepositoryImpl$getUser$1.L$12 = personalDetails6;
                                                                            userRepositoryImpl$getUser$1.L$13 = loginDetails4;
                                                                            userRepositoryImpl$getUser$1.L$14 = contacts4;
                                                                            userRepositoryImpl$getUser$1.L$15 = investorProfile3;
                                                                            userRepositoryImpl$getUser$1.L$16 = financialSummary;
                                                                            userRepositoryImpl$getUser$1.L$17 = customerPackage;
                                                                            userRepositoryImpl$getUser$1.L$18 = str2;
                                                                            userRepositoryImpl$getUser$1.label = 18;
                                                                            userPlatform = mfClientManagerDelegate2.getUserPlatform(userRepositoryImpl$getUser$1);
                                                                            if (userPlatform == coroutine_suspended) {
                                                                                Deferred deferred93 = deferred72;
                                                                                str = str2;
                                                                                obj = userPlatform;
                                                                                user6 = user5;
                                                                                deferred75 = deferred91;
                                                                                deferred76 = deferred71;
                                                                                deferred77 = deferred93;
                                                                                deferred78 = deferred92;
                                                                                Deferred deferred94 = deferred75;
                                                                                UserMapper.FromWrapper.JwtParams jwtParams2 = new UserMapper.FromWrapper.JwtParams(str, (String) obj);
                                                                                userRepositoryImpl$getUser$1.L$0 = trace4;
                                                                                userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob15);
                                                                                userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                                                                userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred62);
                                                                                userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred74);
                                                                                userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred66);
                                                                                userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred67);
                                                                                userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred78);
                                                                                userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred76);
                                                                                userRepositoryImpl$getUser$1.L$9 = SpillingKt.nullOutSpilledVariable(deferred77);
                                                                                userRepositoryImpl$getUser$1.L$10 = SpillingKt.nullOutSpilledVariable(deferred94);
                                                                                userRepositoryImpl$getUser$1.L$11 = user6;
                                                                                userRepositoryImpl$getUser$1.L$12 = personalDetails6;
                                                                                userRepositoryImpl$getUser$1.L$13 = loginDetails4;
                                                                                userRepositoryImpl$getUser$1.L$14 = contacts4;
                                                                                userRepositoryImpl$getUser$1.L$15 = investorProfile3;
                                                                                userRepositoryImpl$getUser$1.L$16 = financialSummary;
                                                                                userRepositoryImpl$getUser$1.L$17 = customerPackage;
                                                                                userRepositoryImpl$getUser$1.L$18 = jwtParams2;
                                                                                userRepositoryImpl$getUser$1.label = 19;
                                                                                obj = deferred77.await(userRepositoryImpl$getUser$1);
                                                                                if (obj != coroutine_suspended) {
                                                                                    customerPackage2 = customerPackage;
                                                                                    personalDetails7 = personalDetails6;
                                                                                    jwtParams = jwtParams2;
                                                                                    LoginDetails loginDetails9 = loginDetails4;
                                                                                    financialSummary2 = financialSummary;
                                                                                    loginDetails5 = loginDetails9;
                                                                                    Contacts contacts6 = contacts4;
                                                                                    investorProfile4 = investorProfile3;
                                                                                    contacts5 = contacts6;
                                                                                    user7 = user6;
                                                                                    trace2 = trace4;
                                                                                    CustomerSegment customerSegment = (CustomerSegment) ((Either) obj).getOrNull();
                                                                                    UserEntity mapFrom = this.userMapper.mapFrom(new UserMapper.FromWrapper(user7, personalDetails7, loginDetails5, contacts5, investorProfile4, financialSummary2, jwtParams, customerSegment == null ? customerSegment.getSegment() : null, customerPackage2));
                                                                                    trace2.stop();
                                                                                    return new Either.Right(mapFrom);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return coroutine_suspended;
                                case 1:
                                    CoroutineScope coroutineScope14 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob21 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace5 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        completableJob = completableJob21;
                                        coroutineScope = coroutineScope14;
                                        newTrace = trace5;
                                        completableJob2 = completableJob;
                                        Deferred deferred792 = (Deferred) obj;
                                        UserRepositoryImpl$getUser$personalDetailsDeferred$1 userRepositoryImpl$getUser$personalDetailsDeferred$12 = new UserRepositoryImpl$getUser$personalDetailsDeferred$1(this, null);
                                        userRepositoryImpl$getUser$1.L$0 = newTrace;
                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob2);
                                        userRepositoryImpl$getUser$1.L$2 = coroutineScope;
                                        userRepositoryImpl$getUser$1.L$3 = deferred792;
                                        userRepositoryImpl$getUser$1.label = 2;
                                        user$callAsync = getUser$callAsync(this, coroutineScope, userRepositoryImpl$getUser$personalDetailsDeferred$12, userRepositoryImpl$getUser$1);
                                        if (user$callAsync != coroutine_suspended) {
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        trace2 = trace5;
                                        trace2.stop();
                                        return new Either.Left(new MfErrorEntity.Canceled(e));
                                    }
                                    break;
                                case 2:
                                    Deferred deferred95 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope15 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob2 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace6 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        coroutineScope2 = coroutineScope15;
                                        deferred = deferred95;
                                        newTrace = trace6;
                                        completableJob3 = completableJob2;
                                        coroutineScope3 = coroutineScope2;
                                        Deferred deferred802 = (Deferred) obj;
                                        UserRepositoryImpl$getUser$loginDetailsDeferred$1 userRepositoryImpl$getUser$loginDetailsDeferred$12 = new UserRepositoryImpl$getUser$loginDetailsDeferred$1(this, null);
                                        userRepositoryImpl$getUser$1.L$0 = newTrace;
                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob3);
                                        userRepositoryImpl$getUser$1.L$2 = coroutineScope3;
                                        userRepositoryImpl$getUser$1.L$3 = deferred;
                                        userRepositoryImpl$getUser$1.L$4 = deferred802;
                                        userRepositoryImpl$getUser$1.label = 3;
                                        user$callAsync2 = getUser$callAsync(this, coroutineScope3, userRepositoryImpl$getUser$loginDetailsDeferred$12, userRepositoryImpl$getUser$1);
                                        if (user$callAsync2 != coroutine_suspended) {
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        trace2 = trace6;
                                        trace2.stop();
                                        return new Either.Left(new MfErrorEntity.Canceled(e));
                                    }
                                    break;
                                case 3:
                                    Deferred deferred96 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    Deferred deferred97 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope3 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob3 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace7 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        deferred2 = deferred97;
                                        deferred3 = deferred96;
                                        newTrace = trace7;
                                        completableJob4 = completableJob3;
                                        coroutineScope4 = coroutineScope3;
                                        deferred4 = deferred2;
                                        Deferred deferred812 = (Deferred) obj;
                                        UserRepositoryImpl$getUser$contactsDeferred$1 userRepositoryImpl$getUser$contactsDeferred$12 = new UserRepositoryImpl$getUser$contactsDeferred$1(this, null);
                                        userRepositoryImpl$getUser$1.L$0 = newTrace;
                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob4);
                                        userRepositoryImpl$getUser$1.L$2 = coroutineScope4;
                                        userRepositoryImpl$getUser$1.L$3 = deferred4;
                                        userRepositoryImpl$getUser$1.L$4 = deferred3;
                                        userRepositoryImpl$getUser$1.L$5 = deferred812;
                                        userRepositoryImpl$getUser$1.label = 4;
                                        user$callAsync3 = getUser$callAsync(this, coroutineScope4, userRepositoryImpl$getUser$contactsDeferred$12, userRepositoryImpl$getUser$1);
                                        if (user$callAsync3 != coroutine_suspended) {
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        trace2 = trace7;
                                        trace2.stop();
                                        return new Either.Left(new MfErrorEntity.Canceled(e));
                                    }
                                    break;
                                case 4:
                                    Deferred deferred98 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    Deferred deferred99 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred4 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope4 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob4 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace8 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    deferred5 = deferred99;
                                    deferred6 = deferred98;
                                    newTrace = trace8;
                                    completableJob5 = completableJob4;
                                    coroutineScope5 = coroutineScope4;
                                    deferred7 = deferred4;
                                    deferred8 = deferred5;
                                    Deferred deferred822 = (Deferred) obj;
                                    UserRepositoryImpl$getUser$investorProfileDeferred$1 userRepositoryImpl$getUser$investorProfileDeferred$12 = new UserRepositoryImpl$getUser$investorProfileDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = newTrace;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob5);
                                    userRepositoryImpl$getUser$1.L$2 = coroutineScope5;
                                    userRepositoryImpl$getUser$1.L$3 = deferred7;
                                    userRepositoryImpl$getUser$1.L$4 = deferred8;
                                    userRepositoryImpl$getUser$1.L$5 = deferred6;
                                    userRepositoryImpl$getUser$1.L$6 = deferred822;
                                    userRepositoryImpl$getUser$1.label = 5;
                                    user$callAsync4 = getUser$callAsync(this, coroutineScope5, userRepositoryImpl$getUser$investorProfileDeferred$12, userRepositoryImpl$getUser$1);
                                    if (user$callAsync4 != coroutine_suspended) {
                                    }
                                    break;
                                case 5:
                                    Deferred deferred100 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred101 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred8 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred7 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope5 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob5 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace9 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        deferred9 = deferred101;
                                        deferred10 = deferred100;
                                        newTrace = trace9;
                                        completableJob6 = completableJob5;
                                        coroutineScope6 = coroutineScope5;
                                        deferred11 = deferred7;
                                        deferred12 = deferred8;
                                        deferred13 = deferred9;
                                        Deferred deferred832 = (Deferred) obj;
                                        UserRepositoryImpl$getUser$financialSummaryDeferred$1 userRepositoryImpl$getUser$financialSummaryDeferred$12 = new UserRepositoryImpl$getUser$financialSummaryDeferred$1(this, null);
                                        userRepositoryImpl$getUser$1.L$0 = newTrace;
                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob6);
                                        userRepositoryImpl$getUser$1.L$2 = coroutineScope6;
                                        userRepositoryImpl$getUser$1.L$3 = deferred11;
                                        userRepositoryImpl$getUser$1.L$4 = deferred12;
                                        userRepositoryImpl$getUser$1.L$5 = deferred13;
                                        userRepositoryImpl$getUser$1.L$6 = deferred10;
                                        userRepositoryImpl$getUser$1.L$7 = deferred832;
                                        userRepositoryImpl$getUser$1.label = 6;
                                        user$callAsync5 = getUser$callAsync(this, coroutineScope6, userRepositoryImpl$getUser$financialSummaryDeferred$12, userRepositoryImpl$getUser$1);
                                        if (user$callAsync5 != coroutine_suspended) {
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        trace2 = trace9;
                                        trace2.stop();
                                        return new Either.Left(new MfErrorEntity.Canceled(e));
                                    }
                                    break;
                                case 6:
                                    Deferred deferred102 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred103 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    deferred13 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred12 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred11 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope6 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob6 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace10 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        deferred14 = deferred103;
                                        deferred15 = deferred102;
                                        newTrace = trace10;
                                        CompletableJob completableJob162 = completableJob6;
                                        coroutineScope7 = coroutineScope6;
                                        deferred16 = deferred11;
                                        deferred17 = deferred12;
                                        deferred18 = deferred13;
                                        deferred19 = deferred14;
                                        Deferred deferred842 = (Deferred) obj;
                                        UserRepositoryImpl$getUser$customerSegmentDeferred$1 userRepositoryImpl$getUser$customerSegmentDeferred$12 = new UserRepositoryImpl$getUser$customerSegmentDeferred$1(this, null);
                                        userRepositoryImpl$getUser$1.L$0 = newTrace;
                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob162);
                                        userRepositoryImpl$getUser$1.L$2 = coroutineScope7;
                                        userRepositoryImpl$getUser$1.L$3 = deferred16;
                                        userRepositoryImpl$getUser$1.L$4 = deferred17;
                                        userRepositoryImpl$getUser$1.L$5 = deferred18;
                                        userRepositoryImpl$getUser$1.L$6 = deferred19;
                                        userRepositoryImpl$getUser$1.L$7 = deferred15;
                                        userRepositoryImpl$getUser$1.L$8 = deferred842;
                                        userRepositoryImpl$getUser$1.label = 7;
                                        user$callAsync6 = getUser$callAsync(this, coroutineScope7, userRepositoryImpl$getUser$customerSegmentDeferred$12, userRepositoryImpl$getUser$1);
                                        if (user$callAsync6 != coroutine_suspended) {
                                        }
                                        return coroutine_suspended;
                                    } catch (Exception e5) {
                                        e = e5;
                                        trace2 = trace10;
                                        trace2.stop();
                                        return new Either.Left(new MfErrorEntity.Canceled(e));
                                    }
                                case 7:
                                    Deferred deferred104 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    deferred15 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    deferred19 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    deferred18 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred17 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred16 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope7 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob22 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    trace4 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    completableJob7 = completableJob22;
                                    deferred20 = deferred104;
                                    Deferred deferred852 = deferred15;
                                    deferred21 = deferred17;
                                    completableJob8 = completableJob7;
                                    CoroutineScope coroutineScope132 = coroutineScope7;
                                    deferred22 = deferred18;
                                    coroutineScope8 = coroutineScope132;
                                    deferred23 = deferred19;
                                    deferred24 = deferred16;
                                    Deferred deferred862 = (Deferred) obj;
                                    c = 2;
                                    UserRepositoryImpl$getUser$customerPackageDeferred$1 userRepositoryImpl$getUser$customerPackageDeferred$12 = new UserRepositoryImpl$getUser$customerPackageDeferred$1(this, null);
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob8);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope8);
                                    userRepositoryImpl$getUser$1.L$3 = deferred24;
                                    userRepositoryImpl$getUser$1.L$4 = deferred21;
                                    userRepositoryImpl$getUser$1.L$5 = deferred22;
                                    userRepositoryImpl$getUser$1.L$6 = deferred23;
                                    userRepositoryImpl$getUser$1.L$7 = deferred852;
                                    userRepositoryImpl$getUser$1.L$8 = deferred20;
                                    userRepositoryImpl$getUser$1.L$9 = deferred862;
                                    i = 8;
                                    userRepositoryImpl$getUser$1.label = 8;
                                    user$callAsync7 = getUser$callAsync(this, coroutineScope8, userRepositoryImpl$getUser$customerPackageDeferred$12, userRepositoryImpl$getUser$1);
                                    if (user$callAsync7 == coroutine_suspended) {
                                    }
                                    break;
                                case 8:
                                    deferred25 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    deferred20 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    Deferred deferred105 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    deferred23 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    deferred22 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred21 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred24 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope8 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob8 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace11 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace11;
                                    deferred26 = deferred105;
                                    c = 2;
                                    i = 8;
                                    Deferred deferred872 = (Deferred) obj;
                                    deferredArr = new Deferred[i];
                                    deferredArr[0] = deferred24;
                                    deferredArr[1] = deferred21;
                                    deferredArr[c] = deferred22;
                                    deferredArr[3] = deferred23;
                                    deferredArr[4] = deferred26;
                                    deferredArr[5] = deferred20;
                                    deferredArr[6] = deferred25;
                                    deferredArr[7] = deferred872;
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob8);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope8);
                                    userRepositoryImpl$getUser$1.L$3 = deferred24;
                                    userRepositoryImpl$getUser$1.L$4 = deferred21;
                                    userRepositoryImpl$getUser$1.L$5 = deferred22;
                                    userRepositoryImpl$getUser$1.L$6 = deferred23;
                                    userRepositoryImpl$getUser$1.L$7 = deferred26;
                                    userRepositoryImpl$getUser$1.L$8 = deferred20;
                                    userRepositoryImpl$getUser$1.L$9 = deferred25;
                                    userRepositoryImpl$getUser$1.L$10 = deferred872;
                                    userRepositoryImpl$getUser$1.label = 9;
                                    if (AwaitKt.awaitAll(deferredArr, userRepositoryImpl$getUser$1) == coroutine_suspended) {
                                    }
                                    break;
                                case 9:
                                    deferred33 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    deferred30 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    deferred32 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    deferred28 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    deferred34 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    deferred29 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred27 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred31 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope9 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob9 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    trace4 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob9);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope9);
                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred31);
                                    userRepositoryImpl$getUser$1.L$4 = deferred27;
                                    userRepositoryImpl$getUser$1.L$5 = deferred29;
                                    userRepositoryImpl$getUser$1.L$6 = deferred34;
                                    userRepositoryImpl$getUser$1.L$7 = deferred28;
                                    userRepositoryImpl$getUser$1.L$8 = deferred32;
                                    userRepositoryImpl$getUser$1.L$9 = deferred30;
                                    userRepositoryImpl$getUser$1.L$10 = deferred33;
                                    userRepositoryImpl$getUser$1.label = 10;
                                    obj = deferred31.await(userRepositoryImpl$getUser$1);
                                    if (obj == coroutine_suspended) {
                                    }
                                    either = (Either) obj;
                                    if (!(either instanceof Either.Right)) {
                                    }
                                    break;
                                case 10:
                                    deferred33 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    deferred30 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    deferred32 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    deferred28 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    deferred34 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    deferred29 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred27 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred31 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope9 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob9 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    trace4 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    either = (Either) obj;
                                    if (!(either instanceof Either.Right)) {
                                    }
                                    break;
                                case 11:
                                    user = (User) userRepositoryImpl$getUser$1.L$11;
                                    Deferred deferred106 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    Deferred deferred107 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    Deferred deferred108 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    Deferred deferred109 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred110 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred111 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    Deferred deferred112 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    Deferred deferred113 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope16 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob23 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace12 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        deferred42 = deferred106;
                                        coroutineScope10 = coroutineScope16;
                                        deferred35 = deferred113;
                                        deferred39 = deferred112;
                                        deferred36 = deferred111;
                                        deferred40 = deferred110;
                                        deferred37 = deferred109;
                                        deferred41 = deferred108;
                                        deferred38 = deferred107;
                                        completableJob10 = completableJob23;
                                        trace4 = trace12;
                                        either2 = (Either) obj;
                                        coroutineScope11 = coroutineScope10;
                                        if (!(either2 instanceof Either.Right)) {
                                        }
                                        userRepositoryImpl$getUser$1.L$0 = trace4;
                                        userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob10);
                                        userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope11);
                                        userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred35);
                                        userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred39);
                                        userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred36);
                                        userRepositoryImpl$getUser$1.L$6 = deferred40;
                                        userRepositoryImpl$getUser$1.L$7 = deferred37;
                                        userRepositoryImpl$getUser$1.L$8 = deferred41;
                                        userRepositoryImpl$getUser$1.L$9 = deferred38;
                                        userRepositoryImpl$getUser$1.L$10 = deferred42;
                                        userRepositoryImpl$getUser$1.L$11 = user;
                                        userRepositoryImpl$getUser$1.L$12 = personalDetails;
                                        userRepositoryImpl$getUser$1.label = 12;
                                        await = deferred36.await(userRepositoryImpl$getUser$1);
                                        if (await == coroutine_suspended) {
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        trace2 = trace12;
                                        trace2.stop();
                                        return new Either.Left(new MfErrorEntity.Canceled(e));
                                    }
                                    break;
                                case 12:
                                    PersonalDetails personalDetails9 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    User user9 = (User) userRepositoryImpl$getUser$1.L$11;
                                    deferred42 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    deferred38 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    deferred41 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    deferred37 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    deferred40 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    deferred36 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred39 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred35 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope17 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    completableJob10 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace13 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace13;
                                    user = user9;
                                    personalDetails2 = personalDetails9;
                                    coroutineScope11 = coroutineScope17;
                                    either3 = (Either) obj;
                                    Deferred deferred892 = deferred36;
                                    if (either3 instanceof Either.Right) {
                                    }
                                    break;
                                case 13:
                                    LoginDetails loginDetails10 = (LoginDetails) userRepositoryImpl$getUser$1.L$13;
                                    PersonalDetails personalDetails10 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    User user10 = (User) userRepositoryImpl$getUser$1.L$11;
                                    Deferred deferred114 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    Deferred deferred115 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    Deferred deferred116 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    Deferred deferred117 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred118 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred119 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    Deferred deferred120 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    Deferred deferred121 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    coroutineScope12 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob24 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace14 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace14;
                                    completableJob11 = completableJob24;
                                    deferred49 = deferred121;
                                    personalDetails3 = personalDetails10;
                                    loginDetails = loginDetails10;
                                    deferred45 = deferred120;
                                    deferred50 = deferred119;
                                    deferred46 = deferred118;
                                    deferred43 = deferred117;
                                    deferred47 = deferred116;
                                    deferred44 = deferred115;
                                    deferred48 = deferred114;
                                    user2 = user10;
                                    either4 = (Either) obj;
                                    CompletableJob completableJob172 = completableJob11;
                                    if (!(either4 instanceof Either.Right)) {
                                    }
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob172);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred49);
                                    userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred45);
                                    userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred50);
                                    userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred46);
                                    userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred43);
                                    userRepositoryImpl$getUser$1.L$8 = deferred47;
                                    userRepositoryImpl$getUser$1.L$9 = deferred44;
                                    userRepositoryImpl$getUser$1.L$10 = deferred48;
                                    userRepositoryImpl$getUser$1.L$11 = user2;
                                    userRepositoryImpl$getUser$1.L$12 = personalDetails3;
                                    userRepositoryImpl$getUser$1.L$13 = loginDetails;
                                    userRepositoryImpl$getUser$1.L$14 = contacts;
                                    userRepositoryImpl$getUser$1.label = 14;
                                    await2 = deferred43.await(userRepositoryImpl$getUser$1);
                                    if (await2 == coroutine_suspended) {
                                    }
                                    break;
                                case 14:
                                    Contacts contacts7 = (Contacts) userRepositoryImpl$getUser$1.L$14;
                                    LoginDetails loginDetails11 = (LoginDetails) userRepositoryImpl$getUser$1.L$13;
                                    PersonalDetails personalDetails11 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    User user11 = (User) userRepositoryImpl$getUser$1.L$11;
                                    deferred48 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    Deferred deferred122 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    Deferred deferred123 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    Deferred deferred124 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred125 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred126 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    Deferred deferred127 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    Deferred deferred128 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope18 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob25 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace15 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace15;
                                    completableJob12 = completableJob25;
                                    deferred51 = deferred128;
                                    coroutineScope12 = coroutineScope18;
                                    deferred52 = deferred127;
                                    loginDetails2 = loginDetails11;
                                    contacts2 = contacts7;
                                    deferred53 = deferred126;
                                    deferred54 = deferred125;
                                    deferred55 = deferred124;
                                    deferred56 = deferred123;
                                    deferred57 = deferred122;
                                    user3 = user11;
                                    personalDetails4 = personalDetails11;
                                    either5 = (Either) obj;
                                    CompletableJob completableJob182 = completableJob12;
                                    if (!(either5 instanceof Either.Right)) {
                                    }
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob182);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred51);
                                    userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred52);
                                    userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred53);
                                    userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred54);
                                    userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred55);
                                    userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred56);
                                    userRepositoryImpl$getUser$1.L$9 = deferred57;
                                    userRepositoryImpl$getUser$1.L$10 = deferred48;
                                    userRepositoryImpl$getUser$1.L$11 = user3;
                                    userRepositoryImpl$getUser$1.L$12 = personalDetails4;
                                    userRepositoryImpl$getUser$1.L$13 = loginDetails2;
                                    userRepositoryImpl$getUser$1.L$14 = contacts2;
                                    userRepositoryImpl$getUser$1.L$15 = investorProfile;
                                    userRepositoryImpl$getUser$1.label = 15;
                                    obj = deferred56.await(userRepositoryImpl$getUser$1);
                                    if (obj == coroutine_suspended) {
                                    }
                                    break;
                                case 15:
                                    InvestorProfile investorProfile6 = (InvestorProfile) userRepositoryImpl$getUser$1.L$15;
                                    Contacts contacts8 = (Contacts) userRepositoryImpl$getUser$1.L$14;
                                    LoginDetails loginDetails12 = (LoginDetails) userRepositoryImpl$getUser$1.L$13;
                                    PersonalDetails personalDetails12 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    User user12 = (User) userRepositoryImpl$getUser$1.L$11;
                                    Deferred deferred129 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    Deferred deferred130 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    Deferred deferred131 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    Deferred deferred132 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred133 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred134 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    Deferred deferred135 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    deferred62 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope19 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob26 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace16 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace16;
                                    completableJob13 = completableJob26;
                                    deferred58 = deferred134;
                                    contacts3 = contacts8;
                                    deferred61 = deferred135;
                                    coroutineScope12 = coroutineScope19;
                                    deferred63 = deferred133;
                                    deferred64 = deferred131;
                                    deferred65 = deferred129;
                                    personalDetails5 = personalDetails12;
                                    loginDetails3 = loginDetails12;
                                    investorProfile2 = investorProfile6;
                                    deferred59 = deferred132;
                                    deferred60 = deferred130;
                                    user4 = user12;
                                    either6 = (Either) obj;
                                    CompletableJob completableJob192 = completableJob13;
                                    if (either6 instanceof Either.Right) {
                                    }
                                    break;
                                case 16:
                                    FinancialSummary financialSummary4 = (FinancialSummary) userRepositoryImpl$getUser$1.L$16;
                                    InvestorProfile investorProfile7 = (InvestorProfile) userRepositoryImpl$getUser$1.L$15;
                                    Contacts contacts9 = (Contacts) userRepositoryImpl$getUser$1.L$14;
                                    LoginDetails loginDetails13 = (LoginDetails) userRepositoryImpl$getUser$1.L$13;
                                    PersonalDetails personalDetails13 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    User user13 = (User) userRepositoryImpl$getUser$1.L$11;
                                    Deferred deferred136 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    Deferred deferred137 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    Deferred deferred138 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    Deferred deferred139 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred140 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred141 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    Deferred deferred142 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    Deferred deferred143 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope20 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob27 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace17 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace17;
                                    completableJob14 = completableJob27;
                                    deferred66 = deferred141;
                                    coroutineScope12 = coroutineScope20;
                                    deferred67 = deferred140;
                                    investorProfile3 = investorProfile7;
                                    deferred61 = deferred142;
                                    deferred62 = deferred143;
                                    deferred68 = deferred139;
                                    deferred70 = deferred137;
                                    deferred65 = deferred136;
                                    personalDetails6 = personalDetails13;
                                    contacts4 = contacts9;
                                    financialSummary = financialSummary4;
                                    deferred69 = deferred138;
                                    user5 = user13;
                                    loginDetails4 = loginDetails13;
                                    CustomerPackage customerPackage32 = (CustomerPackage) ((Either) obj).getOrNull();
                                    CompletableJob completableJob202 = completableJob14;
                                    MfClientManagerDelegate mfClientManagerDelegate3 = this.mfClientManager;
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    Deferred deferred902 = deferred61;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob202);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred62);
                                    userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred902);
                                    userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred66);
                                    userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred67);
                                    userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred68);
                                    userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred69);
                                    userRepositoryImpl$getUser$1.L$9 = deferred70;
                                    userRepositoryImpl$getUser$1.L$10 = SpillingKt.nullOutSpilledVariable(deferred65);
                                    userRepositoryImpl$getUser$1.L$11 = user5;
                                    userRepositoryImpl$getUser$1.L$12 = personalDetails6;
                                    userRepositoryImpl$getUser$1.L$13 = loginDetails4;
                                    userRepositoryImpl$getUser$1.L$14 = contacts4;
                                    userRepositoryImpl$getUser$1.L$15 = investorProfile3;
                                    userRepositoryImpl$getUser$1.L$16 = financialSummary;
                                    userRepositoryImpl$getUser$1.L$17 = customerPackage32;
                                    userRepositoryImpl$getUser$1.label = 17;
                                    userLegacyId = mfClientManagerDelegate3.getUserLegacyId(userRepositoryImpl$getUser$1);
                                    if (userLegacyId == coroutine_suspended) {
                                    }
                                    break;
                                case 17:
                                    CustomerPackage customerPackage4 = (CustomerPackage) userRepositoryImpl$getUser$1.L$17;
                                    FinancialSummary financialSummary5 = (FinancialSummary) userRepositoryImpl$getUser$1.L$16;
                                    InvestorProfile investorProfile8 = (InvestorProfile) userRepositoryImpl$getUser$1.L$15;
                                    Contacts contacts10 = (Contacts) userRepositoryImpl$getUser$1.L$14;
                                    LoginDetails loginDetails14 = (LoginDetails) userRepositoryImpl$getUser$1.L$13;
                                    PersonalDetails personalDetails14 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    User user14 = (User) userRepositoryImpl$getUser$1.L$11;
                                    deferred65 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    Deferred deferred144 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    Deferred deferred145 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    Deferred deferred146 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred147 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred148 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    deferred74 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    Deferred deferred149 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope21 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob28 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace18 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace18;
                                    deferred72 = deferred144;
                                    user5 = user14;
                                    personalDetails6 = personalDetails14;
                                    loginDetails4 = loginDetails14;
                                    contacts4 = contacts10;
                                    investorProfile3 = investorProfile8;
                                    financialSummary = financialSummary5;
                                    customerPackage = customerPackage4;
                                    completableJob15 = completableJob28;
                                    deferred71 = deferred145;
                                    deferred73 = deferred146;
                                    deferred67 = deferred147;
                                    coroutineScope12 = coroutineScope21;
                                    deferred66 = deferred148;
                                    deferred62 = deferred149;
                                    String str22 = (String) obj;
                                    Deferred deferred912 = deferred65;
                                    MfClientManagerDelegate mfClientManagerDelegate22 = this.mfClientManager;
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    Deferred deferred922 = deferred73;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob15);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred62);
                                    userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred74);
                                    userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred66);
                                    userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred67);
                                    userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred922);
                                    userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred71);
                                    userRepositoryImpl$getUser$1.L$9 = deferred72;
                                    userRepositoryImpl$getUser$1.L$10 = SpillingKt.nullOutSpilledVariable(deferred912);
                                    userRepositoryImpl$getUser$1.L$11 = user5;
                                    userRepositoryImpl$getUser$1.L$12 = personalDetails6;
                                    userRepositoryImpl$getUser$1.L$13 = loginDetails4;
                                    userRepositoryImpl$getUser$1.L$14 = contacts4;
                                    userRepositoryImpl$getUser$1.L$15 = investorProfile3;
                                    userRepositoryImpl$getUser$1.L$16 = financialSummary;
                                    userRepositoryImpl$getUser$1.L$17 = customerPackage;
                                    userRepositoryImpl$getUser$1.L$18 = str22;
                                    userRepositoryImpl$getUser$1.label = 18;
                                    userPlatform = mfClientManagerDelegate22.getUserPlatform(userRepositoryImpl$getUser$1);
                                    if (userPlatform == coroutine_suspended) {
                                    }
                                    break;
                                case 18:
                                    String str3 = (String) userRepositoryImpl$getUser$1.L$18;
                                    customerPackage = (CustomerPackage) userRepositoryImpl$getUser$1.L$17;
                                    financialSummary = (FinancialSummary) userRepositoryImpl$getUser$1.L$16;
                                    investorProfile3 = (InvestorProfile) userRepositoryImpl$getUser$1.L$15;
                                    contacts4 = (Contacts) userRepositoryImpl$getUser$1.L$14;
                                    loginDetails4 = (LoginDetails) userRepositoryImpl$getUser$1.L$13;
                                    personalDetails6 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    user6 = (User) userRepositoryImpl$getUser$1.L$11;
                                    deferred75 = (Deferred) userRepositoryImpl$getUser$1.L$10;
                                    Deferred deferred150 = (Deferred) userRepositoryImpl$getUser$1.L$9;
                                    Deferred deferred151 = (Deferred) userRepositoryImpl$getUser$1.L$8;
                                    deferred78 = (Deferred) userRepositoryImpl$getUser$1.L$7;
                                    Deferred deferred152 = (Deferred) userRepositoryImpl$getUser$1.L$6;
                                    Deferred deferred153 = (Deferred) userRepositoryImpl$getUser$1.L$5;
                                    Deferred deferred154 = (Deferred) userRepositoryImpl$getUser$1.L$4;
                                    Deferred deferred155 = (Deferred) userRepositoryImpl$getUser$1.L$3;
                                    CoroutineScope coroutineScope22 = (CoroutineScope) userRepositoryImpl$getUser$1.L$2;
                                    CompletableJob completableJob29 = (CompletableJob) userRepositoryImpl$getUser$1.L$1;
                                    Trace trace19 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    trace4 = trace19;
                                    str = str3;
                                    completableJob15 = completableJob29;
                                    deferred76 = deferred151;
                                    coroutineScope12 = coroutineScope22;
                                    deferred77 = deferred150;
                                    deferred67 = deferred152;
                                    deferred62 = deferred155;
                                    deferred66 = deferred153;
                                    deferred74 = deferred154;
                                    Deferred deferred942 = deferred75;
                                    UserMapper.FromWrapper.JwtParams jwtParams22 = new UserMapper.FromWrapper.JwtParams(str, (String) obj);
                                    userRepositoryImpl$getUser$1.L$0 = trace4;
                                    userRepositoryImpl$getUser$1.L$1 = SpillingKt.nullOutSpilledVariable(completableJob15);
                                    userRepositoryImpl$getUser$1.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope12);
                                    userRepositoryImpl$getUser$1.L$3 = SpillingKt.nullOutSpilledVariable(deferred62);
                                    userRepositoryImpl$getUser$1.L$4 = SpillingKt.nullOutSpilledVariable(deferred74);
                                    userRepositoryImpl$getUser$1.L$5 = SpillingKt.nullOutSpilledVariable(deferred66);
                                    userRepositoryImpl$getUser$1.L$6 = SpillingKt.nullOutSpilledVariable(deferred67);
                                    userRepositoryImpl$getUser$1.L$7 = SpillingKt.nullOutSpilledVariable(deferred78);
                                    userRepositoryImpl$getUser$1.L$8 = SpillingKt.nullOutSpilledVariable(deferred76);
                                    userRepositoryImpl$getUser$1.L$9 = SpillingKt.nullOutSpilledVariable(deferred77);
                                    userRepositoryImpl$getUser$1.L$10 = SpillingKt.nullOutSpilledVariable(deferred942);
                                    userRepositoryImpl$getUser$1.L$11 = user6;
                                    userRepositoryImpl$getUser$1.L$12 = personalDetails6;
                                    userRepositoryImpl$getUser$1.L$13 = loginDetails4;
                                    userRepositoryImpl$getUser$1.L$14 = contacts4;
                                    userRepositoryImpl$getUser$1.L$15 = investorProfile3;
                                    userRepositoryImpl$getUser$1.L$16 = financialSummary;
                                    userRepositoryImpl$getUser$1.L$17 = customerPackage;
                                    userRepositoryImpl$getUser$1.L$18 = jwtParams22;
                                    userRepositoryImpl$getUser$1.label = 19;
                                    obj = deferred77.await(userRepositoryImpl$getUser$1);
                                    if (obj != coroutine_suspended) {
                                    }
                                    return coroutine_suspended;
                                case 19:
                                    UserMapper.FromWrapper.JwtParams jwtParams3 = (UserMapper.FromWrapper.JwtParams) userRepositoryImpl$getUser$1.L$18;
                                    CustomerPackage customerPackage5 = (CustomerPackage) userRepositoryImpl$getUser$1.L$17;
                                    FinancialSummary financialSummary6 = (FinancialSummary) userRepositoryImpl$getUser$1.L$16;
                                    InvestorProfile investorProfile9 = (InvestorProfile) userRepositoryImpl$getUser$1.L$15;
                                    contacts5 = (Contacts) userRepositoryImpl$getUser$1.L$14;
                                    LoginDetails loginDetails15 = (LoginDetails) userRepositoryImpl$getUser$1.L$13;
                                    PersonalDetails personalDetails15 = (PersonalDetails) userRepositoryImpl$getUser$1.L$12;
                                    User user15 = (User) userRepositoryImpl$getUser$1.L$11;
                                    trace2 = (Trace) userRepositoryImpl$getUser$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        financialSummary2 = financialSummary6;
                                        personalDetails7 = personalDetails15;
                                        investorProfile4 = investorProfile9;
                                        loginDetails5 = loginDetails15;
                                        customerPackage2 = customerPackage5;
                                        user7 = user15;
                                        jwtParams = jwtParams3;
                                        CustomerSegment customerSegment2 = (CustomerSegment) ((Either) obj).getOrNull();
                                        UserEntity mapFrom2 = this.userMapper.mapFrom(new UserMapper.FromWrapper(user7, personalDetails7, loginDetails5, contacts5, investorProfile4, financialSummary2, jwtParams, customerSegment2 == null ? customerSegment2.getSegment() : null, customerPackage2));
                                        trace2.stop();
                                        return new Either.Right(mapFrom2);
                                    } catch (Exception e7) {
                                        e = e7;
                                        trace2.stop();
                                        return new Either.Left(new MfErrorEntity.Canceled(e));
                                    }
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    }
                    switch (r4) {
                    }
                } catch (Exception e8) {
                    e = e8;
                    trace2 = r4;
                }
            } catch (Exception e9) {
                e = e9;
                trace2 = trace3;
            }
        } catch (Exception e10) {
            e = e10;
            trace2 = trace;
        }
        userRepositoryImpl$getUser$1 = new UserRepositoryImpl$getUser$1(this, continuation);
        Object obj2 = userRepositoryImpl$getUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r4 = userRepositoryImpl$getUser$1.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object getUser$callAsync(UserRepositoryImpl userRepositoryImpl, CoroutineScope coroutineScope, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super Deferred<? extends Either<? extends MfErrorEntity, ? extends T>>> continuation) {
        Deferred async$default;
        async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.LAZY, new UserRepositoryImpl$getUser$callAsync$2(userRepositoryImpl, function2, null), 1, null);
        return async$default;
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getUserJWT(Continuation<? super Either<? extends MfErrorEntity, String>> continuation) {
        Either right;
        String userJWT = this.mfClientManager.getUserJWT();
        return (userJWT == null || (right = EitherKt.right(userJWT)) == null) ? EitherKt.left(new MfErrorEntity.Undefined(new IllegalStateException("JWT cannot be null"))) : right;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x013f A[Catch: all -> 0x0051, RaiseCancellationException -> 0x0054, TryCatch #6 {RaiseCancellationException -> 0x0054, all -> 0x0051, blocks: (B:12:0x004c, B:13:0x0131, B:15:0x013f, B:17:0x0145, B:21:0x0150, B:22:0x0154, B:24:0x015a, B:27:0x016d, B:35:0x0177, B:36:0x0186, B:38:0x018c, B:41:0x0198, B:46:0x019c, B:48:0x01a6, B:49:0x01b8), top: B:11:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x018c A[Catch: all -> 0x0051, RaiseCancellationException -> 0x0054, TryCatch #6 {RaiseCancellationException -> 0x0054, all -> 0x0051, blocks: (B:12:0x004c, B:13:0x0131, B:15:0x013f, B:17:0x0145, B:21:0x0150, B:22:0x0154, B:24:0x015a, B:27:0x016d, B:35:0x0177, B:36:0x0186, B:38:0x018c, B:41:0x0198, B:46:0x019c, B:48:0x01a6, B:49:0x01b8), top: B:11:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a6 A[Catch: all -> 0x0051, RaiseCancellationException -> 0x0054, TryCatch #6 {RaiseCancellationException -> 0x0054, all -> 0x0051, blocks: (B:12:0x004c, B:13:0x0131, B:15:0x013f, B:17:0x0145, B:21:0x0150, B:22:0x0154, B:24:0x015a, B:27:0x016d, B:35:0x0177, B:36:0x0186, B:38:0x018c, B:41:0x0198, B:46:0x019c, B:48:0x01a6, B:49:0x01b8), top: B:11:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be A[Catch: all -> 0x0077, RaiseCancellationException -> 0x007b, TryCatch #5 {RaiseCancellationException -> 0x007b, all -> 0x0077, blocks: (B:63:0x0073, B:64:0x00b8, B:66:0x00be, B:67:0x00f3, B:71:0x00d2, B:73:0x00d6, B:76:0x00f0, B:78:0x00e7, B:79:0x01c3, B:80:0x01c8), top: B:62:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2 A[Catch: all -> 0x0077, RaiseCancellationException -> 0x007b, TryCatch #5 {RaiseCancellationException -> 0x007b, all -> 0x0077, blocks: (B:63:0x0073, B:64:0x00b8, B:66:0x00be, B:67:0x00f3, B:71:0x00d2, B:73:0x00d6, B:76:0x00f0, B:78:0x00e7, B:79:0x01c3, B:80:0x01c8), top: B:62:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getRequiredActions(Continuation<? super Either<? extends MfErrorEntity, ? extends List<RequiredActionEntity>>> continuation) {
        UserRepositoryImpl$getRequiredActions$1 userRepositoryImpl$getRequiredActions$1;
        Object coroutine_suspended;
        int i;
        DefaultRaise defaultRaise;
        Raise raise;
        int i2;
        int i3;
        int i4;
        DefaultRaise defaultRaise2;
        Raise raise2;
        int i5;
        Either either;
        Either.Right right;
        Object handleApiCall$default;
        List list;
        Raise raise3;
        List<WizardFlow> flows;
        Iterator it;
        boolean z;
        if (continuation instanceof UserRepositoryImpl$getRequiredActions$1) {
            userRepositoryImpl$getRequiredActions$1 = (UserRepositoryImpl$getRequiredActions$1) continuation;
            if ((userRepositoryImpl$getRequiredActions$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$getRequiredActions$1.label -= Integer.MIN_VALUE;
                UserRepositoryImpl$getRequiredActions$1 userRepositoryImpl$getRequiredActions$12 = userRepositoryImpl$getRequiredActions$1;
                Object obj = userRepositoryImpl$getRequiredActions$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepositoryImpl$getRequiredActions$12.label;
                boolean z2 = false;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DefaultRaise defaultRaise3 = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise4 = defaultRaise3;
                        UserRepositoryImpl$getRequiredActions$2$requiredActions$1 userRepositoryImpl$getRequiredActions$2$requiredActions$1 = new UserRepositoryImpl$getRequiredActions$2$requiredActions$1(this, null);
                        userRepositoryImpl$getRequiredActions$12.L$0 = defaultRaise3;
                        userRepositoryImpl$getRequiredActions$12.L$1 = defaultRaise4;
                        userRepositoryImpl$getRequiredActions$12.L$2 = defaultRaise4;
                        userRepositoryImpl$getRequiredActions$12.I$0 = 0;
                        userRepositoryImpl$getRequiredActions$12.I$1 = 0;
                        userRepositoryImpl$getRequiredActions$12.I$2 = 0;
                        userRepositoryImpl$getRequiredActions$12.I$3 = 0;
                        userRepositoryImpl$getRequiredActions$12.label = 1;
                        Object handleApiCall$default2 = BaseRepository.handleApiCall$default(this, null, userRepositoryImpl$getRequiredActions$2$requiredActions$1, userRepositoryImpl$getRequiredActions$12, 1, null);
                        if (handleApiCall$default2 != coroutine_suspended) {
                            raise = defaultRaise4;
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            defaultRaise2 = defaultRaise3;
                            raise2 = raise;
                            obj = handleApiCall$default2;
                            i5 = 0;
                        }
                        return coroutine_suspended;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise = defaultRaise3;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise = defaultRaise3;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i6 = userRepositoryImpl$getRequiredActions$12.I$3;
                    int i7 = userRepositoryImpl$getRequiredActions$12.I$2;
                    int i8 = userRepositoryImpl$getRequiredActions$12.I$1;
                    int i9 = userRepositoryImpl$getRequiredActions$12.I$0;
                    list = (List) userRepositoryImpl$getRequiredActions$12.L$4;
                    raise3 = (Raise) userRepositoryImpl$getRequiredActions$12.L$2;
                    defaultRaise = (DefaultRaise) userRepositoryImpl$getRequiredActions$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        flows = ((Wizard) raise3.bind((Either) obj)).getFlows();
                        if (flows != null) {
                            List<WizardFlow> list2 = flows;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                for (WizardFlow wizardFlow : list2) {
                                    if (Intrinsics.areEqual(wizardFlow.getId(), PIP_MIGRATION_WIZARD_FLOW) && wizardFlow.getStatus() == WizardFlow.Status.TODO) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            z = false;
                            z2 = z;
                        }
                        UserRequiredActionMapper userRequiredActionMapper = this.userRequiredActionMapper;
                        ArrayList arrayList = new ArrayList();
                        it = list.iterator();
                        while (it.hasNext()) {
                            RequiredActionEntity mapFrom = userRequiredActionMapper.mapFrom((RequiredAction) it.next());
                            if (mapFrom != null) {
                                arrayList.add(mapFrom);
                            }
                        }
                        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                        if (z2) {
                            mutableList.add(new RequiredActionEntity(RequiredActionEntity.ResourceId.PipDirectDebitMigration.INSTANCE, System.currentTimeMillis(), RequiredActionEntity.ClaimType.Required));
                        }
                        defaultRaise.complete();
                        return new Either.Right(mutableList);
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                i5 = userRepositoryImpl$getRequiredActions$12.I$3;
                i2 = userRepositoryImpl$getRequiredActions$12.I$2;
                i3 = userRepositoryImpl$getRequiredActions$12.I$1;
                i4 = userRepositoryImpl$getRequiredActions$12.I$0;
                raise = (Raise) userRepositoryImpl$getRequiredActions$12.L$2;
                raise2 = (Raise) userRepositoryImpl$getRequiredActions$12.L$1;
                defaultRaise2 = (DefaultRaise) userRepositoryImpl$getRequiredActions$12.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    defaultRaise = defaultRaise2;
                    defaultRaise.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise = defaultRaise2;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    right = new Either.Right(((RequiredActionResponse) ((Either.Right) either).getValue()).getItems());
                } else if (either instanceof Either.Left) {
                    Either handle404 = getHandle404((MfErrorEntity) ((Either.Left) either).getValue());
                    if (handle404 == null) {
                        handle404 = new Either.Right(CollectionsKt.emptyList());
                    }
                    right = handle404;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                List list3 = (List) raise.bind(right);
                Wizard.Type type = Wizard.Type.PersonalDetailsUpdate;
                UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1 userRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1 = new UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1(this, type, null);
                userRepositoryImpl$getRequiredActions$12.L$0 = defaultRaise2;
                userRepositoryImpl$getRequiredActions$12.L$1 = SpillingKt.nullOutSpilledVariable(raise2);
                userRepositoryImpl$getRequiredActions$12.L$2 = raise2;
                userRepositoryImpl$getRequiredActions$12.L$3 = SpillingKt.nullOutSpilledVariable(type);
                userRepositoryImpl$getRequiredActions$12.L$4 = list3;
                userRepositoryImpl$getRequiredActions$12.I$0 = i4;
                userRepositoryImpl$getRequiredActions$12.I$1 = i3;
                userRepositoryImpl$getRequiredActions$12.I$2 = i2;
                userRepositoryImpl$getRequiredActions$12.I$3 = i5;
                userRepositoryImpl$getRequiredActions$12.label = 2;
                handleApiCall$default = BaseRepository.handleApiCall$default(this, null, userRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1, userRepositoryImpl$getRequiredActions$12, 1, null);
                if (handleApiCall$default != coroutine_suspended) {
                    list = list3;
                    obj = handleApiCall$default;
                    raise3 = raise2;
                    defaultRaise = defaultRaise2;
                    flows = ((Wizard) raise3.bind((Either) obj)).getFlows();
                    if (flows != null) {
                    }
                    UserRequiredActionMapper userRequiredActionMapper2 = this.userRequiredActionMapper;
                    ArrayList arrayList2 = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList2);
                    if (z2) {
                    }
                    defaultRaise.complete();
                    return new Either.Right(mutableList2);
                }
                return coroutine_suspended;
            }
        }
        userRepositoryImpl$getRequiredActions$1 = new UserRepositoryImpl$getRequiredActions$1(this, continuation);
        UserRepositoryImpl$getRequiredActions$1 userRepositoryImpl$getRequiredActions$122 = userRepositoryImpl$getRequiredActions$1;
        Object obj2 = userRepositoryImpl$getRequiredActions$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepositoryImpl$getRequiredActions$122.label;
        boolean z22 = false;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
        List list32 = (List) raise.bind(right);
        Wizard.Type type2 = Wizard.Type.PersonalDetailsUpdate;
        UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1 userRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$12 = new UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1(this, type2, null);
        userRepositoryImpl$getRequiredActions$122.L$0 = defaultRaise2;
        userRepositoryImpl$getRequiredActions$122.L$1 = SpillingKt.nullOutSpilledVariable(raise2);
        userRepositoryImpl$getRequiredActions$122.L$2 = raise2;
        userRepositoryImpl$getRequiredActions$122.L$3 = SpillingKt.nullOutSpilledVariable(type2);
        userRepositoryImpl$getRequiredActions$122.L$4 = list32;
        userRepositoryImpl$getRequiredActions$122.I$0 = i4;
        userRepositoryImpl$getRequiredActions$122.I$1 = i3;
        userRepositoryImpl$getRequiredActions$122.I$2 = i2;
        userRepositoryImpl$getRequiredActions$122.I$3 = i5;
        userRepositoryImpl$getRequiredActions$122.label = 2;
        handleApiCall$default = BaseRepository.handleApiCall$default(this, null, userRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$12, userRepositoryImpl$getRequiredActions$122, 1, null);
        if (handleApiCall$default != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object setPhoneNumber(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        UserRepositoryImpl$setPhoneNumber$1 userRepositoryImpl$setPhoneNumber$1;
        int i;
        Either either;
        if (continuation instanceof UserRepositoryImpl$setPhoneNumber$1) {
            userRepositoryImpl$setPhoneNumber$1 = (UserRepositoryImpl$setPhoneNumber$1) continuation;
            if ((userRepositoryImpl$setPhoneNumber$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$setPhoneNumber$1.label -= Integer.MIN_VALUE;
                UserRepositoryImpl$setPhoneNumber$1 userRepositoryImpl$setPhoneNumber$12 = userRepositoryImpl$setPhoneNumber$1;
                Object obj = userRepositoryImpl$setPhoneNumber$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepositoryImpl$setPhoneNumber$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserRepositoryImpl$setPhoneNumber$2 userRepositoryImpl$setPhoneNumber$2 = new UserRepositoryImpl$setPhoneNumber$2(this, str, null);
                    userRepositoryImpl$setPhoneNumber$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userRepositoryImpl$setPhoneNumber$12.label = 1;
                    obj = BaseRepository.handleApiCall$default(this, null, userRepositoryImpl$setPhoneNumber$2, userRepositoryImpl$setPhoneNumber$12, 1, null);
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
        userRepositoryImpl$setPhoneNumber$1 = new UserRepositoryImpl$setPhoneNumber$1(this, continuation);
        UserRepositoryImpl$setPhoneNumber$1 userRepositoryImpl$setPhoneNumber$122 = userRepositoryImpl$setPhoneNumber$1;
        Object obj2 = userRepositoryImpl$setPhoneNumber$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepositoryImpl$setPhoneNumber$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object isUserLoggedIn(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(this.mfClientManager.isLoggedIn());
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getDocuments(Set<? extends DocumentEntityType> set, Continuation<? super Either<? extends MfErrorEntity, ? extends List<DocumentEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new UserRepositoryImpl$getDocuments$2(this, set, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getUserIdentificationDocuments(List<? extends IdentificationDocumentEntity.Status> list, List<? extends IdentificationDocumentEntity.Type> list2, IdentificationDocumentEntity.RequestType requestType, Continuation<? super Either<? extends MfErrorEntity, ? extends List<IdentificationDocumentEntity>>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new UserRepositoryImpl$getUserIdentificationDocuments$2(this, list, list2, requestType, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getPersonalDetailsUpdateStatus(Continuation<? super Either<? extends MfErrorEntity, ? extends PersonalDetailsStatusEntity>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new UserRepositoryImpl$getPersonalDetailsUpdateStatus$2(this, Wizard.Type.PersonalDetailsUpdate, null), continuation, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008c A[Catch: all -> 0x0041, RaiseCancellationException -> 0x0044, TryCatch #3 {RaiseCancellationException -> 0x0044, all -> 0x0041, blocks: (B:11:0x003d, B:12:0x0086, B:14:0x008c, B:15:0x00b1, B:18:0x009a, B:20:0x009e, B:21:0x00ca, B:22:0x00cf), top: B:10:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009a A[Catch: all -> 0x0041, RaiseCancellationException -> 0x0044, TryCatch #3 {RaiseCancellationException -> 0x0044, all -> 0x0041, blocks: (B:11:0x003d, B:12:0x0086, B:14:0x008c, B:15:0x00b1, B:18:0x009a, B:20:0x009e, B:21:0x00ca, B:22:0x00cf), top: B:10:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getUserTermsAndConditionsStatus(Continuation<? super Either<? extends MfErrorEntity, TermsAndConditionsStatusEntity>> continuation) {
        UserRepositoryImpl$getUserTermsAndConditionsStatus$1 userRepositoryImpl$getUserTermsAndConditionsStatus$1;
        int i;
        DefaultRaise defaultRaise;
        Raise raise;
        Either either;
        Either.Right right;
        if (continuation instanceof UserRepositoryImpl$getUserTermsAndConditionsStatus$1) {
            userRepositoryImpl$getUserTermsAndConditionsStatus$1 = (UserRepositoryImpl$getUserTermsAndConditionsStatus$1) continuation;
            if ((userRepositoryImpl$getUserTermsAndConditionsStatus$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$getUserTermsAndConditionsStatus$1.label -= Integer.MIN_VALUE;
                UserRepositoryImpl$getUserTermsAndConditionsStatus$1 userRepositoryImpl$getUserTermsAndConditionsStatus$12 = userRepositoryImpl$getUserTermsAndConditionsStatus$1;
                Object obj = userRepositoryImpl$getUserTermsAndConditionsStatus$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepositoryImpl$getUserTermsAndConditionsStatus$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DefaultRaise defaultRaise2 = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise3 = defaultRaise2;
                        UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1 userRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1 = new UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1(this, null);
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.L$0 = defaultRaise2;
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.L$2 = defaultRaise3;
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$0 = 0;
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$1 = 0;
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$2 = 0;
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$3 = 0;
                        userRepositoryImpl$getUserTermsAndConditionsStatus$12.label = 1;
                        Object handleApiCall$default = BaseRepository.handleApiCall$default(this, null, userRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1, userRepositoryImpl$getUserTermsAndConditionsStatus$12, 1, null);
                        if (handleApiCall$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        defaultRaise = defaultRaise2;
                        obj = handleApiCall$default;
                        raise = defaultRaise3;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise = defaultRaise2;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise = defaultRaise2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$3;
                    int i3 = userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$2;
                    int i4 = userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$1;
                    int i5 = userRepositoryImpl$getUserTermsAndConditionsStatus$12.I$0;
                    raise = (Raise) userRepositoryImpl$getUserTermsAndConditionsStatus$12.L$2;
                    defaultRaise = (DefaultRaise) userRepositoryImpl$getUserTermsAndConditionsStatus$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    right = new Either.Right((TermsAndConditionsStatus) ((Either.Right) either).getValue());
                } else if (either instanceof Either.Left) {
                    right = new Either.Right(new TermsAndConditionsStatus(false, (String) null, 2, (DefaultConstructorMarker) null));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                TermsAndConditionsStatusEntity mapFrom = this.termsAndConditionsMapper.mapFrom((TermsAndConditionsStatus) raise.bind(right));
                defaultRaise.complete();
                return new Either.Right(mapFrom);
            }
        }
        userRepositoryImpl$getUserTermsAndConditionsStatus$1 = new UserRepositoryImpl$getUserTermsAndConditionsStatus$1(this, continuation);
        UserRepositoryImpl$getUserTermsAndConditionsStatus$1 userRepositoryImpl$getUserTermsAndConditionsStatus$122 = userRepositoryImpl$getUserTermsAndConditionsStatus$1;
        Object obj2 = userRepositoryImpl$getUserTermsAndConditionsStatus$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepositoryImpl$getUserTermsAndConditionsStatus$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
        TermsAndConditionsStatusEntity mapFrom2 = this.termsAndConditionsMapper.mapFrom((TermsAndConditionsStatus) raise.bind(right));
        defaultRaise.complete();
        return new Either.Right(mapFrom2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getUserConsultant(Continuation<? super Either<? extends MfErrorEntity, ConsultantEntity>> continuation) {
        UserRepositoryImpl$getUserConsultant$1 userRepositoryImpl$getUserConsultant$1;
        int i;
        DefaultRaise defaultRaise;
        if (continuation instanceof UserRepositoryImpl$getUserConsultant$1) {
            userRepositoryImpl$getUserConsultant$1 = (UserRepositoryImpl$getUserConsultant$1) continuation;
            if ((userRepositoryImpl$getUserConsultant$1.label & Integer.MIN_VALUE) != 0) {
                userRepositoryImpl$getUserConsultant$1.label -= Integer.MIN_VALUE;
                UserRepositoryImpl$getUserConsultant$1 userRepositoryImpl$getUserConsultant$12 = userRepositoryImpl$getUserConsultant$1;
                Object obj = userRepositoryImpl$getUserConsultant$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userRepositoryImpl$getUserConsultant$12.label;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = userRepositoryImpl$getUserConsultant$12.I$3;
                    int i3 = userRepositoryImpl$getUserConsultant$12.I$2;
                    int i4 = userRepositoryImpl$getUserConsultant$12.I$1;
                    int i5 = userRepositoryImpl$getUserConsultant$12.I$0;
                    defaultRaise = (DefaultRaise) userRepositoryImpl$getUserConsultant$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                ResultKt.throwOnFailure(obj);
                DefaultRaise defaultRaise2 = new DefaultRaise(false);
                try {
                    UserRepositoryImpl$getUserConsultant$2$1 userRepositoryImpl$getUserConsultant$2$1 = new UserRepositoryImpl$getUserConsultant$2$1(this, null);
                    userRepositoryImpl$getUserConsultant$12.L$0 = defaultRaise2;
                    userRepositoryImpl$getUserConsultant$12.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                    userRepositoryImpl$getUserConsultant$12.I$0 = 0;
                    userRepositoryImpl$getUserConsultant$12.I$1 = 0;
                    userRepositoryImpl$getUserConsultant$12.I$2 = 0;
                    userRepositoryImpl$getUserConsultant$12.I$3 = 0;
                    userRepositoryImpl$getUserConsultant$12.label = 1;
                    Object handleApiCall$default = BaseRepository.handleApiCall$default(this, null, userRepositoryImpl$getUserConsultant$2$1, userRepositoryImpl$getUserConsultant$12, 1, null);
                    return handleApiCall$default == coroutine_suspended ? coroutine_suspended : handleApiCall$default;
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    defaultRaise = defaultRaise2;
                    defaultRaise.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                } catch (Throwable th2) {
                    th = th2;
                    defaultRaise = defaultRaise2;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
        }
        userRepositoryImpl$getUserConsultant$1 = new UserRepositoryImpl$getUserConsultant$1(this, continuation);
        UserRepositoryImpl$getUserConsultant$1 userRepositoryImpl$getUserConsultant$122 = userRepositoryImpl$getUserConsultant$1;
        Object obj2 = userRepositoryImpl$getUserConsultant$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userRepositoryImpl$getUserConsultant$122.label;
        if (i == 0) {
        }
    }
}
