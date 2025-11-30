package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.transferisa.TransferIsaRequestMapper;
import com.moneyfarm.data.mappers.transferisa.TransferIsaResponseMapper;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse;
import com.moneyfarm.domain.entities.transferisa.TransferIsaRequestEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TransferIsaRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TransferIsaRepositoryImpl$postTransfer$2", f = "TransferIsaRepositoryImpl.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TransferIsaRepositoryImpl$postTransfer$2 extends SuspendLambda implements Function1<Continuation<? super TransferIsaResponseEntity>, Object> {
    final /* synthetic */ TransferIsaRequestEntity $body;
    int label;
    final /* synthetic */ TransferIsaRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaRepositoryImpl$postTransfer$2(TransferIsaRepositoryImpl transferIsaRepositoryImpl, TransferIsaRequestEntity transferIsaRequestEntity, Continuation<? super TransferIsaRepositoryImpl$postTransfer$2> continuation) {
        super(1, continuation);
        this.this$0 = transferIsaRepositoryImpl;
        this.$body = transferIsaRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TransferIsaRepositoryImpl$postTransfer$2(this.this$0, this.$body, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TransferIsaResponseEntity> continuation) {
        return ((TransferIsaRepositoryImpl$postTransfer$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransferIsaRequestMapper transferIsaRequestMapper;
        TransferIsaResponseMapper transferIsaResponseMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MfClientManagerDelegate mfClientManager = this.this$0.getMfClientManager();
            transferIsaRequestMapper = this.this$0.transferIsaRequestMapper;
            this.label = 1;
            obj = mfClientManager.postTransferIsa(transferIsaRequestMapper.mapTo(this.$body), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        transferIsaResponseMapper = this.this$0.transferIsaResponseMapper;
        return transferIsaResponseMapper.mapFrom((TransferIsaResponse) obj);
    }
}
