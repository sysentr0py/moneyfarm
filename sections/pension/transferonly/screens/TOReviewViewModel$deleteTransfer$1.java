package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOReview;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$deleteTransfer$1", f = "TOReviewViewModel.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOReviewViewModel$deleteTransfer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransferEntity $transfer;
    int label;
    final /* synthetic */ TOReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOReviewViewModel$deleteTransfer$1(TOReviewViewModel tOReviewViewModel, TransferEntity transferEntity, Continuation<? super TOReviewViewModel$deleteTransfer$1> continuation) {
        super(2, continuation);
        this.this$0 = tOReviewViewModel;
        this.$transfer = transferEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOReviewViewModel$deleteTransfer$1(this.this$0, this.$transfer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOReviewViewModel$deleteTransfer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SippRepository sippRepository;
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sippRepository = this.this$0.sippRepository;
            this.label = 1;
            obj = sippRepository.deleteSippTransferIn(this.$transfer.getId(), this);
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
            channel = tOReviewViewModel._navigationEvent;
            channel.mo9388trySendJP2dKIU(new TransferOnlyRoute.Error(TransferOnlyRoute.RETRY_DELETE_CONFIRM));
        }
        TOReviewViewModel tOReviewViewModel2 = this.this$0;
        if (either.isRight()) {
            tOReviewViewModel2.refreshTransfers();
        }
        return Unit.INSTANCE;
    }
}
