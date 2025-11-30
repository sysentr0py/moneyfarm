package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionInboxViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.pension.PensionInboxViewModel$getMessages$1", f = "PensionInboxViewModel.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PensionInboxViewModel$getMessages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PensionConversationEntity $conversation;
    int label;
    final /* synthetic */ PensionInboxViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxViewModel$getMessages$1(PensionInboxViewModel pensionInboxViewModel, PensionConversationEntity pensionConversationEntity, Continuation<? super PensionInboxViewModel$getMessages$1> continuation) {
        super(2, continuation);
        this.this$0 = pensionInboxViewModel;
        this.$conversation = pensionConversationEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionInboxViewModel$getMessages$1(this.this$0, this.$conversation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionInboxViewModel$getMessages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PensionInboxRepository pensionInboxRepository;
        List list;
        Object obj2;
        List list2;
        List list3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pensionInboxRepository = this.this$0.pensionInboxRepository;
            this.label = 1;
            obj = pensionInboxRepository.postFindCheckAndTransferConversationMarkAsRead(this.$conversation.getId(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((PensionConversationEntity) ((Either) obj).getOrNull()) != null) {
            PensionInboxViewModel pensionInboxViewModel = this.this$0;
            PensionConversationEntity pensionConversationEntity = this.$conversation;
            list = pensionInboxViewModel.conversations;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (Intrinsics.areEqual(((PensionConversationEntity) obj2).getId(), pensionConversationEntity.getId())) {
                    break;
                }
            }
            PensionConversationEntity pensionConversationEntity2 = (PensionConversationEntity) obj2;
            if (pensionConversationEntity2 != null) {
                list2 = pensionInboxViewModel.conversations;
                List mutableList = CollectionsKt.toMutableList((Collection) list2);
                list3 = pensionInboxViewModel.conversations;
                mutableList.set(list3.indexOf(pensionConversationEntity2), PensionConversationEntity.copy$default(pensionConversationEntity2, null, null, 0, null, 11, null));
                pensionInboxViewModel.conversations = CollectionsKt.toList(mutableList);
            }
        }
        return Unit.INSTANCE;
    }
}
