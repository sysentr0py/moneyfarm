package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOReview;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$refreshTransfers$1", f = "TOReviewViewModel.kt", i = {}, l = {b.k}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOReviewViewModel$refreshTransfers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TOReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOReviewViewModel$refreshTransfers$1(TOReviewViewModel tOReviewViewModel, Continuation<? super TOReviewViewModel$refreshTransfers$1> continuation) {
        super(2, continuation);
        this.this$0 = tOReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOReviewViewModel$refreshTransfers$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOReviewViewModel$refreshTransfers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SippRepository sippRepository;
        Channel channel;
        Channel channel2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sippRepository = this.this$0.sippRepository;
            this.label = 1;
            obj = sippRepository.getSippTransfersInCurrentSession(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        TOReviewViewModel tOReviewViewModel = this.this$0;
        if (either.isLeft()) {
            tOReviewViewModel._state.setValue(TOReview.State.copy$default((TOReview.State) tOReviewViewModel._state.getValue(), null, false, false, false, 13, null));
            channel2 = tOReviewViewModel._navigationEvent;
            channel2.mo9388trySendJP2dKIU(new TransferOnlyRoute.Error(TransferOnlyRoute.RETRY_DELETE_REFRESH));
        }
        TOReviewViewModel tOReviewViewModel2 = this.this$0;
        if (either.isRight()) {
            List list = (List) ((Either.Right) either).getValue();
            if (list.isEmpty()) {
                channel = tOReviewViewModel2._navigationEvent;
                ChannelResult.m24457boximpl(channel.mo9388trySendJP2dKIU(TransferOnlyRoute.Empty.INSTANCE));
            } else {
                tOReviewViewModel2._state.setValue(TOReview.State.copy$default((TOReview.State) tOReviewViewModel2._state.getValue(), list, false, false, false, 12, null));
            }
        }
        return Unit.INSTANCE;
    }
}
