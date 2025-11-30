package com.moneyfarm.data.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ApiResult.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.utils.ApiResult", f = "ApiResult.kt", i = {0, 0, 0}, l = {29}, m = "tap", n = {"block", OnfidoLauncher.KEY_RESULT, "$i$a$-also-ApiResult$tap$2"}, s = {"L$0", "L$2", "I$0"})
/* loaded from: classes9.dex */
public final class ApiResult$tap$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ApiResult<T> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ApiResult$tap$1(ApiResult<? extends T> apiResult, Continuation<? super ApiResult$tap$1> continuation) {
        super(continuation);
        this.this$0 = apiResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.tap(null, this);
    }
}
