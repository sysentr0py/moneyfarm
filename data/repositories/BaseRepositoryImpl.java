package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.mappers.ApiExceptionMapper;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.cache.CacheService;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.http.RetryPolicy;
import com.moneyfarm.domain.reporting.ErrorTracker;
import com.moneyfarm.domain.repository.BaseRepository;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseRepositoryImpl.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007Jh\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u000b0\t\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00142\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0016H\u0096@¢\u0006\u0002\u0010\u0018JJ\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u000b0\t\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0016H\u0096@¢\u0006\u0002\u0010\u001aJ>\u0010\u001b\u001a\n\u0012\u0004\u0012\u0002H\u000b\u0018\u00010\u001c\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u001dJB\u0010\u001e\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020 0\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u000b0\"H\u0082\b¢\u0006\u0002\u0010#J*\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H%0\t\"\u0004\b\u0000\u0010%*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H%0\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/repositories/BaseRepositoryImpl;", "Lcom/moneyfarm/domain/repository/BaseRepository;", "apiExceptionMapper", "Lcom/moneyfarm/data/mappers/ApiExceptionMapper;", "errorTracker", "Lcom/moneyfarm/domain/reporting/ErrorTracker;", "<init>", "(Lcom/moneyfarm/data/mappers/ApiExceptionMapper;Lcom/moneyfarm/domain/reporting/ErrorTracker;)V", "handleCachedApiCall", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "OutPut", "", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "retryPolicy", "Lcom/moneyfarm/domain/http/RetryPolicy;", "cacheKey", "", "cacheService", "Lcom/moneyfarm/domain/cache/CacheService;", "apiCallBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/http/RetryPolicy;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CacheService;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleApiCall", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedValue", "Larrow/core/Either$Right;", "(Lcom/moneyfarm/domain/cache/CachePolicy;Lcom/moneyfarm/domain/cache/CacheService;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retry", "condition", "", "block", "Lkotlin/Function0;", "(Lcom/moneyfarm/domain/http/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "logOnException", "Output", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BaseRepositoryImpl implements BaseRepository {
    private final ApiExceptionMapper apiExceptionMapper;
    private final ErrorTracker errorTracker;

    public BaseRepositoryImpl(ApiExceptionMapper apiExceptionMapper, ErrorTracker errorTracker) {
        Intrinsics.checkNotNullParameter(apiExceptionMapper, "apiExceptionMapper");
        Intrinsics.checkNotNullParameter(errorTracker, "errorTracker");
        this.apiExceptionMapper = apiExceptionMapper;
        this.errorTracker = errorTracker;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(6:5|6|7|(1:(8:(1:(1:(1:(8:14|15|16|17|18|19|20|21)(2:23|24))(8:25|26|27|28|(2:37|(6:39|17|18|19|20|21)(2:40|41))|42|(7:45|16|17|18|19|20|21)|44))(13:47|48|49|50|51|52|53|54|55|(1:57)|(3:59|(3:64|65|(9:67|68|69|(3:81|82|(2:89|(7:91|52|53|54|55|(0)|(0))(2:92|93)))|71|72|73|74|(8:76|51|52|53|54|55|(0)|(0))))(2:61|(5:63|28|(5:30|32|34|37|(0)(0))|42|(0)))|44)|20|21))(13:109|110|111|112|68|69|(0)|71|72|73|74|(0)|44)|97|80|55|(0)|(0)|20|21)(1:116))(1:122)|117|(2:119|120)(3:121|(0)(0)|44)))|128|6|7|(0)(0)|117|(0)(0)|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:67|(1:68)|69|(3:81|82|(2:89|(7:91|52|53|54|55|(0)|(0))(2:92|93)))|71|72|73|74|(8:76|51|52|53|54|55|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0181, code lost:
    
        if (r8 == r6) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x006c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0392, code lost:
    
        r14 = new arrow.core.Either.Left(r21.apiExceptionMapper.mapFrom(r0));
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x00a6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x00a7, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02a0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02a4, code lost:
    
        r9 = r15;
        r15 = r14;
        r14 = r9;
        r9 = r23;
        r13 = r24;
        r8 = r22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x033c A[Catch: Exception -> 0x006c, TryCatch #3 {Exception -> 0x006c, blocks: (B:15:0x0067, B:17:0x0389, B:28:0x031a, B:30:0x0322, B:32:0x0326, B:34:0x032a, B:37:0x0333, B:40:0x033c, B:41:0x0341, B:42:0x0342), top: B:7:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02e2 A[Catch: Exception -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x00a6, blocks: (B:26:0x009b, B:61:0x02e2), top: B:7:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* JADX WARN: Type inference failed for: r0v36, types: [arrow.core.Either] */
    /* JADX WARN: Type inference failed for: r0v45, types: [arrow.core.Either] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.moneyfarm.data.repositories.BaseRepositoryImpl] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.moneyfarm.domain.cache.CacheService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.moneyfarm.data.repositories.BaseRepositoryImpl] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0266 -> B:51:0x0270). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x02b9 -> B:55:0x02d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0208 -> B:52:0x027a). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.domain.repository.BaseRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <OutPut> Object handleCachedApiCall(CachePolicy cachePolicy, RetryPolicy retryPolicy, String str, CacheService<OutPut> cacheService, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        BaseRepositoryImpl$handleCachedApiCall$1 baseRepositoryImpl$handleCachedApiCall$1;
        int i;
        Either.Left left;
        ?? r3;
        RetryPolicy retryPolicy2;
        Function1<? super Continuation<? super OutPut>, ? extends Object> function12;
        Object cachedValue;
        String str2;
        Either.Right right;
        int attempts;
        CachePolicy cachePolicy2;
        BaseRepositoryImpl baseRepositoryImpl;
        String str3;
        CacheService cacheService2;
        RetryPolicy retryPolicy3;
        Function1<? super Continuation<? super OutPut>, ? extends Object> function13;
        int i2;
        RetryPolicy retryPolicy4;
        int i3;
        BaseRepositoryImpl baseRepositoryImpl2;
        String str4;
        CachePolicy cachePolicy3;
        RetryPolicy retryPolicy5;
        int i4;
        int i5;
        Exception e;
        RetryPolicy retryPolicy6;
        BaseRepositoryImpl baseRepositoryImpl3;
        RetryPolicy retryPolicy7;
        String str5;
        BaseRepositoryImpl baseRepositoryImpl4;
        int i6;
        int i7;
        Object obj;
        int i8;
        char c;
        RetryPolicy retryPolicy8;
        Object obj2;
        int i9;
        Object obj3;
        Object obj4;
        Object obj5;
        CachePolicy cachePolicy4 = cachePolicy;
        String str6 = str;
        ?? r32 = cacheService;
        if (continuation instanceof BaseRepositoryImpl$handleCachedApiCall$1) {
            baseRepositoryImpl$handleCachedApiCall$1 = (BaseRepositoryImpl$handleCachedApiCall$1) continuation;
            if ((baseRepositoryImpl$handleCachedApiCall$1.label & Integer.MIN_VALUE) != 0) {
                baseRepositoryImpl$handleCachedApiCall$1.label -= Integer.MIN_VALUE;
                Object obj6 = baseRepositoryImpl$handleCachedApiCall$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = baseRepositoryImpl$handleCachedApiCall$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj6);
                    baseRepositoryImpl$handleCachedApiCall$1.L$0 = cachePolicy4;
                    retryPolicy2 = retryPolicy;
                    baseRepositoryImpl$handleCachedApiCall$1.L$1 = retryPolicy2;
                    baseRepositoryImpl$handleCachedApiCall$1.L$2 = str6;
                    baseRepositoryImpl$handleCachedApiCall$1.L$3 = r32;
                    function12 = function1;
                    baseRepositoryImpl$handleCachedApiCall$1.L$4 = function12;
                    baseRepositoryImpl$handleCachedApiCall$1.label = 1;
                    cachedValue = getCachedValue(cachePolicy4, r32, str6, baseRepositoryImpl$handleCachedApiCall$1);
                    str2 = str6;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            int i10 = baseRepositoryImpl$handleCachedApiCall$1.I$5;
                            int i11 = baseRepositoryImpl$handleCachedApiCall$1.I$4;
                            int i12 = baseRepositoryImpl$handleCachedApiCall$1.I$3;
                            int i13 = baseRepositoryImpl$handleCachedApiCall$1.I$2;
                            int i14 = baseRepositoryImpl$handleCachedApiCall$1.I$1;
                            int i15 = baseRepositoryImpl$handleCachedApiCall$1.I$0;
                            baseRepositoryImpl2 = (BaseRepositoryImpl) baseRepositoryImpl$handleCachedApiCall$1.L$7;
                            RetryPolicy retryPolicy9 = (RetryPolicy) baseRepositoryImpl$handleCachedApiCall$1.L$6;
                            BaseRepositoryImpl baseRepositoryImpl5 = (BaseRepositoryImpl) baseRepositoryImpl$handleCachedApiCall$1.L$5;
                            Function1<? super Continuation<? super OutPut>, ? extends Object> function14 = (Function1) baseRepositoryImpl$handleCachedApiCall$1.L$4;
                            CacheService cacheService3 = (CacheService) baseRepositoryImpl$handleCachedApiCall$1.L$3;
                            str4 = (String) baseRepositoryImpl$handleCachedApiCall$1.L$2;
                            RetryPolicy retryPolicy10 = (RetryPolicy) baseRepositoryImpl$handleCachedApiCall$1.L$1;
                            CachePolicy cachePolicy5 = (CachePolicy) baseRepositoryImpl$handleCachedApiCall$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj6);
                                str5 = str4;
                                baseRepositoryImpl4 = baseRepositoryImpl2;
                                i8 = i12;
                                i5 = i14;
                                baseRepositoryImpl3 = baseRepositoryImpl5;
                                cacheService2 = cacheService3;
                                retryPolicy6 = retryPolicy10;
                                i7 = i11;
                                i2 = i13;
                                i4 = i15;
                                i6 = i10;
                                retryPolicy7 = retryPolicy9;
                                function13 = function14;
                                cachePolicy3 = cachePolicy5;
                                obj = obj6;
                            } catch (Exception e2) {
                                e = e2;
                                i2 = i13;
                                i5 = i14;
                                i4 = i15;
                                retryPolicy5 = retryPolicy9;
                                baseRepositoryImpl = baseRepositoryImpl5;
                                function13 = function14;
                                cacheService2 = cacheService3;
                                retryPolicy3 = retryPolicy10;
                                cachePolicy3 = cachePolicy5;
                            }
                            if (!Intrinsics.areEqual(cachePolicy3, CachePolicy.CacheFirst.INSTANCE)) {
                            }
                            baseRepositoryImpl$handleCachedApiCall$1.L$0 = cachePolicy3;
                            baseRepositoryImpl$handleCachedApiCall$1.L$1 = SpillingKt.nullOutSpilledVariable(retryPolicy6);
                            baseRepositoryImpl$handleCachedApiCall$1.L$2 = str5;
                            baseRepositoryImpl$handleCachedApiCall$1.L$3 = cacheService2;
                            baseRepositoryImpl$handleCachedApiCall$1.L$4 = function13;
                            baseRepositoryImpl$handleCachedApiCall$1.L$5 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl3);
                            baseRepositoryImpl$handleCachedApiCall$1.L$6 = SpillingKt.nullOutSpilledVariable(retryPolicy7);
                            baseRepositoryImpl$handleCachedApiCall$1.L$7 = obj;
                            baseRepositoryImpl$handleCachedApiCall$1.L$8 = SpillingKt.nullOutSpilledVariable(obj);
                            baseRepositoryImpl$handleCachedApiCall$1.L$9 = baseRepositoryImpl4;
                            baseRepositoryImpl$handleCachedApiCall$1.I$0 = i4;
                            baseRepositoryImpl$handleCachedApiCall$1.I$1 = i5;
                            baseRepositoryImpl$handleCachedApiCall$1.I$2 = i2;
                            baseRepositoryImpl$handleCachedApiCall$1.I$3 = i8;
                            baseRepositoryImpl$handleCachedApiCall$1.I$4 = i7;
                            baseRepositoryImpl$handleCachedApiCall$1.I$5 = i6;
                            baseRepositoryImpl$handleCachedApiCall$1.I$6 = 0;
                            c = 3;
                            baseRepositoryImpl$handleCachedApiCall$1.label = 3;
                            if (cacheService2.set(str5, obj, baseRepositoryImpl$handleCachedApiCall$1) != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i16 = baseRepositoryImpl$handleCachedApiCall$1.I$2;
                                int i17 = baseRepositoryImpl$handleCachedApiCall$1.I$1;
                                int i18 = baseRepositoryImpl$handleCachedApiCall$1.I$0;
                                Object obj7 = (BaseRepositoryImpl) baseRepositoryImpl$handleCachedApiCall$1.L$9;
                                Object obj8 = baseRepositoryImpl$handleCachedApiCall$1.L$8;
                                Object obj9 = baseRepositoryImpl$handleCachedApiCall$1.L$7;
                                ResultKt.throwOnFailure(obj6);
                                obj3 = obj9;
                                obj5 = obj7;
                                r32 = obj3;
                                obj4 = obj5;
                                left = new Either.Right(r32);
                                Object obj10 = obj4;
                                r3 = obj10;
                                return r3.logOnException(left);
                            }
                            i9 = baseRepositoryImpl$handleCachedApiCall$1.I$1;
                            int i19 = baseRepositoryImpl$handleCachedApiCall$1.I$0;
                            Object obj11 = (BaseRepositoryImpl) baseRepositoryImpl$handleCachedApiCall$1.L$7;
                            retryPolicy4 = (RetryPolicy) baseRepositoryImpl$handleCachedApiCall$1.L$6;
                            baseRepositoryImpl = (BaseRepositoryImpl) baseRepositoryImpl$handleCachedApiCall$1.L$5;
                            function13 = (Function1) baseRepositoryImpl$handleCachedApiCall$1.L$4;
                            cacheService2 = (CacheService) baseRepositoryImpl$handleCachedApiCall$1.L$3;
                            str3 = (String) baseRepositoryImpl$handleCachedApiCall$1.L$2;
                            retryPolicy3 = (RetryPolicy) baseRepositoryImpl$handleCachedApiCall$1.L$1;
                            cachePolicy2 = (CachePolicy) baseRepositoryImpl$handleCachedApiCall$1.L$0;
                            ResultKt.throwOnFailure(obj6);
                            i3 = i19;
                            obj2 = obj11;
                            r32 = obj6;
                            if (!Intrinsics.areEqual(cachePolicy2, CachePolicy.CacheFirst.INSTANCE) && !(cachePolicy2 instanceof CachePolicy.ExpireIn) && !(cachePolicy2 instanceof CachePolicy.ExpireAt) && !Intrinsics.areEqual(cachePolicy2, CachePolicy.Refresh.INSTANCE)) {
                                if (Intrinsics.areEqual(cachePolicy2, CachePolicy.Never.INSTANCE)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                obj4 = obj2;
                                left = new Either.Right(r32);
                                Object obj102 = obj4;
                                r3 = obj102;
                                return r3.logOnException(left);
                            }
                            baseRepositoryImpl$handleCachedApiCall$1.L$0 = SpillingKt.nullOutSpilledVariable(cachePolicy2);
                            baseRepositoryImpl$handleCachedApiCall$1.L$1 = SpillingKt.nullOutSpilledVariable(retryPolicy3);
                            baseRepositoryImpl$handleCachedApiCall$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                            baseRepositoryImpl$handleCachedApiCall$1.L$3 = SpillingKt.nullOutSpilledVariable(cacheService2);
                            baseRepositoryImpl$handleCachedApiCall$1.L$4 = SpillingKt.nullOutSpilledVariable(function13);
                            baseRepositoryImpl$handleCachedApiCall$1.L$5 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl);
                            baseRepositoryImpl$handleCachedApiCall$1.L$6 = SpillingKt.nullOutSpilledVariable(retryPolicy4);
                            baseRepositoryImpl$handleCachedApiCall$1.L$7 = r32;
                            baseRepositoryImpl$handleCachedApiCall$1.L$8 = SpillingKt.nullOutSpilledVariable(r32);
                            baseRepositoryImpl$handleCachedApiCall$1.L$9 = obj2;
                            baseRepositoryImpl$handleCachedApiCall$1.I$0 = i3;
                            baseRepositoryImpl$handleCachedApiCall$1.I$1 = i9;
                            baseRepositoryImpl$handleCachedApiCall$1.I$2 = 0;
                            baseRepositoryImpl$handleCachedApiCall$1.label = 5;
                            if (cacheService2.set(str3, r32, baseRepositoryImpl$handleCachedApiCall$1) != coroutine_suspended) {
                                obj3 = r32;
                                obj5 = obj2;
                                r32 = obj3;
                                obj4 = obj5;
                                left = new Either.Right(r32);
                                Object obj1022 = obj4;
                                r3 = obj1022;
                                return r3.logOnException(left);
                            }
                            return coroutine_suspended;
                        }
                        int i20 = baseRepositoryImpl$handleCachedApiCall$1.I$6;
                        int i21 = baseRepositoryImpl$handleCachedApiCall$1.I$5;
                        int i22 = baseRepositoryImpl$handleCachedApiCall$1.I$4;
                        int i23 = baseRepositoryImpl$handleCachedApiCall$1.I$3;
                        i2 = baseRepositoryImpl$handleCachedApiCall$1.I$2;
                        i5 = baseRepositoryImpl$handleCachedApiCall$1.I$1;
                        i4 = baseRepositoryImpl$handleCachedApiCall$1.I$0;
                        baseRepositoryImpl2 = (BaseRepositoryImpl) baseRepositoryImpl$handleCachedApiCall$1.L$9;
                        Object obj12 = baseRepositoryImpl$handleCachedApiCall$1.L$8;
                        Object obj13 = baseRepositoryImpl$handleCachedApiCall$1.L$7;
                        retryPolicy5 = (RetryPolicy) baseRepositoryImpl$handleCachedApiCall$1.L$6;
                        baseRepositoryImpl = (BaseRepositoryImpl) baseRepositoryImpl$handleCachedApiCall$1.L$5;
                        function13 = (Function1) baseRepositoryImpl$handleCachedApiCall$1.L$4;
                        cacheService2 = (CacheService) baseRepositoryImpl$handleCachedApiCall$1.L$3;
                        str4 = (String) baseRepositoryImpl$handleCachedApiCall$1.L$2;
                        retryPolicy3 = (RetryPolicy) baseRepositoryImpl$handleCachedApiCall$1.L$1;
                        cachePolicy3 = (CachePolicy) baseRepositoryImpl$handleCachedApiCall$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj6);
                            retryPolicy8 = retryPolicy5;
                            c = 3;
                        } catch (Exception e3) {
                            e = e3;
                        }
                        BaseRepositoryImpl baseRepositoryImpl6 = baseRepositoryImpl2;
                        str5 = str4;
                        RetryPolicy retryPolicy11 = retryPolicy3;
                        CachePolicy cachePolicy6 = cachePolicy3;
                        CacheService cacheService4 = cacheService2;
                        Function1<? super Continuation<? super OutPut>, ? extends Object> function15 = function13;
                        BaseRepositoryImpl baseRepositoryImpl7 = baseRepositoryImpl;
                        RetryPolicy retryPolicy12 = retryPolicy8;
                        Object obj14 = obj13;
                        try {
                        } catch (Exception e4) {
                            e = e4;
                            retryPolicy5 = retryPolicy12;
                            baseRepositoryImpl = baseRepositoryImpl7;
                            function13 = function15;
                            cacheService2 = cacheService4;
                            cachePolicy3 = cachePolicy6;
                            retryPolicy3 = retryPolicy11;
                            str4 = str5;
                            baseRepositoryImpl2 = baseRepositoryImpl6;
                        }
                        Either.Right right2 = new Either.Right(obj14);
                        attempts = i5;
                        r3 = baseRepositoryImpl6;
                        i3 = i4;
                        retryPolicy4 = retryPolicy12;
                        baseRepositoryImpl = baseRepositoryImpl7;
                        function13 = function15;
                        cacheService2 = cacheService4;
                        str3 = str5;
                        cachePolicy2 = cachePolicy6;
                        retryPolicy3 = retryPolicy11;
                        left = right2;
                        if (!left.isRight()) {
                            left = null;
                        }
                        if (left == null) {
                            i2++;
                            if (i2 >= attempts) {
                                try {
                                } catch (Exception e5) {
                                    e = e5;
                                    str4 = str3;
                                    cachePolicy3 = cachePolicy2;
                                    baseRepositoryImpl2 = r3;
                                    i5 = attempts;
                                    retryPolicy5 = retryPolicy4;
                                    i4 = i3;
                                }
                                baseRepositoryImpl$handleCachedApiCall$1.L$0 = cachePolicy2;
                                baseRepositoryImpl$handleCachedApiCall$1.L$1 = SpillingKt.nullOutSpilledVariable(retryPolicy3);
                                baseRepositoryImpl$handleCachedApiCall$1.L$2 = str3;
                                baseRepositoryImpl$handleCachedApiCall$1.L$3 = cacheService2;
                                baseRepositoryImpl$handleCachedApiCall$1.L$4 = function13;
                                baseRepositoryImpl$handleCachedApiCall$1.L$5 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl);
                                baseRepositoryImpl$handleCachedApiCall$1.L$6 = SpillingKt.nullOutSpilledVariable(retryPolicy4);
                                baseRepositoryImpl$handleCachedApiCall$1.L$7 = r3;
                                baseRepositoryImpl$handleCachedApiCall$1.L$8 = null;
                                baseRepositoryImpl$handleCachedApiCall$1.L$9 = null;
                                baseRepositoryImpl$handleCachedApiCall$1.I$0 = i3;
                                baseRepositoryImpl$handleCachedApiCall$1.I$1 = attempts;
                                baseRepositoryImpl$handleCachedApiCall$1.I$2 = i2;
                                baseRepositoryImpl$handleCachedApiCall$1.I$3 = i2;
                                baseRepositoryImpl$handleCachedApiCall$1.I$4 = 0;
                                baseRepositoryImpl$handleCachedApiCall$1.I$5 = 0;
                                baseRepositoryImpl$handleCachedApiCall$1.label = 2;
                                Object invoke = function13.invoke(baseRepositoryImpl$handleCachedApiCall$1);
                                if (invoke != coroutine_suspended) {
                                    CachePolicy cachePolicy7 = cachePolicy2;
                                    str5 = str3;
                                    cachePolicy3 = cachePolicy7;
                                    baseRepositoryImpl4 = r3;
                                    retryPolicy7 = retryPolicy4;
                                    i5 = attempts;
                                    baseRepositoryImpl3 = baseRepositoryImpl;
                                    retryPolicy6 = retryPolicy3;
                                    i7 = 0;
                                    i6 = 0;
                                    i4 = i3;
                                    obj = invoke;
                                    i8 = i2;
                                    try {
                                    } catch (Exception e6) {
                                        e = e6;
                                        c = 3;
                                    }
                                    if (!Intrinsics.areEqual(cachePolicy3, CachePolicy.CacheFirst.INSTANCE)) {
                                        try {
                                        } catch (Exception e7) {
                                            e = e7;
                                            String str7 = str5;
                                            baseRepositoryImpl2 = baseRepositoryImpl4;
                                            str4 = str7;
                                            retryPolicy5 = retryPolicy7;
                                            baseRepositoryImpl = baseRepositoryImpl3;
                                            retryPolicy3 = retryPolicy6;
                                        }
                                        if (!(cachePolicy3 instanceof CachePolicy.ExpireIn) && !(cachePolicy3 instanceof CachePolicy.ExpireAt) && !Intrinsics.areEqual(cachePolicy3, CachePolicy.Refresh.INSTANCE)) {
                                            if (!Intrinsics.areEqual(cachePolicy3, CachePolicy.Never.INSTANCE)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            retryPolicy12 = retryPolicy7;
                                            cachePolicy6 = cachePolicy3;
                                            baseRepositoryImpl6 = baseRepositoryImpl4;
                                            c = 3;
                                            retryPolicy11 = retryPolicy6;
                                            cacheService4 = cacheService2;
                                            function15 = function13;
                                            baseRepositoryImpl7 = baseRepositoryImpl3;
                                            obj14 = obj;
                                            Either.Right right22 = new Either.Right(obj14);
                                            attempts = i5;
                                            r3 = baseRepositoryImpl6;
                                            i3 = i4;
                                            retryPolicy4 = retryPolicy12;
                                            baseRepositoryImpl = baseRepositoryImpl7;
                                            function13 = function15;
                                            cacheService2 = cacheService4;
                                            str3 = str5;
                                            cachePolicy2 = cachePolicy6;
                                            retryPolicy3 = retryPolicy11;
                                            left = right22;
                                            if (!left.isRight()) {
                                            }
                                            if (left == null) {
                                            }
                                        }
                                    }
                                    baseRepositoryImpl$handleCachedApiCall$1.L$0 = cachePolicy3;
                                    baseRepositoryImpl$handleCachedApiCall$1.L$1 = SpillingKt.nullOutSpilledVariable(retryPolicy6);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$2 = str5;
                                    baseRepositoryImpl$handleCachedApiCall$1.L$3 = cacheService2;
                                    baseRepositoryImpl$handleCachedApiCall$1.L$4 = function13;
                                    baseRepositoryImpl$handleCachedApiCall$1.L$5 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl3);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$6 = SpillingKt.nullOutSpilledVariable(retryPolicy7);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$7 = obj;
                                    baseRepositoryImpl$handleCachedApiCall$1.L$8 = SpillingKt.nullOutSpilledVariable(obj);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$9 = baseRepositoryImpl4;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$0 = i4;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$1 = i5;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$2 = i2;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$3 = i8;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$4 = i7;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$5 = i6;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$6 = 0;
                                    c = 3;
                                    baseRepositoryImpl$handleCachedApiCall$1.label = 3;
                                    if (cacheService2.set(str5, obj, baseRepositoryImpl$handleCachedApiCall$1) != coroutine_suspended) {
                                        String str8 = str5;
                                        baseRepositoryImpl2 = baseRepositoryImpl4;
                                        str4 = str8;
                                        baseRepositoryImpl = baseRepositoryImpl3;
                                        retryPolicy3 = retryPolicy6;
                                        obj13 = obj;
                                        retryPolicy8 = retryPolicy7;
                                        BaseRepositoryImpl baseRepositoryImpl62 = baseRepositoryImpl2;
                                        str5 = str4;
                                        RetryPolicy retryPolicy112 = retryPolicy3;
                                        CachePolicy cachePolicy62 = cachePolicy3;
                                        CacheService cacheService42 = cacheService2;
                                        Function1<? super Continuation<? super OutPut>, ? extends Object> function152 = function13;
                                        BaseRepositoryImpl baseRepositoryImpl72 = baseRepositoryImpl;
                                        RetryPolicy retryPolicy122 = retryPolicy8;
                                        Object obj142 = obj13;
                                        Either.Right right222 = new Either.Right(obj142);
                                        attempts = i5;
                                        r3 = baseRepositoryImpl62;
                                        i3 = i4;
                                        retryPolicy4 = retryPolicy122;
                                        baseRepositoryImpl = baseRepositoryImpl72;
                                        function13 = function152;
                                        cacheService2 = cacheService42;
                                        str3 = str5;
                                        cachePolicy2 = cachePolicy62;
                                        retryPolicy3 = retryPolicy112;
                                        left = right222;
                                        if (!left.isRight()) {
                                        }
                                        if (left == null) {
                                        }
                                    }
                                }
                            } else {
                                baseRepositoryImpl$handleCachedApiCall$1.L$0 = cachePolicy2;
                                baseRepositoryImpl$handleCachedApiCall$1.L$1 = SpillingKt.nullOutSpilledVariable(retryPolicy3);
                                baseRepositoryImpl$handleCachedApiCall$1.L$2 = str3;
                                baseRepositoryImpl$handleCachedApiCall$1.L$3 = cacheService2;
                                baseRepositoryImpl$handleCachedApiCall$1.L$4 = SpillingKt.nullOutSpilledVariable(function13);
                                baseRepositoryImpl$handleCachedApiCall$1.L$5 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl);
                                baseRepositoryImpl$handleCachedApiCall$1.L$6 = SpillingKt.nullOutSpilledVariable(retryPolicy4);
                                baseRepositoryImpl$handleCachedApiCall$1.L$7 = r3;
                                baseRepositoryImpl$handleCachedApiCall$1.L$8 = null;
                                baseRepositoryImpl$handleCachedApiCall$1.L$9 = null;
                                baseRepositoryImpl$handleCachedApiCall$1.I$0 = i3;
                                baseRepositoryImpl$handleCachedApiCall$1.I$1 = 0;
                                baseRepositoryImpl$handleCachedApiCall$1.label = 4;
                                Object invoke2 = function13.invoke(baseRepositoryImpl$handleCachedApiCall$1);
                                if (invoke2 != coroutine_suspended) {
                                    obj2 = r3;
                                    r32 = invoke2;
                                    i9 = 0;
                                    if (!Intrinsics.areEqual(cachePolicy2, CachePolicy.CacheFirst.INSTANCE)) {
                                        if (Intrinsics.areEqual(cachePolicy2, CachePolicy.Never.INSTANCE)) {
                                        }
                                    }
                                    baseRepositoryImpl$handleCachedApiCall$1.L$0 = SpillingKt.nullOutSpilledVariable(cachePolicy2);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$1 = SpillingKt.nullOutSpilledVariable(retryPolicy3);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$3 = SpillingKt.nullOutSpilledVariable(cacheService2);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$4 = SpillingKt.nullOutSpilledVariable(function13);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$5 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$6 = SpillingKt.nullOutSpilledVariable(retryPolicy4);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$7 = r32;
                                    baseRepositoryImpl$handleCachedApiCall$1.L$8 = SpillingKt.nullOutSpilledVariable(r32);
                                    baseRepositoryImpl$handleCachedApiCall$1.L$9 = obj2;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$0 = i3;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$1 = i9;
                                    baseRepositoryImpl$handleCachedApiCall$1.I$2 = 0;
                                    baseRepositoryImpl$handleCachedApiCall$1.label = 5;
                                    if (cacheService2.set(str3, r32, baseRepositoryImpl$handleCachedApiCall$1) != coroutine_suspended) {
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        return r3.logOnException(left);
                        RetryPolicy retryPolicy13 = retryPolicy5;
                        attempts = i5;
                        r3 = baseRepositoryImpl2;
                        cachePolicy2 = cachePolicy3;
                        str3 = str4;
                        left = new Either.Left(this.apiExceptionMapper.mapFrom(e));
                        i3 = i4;
                        retryPolicy4 = retryPolicy13;
                        if (!left.isRight()) {
                        }
                        if (left == null) {
                        }
                        return r3.logOnException(left);
                    }
                    Function1<? super Continuation<? super OutPut>, ? extends Object> function16 = (Function1) baseRepositoryImpl$handleCachedApiCall$1.L$4;
                    CacheService cacheService5 = (CacheService) baseRepositoryImpl$handleCachedApiCall$1.L$3;
                    String str9 = (String) baseRepositoryImpl$handleCachedApiCall$1.L$2;
                    RetryPolicy retryPolicy14 = (RetryPolicy) baseRepositoryImpl$handleCachedApiCall$1.L$1;
                    CachePolicy cachePolicy8 = (CachePolicy) baseRepositoryImpl$handleCachedApiCall$1.L$0;
                    ResultKt.throwOnFailure(obj6);
                    function12 = function16;
                    cachePolicy4 = cachePolicy8;
                    cachedValue = obj6;
                    retryPolicy2 = retryPolicy14;
                    r32 = cacheService5;
                    str2 = str9;
                }
                right = (Either.Right) cachedValue;
                if (right == null) {
                    return right;
                }
                attempts = retryPolicy2.getAttempts();
                cachePolicy2 = cachePolicy4;
                baseRepositoryImpl = this;
                str3 = str2;
                cacheService2 = r32;
                retryPolicy3 = retryPolicy2;
                function13 = function12;
                i2 = 0;
                r3 = baseRepositoryImpl;
                retryPolicy4 = retryPolicy3;
                i3 = 0;
                if (i2 >= attempts) {
                }
                return coroutine_suspended;
            }
        }
        baseRepositoryImpl$handleCachedApiCall$1 = new BaseRepositoryImpl$handleCachedApiCall$1(this, continuation);
        Object obj62 = baseRepositoryImpl$handleCachedApiCall$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = baseRepositoryImpl$handleCachedApiCall$1.label;
        if (i != 0) {
        }
        right = (Either.Right) cachedValue;
        if (right == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00bd -> B:26:0x00cb). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.domain.repository.BaseRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <OutPut> Object handleApiCall(RetryPolicy retryPolicy, Function1<? super Continuation<? super OutPut>, ? extends Object> function1, Continuation<? super Either<? extends MfErrorEntity, ? extends OutPut>> continuation) {
        BaseRepositoryImpl$handleApiCall$1 baseRepositoryImpl$handleApiCall$1;
        int i;
        RetryPolicy retryPolicy2;
        Function1<? super Continuation<? super OutPut>, ? extends Object> function12;
        int attempts;
        BaseRepositoryImpl baseRepositoryImpl;
        BaseRepositoryImpl baseRepositoryImpl2;
        BaseRepositoryImpl$handleApiCall$1 baseRepositoryImpl$handleApiCall$12;
        int i2;
        int i3;
        RetryPolicy retryPolicy3;
        Either.Left left;
        BaseRepositoryImpl baseRepositoryImpl3;
        Either.Left left2;
        if (continuation instanceof BaseRepositoryImpl$handleApiCall$1) {
            baseRepositoryImpl$handleApiCall$1 = (BaseRepositoryImpl$handleApiCall$1) continuation;
            if ((baseRepositoryImpl$handleApiCall$1.label & Integer.MIN_VALUE) != 0) {
                baseRepositoryImpl$handleApiCall$1.label -= Integer.MIN_VALUE;
                Object obj = baseRepositoryImpl$handleApiCall$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = baseRepositoryImpl$handleApiCall$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    retryPolicy2 = retryPolicy;
                    function12 = function1;
                    attempts = retryPolicy.getAttempts();
                    baseRepositoryImpl = this;
                    baseRepositoryImpl2 = baseRepositoryImpl;
                    baseRepositoryImpl$handleApiCall$12 = baseRepositoryImpl$handleApiCall$1;
                    i2 = 0;
                    i3 = 0;
                    retryPolicy3 = retryPolicy2;
                    if (i2 < attempts) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = baseRepositoryImpl$handleApiCall$1.I$1;
                    int i5 = baseRepositoryImpl$handleApiCall$1.I$0;
                    baseRepositoryImpl3 = (BaseRepositoryImpl) baseRepositoryImpl$handleApiCall$1.L$4;
                    try {
                        ResultKt.throwOnFailure(obj);
                        left2 = new Either.Right(obj);
                    } catch (Exception e) {
                        e = e;
                        left2 = new Either.Left(this.apiExceptionMapper.mapFrom(e));
                        left = left2;
                        baseRepositoryImpl = baseRepositoryImpl3;
                        return baseRepositoryImpl.logOnException(left);
                    }
                    left = left2;
                    baseRepositoryImpl = baseRepositoryImpl3;
                    return baseRepositoryImpl.logOnException(left);
                }
                int i6 = baseRepositoryImpl$handleApiCall$1.I$5;
                int i7 = baseRepositoryImpl$handleApiCall$1.I$4;
                int i8 = baseRepositoryImpl$handleApiCall$1.I$3;
                int i9 = baseRepositoryImpl$handleApiCall$1.I$2;
                int i10 = baseRepositoryImpl$handleApiCall$1.I$1;
                int i11 = baseRepositoryImpl$handleApiCall$1.I$0;
                baseRepositoryImpl = (BaseRepositoryImpl) baseRepositoryImpl$handleApiCall$1.L$4;
                RetryPolicy retryPolicy4 = (RetryPolicy) baseRepositoryImpl$handleApiCall$1.L$3;
                BaseRepositoryImpl baseRepositoryImpl4 = (BaseRepositoryImpl) baseRepositoryImpl$handleApiCall$1.L$2;
                Function1<? super Continuation<? super OutPut>, ? extends Object> function13 = (Function1) baseRepositoryImpl$handleApiCall$1.L$1;
                RetryPolicy retryPolicy5 = (RetryPolicy) baseRepositoryImpl$handleApiCall$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    left = new Either.Left(this.apiExceptionMapper.mapFrom(e2));
                }
                left = new Either.Right(obj);
                int i12 = i11;
                baseRepositoryImpl$handleApiCall$12 = baseRepositoryImpl$handleApiCall$1;
                retryPolicy3 = retryPolicy5;
                baseRepositoryImpl2 = baseRepositoryImpl4;
                attempts = i10;
                function12 = function13;
                i3 = i12;
                if (!left.isRight()) {
                    left = null;
                }
                if (left == null) {
                    int i13 = i9 + 1;
                    retryPolicy2 = retryPolicy4;
                    i2 = i13;
                    if (i2 < attempts) {
                        try {
                            baseRepositoryImpl$handleApiCall$12.L$0 = SpillingKt.nullOutSpilledVariable(retryPolicy3);
                            baseRepositoryImpl$handleApiCall$12.L$1 = SpillingKt.nullOutSpilledVariable(function12);
                            baseRepositoryImpl$handleApiCall$12.L$2 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl2);
                            baseRepositoryImpl$handleApiCall$12.L$3 = SpillingKt.nullOutSpilledVariable(retryPolicy2);
                            baseRepositoryImpl$handleApiCall$12.L$4 = baseRepositoryImpl;
                            baseRepositoryImpl$handleApiCall$12.I$0 = i3;
                            baseRepositoryImpl$handleApiCall$12.I$1 = 0;
                            baseRepositoryImpl$handleApiCall$12.label = 2;
                            obj = function12.invoke(baseRepositoryImpl$handleApiCall$12);
                        } catch (Exception e3) {
                            e = e3;
                            baseRepositoryImpl3 = baseRepositoryImpl;
                            left2 = new Either.Left(this.apiExceptionMapper.mapFrom(e));
                            left = left2;
                            baseRepositoryImpl = baseRepositoryImpl3;
                            return baseRepositoryImpl.logOnException(left);
                        }
                        if (obj != coroutine_suspended) {
                            baseRepositoryImpl3 = baseRepositoryImpl;
                            left2 = new Either.Right(obj);
                            left = left2;
                            baseRepositoryImpl = baseRepositoryImpl3;
                        }
                    } else {
                        try {
                        } catch (Exception e4) {
                            BaseRepositoryImpl baseRepositoryImpl5 = baseRepositoryImpl2;
                            retryPolicy5 = retryPolicy3;
                            baseRepositoryImpl$handleApiCall$1 = baseRepositoryImpl$handleApiCall$12;
                            i11 = i3;
                            function13 = function12;
                            i10 = attempts;
                            baseRepositoryImpl4 = baseRepositoryImpl5;
                            int i14 = i2;
                            retryPolicy4 = retryPolicy2;
                            i9 = i14;
                            left = new Either.Left(this.apiExceptionMapper.mapFrom(e4));
                        }
                        baseRepositoryImpl$handleApiCall$12.L$0 = SpillingKt.nullOutSpilledVariable(retryPolicy3);
                        baseRepositoryImpl$handleApiCall$12.L$1 = function12;
                        baseRepositoryImpl$handleApiCall$12.L$2 = SpillingKt.nullOutSpilledVariable(baseRepositoryImpl2);
                        baseRepositoryImpl$handleApiCall$12.L$3 = SpillingKt.nullOutSpilledVariable(retryPolicy2);
                        baseRepositoryImpl$handleApiCall$12.L$4 = baseRepositoryImpl;
                        baseRepositoryImpl$handleApiCall$12.I$0 = i3;
                        baseRepositoryImpl$handleApiCall$12.I$1 = attempts;
                        baseRepositoryImpl$handleApiCall$12.I$2 = i2;
                        baseRepositoryImpl$handleApiCall$12.I$3 = i2;
                        baseRepositoryImpl$handleApiCall$12.I$4 = 0;
                        baseRepositoryImpl$handleApiCall$12.I$5 = 0;
                        baseRepositoryImpl$handleApiCall$12.label = 1;
                        obj = function12.invoke(baseRepositoryImpl$handleApiCall$12);
                        if (obj != coroutine_suspended) {
                            BaseRepositoryImpl baseRepositoryImpl6 = baseRepositoryImpl2;
                            retryPolicy5 = retryPolicy3;
                            baseRepositoryImpl$handleApiCall$1 = baseRepositoryImpl$handleApiCall$12;
                            i11 = i3;
                            function13 = function12;
                            i10 = attempts;
                            baseRepositoryImpl4 = baseRepositoryImpl6;
                            int i15 = i2;
                            retryPolicy4 = retryPolicy2;
                            i9 = i15;
                            left = new Either.Right(obj);
                            int i122 = i11;
                            baseRepositoryImpl$handleApiCall$12 = baseRepositoryImpl$handleApiCall$1;
                            retryPolicy3 = retryPolicy5;
                            baseRepositoryImpl2 = baseRepositoryImpl4;
                            attempts = i10;
                            function12 = function13;
                            i3 = i122;
                            if (!left.isRight()) {
                            }
                            if (left == null) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                return baseRepositoryImpl.logOnException(left);
            }
        }
        baseRepositoryImpl$handleApiCall$1 = new BaseRepositoryImpl$handleApiCall$1(this, continuation);
        Object obj2 = baseRepositoryImpl$handleApiCall$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = baseRepositoryImpl$handleApiCall$1.label;
        if (i != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <OutPut> Object getCachedValue(CachePolicy cachePolicy, CacheService<OutPut> cacheService, String str, Continuation<? super Either.Right<? extends OutPut>> continuation) {
        BaseRepositoryImpl$getCachedValue$1 baseRepositoryImpl$getCachedValue$1;
        Object obj;
        int i;
        if (continuation instanceof BaseRepositoryImpl$getCachedValue$1) {
            baseRepositoryImpl$getCachedValue$1 = (BaseRepositoryImpl$getCachedValue$1) continuation;
            if ((baseRepositoryImpl$getCachedValue$1.label & Integer.MIN_VALUE) != 0) {
                baseRepositoryImpl$getCachedValue$1.label -= Integer.MIN_VALUE;
                obj = baseRepositoryImpl$getCachedValue$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = baseRepositoryImpl$getCachedValue$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(cachePolicy, CachePolicy.CacheFirst.INSTANCE) || (cachePolicy instanceof CachePolicy.ExpireAt) || (cachePolicy instanceof CachePolicy.ExpireIn)) {
                        baseRepositoryImpl$getCachedValue$1.L$0 = SpillingKt.nullOutSpilledVariable(cachePolicy);
                        baseRepositoryImpl$getCachedValue$1.L$1 = SpillingKt.nullOutSpilledVariable(cacheService);
                        baseRepositoryImpl$getCachedValue$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
                        baseRepositoryImpl$getCachedValue$1.label = 1;
                        obj = cacheService.get(str, cachePolicy, baseRepositoryImpl$getCachedValue$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (Intrinsics.areEqual(cachePolicy, CachePolicy.Refresh.INSTANCE) || Intrinsics.areEqual(cachePolicy, CachePolicy.Never.INSTANCE)) {
                            return null;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (obj == null) {
                    return new Either.Right(obj);
                }
                return null;
            }
        }
        baseRepositoryImpl$getCachedValue$1 = new BaseRepositoryImpl$getCachedValue$1(this, continuation);
        obj = baseRepositoryImpl$getCachedValue$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = baseRepositoryImpl$getCachedValue$1.label;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    private final <OutPut> OutPut retry(RetryPolicy retryPolicy, Function1<? super OutPut, Boolean> condition, Function0<? extends OutPut> block) {
        int attempts = retryPolicy.getAttempts();
        for (int i = 0; i < attempts; i++) {
            OutPut invoke = block.invoke();
            if (!condition.invoke(invoke).booleanValue()) {
                invoke = (OutPut) null;
            }
            if (invoke != null) {
                return (OutPut) invoke;
            }
        }
        return block.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <Output> Either<MfErrorEntity, Output> logOnException(Either<? extends MfErrorEntity, ? extends Output> either) {
        if (either instanceof Either.Left) {
            this.errorTracker.trackError((MfErrorEntity) ((Either.Left) either).getValue());
        }
        return either;
    }
}
