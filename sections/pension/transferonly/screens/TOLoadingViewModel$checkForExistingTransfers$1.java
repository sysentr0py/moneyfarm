package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOLoadingViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOLoadingViewModel$checkForExistingTransfers$1", f = "TOLoadingViewModel.kt", i = {1}, l = {31, 35}, m = "invokeSuspend", n = {"transfers"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class TOLoadingViewModel$checkForExistingTransfers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ TOLoadingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOLoadingViewModel$checkForExistingTransfers$1(TOLoadingViewModel tOLoadingViewModel, Continuation<? super TOLoadingViewModel$checkForExistingTransfers$1> continuation) {
        super(2, continuation);
        this.this$0 = tOLoadingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOLoadingViewModel$checkForExistingTransfers$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOLoadingViewModel$checkForExistingTransfers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (r1.send(r3, r5) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        if (r6 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SippRepository sippRepository;
        Channel channel;
        TransferOnlyStateHolder transferOnlyStateHolder;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sippRepository = this.this$0.sippRepository;
            this.label = 1;
            obj = sippRepository.getSippTransfersInCurrentSession(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        List<TransferEntity> list = (List) ((Either) obj).getOrNull();
        if (list != null) {
            transferOnlyStateHolder = this.this$0.transferOnlyStateHolder;
            transferOnlyStateHolder.updateTransfers(list);
        }
        channel = this.this$0._navigationEvent;
        TransferOnlyRoute transferOnlyRoute = (list == null || !(list.isEmpty() ^ true)) ? TransferOnlyRoute.Provider.INSTANCE : TransferOnlyRoute.Review.INSTANCE;
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.label = 2;
    }
}
