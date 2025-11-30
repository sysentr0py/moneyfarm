package com.moneyfarm.data.network.client;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.InAppCuratedContent;
import com.moneyfarm.data.network.service.MfApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClient.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/data/legacy/InAppCuratedContent;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClient$getCuratedContents$2", f = "MfClient.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MfClient$getCuratedContents$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends InAppCuratedContent>>, Object> {
    int label;
    final /* synthetic */ MfClient this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfClient$getCuratedContents$2(MfClient mfClient, Continuation<? super MfClient$getCuratedContents$2> continuation) {
        super(1, continuation);
        this.this$0 = mfClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MfClient$getCuratedContents$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends InAppCuratedContent>> continuation) {
        return invoke2((Continuation<? super List<InAppCuratedContent>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<InAppCuratedContent>> continuation) {
        return ((MfClient$getCuratedContents$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfApi mfApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfApi = this.this$0.api;
            this.label = 1;
            obj = mfApi.getCuratedContents(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InAppCuratedContent.Response response = (InAppCuratedContent.Response) obj;
        if (response != null) {
            return response.getItems();
        }
        return null;
    }
}
