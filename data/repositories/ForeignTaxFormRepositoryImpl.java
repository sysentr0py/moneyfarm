package com.moneyfarm.data.repositories;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.data.mappers.user.CitizenshipMapper;
import com.moneyfarm.data.mappers.user.TaxResidenceMapper;
import com.moneyfarm.data.mappers.user.taxRelief.AvailableTaxReliefDocumentMapper;
import com.moneyfarm.data.mappers.user.taxRelief.TaxReliefMapper;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.UserForm;
import com.moneyfarm.domain.entities.user.Citizenship;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.TaxResidence;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocument;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentStatus;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: ForeignTaxFormRepositoryImpl.kt */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001BBO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001bH\u0096@¢\u0006\u0002\u0010\u0019J\"\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\"\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020$0\u001b2\u0006\u0010%\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\"\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010)\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010+\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\u001a\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001f0\u001bH\u0082@¢\u0006\u0002\u0010\u0019J\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020.0\u001bH\u0082@¢\u0006\u0002\u0010\u0019J\u0010\u0010/\u001a\u0004\u0018\u000100H\u0082@¢\u0006\u0002\u0010\u0019J\u0010\u00101\u001a\u00020&2\u0006\u0010%\u001a\u00020&H\u0002JJ\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u0002H30\u001b\"\b\b\u0000\u00103*\u0002042\u0006\u00105\u001a\u0002062\u001c\u00107\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H309\u0012\u0006\u0012\u0004\u0018\u00010408H\u0096A¢\u0006\u0002\u0010:Jh\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u0002H30\u001b\"\b\b\u0000\u00103*\u0002042\u0006\u0010<\u001a\u00020=2\u0006\u00105\u001a\u0002062\u0006\u0010>\u001a\u00020&2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002H30@2\u001c\u00107\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H309\u0012\u0006\u0012\u0004\u0018\u00010408H\u0096A¢\u0006\u0002\u0010AR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/moneyfarm/data/repositories/ForeignTaxFormRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;", "context", "Landroid/content/Context;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "taxReliefMapper", "Lcom/moneyfarm/data/mappers/user/taxRelief/TaxReliefMapper;", "availableTaxReliefDocumentMapper", "Lcom/moneyfarm/data/mappers/user/taxRelief/AvailableTaxReliefDocumentMapper;", "citizenshipMapper", "Lcom/moneyfarm/data/mappers/user/CitizenshipMapper;", "taxResidenceMapper", "Lcom/moneyfarm/data/mappers/user/TaxResidenceMapper;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "clientManager", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "<init>", "(Landroid/content/Context;Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;Lcom/moneyfarm/data/mappers/user/taxRelief/TaxReliefMapper;Lcom/moneyfarm/data/mappers/user/taxRelief/AvailableTaxReliefDocumentMapper;Lcom/moneyfarm/data/mappers/user/CitizenshipMapper;Lcom/moneyfarm/data/mappers/user/TaxResidenceMapper;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/data/http/MfClientManagerDelegate;)V", "userRequireSubmission", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserForm", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/UserForm;", "generateTaxDocument", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocument;", "documentType", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;", "(Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadDocument", "Ljava/io/File;", "uuid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitForm", "documentId", "instrumentIsEligible", "instrumentId", "getDocument", "getTaxResidence", "Lcom/moneyfarm/domain/entities/user/TaxResidence;", "getCitizenship", "Lcom/moneyfarm/domain/entities/user/Citizenship;", "getFileName", "handleApiCall", "OutPut", "", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCachedApiCall", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "cacheKey", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ForeignTaxFormRepositoryImpl implements BaseRepository, ForeignTaxFormRepository {
    public static final String W8_BEN_FILE_EXTENSION = ".pdf";
    private final /* synthetic */ BaseRepositoryImpl $$delegate_0;
    private final AvailableTaxReliefDocumentMapper availableTaxReliefDocumentMapper;
    private final CitizenshipMapper citizenshipMapper;
    private final MfClientManagerDelegate clientManager;
    private final Context context;
    private final TaxReliefMapper taxReliefMapper;
    private final TaxResidenceMapper taxResidenceMapper;
    private final UserDataSource userDataSource;

    /* compiled from: ForeignTaxFormRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaxReliefDocumentStatus.values().length];
            try {
                iArr[TaxReliefDocumentStatus.NOT_ELIGIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaxReliefDocumentStatus.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TaxReliefDocumentStatus.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TaxReliefDocumentStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TaxReliefDocumentStatus.EXPIRATION_GRACE_PERIOD_STARTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TaxReliefDocumentStatus.EXPIRATION_GRACE_PERIOD_ENDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleApiCall(retryPolicy, function1, continuation);
    }

    @Override // com.moneyfarm.domain.repository.BaseRepository
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        return this.$$delegate_0.handleCachedApiCall(cachePolicy, retryPolicy, str, cacheService, function1, continuation);
    }

    public ForeignTaxFormRepositoryImpl(Context context, ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker, TaxReliefMapper taxReliefMapper, AvailableTaxReliefDocumentMapper availableTaxReliefDocumentMapper, CitizenshipMapper citizenshipMapper, TaxResidenceMapper taxResidenceMapper, UserDataSource userDataSource, MfClientManagerDelegate clientManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        Intrinsics.checkNotNullParameter(taxReliefMapper, "taxReliefMapper");
        Intrinsics.checkNotNullParameter(availableTaxReliefDocumentMapper, "availableTaxReliefDocumentMapper");
        Intrinsics.checkNotNullParameter(citizenshipMapper, "citizenshipMapper");
        Intrinsics.checkNotNullParameter(taxResidenceMapper, "taxResidenceMapper");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(clientManager, "clientManager");
        this.$$delegate_0 = new BaseRepositoryImpl(apiExceptionMapper, errorTracker);
        this.context = context;
        this.taxReliefMapper = taxReliefMapper;
        this.availableTaxReliefDocumentMapper = availableTaxReliefDocumentMapper;
        this.citizenshipMapper = citizenshipMapper;
        this.taxResidenceMapper = taxResidenceMapper;
        this.userDataSource = userDataSource;
        this.clientManager = clientManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0094, code lost:
    
        if (r0 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0068, code lost:
    
        if (r6 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0044, code lost:
    
        if (r6 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.ForeignTaxFormRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object userRequireSubmission(Continuation<? super Boolean> continuation) {
        ForeignTaxFormRepositoryImpl$userRequireSubmission$1 foreignTaxFormRepositoryImpl$userRequireSubmission$1;
        Object obj;
        int i;
        UserEntity userEntity;
        List<String> accountIds;
        if (continuation instanceof ForeignTaxFormRepositoryImpl$userRequireSubmission$1) {
            foreignTaxFormRepositoryImpl$userRequireSubmission$1 = (ForeignTaxFormRepositoryImpl$userRequireSubmission$1) continuation;
            if ((foreignTaxFormRepositoryImpl$userRequireSubmission$1.label & Integer.MIN_VALUE) != 0) {
                foreignTaxFormRepositoryImpl$userRequireSubmission$1.label -= Integer.MIN_VALUE;
                obj = foreignTaxFormRepositoryImpl$userRequireSubmission$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = foreignTaxFormRepositoryImpl$userRequireSubmission$1.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    foreignTaxFormRepositoryImpl$userRequireSubmission$1.label = 1;
                    obj = userDataSource.getUser(foreignTaxFormRepositoryImpl$userRequireSubmission$1);
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    List list = (List) ((Either) obj).getOrNull();
                    Object obj2 = null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((RequiredActionEntity) next).getResourceId() instanceof RequiredActionEntity.ResourceId.W8BenForm) {
                                obj2 = next;
                                break;
                            }
                        }
                        obj2 = (RequiredActionEntity) obj2;
                    }
                }
                userEntity = (UserEntity) ((Either) obj).getOrNull();
                if (userEntity != null && (accountIds = userEntity.getAccountIds()) != null && (!accountIds.isEmpty())) {
                    UserDataSource userDataSource2 = this.userDataSource;
                    foreignTaxFormRepositoryImpl$userRequireSubmission$1.label = 2;
                    obj = userDataSource2.getRequiredActions(foreignTaxFormRepositoryImpl$userRequireSubmission$1);
                }
                z = false;
                return Boxing.boxBoolean(z);
            }
        }
        foreignTaxFormRepositoryImpl$userRequireSubmission$1 = new ForeignTaxFormRepositoryImpl$userRequireSubmission$1(this, continuation);
        obj = foreignTaxFormRepositoryImpl$userRequireSubmission$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = foreignTaxFormRepositoryImpl$userRequireSubmission$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) obj).getOrNull();
        if (userEntity != null) {
            UserDataSource userDataSource22 = this.userDataSource;
            foreignTaxFormRepositoryImpl$userRequireSubmission$1.label = 2;
            obj = userDataSource22.getRequiredActions(foreignTaxFormRepositoryImpl$userRequireSubmission$1);
        }
        z2 = false;
        return Boxing.boxBoolean(z2);
    }

    @Override // com.moneyfarm.domain.repository.ForeignTaxFormRepository
    public Object getUserForm(Continuation<? super Either<? extends MfErrorEntity, UserForm>> continuation) {
        return CoroutineScopeKt.coroutineScope(new ForeignTaxFormRepositoryImpl$getUserForm$2(this, null), continuation);
    }

    @Override // com.moneyfarm.domain.repository.ForeignTaxFormRepository
    public Object generateTaxDocument(TaxReliefDocumentType taxReliefDocumentType, Continuation<? super Either<? extends MfErrorEntity, TaxReliefDocument>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new ForeignTaxFormRepositoryImpl$generateTaxDocument$2(this, taxReliefDocumentType, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.ForeignTaxFormRepository
    public Object downloadDocument(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends File>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new ForeignTaxFormRepositoryImpl$downloadDocument$2(this, str, null), continuation, 1, null);
    }

    @Override // com.moneyfarm.domain.repository.ForeignTaxFormRepository
    public Object submitForm(String str, Continuation<? super Either<? extends MfErrorEntity, TaxReliefDocument>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new ForeignTaxFormRepositoryImpl$submitForm$2(this, str, null), continuation, 1, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        if (r12 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x006a, code lost:
    
        if (r12 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.moneyfarm.domain.repository.ForeignTaxFormRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object instrumentIsEligible(String str, Continuation<? super Either<? extends MfErrorEntity, Boolean>> continuation) {
        ForeignTaxFormRepositoryImpl$instrumentIsEligible$1 foreignTaxFormRepositoryImpl$instrumentIsEligible$1;
        int i;
        Either either;
        Either.Right right;
        if (continuation instanceof ForeignTaxFormRepositoryImpl$instrumentIsEligible$1) {
            foreignTaxFormRepositoryImpl$instrumentIsEligible$1 = (ForeignTaxFormRepositoryImpl$instrumentIsEligible$1) continuation;
            if ((foreignTaxFormRepositoryImpl$instrumentIsEligible$1.label & Integer.MIN_VALUE) != 0) {
                foreignTaxFormRepositoryImpl$instrumentIsEligible$1.label -= Integer.MIN_VALUE;
                ForeignTaxFormRepositoryImpl$instrumentIsEligible$1 foreignTaxFormRepositoryImpl$instrumentIsEligible$12 = foreignTaxFormRepositoryImpl$instrumentIsEligible$1;
                Object obj = foreignTaxFormRepositoryImpl$instrumentIsEligible$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = foreignTaxFormRepositoryImpl$instrumentIsEligible$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ForeignTaxFormRepositoryImpl$instrumentIsEligible$2 foreignTaxFormRepositoryImpl$instrumentIsEligible$2 = new ForeignTaxFormRepositoryImpl$instrumentIsEligible$2(this, str, null);
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.label = 1;
                    obj = BaseRepository.handleApiCall$default(this, null, foreignTaxFormRepositoryImpl$instrumentIsEligible$2, foreignTaxFormRepositoryImpl$instrumentIsEligible$12, 1, null);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = foreignTaxFormRepositoryImpl$instrumentIsEligible$12.I$1;
                        boolean z = foreignTaxFormRepositoryImpl$instrumentIsEligible$12.Z$0;
                        int i3 = foreignTaxFormRepositoryImpl$instrumentIsEligible$12.I$0;
                        ResultKt.throwOnFailure(obj);
                        Either either2 = (Either) obj;
                        if (either2 instanceof Either.Right) {
                            switch (WhenMappings.$EnumSwitchMapping$0[((TaxReliefDocument) ((Either.Right) either2).getValue()).getStatus().ordinal()]) {
                                case 1:
                                case 2:
                                case 3:
                                    right = new Either.Right(Boxing.boxBoolean(false));
                                    break;
                                case 4:
                                case 5:
                                case 6:
                                    right = new Either.Right(Boxing.boxBoolean(true));
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            return right;
                        }
                        if (either2 instanceof Either.Left) {
                            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either2).getValue();
                            if (mfErrorEntity instanceof MfErrorEntity.NotFound) {
                                return new Either.Right(Boxing.boxBoolean(true));
                            }
                            return new Either.Left(mfErrorEntity);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    str = (String) foreignTaxFormRepositoryImpl$instrumentIsEligible$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either instanceof Either.Right) {
                    if (either instanceof Either.Left) {
                        return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                boolean booleanValue = ((Boolean) ((Either.Right) either).getValue()).booleanValue();
                if (booleanValue) {
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.L$1 = SpillingKt.nullOutSpilledVariable(either);
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.I$0 = 0;
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.Z$0 = booleanValue;
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.I$1 = 0;
                    foreignTaxFormRepositoryImpl$instrumentIsEligible$12.label = 2;
                    obj = getDocument(foreignTaxFormRepositoryImpl$instrumentIsEligible$12);
                } else {
                    return new Either.Right(Boxing.boxBoolean(false));
                }
            }
        }
        foreignTaxFormRepositoryImpl$instrumentIsEligible$1 = new ForeignTaxFormRepositoryImpl$instrumentIsEligible$1(this, continuation);
        ForeignTaxFormRepositoryImpl$instrumentIsEligible$1 foreignTaxFormRepositoryImpl$instrumentIsEligible$122 = foreignTaxFormRepositoryImpl$instrumentIsEligible$1;
        Object obj2 = foreignTaxFormRepositoryImpl$instrumentIsEligible$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = foreignTaxFormRepositoryImpl$instrumentIsEligible$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either instanceof Either.Right) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getDocument(Continuation<? super Either<? extends MfErrorEntity, TaxReliefDocument>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new ForeignTaxFormRepositoryImpl$getDocument$2(this, null), continuation, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getTaxResidence(Continuation<? super Either<? extends MfErrorEntity, TaxResidence>> continuation) {
        return BaseRepository.handleApiCall$default(this, null, new ForeignTaxFormRepositoryImpl$getTaxResidence$2(this, null), continuation, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCitizenship(Continuation<? super Citizenship> continuation) {
        ForeignTaxFormRepositoryImpl$getCitizenship$1 foreignTaxFormRepositoryImpl$getCitizenship$1;
        int i;
        List list;
        Object obj;
        if (continuation instanceof ForeignTaxFormRepositoryImpl$getCitizenship$1) {
            foreignTaxFormRepositoryImpl$getCitizenship$1 = (ForeignTaxFormRepositoryImpl$getCitizenship$1) continuation;
            if ((foreignTaxFormRepositoryImpl$getCitizenship$1.label & Integer.MIN_VALUE) != 0) {
                foreignTaxFormRepositoryImpl$getCitizenship$1.label -= Integer.MIN_VALUE;
                ForeignTaxFormRepositoryImpl$getCitizenship$1 foreignTaxFormRepositoryImpl$getCitizenship$12 = foreignTaxFormRepositoryImpl$getCitizenship$1;
                Object obj2 = foreignTaxFormRepositoryImpl$getCitizenship$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = foreignTaxFormRepositoryImpl$getCitizenship$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    ForeignTaxFormRepositoryImpl$getCitizenship$citizenship$1 foreignTaxFormRepositoryImpl$getCitizenship$citizenship$1 = new ForeignTaxFormRepositoryImpl$getCitizenship$citizenship$1(this, null);
                    foreignTaxFormRepositoryImpl$getCitizenship$12.label = 1;
                    obj2 = BaseRepository.handleApiCall$default(this, null, foreignTaxFormRepositoryImpl$getCitizenship$citizenship$1, foreignTaxFormRepositoryImpl$getCitizenship$12, 1, null);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                list = (List) ((Either) obj2).getOrNull();
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        Citizenship citizenship = (Citizenship) obj;
                        if (Intrinsics.areEqual(citizenship.getIsoCountryCode(), Platform.IT.getKey()) || Intrinsics.areEqual(citizenship.getIsoCountryCode(), Platform.UK.getKey())) {
                            break;
                        }
                    }
                    Citizenship citizenship2 = (Citizenship) obj;
                    if (citizenship2 != null) {
                        return citizenship2;
                    }
                }
                if (list == null) {
                    return (Citizenship) CollectionsKt.firstOrNull(list);
                }
                return null;
            }
        }
        foreignTaxFormRepositoryImpl$getCitizenship$1 = new ForeignTaxFormRepositoryImpl$getCitizenship$1(this, continuation);
        ForeignTaxFormRepositoryImpl$getCitizenship$1 foreignTaxFormRepositoryImpl$getCitizenship$122 = foreignTaxFormRepositoryImpl$getCitizenship$1;
        Object obj22 = foreignTaxFormRepositoryImpl$getCitizenship$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = foreignTaxFormRepositoryImpl$getCitizenship$122.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj22).getOrNull();
        if (list != null) {
        }
        if (list == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFileName(String uuid) {
        return uuid + W8_BEN_FILE_EXTENSION;
    }
}
