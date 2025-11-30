package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Message;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfPagingSource.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003Ba\u0012X\u0010\u0005\u001aT\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0096@¢\u0006\u0002\u0010\u0016J#\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0002\u0010\u001aRb\u0010\u0005\u001aT\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/core/utils/MfPagingSource;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroidx/paging/PagingSource;", "", "apiCall", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "pageSize", MessageType.PAGE, "Lkotlin/coroutines/Continuation;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", "load", "Landroidx/paging/PagingSource$LoadResult;", Message.JsonKeys.PARAMS, "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefreshKey", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfPagingSource<T> extends PagingSource<Integer, T> {
    public static final int $stable = 8;
    private final Function3<Integer, Integer, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<T>>>, Object> apiCall;

    /* JADX WARN: Multi-variable type inference failed */
    public MfPagingSource(Function3<? super Integer, ? super Integer, ? super Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<T>>>, ? extends Object> apiCall) {
        Intrinsics.checkNotNullParameter(apiCall, "apiCall");
        this.apiCall = apiCall;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // androidx.paging.PagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object load(PagingSource.LoadParams<Integer> loadParams, Continuation<? super PagingSource.LoadResult<Integer, T>> continuation) {
        MfPagingSource$load$1 mfPagingSource$load$1;
        int i;
        int i2;
        int i3;
        Either either;
        if (continuation instanceof MfPagingSource$load$1) {
            mfPagingSource$load$1 = (MfPagingSource$load$1) continuation;
            if ((mfPagingSource$load$1.label & Integer.MIN_VALUE) != 0) {
                mfPagingSource$load$1.label -= Integer.MIN_VALUE;
                Object obj = mfPagingSource$load$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfPagingSource$load$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Integer key = loadParams.getKey();
                    int intValue = key != null ? key.intValue() : 0;
                    int loadSize = loadParams.getLoadSize();
                    Function3<Integer, Integer, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<T>>>, Object> function3 = this.apiCall;
                    Integer boxInt = Boxing.boxInt(loadSize);
                    Integer boxInt2 = Boxing.boxInt(intValue);
                    mfPagingSource$load$1.L$0 = SpillingKt.nullOutSpilledVariable(loadParams);
                    mfPagingSource$load$1.I$0 = intValue;
                    mfPagingSource$load$1.I$1 = loadSize;
                    mfPagingSource$load$1.label = 1;
                    Object invoke = function3.invoke(boxInt, boxInt2, mfPagingSource$load$1);
                    if (invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = intValue;
                    obj = invoke;
                    i3 = loadSize;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = mfPagingSource$load$1.I$1;
                    i2 = mfPagingSource$load$1.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getValue();
                    int i4 = i2 + i3;
                    return new PagingSource.LoadResult.Page(paginateEntity.getItems(), i2 != 0 ? Boxing.boxInt(i2 - i3) : null, i4 >= paginateEntity.getTotalItems() ? null : Boxing.boxInt(i4));
                }
                if (either instanceof Either.Left) {
                    return new PagingSource.LoadResult.Error(((MfErrorEntity) ((Either.Left) either).getValue()).getCause());
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        mfPagingSource$load$1 = new MfPagingSource$load$1(this, continuation);
        Object obj2 = mfPagingSource$load$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfPagingSource$load$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.paging.PagingSource
    public Integer getRefreshKey(PagingState<Integer, T> state) {
        Integer nextKey;
        Integer prevKey;
        Intrinsics.checkNotNullParameter(state, "state");
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition != null) {
            int intValue = anchorPosition.intValue();
            PagingSource.LoadResult.Page<Integer, T> closestPageToPosition = state.closestPageToPosition(intValue);
            if (closestPageToPosition != null && (prevKey = closestPageToPosition.getPrevKey()) != null) {
                return Integer.valueOf(prevKey.intValue() + state.getConfig().pageSize);
            }
            PagingSource.LoadResult.Page<Integer, T> closestPageToPosition2 = state.closestPageToPosition(intValue);
            if (closestPageToPosition2 != null && (nextKey = closestPageToPosition2.getNextKey()) != null) {
                return Integer.valueOf(nextKey.intValue() - state.getConfig().pageSize);
            }
        }
        return null;
    }
}
