package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XOAllAssetsPageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/discovery/XOPagingUIModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsCustomListItem;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$uiStateFlow$1", f = "XOAllAssetsPageViewModelImpl.kt", i = {0, 0, 0}, l = {89}, m = "invokeSuspend", n = {"$this$channelFlow", "pagingJob", "uiStateTransformInvocations"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class XOAllAssetsPageViewModelImpl$uiStateFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Trackers $trackers;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ XOAllAssetsPageViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XOAllAssetsPageViewModelImpl$uiStateFlow$1(XOAllAssetsPageViewModelImpl xOAllAssetsPageViewModelImpl, Trackers trackers, Continuation<? super XOAllAssetsPageViewModelImpl$uiStateFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = xOAllAssetsPageViewModelImpl;
        this.$trackers = trackers;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XOAllAssetsPageViewModelImpl$uiStateFlow$1 xOAllAssetsPageViewModelImpl$uiStateFlow$1 = new XOAllAssetsPageViewModelImpl$uiStateFlow$1(this.this$0, this.$trackers, continuation);
        xOAllAssetsPageViewModelImpl$uiStateFlow$1.L$0 = obj;
        return xOAllAssetsPageViewModelImpl$uiStateFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> producerScope, Continuation<? super Unit> continuation) {
        return ((XOAllAssetsPageViewModelImpl$uiStateFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow parentUiModelAndCollectionFlow;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            parentUiModelAndCollectionFlow = this.this$0.getParentUiModelAndCollectionFlow();
            mutableStateFlow = this.this$0.userSelectedAssetTypeFlow;
            mutableStateFlow2 = this.this$0.filtersCacheFlow;
            Flow combine = FlowKt.combine(parentUiModelAndCollectionFlow, mutableStateFlow, mutableStateFlow2, AnonymousClass3.INSTANCE);
            final XOAllAssetsPageViewModelImpl xOAllAssetsPageViewModelImpl = this.this$0;
            final Trackers trackers = this.$trackers;
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
            this.L$2 = SpillingKt.nullOutSpilledVariable(intRef);
            this.label = 1;
            if (combine.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$uiStateFlow$1.4
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Triple<? extends LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>>, ? extends AssetTypeEntity, ? extends Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>>>) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: XOAllAssetsPageViewModelImpl.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$uiStateFlow$1$4$1", f = "XOAllAssetsPageViewModelImpl.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$uiStateFlow$1$4$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ ProducerScope<LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> $$this$channelFlow;
                    final /* synthetic */ Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>> $filtersCache;
                    final /* synthetic */ LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>> $parentUIModelAndCollection;
                    final /* synthetic */ AssetTypeEntity $selected;
                    final /* synthetic */ Trackers $trackers;
                    final /* synthetic */ Ref.IntRef $uiStateTransformInvocations;
                    private /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ XOAllAssetsPageViewModelImpl this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(ProducerScope<? super LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> producerScope, LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>> liveDataResult, XOAllAssetsPageViewModelImpl xOAllAssetsPageViewModelImpl, AssetTypeEntity assetTypeEntity, Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>> map, Ref.IntRef intRef, Trackers trackers, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$$this$channelFlow = producerScope;
                        this.$parentUIModelAndCollection = liveDataResult;
                        this.this$0 = xOAllAssetsPageViewModelImpl;
                        this.$selected = assetTypeEntity;
                        this.$filtersCache = map;
                        this.$uiStateTransformInvocations = intRef;
                        this.$trackers = trackers;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$channelFlow, this.$parentUIModelAndCollection, this.this$0, this.$selected, this.$filtersCache, this.$uiStateTransformInvocations, this.$trackers, continuation);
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
                        ITrackableEvent viewedTrackingEvent;
                        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            ProducerScope<LiveDataResult<XOPagingUIModel<XOAllAssetsCustomListItem>>> producerScope = this.$$this$channelFlow;
                            LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>> liveDataResult = this.$parentUIModelAndCollection;
                            if (liveDataResult != null) {
                                XOAllAssetsPageViewModelImpl xOAllAssetsPageViewModelImpl = this.this$0;
                                AssetTypeEntity assetTypeEntity = this.$selected;
                                Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>> map = this.$filtersCache;
                                Ref.IntRef intRef = this.$uiStateTransformInvocations;
                                Trackers trackers = this.$trackers;
                                if (liveDataResult instanceof LiveDataResult.ErrorException) {
                                    loading = new LiveDataResult.ErrorException(((LiveDataResult.ErrorException) liveDataResult).getErr());
                                } else if (liveDataResult instanceof LiveDataResult.Failure) {
                                    loading = new LiveDataResult.Failure(((LiveDataResult.Failure) liveDataResult).getErr());
                                } else if (liveDataResult instanceof LiveDataResult.Loading) {
                                    LiveDataResult.Loading loading2 = (LiveDataResult.Loading) liveDataResult;
                                    loading = new LiveDataResult.Loading(loading2.getLoading(), loading2.getLoadingMessage());
                                } else if (liveDataResult instanceof LiveDataResult.Success) {
                                    Pair pair = (Pair) ((LiveDataResult.Success) liveDataResult).getData();
                                    loading = xOAllAssetsPageViewModelImpl.transformToUiState(coroutineScope, pair, assetTypeEntity, map.get(assetTypeEntity));
                                    if (intRef.element == 0 && (viewedTrackingEvent = XOAllAssetsPageViewModelImpl.INSTANCE.getViewedTrackingEvent((InstrumentCollectionEntity) pair.getSecond())) != null) {
                                        trackers.trackEvent(viewedTrackingEvent);
                                    }
                                    intRef.element++;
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

                public final Object emit(Triple<? extends LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>>, ? extends AssetTypeEntity, ? extends Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>>> triple, Continuation<? super Unit> continuation) {
                    Job launch$default;
                    LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>> component1 = triple.component1();
                    AssetTypeEntity component2 = triple.component2();
                    Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>> component3 = triple.component3();
                    Job job = objectRef.element;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    Ref.ObjectRef<Job> objectRef2 = objectRef;
                    launch$default = BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new AnonymousClass1(producerScope, component1, xOAllAssetsPageViewModelImpl, component2, component3, intRef, trackers, null), 3, null);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XOAllAssetsPageViewModelImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$uiStateFlow$1$3, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4<LiveDataResult<Pair<? extends XODiscoveryParentModel, ? extends InstrumentCollectionEntity>>, AssetTypeEntity, Map<AssetTypeEntity, ? extends SortTypeEntity<InstrumentsSortFieldEntity>>, Continuation<? super Triple<? extends LiveDataResult<Pair<? extends XODiscoveryParentModel, ? extends InstrumentCollectionEntity>>, ? extends AssetTypeEntity, ? extends Map<AssetTypeEntity, ? extends SortTypeEntity<InstrumentsSortFieldEntity>>>>, Object>, SuspendFunction {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>> liveDataResult, AssetTypeEntity assetTypeEntity, Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>> map, Continuation<? super Triple<? extends LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>>, ? extends AssetTypeEntity, ? extends Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>>>> continuation) {
            return XOAllAssetsPageViewModelImpl$uiStateFlow$1.invokeSuspend$lambda$0(liveDataResult, assetTypeEntity, map, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(LiveDataResult<Pair<? extends XODiscoveryParentModel, ? extends InstrumentCollectionEntity>> liveDataResult, AssetTypeEntity assetTypeEntity, Map<AssetTypeEntity, ? extends SortTypeEntity<InstrumentsSortFieldEntity>> map, Continuation<? super Triple<? extends LiveDataResult<Pair<? extends XODiscoveryParentModel, ? extends InstrumentCollectionEntity>>, ? extends AssetTypeEntity, ? extends Map<AssetTypeEntity, ? extends SortTypeEntity<InstrumentsSortFieldEntity>>>> continuation) {
            return invoke2((LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>>) liveDataResult, assetTypeEntity, (Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>>) map, (Continuation<? super Triple<? extends LiveDataResult<Pair<XODiscoveryParentModel, InstrumentCollectionEntity>>, ? extends AssetTypeEntity, ? extends Map<AssetTypeEntity, SortTypeEntity<InstrumentsSortFieldEntity>>>>) continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$lambda$0(LiveDataResult liveDataResult, AssetTypeEntity assetTypeEntity, Map map, Continuation continuation) {
        return new Triple(liveDataResult, assetTypeEntity, map);
    }
}
