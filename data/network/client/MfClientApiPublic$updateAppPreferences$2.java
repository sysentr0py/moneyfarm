package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.service.MfApiPublic;
import com.moneyfarm.data.publicApi.AppPreferences;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClientApiPublic.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/publicApi/AppPreferences;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientApiPublic$updateAppPreferences$2", f = "MfClientApiPublic.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MfClientApiPublic$updateAppPreferences$2 extends SuspendLambda implements Function1<Continuation<? super AppPreferences>, Object> {
    final /* synthetic */ Map<String, String> $params;
    int label;
    final /* synthetic */ MfClientApiPublic this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfClientApiPublic$updateAppPreferences$2(MfClientApiPublic mfClientApiPublic, Map<String, String> map, Continuation<? super MfClientApiPublic$updateAppPreferences$2> continuation) {
        super(1, continuation);
        this.this$0 = mfClientApiPublic;
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MfClientApiPublic$updateAppPreferences$2(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AppPreferences> continuation) {
        return ((MfClientApiPublic$updateAppPreferences$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfApiPublic mfApiPublic;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        mfApiPublic = this.this$0.api;
        this.label = 1;
        Object updateAppPreferences = mfApiPublic.updateAppPreferences(this.$params, this);
        return updateAppPreferences == coroutine_suspended ? coroutine_suspended : updateAppPreferences;
    }
}
