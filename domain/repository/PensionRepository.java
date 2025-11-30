package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferRequestEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: PensionRepository.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0010\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0010\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/PensionRepository;", "", "getFindCheckAndTransferRequests", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "status", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFindCheckAndTransferRequest", "request", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity;", "(Lcom/moneyfarm/domain/entities/pension/FindCheckTransferRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFindCheckAndTransferRequest", "", "findCheckTransferId", "confirmFindCheckAndTransferRequest", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface PensionRepository {
    Object confirmFindCheckAndTransferRequest(String str, Continuation<? super Either<? extends MfErrorEntity, FindCheckTransferEntity>> continuation);

    Object deleteFindCheckAndTransferRequest(String str, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation);

    Object getFindCheckAndTransferRequests(String str, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<FindCheckTransferEntity>>> continuation);

    Object postFindCheckAndTransferRequest(FindCheckTransferRequestEntity findCheckTransferRequestEntity, Continuation<? super Either<? extends MfErrorEntity, FindCheckTransferEntity>> continuation);
}
