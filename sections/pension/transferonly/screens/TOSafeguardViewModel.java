package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguard;
import com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: TOSafeguardViewModel.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguardViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "sippRepository", "Lcom/moneyfarm/domain/repository/SippRepository;", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/SippRepository;Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onIntent", "", "intent", "submitTransfer", "getTransferList", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOSafeguardViewModel extends MviViewModel<TOSafeguard.State, TransferOnlyRoute, TOSafeguard.UserIntent> {
    public static final int $stable = 8;
    private final Channel<TransferOnlyRoute> _navigationEvent;
    private final MutableStateFlow<TOSafeguard.State> _state;
    private final Flow<TransferOnlyRoute> navigationEvent;
    private final SavedStateHandle savedStateHandle;
    private final SippRepository sippRepository;
    private final StateFlow<TOSafeguard.State> state;
    private final TransferOnlyStateHolder transferOnlyStateHolder;

    public TOSafeguardViewModel(SavedStateHandle savedStateHandle, SippRepository sippRepository, TransferOnlyStateHolder transferOnlyStateHolder) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(sippRepository, "sippRepository");
        Intrinsics.checkNotNullParameter(transferOnlyStateHolder, "transferOnlyStateHolder");
        this.savedStateHandle = savedStateHandle;
        this.sippRepository = sippRepository;
        this.transferOnlyStateHolder = transferOnlyStateHolder;
        Channel<TransferOnlyRoute> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        String str = (String) savedStateHandle.get(TransferOnlyRoute.ARG_PROVIDER_NAME);
        str = str == null ? "" : str;
        String str2 = (String) savedStateHandle.get(TransferOnlyRoute.ARG_POLICY_NUMBER);
        String str3 = str2 != null ? str2 : "";
        String str4 = (String) savedStateHandle.get(TransferOnlyRoute.ARG_TOTAL_VALUE);
        MutableStateFlow<TOSafeguard.State> MutableStateFlow = StateFlowKt.MutableStateFlow(new TOSafeguard.State(null, null, false, false, new TransferOnlyRoute.TO2FCTransfer(str, str3, str4 == null ? ServerSentEventsService.DEFAULT_LAST_EVENT_ID : str4), 15, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<TransferOnlyRoute> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<TOSafeguard.State> getState() {
        return this.state;
    }

    /* compiled from: TOSafeguardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardViewModel$1", f = "TOSafeguardViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {133}, m = "invokeSuspend", n = {"$this$consumeEach$iv", "$this$consume$iv$iv", "$this$consumeEach_u24lambda_u240$iv", "$i$f$consumeEach", "$i$f$consume", "$i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
    /* renamed from: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardViewModel$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0093 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #0 {all -> 0x009b, blocks: (B:6:0x0026, B:7:0x006d, B:9:0x0075, B:11:0x0083, B:12:0x004c, B:16:0x0087, B:18:0x008f, B:19:0x0093, B:26:0x0041), top: B:2:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0075 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:6:0x0026, B:7:0x006d, B:9:0x0075, B:11:0x0083, B:12:0x004c, B:16:0x0087, B:18:0x008f, B:19:0x0093, B:26:0x0041), top: B:2:0x0008 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x006a -> B:7:0x006d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ReceiveChannel<String> retryPostTransfer;
            int i;
            TOSafeguardViewModel tOSafeguardViewModel;
            ChannelIterator<String> it;
            int i2;
            int i3;
            ReceiveChannel<String> receiveChannel;
            ReceiveChannel<String> receiveChannel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    retryPostTransfer = TOSafeguardViewModel.this.transferOnlyStateHolder.getRetryPostTransfer();
                    i = 0;
                    tOSafeguardViewModel = TOSafeguardViewModel.this;
                    it = retryPostTransfer.iterator();
                    i2 = 0;
                    i3 = 0;
                    receiveChannel = retryPostTransfer;
                    receiveChannel2 = receiveChannel;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(receiveChannel2);
                    this.L$1 = tOSafeguardViewModel;
                    this.L$2 = retryPostTransfer;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(receiveChannel);
                    this.L$4 = it;
                    this.I$0 = i3;
                    this.I$1 = i;
                    this.I$2 = i2;
                    this.label = 1;
                    obj = it.hasNext(this);
                    if (obj == coroutine_suspended) {
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = this.I$2;
                    i = this.I$1;
                    i3 = this.I$0;
                    it = (ChannelIterator) this.L$4;
                    receiveChannel = (ReceiveChannel) this.L$3;
                    retryPostTransfer = (ReceiveChannel) this.L$2;
                    tOSafeguardViewModel = (TOSafeguardViewModel) this.L$1;
                    receiveChannel2 = (ReceiveChannel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        String next = it.next();
                        if (Intrinsics.areEqual(next, TransferOnlyRoute.RETRY_VALUE_SEND)) {
                            tOSafeguardViewModel.submitTransfer();
                        } else if (Intrinsics.areEqual(next, TransferOnlyRoute.RETRY_VALUE_LIST)) {
                            tOSafeguardViewModel.getTransferList();
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(receiveChannel2);
                        this.L$1 = tOSafeguardViewModel;
                        this.L$2 = retryPostTransfer;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(receiveChannel);
                        this.L$4 = it;
                        this.I$0 = i3;
                        this.I$1 = i;
                        this.I$2 = i2;
                        this.label = 1;
                        obj = it.hasNext(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) obj).booleanValue()) {
                            Unit unit = Unit.INSTANCE;
                            ChannelsKt.cancelConsumed(retryPostTransfer, null);
                            return Unit.INSTANCE;
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.moneyfarm.MviViewModel
    public void onIntent(TOSafeguard.UserIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof TOSafeguard.UserIntent.Submit) {
            if (this._state.getValue().isContinueButtonEnabled()) {
                submitTransfer();
            }
        } else if (intent instanceof TOSafeguard.UserIntent.SetBenefitsCheck) {
            TOSafeguard.State copy$default = TOSafeguard.State.copy$default(this._state.getValue(), Boolean.valueOf(((TOSafeguard.UserIntent.SetBenefitsCheck) intent).getHasChecked()), null, false, false, null, 30, null);
            this._state.setValue(TOSafeguard.State.copy$default(copy$default, null, null, (copy$default.getHasBenefitsCheck() == null || copy$default.getIAmBankrupt() == null) ? false : true, false, null, 27, null));
        } else {
            if (!(intent instanceof TOSafeguard.UserIntent.SetBankruptcy)) {
                throw new NoWhenBranchMatchedException();
            }
            TOSafeguard.State copy$default2 = TOSafeguard.State.copy$default(this._state.getValue(), null, Boolean.valueOf(((TOSafeguard.UserIntent.SetBankruptcy) intent).isBankrupt()), false, false, null, 29, null);
            this._state.setValue(TOSafeguard.State.copy$default(copy$default2, null, null, (copy$default2.getHasBenefitsCheck() == null || copy$default2.getIAmBankrupt() == null) ? false : true, false, null, 27, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitTransfer() {
        MutableStateFlow<TOSafeguard.State> mutableStateFlow = this._state;
        mutableStateFlow.setValue(TOSafeguard.State.copy$default(mutableStateFlow.getValue(), null, null, false, true, null, 23, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TOSafeguardViewModel$submitTransfer$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getTransferList() {
        MutableStateFlow<TOSafeguard.State> mutableStateFlow = this._state;
        mutableStateFlow.setValue(TOSafeguard.State.copy$default(mutableStateFlow.getValue(), null, null, false, true, null, 23, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TOSafeguardViewModel$getTransferList$1(this, null), 3, null);
    }
}
