package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import com.moneyfarm.sections.pension.transferonly.screens.TOValue;
import com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: TOValueViewModel.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002J4\u0010\u001b\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001dH\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOValueViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onIntent", "", "intent", "saveValuesAndNavigate", "updateNewValueAndEvaluate", TransferOnlyRoute.ARG_TOTAL_VALUE, "Ljava/math/BigDecimal;", TransferOnlyRoute.ARG_VALUATION_DATE, "", "transferEverything", "", TransferOnlyRoute.ARG_PART_VALUE, "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOValueViewModel extends MviViewModel<TOValue.State, TransferOnlyRoute, TOValue.UserIntent> {
    public static final String DATE_FORMAT = "dd/MM/yyyy";
    private final Channel<TransferOnlyRoute> _navigationEvent;
    private final MutableStateFlow<TOValue.State> _state;
    private final Flow<TransferOnlyRoute> navigationEvent;
    private final SavedStateHandle savedStateHandle;
    private final StateFlow<TOValue.State> state;
    private final TransferOnlyStateHolder transferOnlyStateHolder;
    public static final int $stable = 8;

    public TOValueViewModel(SavedStateHandle savedStateHandle, TransferOnlyStateHolder transferOnlyStateHolder) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(transferOnlyStateHolder, "transferOnlyStateHolder");
        this.savedStateHandle = savedStateHandle;
        this.transferOnlyStateHolder = transferOnlyStateHolder;
        Channel<TransferOnlyRoute> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<TOValue.State> MutableStateFlow = StateFlowKt.MutableStateFlow(new TOValue.State(null, null, null, false, null, null, false, false, 255, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<TransferOnlyRoute> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<TOValue.State> getState() {
        return this.state;
    }

    /* compiled from: TOValueViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOValueViewModel$1", f = "TOValueViewModel.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.pension.transferonly.screens.TOValueViewModel$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TOValueViewModel.this.transferOnlyStateHolder.updateFilter(0L);
                StateFlow<Long> validationDateFlow = TOValueViewModel.this.transferOnlyStateHolder.getValidationDateFlow();
                final TOValueViewModel tOValueViewModel = TOValueViewModel.this;
                this.label = 1;
                if (validationDateFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueViewModel.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).longValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(long j, Continuation<? super Unit> continuation) {
                        if (j > 0) {
                            String format = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.of("UTC")).toLocalDate().format(DateTimeFormatter.ofPattern(TOValueViewModel.DATE_FORMAT));
                            TOValueViewModel tOValueViewModel2 = TOValueViewModel.this;
                            Intrinsics.checkNotNull(format);
                            TOValueViewModel.updateNewValueAndEvaluate$default(tOValueViewModel2, null, format, false, null, 13, null);
                        } else {
                            TOValueViewModel.updateNewValueAndEvaluate$default(TOValueViewModel.this, null, "", false, null, 13, null);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.moneyfarm.MviViewModel
    public void onIntent(TOValue.UserIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof TOValue.UserIntent.TotalValueUpdated) {
            updateNewValueAndEvaluate$default(this, ((TOValue.UserIntent.TotalValueUpdated) intent).getTotalValue(), null, false, null, 14, null);
            return;
        }
        if (intent instanceof TOValue.UserIntent.TransferEverythingUpdated) {
            updateNewValueAndEvaluate$default(this, null, null, ((TOValue.UserIntent.TransferEverythingUpdated) intent).getTransferEverything(), null, 11, null);
            return;
        }
        if (intent instanceof TOValue.UserIntent.PartValueUpdated) {
            updateNewValueAndEvaluate$default(this, null, null, false, ((TOValue.UserIntent.PartValueUpdated) intent).getPartValue(), 7, null);
            return;
        }
        if (intent instanceof TOValue.UserIntent.NavigateToDateDialog) {
            ChannelResult.m24457boximpl(this._navigationEvent.mo9388trySendJP2dKIU(TransferOnlyRoute.ValidationDate.INSTANCE));
        } else {
            if (!(intent instanceof TOValue.UserIntent.Submit)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this._state.getValue().isContinueButtonEnabled()) {
                saveValuesAndNavigate();
            }
        }
    }

    private final void saveValuesAndNavigate() {
        String str;
        String str2 = (String) this.savedStateHandle.get(TransferOnlyRoute.ARG_PROVIDER_ID);
        String str3 = str2 == null ? "" : str2;
        String str4 = (String) this.savedStateHandle.get(TransferOnlyRoute.ARG_PROVIDER_NAME);
        String str5 = str4 == null ? "" : str4;
        String str6 = (String) this.savedStateHandle.get(TransferOnlyRoute.ARG_POLICY_NUMBER);
        String str7 = str6 == null ? "" : str6;
        Channel<TransferOnlyRoute> channel = this._navigationEvent;
        BigDecimal totalValue = this._state.getValue().getTotalValue();
        if (totalValue == null || (str = totalValue.toString()) == null) {
            str = ServerSentEventsService.DEFAULT_LAST_EVENT_ID;
        }
        String str8 = str;
        String valuationDate = this._state.getValue().getValuationDate();
        BigDecimal partValue = this._state.getValue().getPartValue();
        channel.mo9388trySendJP2dKIU(new TransferOnlyRoute.SafeGuard(str3, str5, str7, str8, valuationDate, partValue != null ? partValue.toString() : null));
    }

    public static /* synthetic */ void updateNewValueAndEvaluate$default(TOValueViewModel tOValueViewModel, BigDecimal bigDecimal, String str, boolean z, BigDecimal bigDecimal2, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = tOValueViewModel._state.getValue().getTotalValue();
        }
        if ((i & 2) != 0) {
            str = tOValueViewModel._state.getValue().getValuationDate();
        }
        if ((i & 4) != 0) {
            z = tOValueViewModel._state.getValue().getTransferEverything();
        }
        if ((i & 8) != 0) {
            bigDecimal2 = tOValueViewModel._state.getValue().getPartValue();
        }
        tOValueViewModel.updateNewValueAndEvaluate(bigDecimal, str, z, bigDecimal2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateNewValueAndEvaluate(BigDecimal totalValue, String valuationDate, boolean transferEverything, BigDecimal partValue) {
        LocalDate localDate;
        String str;
        Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
        BigDecimal bigDecimal = new BigDecimal("1000000000");
        String m12700smithersCeaDx_A = (totalValue == null || totalValue.compareTo(bigDecimal) < 0) ? null : MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14793x786854fe(), new MfSParam(MfSParam.Key.Value.INSTANCE, "£ 1.000.000.000"));
        DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern(DATE_FORMAT);
        if (!StringsKt.isBlank(valuationDate)) {
            localDate = LocalDate.parse(valuationDate, ofPattern);
            if (!transferEverything && totalValue != null) {
                BigDecimal bigDecimal2 = BigDecimal.ZERO;
                if (partValue != null) {
                    if (partValue.compareTo(bigDecimal2) <= 0) {
                        str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14795x1b633e39(), new MfSParam(MfSParam.Key.Value.INSTANCE, "£ 0.00"));
                    } else if (partValue.compareTo(totalValue) >= 0) {
                        str = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14797xf1921d08(), new MfSParam(MfSParam.Key.Value.INSTANCE, bigDecimal.toString()));
                    }
                    boolean z = totalValue == null && m12700smithersCeaDx_A == null && valuationDate.length() > 0 && localDate != null && (transferEverything || (partValue != null && str == null));
                    MutableStateFlow<TOValue.State> mutableStateFlow = this._state;
                    mutableStateFlow.setValue(TOValue.State.copy$default(mutableStateFlow.getValue(), totalValue, m12700smithersCeaDx_A, valuationDate, transferEverything, transferEverything ? null : partValue, str, z, false, 128, null));
                }
            }
            str = null;
            if (totalValue == null) {
            }
            MutableStateFlow<TOValue.State> mutableStateFlow2 = this._state;
            mutableStateFlow2.setValue(TOValue.State.copy$default(mutableStateFlow2.getValue(), totalValue, m12700smithersCeaDx_A, valuationDate, transferEverything, transferEverything ? null : partValue, str, z, false, 128, null));
        }
        localDate = null;
        if (!transferEverything) {
            BigDecimal bigDecimal22 = BigDecimal.ZERO;
            if (partValue != null) {
            }
        }
        str = null;
        if (totalValue == null) {
        }
        MutableStateFlow<TOValue.State> mutableStateFlow22 = this._state;
        mutableStateFlow22.setValue(TOValue.State.copy$default(mutableStateFlow22.getValue(), totalValue, m12700smithersCeaDx_A, valuationDate, transferEverything, transferEverything ? null : partValue, str, z, false, 128, null));
    }
}
