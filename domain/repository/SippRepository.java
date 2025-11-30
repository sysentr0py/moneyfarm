package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.NewTransferEntity;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: SippRepository.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H¦@¢\u0006\u0002\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H¦@¢\u0006\u0002\u0010\u0007J\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H¦@¢\u0006\u0002\u0010\u0007J,\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00050\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010H¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/SippRepository;", "", "getSippTransfers", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSippTransfer", "Lcom/moneyfarm/domain/entities/Success;", "transferEntity", "Lcom/moneyfarm/domain/entities/payment/NewTransferEntity;", "(Lcom/moneyfarm/domain/entities/payment/NewTransferEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSippTransfersInCurrentSession", "deleteSippTransferIn", "transferId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitSippTransfersIn", "getProviders", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "searchByName", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface SippRepository {
    Object addSippTransfer(NewTransferEntity newTransferEntity, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object deleteSippTransferIn(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);

    Object getProviders(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<ProviderEntity>>> continuation);

    Object getSippTransfers(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferEntity>>> continuation);

    Object getSippTransfersInCurrentSession(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferEntity>>> continuation);

    Object submitSippTransfersIn(Continuation<? super Either<? extends MfErrorEntity, ? extends List<TransferEntity>>> continuation);

    /* compiled from: SippRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getProviders$default(SippRepository sippRepository, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProviders");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return sippRepository.getProviders(str, continuation);
    }
}
