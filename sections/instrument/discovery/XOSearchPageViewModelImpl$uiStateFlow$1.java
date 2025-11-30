package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XOSearchPageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOSearchPageCustomListItem;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl$uiStateFlow$1", f = "XOSearchPageViewModelImpl.kt", i = {0, 0}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {"$this$channelFlow", "pagingJob"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class XOSearchPageViewModelImpl$uiStateFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ XOSearchPageViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XOSearchPageViewModelImpl$uiStateFlow$1(XOSearchPageViewModelImpl xOSearchPageViewModelImpl, Continuation<? super XOSearchPageViewModelImpl$uiStateFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = xOSearchPageViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XOSearchPageViewModelImpl$uiStateFlow$1 xOSearchPageViewModelImpl$uiStateFlow$1 = new XOSearchPageViewModelImpl$uiStateFlow$1(this.this$0, continuation);
        xOSearchPageViewModelImpl$uiStateFlow$1.L$0 = obj;
        return xOSearchPageViewModelImpl$uiStateFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> producerScope, Continuation<? super Unit> continuation) {
        return ((XOSearchPageViewModelImpl$uiStateFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Flow debounce = FlowKt.debounce(FlowKt.withIndex(this.this$0.getSearchQueryFlow()), new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl$uiStateFlow$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    long invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = XOSearchPageViewModelImpl$uiStateFlow$1.invokeSuspend$lambda$0((IndexedValue) obj2);
                    return Long.valueOf(invokeSuspend$lambda$0);
                }
            });
            mutableStateFlow = this.this$0.parentUiModelFlow;
            mutableStateFlow2 = this.this$0.selectedAssetType;
            Flow combine = FlowKt.combine(debounce, mutableStateFlow, mutableStateFlow2, AnonymousClass4.INSTANCE);
            final XOSearchPageViewModelImpl xOSearchPageViewModelImpl = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
            this.label = 1;
            if (combine.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl$uiStateFlow$1.5
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Triple<IndexedValue<String>, ? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: XOSearchPageViewModelImpl.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl$uiStateFlow$1$5$1", f = "XOSearchPageViewModelImpl.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl$uiStateFlow$1$5$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ ProducerScope<LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> $$this$channelFlow;
                    final /* synthetic */ LiveDataResult<XODiscoveryParentModel> $parentUIModel;
                    final /* synthetic */ IndexedValue<String> $query;
                    final /* synthetic */ AssetTypeEntity $selected;
                    private /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ XOSearchPageViewModelImpl this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(ProducerScope<? super LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> producerScope, LiveDataResult<XODiscoveryParentModel> liveDataResult, XOSearchPageViewModelImpl xOSearchPageViewModelImpl, IndexedValue<String> indexedValue, AssetTypeEntity assetTypeEntity, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$$this$channelFlow = producerScope;
                        this.$parentUIModel = liveDataResult;
                        this.this$0 = xOSearchPageViewModelImpl;
                        this.$query = indexedValue;
                        this.$selected = assetTypeEntity;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$channelFlow, this.$parentUIModel, this.this$0, this.$query, this.$selected, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        LiveDataResult.Loading loading;
                        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            ProducerScope<LiveDataResult<XOPagingUIModel<XOSearchPageCustomListItem>>> producerScope = this.$$this$channelFlow;
                            LiveDataResult<XODiscoveryParentModel> liveDataResult = this.$parentUIModel;
                            if (liveDataResult != null) {
                                XOSearchPageViewModelImpl xOSearchPageViewModelImpl = this.this$0;
                                IndexedValue<String> indexedValue = this.$query;
                                AssetTypeEntity assetTypeEntity = this.$selected;
                                if (liveDataResult instanceof LiveDataResult.ErrorException) {
                                    loading = new LiveDataResult.ErrorException(((LiveDataResult.ErrorException) liveDataResult).getErr());
                                } else if (liveDataResult instanceof LiveDataResult.Failure) {
                                    loading = new LiveDataResult.Failure(((LiveDataResult.Failure) liveDataResult).getErr());
                                } else if (liveDataResult instanceof LiveDataResult.Loading) {
                                    LiveDataResult.Loading loading2 = (LiveDataResult.Loading) liveDataResult;
                                    loading = new LiveDataResult.Loading(loading2.getLoading(), loading2.getLoadingMessage());
                                } else if (liveDataResult instanceof LiveDataResult.Success) {
                                    loading = xOSearchPageViewModelImpl.transformToUiState(coroutineScope, indexedValue, (XODiscoveryParentModel) ((LiveDataResult.Success) liveDataResult).getData(), assetTypeEntity);
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                loading = null;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.label = 1;
                            if (producerScope.send(loading, this) == coroutine_suspended) {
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

                public final Object emit(Triple<IndexedValue<String>, ? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity> triple, Continuation<? super Unit> continuation) {
                    Job launch$default;
                    IndexedValue<String> component1 = triple.component1();
                    LiveDataResult<XODiscoveryParentModel> component2 = triple.component2();
                    AssetTypeEntity component3 = triple.component3();
                    Job job = objectRef.element;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    Ref.ObjectRef<Job> objectRef2 = objectRef;
                    launch$default = BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new AnonymousClass1(producerScope, component2, xOSearchPageViewModelImpl, component1, component3, null), 3, null);
                    objectRef2.element = (T) launch$default;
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invokeSuspend$lambda$0(IndexedValue indexedValue) {
        return indexedValue.getIndex() == 0 ? 0L : 250L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XOSearchPageViewModelImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XOSearchPageViewModelImpl$uiStateFlow$1$4, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function4<IndexedValue<? extends String>, LiveDataResult<XODiscoveryParentModel>, AssetTypeEntity, Continuation<? super Triple<? extends IndexedValue<? extends String>, ? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>>, Object>, SuspendFunction {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(IndexedValue<? extends String> indexedValue, LiveDataResult<XODiscoveryParentModel> liveDataResult, AssetTypeEntity assetTypeEntity, Continuation<? super Triple<? extends IndexedValue<? extends String>, ? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>> continuation) {
            return invoke2((IndexedValue<String>) indexedValue, liveDataResult, assetTypeEntity, (Continuation<? super Triple<IndexedValue<String>, ? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(IndexedValue<String> indexedValue, LiveDataResult<XODiscoveryParentModel> liveDataResult, AssetTypeEntity assetTypeEntity, Continuation<? super Triple<IndexedValue<String>, ? extends LiveDataResult<XODiscoveryParentModel>, ? extends AssetTypeEntity>> continuation) {
            return XOSearchPageViewModelImpl$uiStateFlow$1.invokeSuspend$lambda$1(indexedValue, liveDataResult, assetTypeEntity, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$lambda$1(IndexedValue indexedValue, LiveDataResult liveDataResult, AssetTypeEntity assetTypeEntity, Continuation continuation) {
        return new Triple(indexedValue, liveDataResult, assetTypeEntity);
    }
}
