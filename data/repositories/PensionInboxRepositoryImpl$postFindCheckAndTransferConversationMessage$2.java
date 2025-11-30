package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.pension.PensionConversationMessageMapper;
import com.moneyfarm.data.publicApi.pension.NewPensionConversationMessage;
import com.moneyfarm.data.publicApi.pension.PensionConversationMessage;
import com.moneyfarm.domain.entities.pension.NewPensionConversationMessageEntity;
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
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/pension/PensionConversationMessageEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMessage$2", f = "PensionInboxRepositoryImpl.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMessage$2 extends SuspendLambda implements Function1<Continuation<? super PensionConversationMessageEntity>, Object> {
    final /* synthetic */ String $conversationId;
    final /* synthetic */ NewPensionConversationMessageEntity $newPensionConversationMessage;
    int label;
    final /* synthetic */ PensionInboxRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMessage$2(PensionInboxRepositoryImpl pensionInboxRepositoryImpl, String str, NewPensionConversationMessageEntity newPensionConversationMessageEntity, Continuation<? super PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMessage$2> continuation) {
        super(1, continuation);
        this.this$0 = pensionInboxRepositoryImpl;
        this.$conversationId = str;
        this.$newPensionConversationMessage = newPensionConversationMessageEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMessage$2(this.this$0, this.$conversationId, this.$newPensionConversationMessage, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PensionConversationMessageEntity> continuation) {
        return ((PensionInboxRepositoryImpl$postFindCheckAndTransferConversationMessage$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PensionConversationMessageMapper pensionConversationMessageMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.postFindCheckAndTransferConversationMessage(this.$conversationId, new NewPensionConversationMessage(this.$newPensionConversationMessage.getContent()), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pensionConversationMessageMapper = this.this$0.pensionConversationMessageMapper;
        return pensionConversationMessageMapper.mapFrom((PensionConversationMessage) obj);
    }
}
