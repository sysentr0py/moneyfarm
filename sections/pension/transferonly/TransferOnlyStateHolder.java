package com.moneyfarm.sections.pension.transferonly;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: TransferOnlyStateHolder.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0010\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0016J\u0010\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001cJ\u000e\u0010#\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u001cJ\u000e\u0010)\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u001cR\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000bR\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000bR\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0$¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "", "<init>", "()V", "_transfersFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "transfersFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getTransfersFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "updateTransfers", "", "newList", "_providerFlow", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "providerFlow", "getProviderFlow", "updateProvider", "newProvider", "_validationDateFlow", "", "validationDateFlow", "getValidationDateFlow", "updateFilter", "newValidationDate", "_transferDeleteFlow", "", "transferDeleteFlow", "getTransferDeleteFlow", "setTransferDelete", "transferId", "_retryPostTransfer", "Lkotlinx/coroutines/channels/Channel;", "retryPostTransfer", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getRetryPostTransfer", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "retry", "_retryConfirmTransfers", "retryConfirmTransfers", "getRetryConfirmTransfers", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TransferOnlyStateHolder {
    public static final int $stable = 8;
    private final MutableStateFlow<ProviderEntity> _providerFlow;
    private final Channel<String> _retryConfirmTransfers;
    private final Channel<String> _retryPostTransfer;
    private final MutableStateFlow<String> _transferDeleteFlow;
    private final MutableStateFlow<List<TransferEntity>> _transfersFlow;
    private final MutableStateFlow<Long> _validationDateFlow;
    private final StateFlow<ProviderEntity> providerFlow;
    private final ReceiveChannel<String> retryConfirmTransfers;
    private final ReceiveChannel<String> retryPostTransfer;
    private final StateFlow<String> transferDeleteFlow;
    private final StateFlow<List<TransferEntity>> transfersFlow;
    private final StateFlow<Long> validationDateFlow;

    public TransferOnlyStateHolder() {
        MutableStateFlow<List<TransferEntity>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._transfersFlow = MutableStateFlow;
        this.transfersFlow = MutableStateFlow;
        MutableStateFlow<ProviderEntity> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._providerFlow = MutableStateFlow2;
        this.providerFlow = MutableStateFlow2;
        MutableStateFlow<Long> MutableStateFlow3 = StateFlowKt.MutableStateFlow(0L);
        this._validationDateFlow = MutableStateFlow3;
        this.validationDateFlow = MutableStateFlow3;
        MutableStateFlow<String> MutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this._transferDeleteFlow = MutableStateFlow4;
        this.transferDeleteFlow = MutableStateFlow4;
        Channel<String> Channel$default = ChannelKt.Channel$default(1, null, null, 6, null);
        this._retryPostTransfer = Channel$default;
        this.retryPostTransfer = Channel$default;
        Channel<String> Channel$default2 = ChannelKt.Channel$default(1, null, null, 6, null);
        this._retryConfirmTransfers = Channel$default2;
        this.retryConfirmTransfers = Channel$default2;
    }

    public final StateFlow<List<TransferEntity>> getTransfersFlow() {
        return this.transfersFlow;
    }

    public final void updateTransfers(List<TransferEntity> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this._transfersFlow.setValue(newList);
    }

    public final StateFlow<ProviderEntity> getProviderFlow() {
        return this.providerFlow;
    }

    public final void updateProvider(ProviderEntity newProvider) {
        this._providerFlow.setValue(newProvider);
    }

    public final StateFlow<Long> getValidationDateFlow() {
        return this.validationDateFlow;
    }

    public final void updateFilter(long newValidationDate) {
        this._validationDateFlow.setValue(Long.valueOf(newValidationDate));
    }

    public final StateFlow<String> getTransferDeleteFlow() {
        return this.transferDeleteFlow;
    }

    public final void setTransferDelete(String transferId) {
        this._transferDeleteFlow.setValue(transferId);
    }

    public final ReceiveChannel<String> getRetryPostTransfer() {
        return this.retryPostTransfer;
    }

    public final void retryPostTransfer(String retry) {
        Intrinsics.checkNotNullParameter(retry, "retry");
        this._retryPostTransfer.mo9388trySendJP2dKIU(retry);
    }

    public final ReceiveChannel<String> getRetryConfirmTransfers() {
        return this.retryConfirmTransfers;
    }

    public final void retryConfirmTransfers(String retry) {
        Intrinsics.checkNotNullParameter(retry, "retry");
        this._retryConfirmTransfers.mo9388trySendJP2dKIU(retry);
    }
}
