package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.PaginateMapper;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationMessageEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PensionInboxRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/pension/PensionConversationMessageEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PensionInboxRepositoryImpl$getFindCheckAndTransferConversationMessages$2", f = "PensionInboxRepositoryImpl.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PensionInboxRepositoryImpl$getFindCheckAndTransferConversationMessages$2 extends SuspendLambda implements Function1<Continuation<? super PaginateEntity<PensionConversationMessageEntity>>, Object> {
    final /* synthetic */ String $conversationId;
    int label;
    final /* synthetic */ PensionInboxRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxRepositoryImpl$getFindCheckAndTransferConversationMessages$2(PensionInboxRepositoryImpl pensionInboxRepositoryImpl, String str, Continuation<? super PensionInboxRepositoryImpl$getFindCheckAndTransferConversationMessages$2> continuation) {
        super(1, continuation);
        this.this$0 = pensionInboxRepositoryImpl;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PensionInboxRepositoryImpl$getFindCheckAndTransferConversationMessages$2(this.this$0, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaginateEntity<PensionConversationMessageEntity>> continuation) {
        return ((PensionInboxRepositoryImpl$getFindCheckAndTransferConversationMessages$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PaginateMapper paginateMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getFindCheckAndTransferConversationMessages(this.$conversationId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        paginateMapper = this.this$0.paginateConversationMessageMapper;
        return paginateMapper.mapFrom((PaginateResponse) obj);
    }
}
