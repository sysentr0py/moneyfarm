package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.payment.NewTransferMapper;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.payment.NewTransferEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: SippRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/Success;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.SippRepositoryImpl$addSippTransfer$2", f = "SippRepositoryImpl.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SippRepositoryImpl$addSippTransfer$2 extends SuspendLambda implements Function1<Continuation<? super Success>, Object> {
    final /* synthetic */ NewTransferEntity $transferEntity;
    int label;
    final /* synthetic */ SippRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippRepositoryImpl$addSippTransfer$2(SippRepositoryImpl sippRepositoryImpl, NewTransferEntity newTransferEntity, Continuation<? super SippRepositoryImpl$addSippTransfer$2> continuation) {
        super(1, continuation);
        this.this$0 = sippRepositoryImpl;
        this.$transferEntity = newTransferEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SippRepositoryImpl$addSippTransfer$2(this.this$0, this.$transferEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Success> continuation) {
        return ((SippRepositoryImpl$addSippTransfer$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        NewTransferMapper newTransferMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            newTransferMapper = this.this$0.newTransferMapper;
            this.label = 1;
            if (mfClientManagerDelegate.addSippTransfersIn(newTransferMapper.mapTo(this.$transferEntity), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Success.INSTANCE;
    }
}
