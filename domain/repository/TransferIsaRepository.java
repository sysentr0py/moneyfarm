package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaRequestEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryLogEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: TransferIsaRepository.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00130\u0003H¦@¢\u0006\u0002\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/TransferIsaRepository;", "", "getProviders", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", MessageType.PAGE, "", "pageSize", "searchByName", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTransfer", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;", SentryLogEvent.JsonKeys.BODY, "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaRequestEntity;", "(Lcom/moneyfarm/domain/entities/transferisa/TransferIsaRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransfers", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface TransferIsaRepository {
    Object getProviders(Integer num, Integer num2, String str, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<ProviderEntity>>> continuation);

    Object getTransfers(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferIsaResponseEntity>>> continuation);

    Object postTransfer(TransferIsaRequestEntity transferIsaRequestEntity, Continuation<? super Either<? extends MfErrorEntity, TransferIsaResponseEntity>> continuation);
}
