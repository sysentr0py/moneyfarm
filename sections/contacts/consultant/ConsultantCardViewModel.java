package com.moneyfarm.sections.contacts.consultant;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.consultant.ConsultantCard;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ConsultantCardViewModel.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0004H\u0016J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/contacts/consultant/ConsultantCardViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$State;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Lcom/moneyfarm/sections/contacts/consultant/ConsultantCard$UserIntent;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "dedicatedConsultant", "dedicatedConsultantEnabled", "", "getDedicatedConsultantEnabled", "()Z", "dedicatedConsultantEnabled$delegate", "Lkotlin/Lazy;", "onIntent", "", "intent", "updateCardState", "packageType", "Lcom/moneyfarm/domain/entities/packages/PackageType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ConsultantCardViewModel extends MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> {
    public static final int $stable = 8;
    private final Channel<AppRoute.RouteTo> _navigationEvent;
    private final MutableStateFlow<ConsultantCard.State> _state;
    private ConsultantCard.State dedicatedConsultant;

    /* renamed from: dedicatedConsultantEnabled$delegate, reason: from kotlin metadata */
    private final Lazy dedicatedConsultantEnabled;
    private final Flow<AppRoute.RouteTo> navigationEvent;
    private final StateFlow<ConsultantCard.State> state;
    private final UserDataSource userDataSource;

    public ConsultantCardViewModel(UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
        Channel<AppRoute.RouteTo> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<ConsultantCard.State> MutableStateFlow = StateFlowKt.MutableStateFlow(ConsultantCard.State.Loading.INSTANCE);
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        this.dedicatedConsultantEnabled = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean dedicatedConsultantEnabled_delegate$lambda$0;
                dedicatedConsultantEnabled_delegate$lambda$0 = ConsultantCardViewModel.dedicatedConsultantEnabled_delegate$lambda$0();
                return Boolean.valueOf(dedicatedConsultantEnabled_delegate$lambda$0);
            }
        });
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<AppRoute.RouteTo> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<ConsultantCard.State> getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dedicatedConsultantEnabled_delegate$lambda$0() {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultant());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getDedicatedConsultantEnabled() {
        return ((Boolean) this.dedicatedConsultantEnabled.getValue()).booleanValue();
    }

    @Override // com.moneyfarm.MviViewModel
    public void onIntent(ConsultantCard.UserIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof ConsultantCard.UserIntent.ShowConsultantInfo) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ConsultantCardViewModel$onIntent$1(this, intent, null), 3, null);
        } else {
            if (!(intent instanceof ConsultantCard.UserIntent.PackageTypeChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            updateCardState(((ConsultantCard.UserIntent.PackageTypeChanged) intent).getPackageType());
        }
    }

    public final void updateCardState(PackageType packageType) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ConsultantCardViewModel$updateCardState$1(this, packageType, null), 3, null);
    }
}
