package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.domain.entities.trading.UserForm;
import com.moneyfarm.domain.entities.user.TaxResidence;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxUserDetailIntent;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxUserDetailState;
import defpackage.isNotAttached;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ForeignTaxFormUserViewModel.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0017J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\f\u0010\u001c\u001a\u00020\u001d*\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxFormUserDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "foreignTaxFormRepository", "Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_event", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxNavigationEvent;", "event", "Lkotlinx/coroutines/flow/Flow;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "currentForm", "Lcom/moneyfarm/domain/entities/trading/UserForm;", "onIntent", "", "intent", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailIntent;", "loadData", "onConfirmDetail", "getIdentifierLabel", "", "Lcom/moneyfarm/domain/entities/user/TaxResidence;", "getLongCountryName", "countryIsoCode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ForeignTaxFormUserDetailViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<ForeignTaxNavigationEvent> _event;
    private final MutableStateFlow<ForeignTaxUserDetailState> _state;
    private UserForm currentForm;
    private final Flow<ForeignTaxNavigationEvent> event;
    private final ForeignTaxFormRepository foreignTaxFormRepository;

    public ForeignTaxFormUserDetailViewModel(ForeignTaxFormRepository foreignTaxFormRepository) {
        Intrinsics.checkNotNullParameter(foreignTaxFormRepository, "foreignTaxFormRepository");
        this.foreignTaxFormRepository = foreignTaxFormRepository;
        this._state = StateFlowKt.MutableStateFlow(ForeignTaxUserDetailState.Loading.INSTANCE);
        Channel<ForeignTaxNavigationEvent> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._event = Channel$default;
        this.event = FlowKt.receiveAsFlow(Channel$default);
    }

    public final StateFlow<ForeignTaxUserDetailState> getState() {
        return this._state;
    }

    public final Flow<ForeignTaxNavigationEvent> getEvent() {
        return this.event;
    }

    public final void onIntent(ForeignTaxUserDetailIntent intent) {
        ForeignTaxUserDetailState value;
        ForeignTaxUserDetailState.UserDetail userDetail;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(intent instanceof ForeignTaxUserDetailIntent.OnUserAcceptForm)) {
            if (Intrinsics.areEqual(intent, ForeignTaxUserDetailIntent.OnConfirmDetail.INSTANCE)) {
                onConfirmDetail();
                return;
            } else {
                if (!Intrinsics.areEqual(intent, ForeignTaxUserDetailIntent.OnRetry.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                loadData();
                return;
            }
        }
        MutableStateFlow<ForeignTaxUserDetailState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            userDetail = value;
            if (userDetail instanceof ForeignTaxUserDetailState.UserDetail) {
                userDetail = ForeignTaxUserDetailState.UserDetail.copy$default((ForeignTaxUserDetailState.UserDetail) userDetail, null, null, null, null, null, ((ForeignTaxUserDetailIntent.OnUserAcceptForm) intent).isAccepted(), 31, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, userDetail));
    }

    public final void loadData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ForeignTaxFormUserDetailViewModel$loadData$1(this, null), 3, null);
    }

    private final void onConfirmDetail() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ForeignTaxFormUserDetailViewModel$onConfirmDetail$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getIdentifierLabel(TaxResidence taxResidence) {
        String lowerCase = taxResidence.getIsoCountryCode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return "citizenship.identifier." + lowerCase + FileUtils.HIDDEN_PREFIX + isNotAttached.kebabToCamel(taxResidence.getIdentifierType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLongCountryName(String countryIsoCode) {
        return "countries." + countryIsoCode;
    }
}
