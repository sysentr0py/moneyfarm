package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.authentication.ParameterBuilder;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$uiStateFlow$1", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0}, l = {81}, m = "invokeSuspend", n = {"$this$channelFlow", "uiModelProducerInvocations"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class XODiscoveryHomePageViewModelImpl$uiStateFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super LiveDataResult<XODiscoveryHomeUIModel>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ XODiscoveryHomePageViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryHomePageViewModelImpl$uiStateFlow$1(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, Continuation<? super XODiscoveryHomePageViewModelImpl$uiStateFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = xODiscoveryHomePageViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryHomePageViewModelImpl$uiStateFlow$1 xODiscoveryHomePageViewModelImpl$uiStateFlow$1 = new XODiscoveryHomePageViewModelImpl$uiStateFlow$1(this.this$0, continuation);
        xODiscoveryHomePageViewModelImpl$uiStateFlow$1.L$0 = obj;
        return xODiscoveryHomePageViewModelImpl$uiStateFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super LiveDataResult<XODiscoveryHomeUIModel>> producerScope, Continuation<? super Unit> continuation) {
        return ((XODiscoveryHomePageViewModelImpl$uiStateFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow mutableSharedFlow;
        MutableSharedFlow mutableSharedFlow2;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            mutableSharedFlow = this.this$0.parentUiModelFlow;
            mutableSharedFlow2 = this.this$0.selectedAssetType;
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(intRef);
            this.label = 1;
            if (FlowKt.collectLatest(FlowKt.combine(mutableSharedFlow, FlowKt.distinctUntilChanged(mutableSharedFlow2), AnonymousClass3.INSTANCE), new AnonymousClass4(producerScope, intRef, this.this$0, null), this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XODiscoveryHomePageViewModelImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$uiStateFlow$1$3, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3<LiveDataResult<XODiscoveryParentModel>, AssetTypeEntity, Continuation<? super Pair<? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>>, Object>, SuspendFunction {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(LiveDataResult<XODiscoveryParentModel> liveDataResult, AssetTypeEntity assetTypeEntity, Continuation<? super Pair<? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>> continuation) {
            return XODiscoveryHomePageViewModelImpl$uiStateFlow$1.invokeSuspend$lambda$0(liveDataResult, assetTypeEntity, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XODiscoveryHomePageViewModelImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012+\u0010\u0002\u001a'\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentModel;", "Lkotlin/ParameterName;", "name", "a", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$uiStateFlow$1$4", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {84, 86, 88, 91, 93}, m = "invokeSuspend", n = {"<destruct>", "parentUIModel", "selected", "<destruct>", "parentUIModel", "selected", "<destruct>", "parentUIModel", "selected", "<destruct>", "parentUIModel", "selected", "<destruct>", "parentUIModel", "selected"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$uiStateFlow$1$4, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<Pair<? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProducerScope<LiveDataResult<XODiscoveryHomeUIModel>> $$this$channelFlow;
        final /* synthetic */ Ref.IntRef $uiModelProducerInvocations;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ XODiscoveryHomePageViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(ProducerScope<? super LiveDataResult<XODiscoveryHomeUIModel>> producerScope, Ref.IntRef intRef, XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$$this$channelFlow = producerScope;
            this.$uiModelProducerInvocations = intRef;
            this.this$0 = xODiscoveryHomePageViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$$this$channelFlow, this.$uiModelProducerInvocations, this.this$0, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
        
            if (r9.$$this$channelFlow.send(new com.moneyfarm.domain.entities.LiveDataResult.ErrorException(((com.moneyfarm.domain.entities.LiveDataResult.ErrorException) r10).getErr()), r9) == r1) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x013f, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x009e, code lost:
        
            if (r9.$$this$channelFlow.send(new com.moneyfarm.domain.entities.LiveDataResult.Failure(((com.moneyfarm.domain.entities.LiveDataResult.Failure) r10).getErr()), r9) == r1) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00d3, code lost:
        
            if (r9.$$this$channelFlow.send(new com.moneyfarm.domain.entities.LiveDataResult.Loading(r6.getLoading(), r6.getLoadingMessage()), r9) == r1) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x011a, code lost:
        
            if (r3.collect(new com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$uiStateFlow$1.AnonymousClass4.AnonymousClass1(r9.$$this$channelFlow), r9) == r1) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x013d, code lost:
        
            if (r9.$$this$channelFlow.send(null, r9) == r1) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Flow produceUIModel;
            Pair pair = (Pair) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LiveDataResult liveDataResult = (LiveDataResult) pair.component1();
                AssetTypeEntity assetTypeEntity = (AssetTypeEntity) pair.component2();
                if (liveDataResult instanceof LiveDataResult.ErrorException) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(assetTypeEntity);
                    this.label = 1;
                } else if (liveDataResult instanceof LiveDataResult.Failure) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(assetTypeEntity);
                    this.label = 2;
                } else if (liveDataResult instanceof LiveDataResult.Loading) {
                    LiveDataResult.Loading loading = (LiveDataResult.Loading) liveDataResult;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(assetTypeEntity);
                    this.label = 3;
                } else if (liveDataResult instanceof LiveDataResult.Success) {
                    this.$uiModelProducerInvocations.element++;
                    produceUIModel = this.this$0.produceUIModel(this.$uiModelProducerInvocations.element, (XODiscoveryParentModel) ((LiveDataResult.Success) liveDataResult).getData(), assetTypeEntity);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(assetTypeEntity);
                    this.label = 4;
                } else {
                    if (liveDataResult != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(assetTypeEntity);
                    this.label = 5;
                }
            } else {
                if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: XODiscoveryHomePageViewModelImpl.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$uiStateFlow$1$4$1, reason: invalid class name */
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
            final /* synthetic */ ProducerScope<LiveDataResult<XODiscoveryHomeUIModel>> $tmp0;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(ProducerScope<? super LiveDataResult<XODiscoveryHomeUIModel>> producerScope) {
                this.$tmp0 = producerScope;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.$tmp0, ProducerScope.class, ParameterBuilder.SEND_KEY, "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            public final Object emit(LiveDataResult<XODiscoveryHomeUIModel> liveDataResult, Continuation<? super Unit> continuation) {
                Object send = this.$tmp0.send(liveDataResult, continuation);
                return send == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? send : Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((LiveDataResult<XODiscoveryHomeUIModel>) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$lambda$0(LiveDataResult liveDataResult, AssetTypeEntity assetTypeEntity, Continuation continuation) {
        return new Pair(liveDataResult, assetTypeEntity);
    }
}
