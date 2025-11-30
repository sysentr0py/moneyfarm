package com.moneyfarm.core.salesforcemessaging;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.core.CoreClient;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SalesForceMessagingManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager$initialize$1$1$3", f = "SalesForceMessagingManager.kt", i = {}, l = {MenuKt.InTransitionDuration}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class SalesForceMessagingManager$initialize$1$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoreClient $this_apply;
    final /* synthetic */ SalesForceMessagingManager $this_run;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SalesForceMessagingManager$initialize$1$1$3(CoreClient coreClient, SalesForceMessagingManager salesForceMessagingManager, Continuation<? super SalesForceMessagingManager$initialize$1$1$3> continuation) {
        super(2, continuation);
        this.$this_apply = coreClient;
        this.$this_run = salesForceMessagingManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SalesForceMessagingManager$initialize$1$1$3(this.$this_apply, this.$this_run, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SalesForceMessagingManager$initialize$1$1$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow conversationsFlow$default = CoreClient.DefaultImpls.conversationsFlow$default(this.$this_apply, 1, false, null, 2, null);
            final SalesForceMessagingManager salesForceMessagingManager = this.$this_run;
            this.label = 1;
            if (conversationsFlow$default.collect(new FlowCollector() { // from class: com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager$initialize$1$1$3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Result<? extends List<? extends Conversation>>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Result<? extends List<? extends Conversation>> result, Continuation<? super Unit> continuation) {
                    UUID conversationId;
                    if (result instanceof Result.Success) {
                        SalesForceMessagingManager salesForceMessagingManager2 = SalesForceMessagingManager.this;
                        Conversation conversation = (Conversation) CollectionsKt.firstOrNull((List) ((Result.Success) result).getData());
                        if ((conversation == null || (conversationId = conversation.getIdentifier()) == null) && (conversationId = SalesForceMessagingManager.this.getConversationId()) == null) {
                            conversationId = UUID.randomUUID();
                        }
                        salesForceMessagingManager2.setConversationId(conversationId);
                    } else if (result instanceof Result.Error) {
                        SalesForceMessagingManager salesForceMessagingManager3 = SalesForceMessagingManager.this;
                        UUID conversationId2 = salesForceMessagingManager3.getConversationId();
                        if (conversationId2 == null) {
                            conversationId2 = UUID.randomUUID();
                        }
                        salesForceMessagingManager3.setConversationId(conversationId2);
                    } else if (!(result instanceof Result.Loading) && !(result instanceof Result.Empty)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
