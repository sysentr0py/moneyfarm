package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import com.moneyfarm.sections.pension.transferonly.screens.TOLoading;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: TOLoadingViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOLoadingViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOLoading$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOLoading$UserIntent;", "sippRepository", "Lcom/moneyfarm/domain/repository/SippRepository;", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "<init>", "(Lcom/moneyfarm/domain/repository/SippRepository;Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "checkForExistingTransfers", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOLoadingViewModel extends MviViewModel<TOLoading.State, TransferOnlyRoute, TOLoading.UserIntent> {
    public static final int $stable = 8;
    private final Channel<TransferOnlyRoute> _navigationEvent;
    private final Flow<TransferOnlyRoute> navigationEvent;
    private final SippRepository sippRepository;
    private final TransferOnlyStateHolder transferOnlyStateHolder;

    public TOLoadingViewModel(SippRepository sippRepository, TransferOnlyStateHolder transferOnlyStateHolder) {
        Intrinsics.checkNotNullParameter(sippRepository, "sippRepository");
        Intrinsics.checkNotNullParameter(transferOnlyStateHolder, "transferOnlyStateHolder");
        this.sippRepository = sippRepository;
        this.transferOnlyStateHolder = transferOnlyStateHolder;
        Channel<TransferOnlyRoute> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        checkForExistingTransfers();
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<TransferOnlyRoute> getNavigationEvent() {
        return this.navigationEvent;
    }

    private final void checkForExistingTransfers() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new TOLoadingViewModel$checkForExistingTransfers$1(this, null), 2, null);
    }
}
