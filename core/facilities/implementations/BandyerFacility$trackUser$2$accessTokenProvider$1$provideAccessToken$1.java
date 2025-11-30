package com.moneyfarm.core.facilities.implementations;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.VideoCallParams;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BandyerFacility.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$accessTokenProvider$1$provideAccessToken$1", f = "BandyerFacility.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class BandyerFacility$trackUser$2$accessTokenProvider$1$provideAccessToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ BandyerFacility this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BandyerFacility$trackUser$2$accessTokenProvider$1$provideAccessToken$1(BandyerFacility bandyerFacility, Continuation<? super BandyerFacility$trackUser$2$accessTokenProvider$1$provideAccessToken$1> continuation) {
        super(2, continuation);
        this.this$0 = bandyerFacility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BandyerFacility$trackUser$2$accessTokenProvider$1$provideAccessToken$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BandyerFacility$trackUser$2$accessTokenProvider$1$provideAccessToken$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object trackUser$fetchVideoCallParams;
        BandyerFacility bandyerFacility;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BandyerFacility bandyerFacility2 = this.this$0;
            this.L$0 = bandyerFacility2;
            this.label = 1;
            trackUser$fetchVideoCallParams = BandyerFacility.trackUser$fetchVideoCallParams(bandyerFacility2, this);
            if (trackUser$fetchVideoCallParams == coroutine_suspended) {
                return coroutine_suspended;
            }
            bandyerFacility = bandyerFacility2;
            obj = trackUser$fetchVideoCallParams;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bandyerFacility = (BandyerFacility) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        bandyerFacility.setMCachedParams((VideoCallParams) obj);
        return Unit.INSTANCE;
    }
}
