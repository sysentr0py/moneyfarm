package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.pension.FindCheckTransferMapper;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: PensionRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PensionRepositoryImpl$confirmFindCheckAndTransferRequest$2", f = "PensionRepositoryImpl.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PensionRepositoryImpl$confirmFindCheckAndTransferRequest$2 extends SuspendLambda implements Function1<Continuation<? super FindCheckTransferEntity>, Object> {
    final /* synthetic */ String $findCheckTransferId;
    int label;
    final /* synthetic */ PensionRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionRepositoryImpl$confirmFindCheckAndTransferRequest$2(PensionRepositoryImpl pensionRepositoryImpl, String str, Continuation<? super PensionRepositoryImpl$confirmFindCheckAndTransferRequest$2> continuation) {
        super(1, continuation);
        this.this$0 = pensionRepositoryImpl;
        this.$findCheckTransferId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PensionRepositoryImpl$confirmFindCheckAndTransferRequest$2(this.this$0, this.$findCheckTransferId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super FindCheckTransferEntity> continuation) {
        return ((PensionRepositoryImpl$confirmFindCheckAndTransferRequest$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        FindCheckTransferMapper findCheckTransferMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.confirmFindCheckAndTransferRequest(this.$findCheckTransferId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        findCheckTransferMapper = this.this$0.findCheckTransferMapper;
        return findCheckTransferMapper.mapFrom((FindCheckTransferResponse) obj);
    }
}
