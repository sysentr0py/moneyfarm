package com.moneyfarm.data.network;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.data.network.client.NetworkExtensionKt;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.utils.ApiResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import retrofit2.HttpException;
import retrofit2.Response;

/* compiled from: AbsMfClient.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\n\b\u0000\u0010\u0004*\u0004\u0018\u00010\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0096@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/network/AbsMfClient;", "", "handleApiCall", "Lcom/moneyfarm/data/utils/ApiResult;", ExifInterface.GPS_DIRECTION_TRUE, "apiBlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface AbsMfClient {
    default <T> Object handleApiCall(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super ApiResult<? extends T>> continuation) {
        return handleApiCall$suspendImpl(this, function1, continuation);
    }

    /* compiled from: AbsMfClient.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static <T> Object handleApiCall(AbsMfClient absMfClient, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super ApiResult<? extends T>> continuation) {
            return AbsMfClient.super.handleApiCall(function1, continuation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ <T> Object handleApiCall$suspendImpl(AbsMfClient absMfClient, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super ApiResult<? extends T>> continuation) {
        AbsMfClient$handleApiCall$1 absMfClient$handleApiCall$1;
        int i;
        MfError handleFailure;
        try {
            if (continuation instanceof AbsMfClient$handleApiCall$1) {
                absMfClient$handleApiCall$1 = (AbsMfClient$handleApiCall$1) continuation;
                if ((absMfClient$handleApiCall$1.label & Integer.MIN_VALUE) != 0) {
                    absMfClient$handleApiCall$1.label -= Integer.MIN_VALUE;
                    Object obj = absMfClient$handleApiCall$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = absMfClient$handleApiCall$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        absMfClient$handleApiCall$1.L$0 = SpillingKt.nullOutSpilledVariable(absMfClient);
                        absMfClient$handleApiCall$1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
                        absMfClient$handleApiCall$1.label = 1;
                        obj = function1.invoke(absMfClient$handleApiCall$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return new ApiResult.Success(obj);
                }
            }
            if (i != 0) {
            }
            return new ApiResult.Success(obj);
        } catch (Exception e) {
            if (e instanceof HttpException) {
                MfError.Companion companion = MfError.INSTANCE;
                Response<?> response = ((HttpException) e).response();
                if (!(response instanceof Response)) {
                    response = null;
                }
                handleFailure = companion.parse(null, response);
            } else {
                handleFailure = NetworkExtensionKt.handleFailure(e);
            }
            return new ApiResult.Error(handleFailure);
        }
        absMfClient$handleApiCall$1 = new AbsMfClient$handleApiCall$1(absMfClient, continuation);
        Object obj2 = absMfClient$handleApiCall$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = absMfClient$handleApiCall$1.label;
    }
}
