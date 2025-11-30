package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguard;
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
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOSafeguardViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardViewModel$getTransferList$1", f = "TOSafeguardViewModel.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOSafeguardViewModel$getTransferList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TOSafeguardViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOSafeguardViewModel$getTransferList$1(TOSafeguardViewModel tOSafeguardViewModel, Continuation<? super TOSafeguardViewModel$getTransferList$1> continuation) {
        super(2, continuation);
        this.this$0 = tOSafeguardViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOSafeguardViewModel$getTransferList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOSafeguardViewModel$getTransferList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SippRepository sippRepository;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        Channel channel;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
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
        TOSafeguardViewModel tOSafeguardViewModel = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow3 = tOSafeguardViewModel._state;
            mutableStateFlow4 = tOSafeguardViewModel._state;
            mutableStateFlow3.setValue(TOSafeguard.State.copy$default((TOSafeguard.State) mutableStateFlow4.getValue(), null, null, false, false, null, 23, null));
            channel2 = tOSafeguardViewModel._navigationEvent;
            channel2.mo9388trySendJP2dKIU(new TransferOnlyRoute.Error(TransferOnlyRoute.RETRY_VALUE_LIST));
        }
        TOSafeguardViewModel tOSafeguardViewModel2 = this.this$0;
        if (either.isRight()) {
            List<TransferEntity> list = (List) ((Either.Right) either).getValue();
            mutableStateFlow = tOSafeguardViewModel2._state;
            mutableStateFlow2 = tOSafeguardViewModel2._state;
            mutableStateFlow.setValue(TOSafeguard.State.copy$default((TOSafeguard.State) mutableStateFlow2.getValue(), null, null, false, false, null, 23, null));
            tOSafeguardViewModel2.transferOnlyStateHolder.updateTransfers(list);
            channel = tOSafeguardViewModel2._navigationEvent;
            channel.mo9388trySendJP2dKIU(TransferOnlyRoute.Review.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
