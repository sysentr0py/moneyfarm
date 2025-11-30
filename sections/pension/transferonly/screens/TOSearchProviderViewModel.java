package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: TOSearchProviderViewModel.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSearchProviderViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSearchProvider$State;", "", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSearchProvider$UserIntent;", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "sippRepository", "Lcom/moneyfarm/domain/repository/SippRepository;", "<init>", "(Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;Lcom/moneyfarm/domain/repository/SippRepository;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "allProviders", "", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "loadProviders", "", "onIntent", "intent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOSearchProviderViewModel extends MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> {
    public static final int $stable = 8;
    private final Channel<String> _navigationEvent;
    private final MutableStateFlow<TOSearchProvider.State> _state;
    private List<ProviderEntity> allProviders;
    private final Flow<String> navigationEvent;
    private final SippRepository sippRepository;
    private final StateFlow<TOSearchProvider.State> state;
    private final TransferOnlyStateHolder transferOnlyStateHolder;

    public TOSearchProviderViewModel(TransferOnlyStateHolder transferOnlyStateHolder, SippRepository sippRepository) {
        Intrinsics.checkNotNullParameter(transferOnlyStateHolder, "transferOnlyStateHolder");
        Intrinsics.checkNotNullParameter(sippRepository, "sippRepository");
        this.transferOnlyStateHolder = transferOnlyStateHolder;
        this.sippRepository = sippRepository;
        Channel<String> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<TOSearchProvider.State> MutableStateFlow = StateFlowKt.MutableStateFlow(new TOSearchProvider.State(null, false, false, 7, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        this.allProviders = CollectionsKt.emptyList();
        loadProviders();
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<String> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<TOSearchProvider.State> getState() {
        return this.state;
    }

    private final void loadProviders() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TOSearchProviderViewModel$loadProviders$1(this, null), 3, null);
    }

    @Override // com.moneyfarm.MviViewModel
    public void onIntent(TOSearchProvider.UserIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof TOSearchProvider.UserIntent.SelectProvider) {
            this.transferOnlyStateHolder.updateProvider(((TOSearchProvider.UserIntent.SelectProvider) intent).getProvider());
            ChannelResult.m24457boximpl(this._navigationEvent.mo9388trySendJP2dKIU(""));
        } else if (intent instanceof TOSearchProvider.UserIntent.Search) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TOSearchProviderViewModel$onIntent$1(intent, this, null), 3, null);
        } else {
            if (!Intrinsics.areEqual(intent, TOSearchProvider.UserIntent.Retry.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            MutableStateFlow<TOSearchProvider.State> mutableStateFlow = this._state;
            mutableStateFlow.setValue(TOSearchProvider.State.copy$default(mutableStateFlow.getValue(), null, true, false, 1, null));
            loadProviders();
            Unit unit = Unit.INSTANCE;
        }
    }
}
