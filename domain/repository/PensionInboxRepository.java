package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.pension.NewPensionConversationMessageEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationMessageEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: PensionInboxRepository.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H¦@¢\u0006\u0002\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ(\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00050\u00032\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ*\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/PensionInboxRepository;", "", "getFindCheckAndTransferConversations", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFindCheckAndTransferConversationMarkAsRead", "conversationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferConversationMessages", "Lcom/moneyfarm/domain/entities/pension/PensionConversationMessageEntity;", "postFindCheckAndTransferConversationMessage", "newPensionConversationMessage", "Lcom/moneyfarm/domain/entities/pension/NewPensionConversationMessageEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/pension/NewPensionConversationMessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PensionInboxRepository {
    Object getFindCheckAndTransferConversationMessages(String str, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PensionConversationMessageEntity>>> continuation);

    Object getFindCheckAndTransferConversations(Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<PensionConversationEntity>>> continuation);

    Object postFindCheckAndTransferConversationMarkAsRead(String str, Continuation<? super Either<? extends MfErrorEntity, PensionConversationEntity>> continuation);

    Object postFindCheckAndTransferConversationMessage(String str, NewPensionConversationMessageEntity newPensionConversationMessageEntity, Continuation<? super Either<? extends MfErrorEntity, PensionConversationMessageEntity>> continuation);
}
