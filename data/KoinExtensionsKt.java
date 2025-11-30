package com.moneyfarm.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.cache.CacheService;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* compiled from: KoinExtensions.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b\u001a\u0011\u0010\u0004\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\u0086\b\u001ai\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b0\u0007\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b25\b\b\u0010\f\u001a/\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b0\rj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b`\u0011¢\u0006\u0002\b\u0010H\u0086\bø\u0001\u0000\u001a:\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u000e2\u0016\b\n\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015H\u0086\bø\u0001\u0000\u001a\u000e\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019"}, d2 = {"named", "Lorg/koin/core/qualifier/StringQualifier;", ExifInterface.GPS_DIRECTION_TRUE, "", "name", "", "singleStoreService", "Lorg/koin/core/definition/KoinDefinition;", "Lcom/moneyfarm/domain/cache/CacheService;", "Lorg/koin/core/module/Module;", "createdAtStart", "", "definition", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "Lkotlin/ExtensionFunctionType;", "Lorg/koin/core/definition/Definition;", "getStoreService", "parameters", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersDefinition;", "clearStoreServices", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class KoinExtensionsKt {
    public static final /* synthetic */ <T> String name() {
        Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
        Object obj = null;
        obj.toString();
        throw null;
    }

    public static /* synthetic */ KoinDefinition singleStoreService$default(Module module, boolean z, Function2 definition, int i, Object obj) {
        Intrinsics.checkNotNullParameter(module, "<this>");
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
        Object obj2 = null;
        obj2.toString();
        throw null;
    }

    public static final /* synthetic */ <T> CacheService<T> getStoreService(Scope scope, Function0<? extends ParametersHolder> function0) {
        Intrinsics.checkNotNullParameter(scope, "<this>");
        Reflection.getOrCreateKotlinClass(CacheService.class);
        Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
        Object obj = null;
        obj.toString();
        throw null;
    }

    public static /* synthetic */ CacheService getStoreService$default(Scope scope, Function0 function0, int i, Object obj) {
        Intrinsics.checkNotNullParameter(scope, "<this>");
        Reflection.getOrCreateKotlinClass(CacheService.class);
        Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
        Object obj2 = null;
        obj2.toString();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object clearStoreServices(Continuation<? super Unit> continuation) {
        KoinExtensionsKt$clearStoreServices$1 koinExtensionsKt$clearStoreServices$1;
        int i;
        Iterable iterable;
        Iterator it;
        int i2;
        if (continuation instanceof KoinExtensionsKt$clearStoreServices$1) {
            koinExtensionsKt$clearStoreServices$1 = (KoinExtensionsKt$clearStoreServices$1) continuation;
            if ((koinExtensionsKt$clearStoreServices$1.label & Integer.MIN_VALUE) != 0) {
                koinExtensionsKt$clearStoreServices$1.label -= Integer.MIN_VALUE;
                Object obj = koinExtensionsKt$clearStoreServices$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = koinExtensionsKt$clearStoreServices$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List all = KoinPlatformTools.INSTANCE.defaultContext().get().getScopeRegistry().getRootScope().getAll(Reflection.getOrCreateKotlinClass(CacheService.class));
                    iterable = all;
                    it = all.iterator();
                    i2 = 0;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = koinExtensionsKt$clearStoreServices$1.I$1;
                    i2 = koinExtensionsKt$clearStoreServices$1.I$0;
                    Object obj2 = koinExtensionsKt$clearStoreServices$1.L$2;
                    it = (Iterator) koinExtensionsKt$clearStoreServices$1.L$1;
                    iterable = (Iterable) koinExtensionsKt$clearStoreServices$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    CacheService cacheService = (CacheService) next;
                    koinExtensionsKt$clearStoreServices$1.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
                    koinExtensionsKt$clearStoreServices$1.L$1 = it;
                    koinExtensionsKt$clearStoreServices$1.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    koinExtensionsKt$clearStoreServices$1.L$3 = SpillingKt.nullOutSpilledVariable(cacheService);
                    koinExtensionsKt$clearStoreServices$1.I$0 = i2;
                    koinExtensionsKt$clearStoreServices$1.I$1 = 0;
                    koinExtensionsKt$clearStoreServices$1.label = 1;
                    if (cacheService.clear(koinExtensionsKt$clearStoreServices$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        koinExtensionsKt$clearStoreServices$1 = new KoinExtensionsKt$clearStoreServices$1(continuation);
        Object obj3 = koinExtensionsKt$clearStoreServices$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = koinExtensionsKt$clearStoreServices$1.label;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ <T> StringQualifier named() {
        Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
        Object obj = null;
        obj.toString();
        throw null;
    }

    public static final /* synthetic */ <T> KoinDefinition<CacheService<T>> singleStoreService(Module module, boolean z, Function2<? super Scope, ? super ParametersHolder, ? extends CacheService<T>> definition) {
        Intrinsics.checkNotNullParameter(module, "<this>");
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
        Object obj = null;
        obj.toString();
        throw null;
    }
}
