package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import com.moneyfarm.sections.pension.transferonly.screens.TOReview;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: TOReviewViewModel.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/screens/TOReviewViewModel;", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent;", "sippRepository", "Lcom/moneyfarm/domain/repository/SippRepository;", "transferOnlyStateHolder", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;", "<init>", "(Lcom/moneyfarm/domain/repository/SippRepository;Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyStateHolder;)V", "_navigationEvent", "Lkotlinx/coroutines/channels/Channel;", "navigationEvent", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvent", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onIntent", "", "intent", "deleteTransfer", "transfer", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "refreshTransfers", "confirmTransfers", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOReviewViewModel extends MviViewModel<TOReview.State, TransferOnlyRoute, TOReview.UserIntent> {
    public static final int $stable = 8;
    private final Channel<TransferOnlyRoute> _navigationEvent;
    private final MutableStateFlow<TOReview.State> _state;
    private final Flow<TransferOnlyRoute> navigationEvent;
    private final SippRepository sippRepository;
    private final StateFlow<TOReview.State> state;
    private final TransferOnlyStateHolder transferOnlyStateHolder;

    public TOReviewViewModel(SippRepository sippRepository, TransferOnlyStateHolder transferOnlyStateHolder) {
        Intrinsics.checkNotNullParameter(sippRepository, "sippRepository");
        Intrinsics.checkNotNullParameter(transferOnlyStateHolder, "transferOnlyStateHolder");
        this.sippRepository = sippRepository;
        this.transferOnlyStateHolder = transferOnlyStateHolder;
        Channel<TransferOnlyRoute> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvent = Channel$default;
        this.navigationEvent = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<TOReview.State> MutableStateFlow = StateFlowKt.MutableStateFlow(new TOReview.State(null, false, false, false, 15, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.moneyfarm.MviViewModel
    public Flow<TransferOnlyRoute> getNavigationEvent() {
        return this.navigationEvent;
    }

    @Override // com.moneyfarm.MviViewModel
    public StateFlow<TOReview.State> getState() {
        return this.state;
    }

    /* compiled from: TOReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1", f = "TOReviewViewModel.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1, reason: invalid class name */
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

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: TOReviewViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1", f = "TOReviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C02731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TOReviewViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02731(TOReviewViewModel tOReviewViewModel, Continuation<? super C02731> continuation) {
                super(2, continuation);
                this.this$0 = tOReviewViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02731 c02731 = new C02731(this.this$0, continuation);
                c02731.L$0 = obj;
                return c02731;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: TOReviewViewModel.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1$1", f = "TOReviewViewModel.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C02741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ TOReviewViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C02741(TOReviewViewModel tOReviewViewModel, Continuation<? super C02741> continuation) {
                    super(2, continuation);
                    this.this$0 = tOReviewViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02741(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C02741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<List<TransferEntity>> transfersFlow = this.this$0.transferOnlyStateHolder.getTransfersFlow();
                        final TOReviewViewModel tOReviewViewModel = this.this$0;
                        this.label = 1;
                        if (transfersFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel.1.1.1.1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((List<TransferEntity>) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(List<TransferEntity> list, Continuation<? super Unit> continuation) {
                                TOReviewViewModel.this._state.setValue(TOReview.State.copy$default((TOReview.State) TOReviewViewModel.this._state.getValue(), list, false, false, false, 14, null));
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

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C02741(this.this$0, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: TOReviewViewModel.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1$2", f = "TOReviewViewModel.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ TOReviewViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(TOReviewViewModel tOReviewViewModel, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = tOReviewViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<String> transferDeleteFlow = this.this$0.transferOnlyStateHolder.getTransferDeleteFlow();
                        final TOReviewViewModel tOReviewViewModel = this.this$0;
                        this.label = 1;
                        if (transferDeleteFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel.1.1.2.1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((String) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(String str, Continuation<? super Unit> continuation) {
                                T t;
                                if (str != null) {
                                    TOReviewViewModel tOReviewViewModel2 = TOReviewViewModel.this;
                                    tOReviewViewModel2._state.setValue(TOReview.State.copy$default((TOReview.State) tOReviewViewModel2._state.getValue(), null, true, false, false, 13, null));
                                    Iterator<T> it = ((TOReview.State) tOReviewViewModel2._state.getValue()).getTransfers().iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            t = (T) null;
                                            break;
                                        }
                                        t = it.next();
                                        if (Intrinsics.areEqual(((TransferEntity) t).getId(), str)) {
                                            break;
                                        }
                                    }
                                    TransferEntity transferEntity = t;
                                    if (transferEntity != null) {
                                        tOReviewViewModel2.deleteTransfer(transferEntity);
                                    }
                                    tOReviewViewModel2.transferOnlyStateHolder.setTransferDelete(null);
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

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: TOReviewViewModel.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1$3", f = "TOReviewViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {134}, m = "invokeSuspend", n = {"$this$consumeEach$iv", "$this$consume$iv$iv", "$this$consumeEach_u24lambda_u240$iv", "$i$f$consumeEach", "$i$f$consume", "$i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
            /* renamed from: com.moneyfarm.sections.pension.transferonly.screens.TOReviewViewModel$1$1$3, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int I$0;
                int I$1;
                int I$2;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                final /* synthetic */ TOReviewViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(TOReviewViewModel tOReviewViewModel, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.this$0 = tOReviewViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x006c A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00b2 A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #0 {all -> 0x00ba, blocks: (B:6:0x0026, B:7:0x006d, B:9:0x0075, B:16:0x004c, B:20:0x008f, B:23:0x00ae, B:24:0x0098, B:27:0x00a1, B:28:0x00a5, B:31:0x00b2, B:38:0x0041), top: B:2:0x0008 }] */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0075 A[Catch: all -> 0x00ba, TryCatch #0 {all -> 0x00ba, blocks: (B:6:0x0026, B:7:0x006d, B:9:0x0075, B:16:0x004c, B:20:0x008f, B:23:0x00ae, B:24:0x0098, B:27:0x00a1, B:28:0x00a5, B:31:0x00b2, B:38:0x0041), top: B:2:0x0008 }] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006a -> B:7:0x006d). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    ReceiveChannel<String> retryConfirmTransfers;
                    int i;
                    TOReviewViewModel tOReviewViewModel;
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
                            retryConfirmTransfers = this.this$0.transferOnlyStateHolder.getRetryConfirmTransfers();
                            i = 0;
                            tOReviewViewModel = this.this$0;
                            it = retryConfirmTransfers.iterator();
                            i2 = 0;
                            i3 = 0;
                            receiveChannel = retryConfirmTransfers;
                            receiveChannel2 = receiveChannel;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(receiveChannel2);
                            this.L$1 = tOReviewViewModel;
                            this.L$2 = retryConfirmTransfers;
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
                            retryConfirmTransfers = (ReceiveChannel) this.L$2;
                            tOReviewViewModel = (TOReviewViewModel) this.L$1;
                            receiveChannel2 = (ReceiveChannel) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            if (((Boolean) obj).booleanValue()) {
                                String next = it.next();
                                int hashCode = next.hashCode();
                                if (hashCode == -1631618524) {
                                    if (!next.equals(TransferOnlyRoute.RETRY_DELETE_REFRESH)) {
                                    }
                                    tOReviewViewModel.refreshTransfers();
                                } else if (hashCode == -1631414002) {
                                    if (next.equals(TransferOnlyRoute.RETRY_CONFIRM_SEND)) {
                                        tOReviewViewModel.confirmTransfers();
                                    }
                                } else if (hashCode == -555285071) {
                                    if (!next.equals(TransferOnlyRoute.RETRY_DELETE_CONFIRM)) {
                                    }
                                    tOReviewViewModel.refreshTransfers();
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(receiveChannel2);
                                this.L$1 = tOReviewViewModel;
                                this.L$2 = retryConfirmTransfers;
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
                                }
                            } else {
                                Unit unit = Unit.INSTANCE;
                                ChannelsKt.cancelConsumed(retryConfirmTransfers, null);
                                return Unit.INSTANCE;
                            }
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(new C02731(TOReviewViewModel.this, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.moneyfarm.MviViewModel
    public void onIntent(TOReview.UserIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent, TOReview.UserIntent.AddNewTransfer.INSTANCE)) {
            ChannelResult.m24457boximpl(this._navigationEvent.mo9388trySendJP2dKIU(TransferOnlyRoute.Provider.INSTANCE));
            return;
        }
        if (intent instanceof TOReview.UserIntent.ClickedTermsAndConditions) {
            MutableStateFlow<TOReview.State> mutableStateFlow = this._state;
            TOReview.UserIntent.ClickedTermsAndConditions clickedTermsAndConditions = (TOReview.UserIntent.ClickedTermsAndConditions) intent;
            mutableStateFlow.setValue(TOReview.State.copy$default(mutableStateFlow.getValue(), null, false, clickedTermsAndConditions.getAccepted(), clickedTermsAndConditions.getAccepted() && !this._state.getValue().getTransfers().isEmpty(), 3, null));
        } else if (intent instanceof TOReview.UserIntent.DeleteTransfer) {
            ChannelResult.m24457boximpl(this._navigationEvent.mo9388trySendJP2dKIU(new TransferOnlyRoute.ReviewDeleteTransfer(((TOReview.UserIntent.DeleteTransfer) intent).getTransfer().getId())));
        } else {
            if (!(intent instanceof TOReview.UserIntent.ConfirmAndContinue)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this._state.getValue().isConfirmAndContinueButtonEnabled()) {
                confirmTransfers();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteTransfer(TransferEntity transfer) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new TOReviewViewModel$deleteTransfer$1(this, transfer, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshTransfers() {
        MutableStateFlow<TOReview.State> mutableStateFlow = this._state;
        mutableStateFlow.setValue(TOReview.State.copy$default(mutableStateFlow.getValue(), null, true, false, false, 13, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new TOReviewViewModel$refreshTransfers$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void confirmTransfers() {
        MutableStateFlow<TOReview.State> mutableStateFlow = this._state;
        mutableStateFlow.setValue(TOReview.State.copy$default(mutableStateFlow.getValue(), null, true, false, false, 13, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new TOReviewViewModel$confirmTransfers$1(this, null), 2, null);
    }
}
