package com.moneyfarm.domain.cache;

import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: MemoryCacheService.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0010J \u0010\u0011\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/domain/cache/MemoryCacheService;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Lcom/moneyfarm/domain/cache/CacheService;", "<init>", "()V", "mMutex", "Lkotlinx/coroutines/sync/Mutex;", "mValueMap", "", "", "Lcom/moneyfarm/domain/cache/CacheItem;", XmlAnimatorParser_androidKt.TagSet, "", "key", "value", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/lang/String;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MemoryCacheService<V> implements CacheService<V> {
    private final Mutex mMutex = MutexKt.Mutex$default(false, 1, null);
    private Map<String, CacheItem<V>> mValueMap = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.cache.CacheService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object set(String str, V v, Continuation<? super Unit> continuation) {
        MemoryCacheService$set$1 memoryCacheService$set$1;
        int i;
        Mutex mutex;
        try {
            if (continuation instanceof MemoryCacheService$set$1) {
                memoryCacheService$set$1 = (MemoryCacheService$set$1) continuation;
                if ((memoryCacheService$set$1.label & Integer.MIN_VALUE) != 0) {
                    memoryCacheService$set$1.label -= Integer.MIN_VALUE;
                    Object obj = memoryCacheService$set$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = memoryCacheService$set$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        mutex = this.mMutex;
                        memoryCacheService$set$1.L$0 = str;
                        memoryCacheService$set$1.L$1 = v;
                        memoryCacheService$set$1.L$2 = mutex;
                        memoryCacheService$set$1.I$0 = 0;
                        memoryCacheService$set$1.label = 1;
                        if (mutex.lock(null, memoryCacheService$set$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = memoryCacheService$set$1.I$0;
                        Mutex mutex2 = (Mutex) memoryCacheService$set$1.L$2;
                        v = (V) memoryCacheService$set$1.L$1;
                        String str2 = (String) memoryCacheService$set$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutex = mutex2;
                        str = str2;
                    }
                    this.mValueMap.put(str, new CacheItem<>(v, 0L, 2, null));
                    return Unit.INSTANCE;
                }
            }
            this.mValueMap.put(str, new CacheItem<>(v, 0L, 2, null));
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
        memoryCacheService$set$1 = new MemoryCacheService$set$1(this, continuation);
        Object obj2 = memoryCacheService$set$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = memoryCacheService$set$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:11:0x005a, B:13:0x0064, B:17:0x0073, B:22:0x006b), top: B:10:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.cache.CacheService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object get(String str, CachePolicy cachePolicy, Continuation<? super V> continuation) {
        MemoryCacheService$get$1 memoryCacheService$get$1;
        int i;
        Mutex mutex;
        CacheItem<V> cacheItem;
        V v;
        try {
            if (continuation instanceof MemoryCacheService$get$1) {
                memoryCacheService$get$1 = (MemoryCacheService$get$1) continuation;
                if ((memoryCacheService$get$1.label & Integer.MIN_VALUE) != 0) {
                    memoryCacheService$get$1.label -= Integer.MIN_VALUE;
                    Object obj = memoryCacheService$get$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = memoryCacheService$get$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        mutex = this.mMutex;
                        memoryCacheService$get$1.L$0 = str;
                        memoryCacheService$get$1.L$1 = cachePolicy;
                        memoryCacheService$get$1.L$2 = mutex;
                        memoryCacheService$get$1.I$0 = 0;
                        memoryCacheService$get$1.label = 1;
                        if (mutex.lock(null, memoryCacheService$get$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = memoryCacheService$get$1.I$0;
                        Mutex mutex2 = (Mutex) memoryCacheService$get$1.L$2;
                        cachePolicy = (CachePolicy) memoryCacheService$get$1.L$1;
                        String str2 = (String) memoryCacheService$get$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutex = mutex2;
                        str = str2;
                    }
                    cacheItem = this.mValueMap.get(str);
                    if (cacheItem != null) {
                        if (!cacheItem.isValid(cachePolicy)) {
                            this.mValueMap.remove(str);
                            cacheItem = null;
                        }
                        if (cacheItem != null) {
                            v = cacheItem.getValue();
                            return v;
                        }
                    }
                    v = null;
                    return v;
                }
            }
            cacheItem = this.mValueMap.get(str);
            if (cacheItem != null) {
            }
            v = null;
            return v;
        } finally {
            mutex.unlock(null);
        }
        memoryCacheService$get$1 = new MemoryCacheService$get$1(this, continuation);
        Object obj2 = memoryCacheService$get$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = memoryCacheService$get$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.cache.CacheService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object clear(Continuation<? super Unit> continuation) {
        MemoryCacheService$clear$1 memoryCacheService$clear$1;
        int i;
        Mutex mutex;
        try {
            if (continuation instanceof MemoryCacheService$clear$1) {
                memoryCacheService$clear$1 = (MemoryCacheService$clear$1) continuation;
                if ((memoryCacheService$clear$1.label & Integer.MIN_VALUE) != 0) {
                    memoryCacheService$clear$1.label -= Integer.MIN_VALUE;
                    Object obj = memoryCacheService$clear$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = memoryCacheService$clear$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Mutex mutex2 = this.mMutex;
                        memoryCacheService$clear$1.L$0 = mutex2;
                        memoryCacheService$clear$1.I$0 = 0;
                        memoryCacheService$clear$1.label = 1;
                        if (mutex2.lock(null, memoryCacheService$clear$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = mutex2;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = memoryCacheService$clear$1.I$0;
                        mutex = (Mutex) memoryCacheService$clear$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.mValueMap.clear();
                    return Unit.INSTANCE;
                }
            }
            this.mValueMap.clear();
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
        memoryCacheService$clear$1 = new MemoryCacheService$clear$1(this, continuation);
        Object obj2 = memoryCacheService$clear$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = memoryCacheService$clear$1.label;
        if (i != 0) {
        }
    }
}
