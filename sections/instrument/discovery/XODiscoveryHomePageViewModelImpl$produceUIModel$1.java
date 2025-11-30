package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import arrow.core.Either;
import com.auth0.android.authentication.ParameterBuilder;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/moneyfarm/domain/entities/LiveDataResult$Success;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0, 0}, l = {191}, m = "invokeSuspend", n = {"$this$channelFlow", "collectionsFlow", "assetTypeCollection"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class XODiscoveryHomePageViewModelImpl$produceUIModel$1 extends SuspendLambda implements Function2<ProducerScope<? super LiveDataResult.Success<XODiscoveryHomeUIModel>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $invocationCount;
    final /* synthetic */ XODiscoveryParentModel $parentUIModel;
    final /* synthetic */ AssetTypeEntity $selectedAssetType;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ XODiscoveryHomePageViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryHomePageViewModelImpl$produceUIModel$1(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, int i, XODiscoveryParentModel xODiscoveryParentModel, AssetTypeEntity assetTypeEntity, Continuation<? super XODiscoveryHomePageViewModelImpl$produceUIModel$1> continuation) {
        super(2, continuation);
        this.this$0 = xODiscoveryHomePageViewModelImpl;
        this.$invocationCount = i;
        this.$parentUIModel = xODiscoveryParentModel;
        this.$selectedAssetType = assetTypeEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryHomePageViewModelImpl$produceUIModel$1 xODiscoveryHomePageViewModelImpl$produceUIModel$1 = new XODiscoveryHomePageViewModelImpl$produceUIModel$1(this.this$0, this.$invocationCount, this.$parentUIModel, this.$selectedAssetType, continuation);
        xODiscoveryHomePageViewModelImpl$produceUIModel$1.L$0 = obj;
        return xODiscoveryHomePageViewModelImpl$produceUIModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super LiveDataResult.Success<XODiscoveryHomeUIModel>> producerScope, Continuation<? super Unit> continuation) {
        return ((XODiscoveryHomePageViewModelImpl$produceUIModel$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow collectionsMapProducer;
        Flow produceSingleCollectionSections;
        Flow produceCollectionGroupSections;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            collectionsMapProducer = this.this$0.collectionsMapProducer(this.$invocationCount, this.$parentUIModel, this.$selectedAssetType);
            SharedFlow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> shareIn = FlowKt.shareIn(collectionsMapProducer, producerScope, SharingStarted.INSTANCE.getEagerly(), 1);
            final XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl = this.this$0;
            final XODiscoveryParentModel xODiscoveryParentModel = this.$parentUIModel;
            final AssetTypeEntity assetTypeEntity = this.$selectedAssetType;
            final Flow m19238produceSectionWithId3hTZFzY$default = XODiscoveryHomePageViewModelImpl.m19238produceSectionWithId3hTZFzY$default(xODiscoveryHomePageViewModelImpl, null, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Flow invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = XODiscoveryHomePageViewModelImpl$produceUIModel$1.invokeSuspend$lambda$0(XODiscoveryHomePageViewModelImpl.this, xODiscoveryParentModel, assetTypeEntity);
                    return invokeSuspend$lambda$0;
                }
            }, 1, null);
            Flow<List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flow = new Flow<List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Continuation continuation) {
                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                }

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$map$1$2", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    /* loaded from: classes10.dex */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        int i;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                i = anonymousClass1.label;
                                if (i != 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    FlowCollector flowCollector = this.$this_unsafeFlow;
                                    List listOf = CollectionsKt.listOf((Pair) obj);
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(listOf, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    int i2 = anonymousClass1.I$0;
                                    Object obj3 = anonymousClass1.L$2;
                                    Object obj4 = anonymousClass1.L$0;
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        anonymousClass1 = new AnonymousClass1(continuation);
                        Object obj22 = anonymousClass1.result;
                        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        i = anonymousClass1.label;
                        if (i != 0) {
                        }
                        return Unit.INSTANCE;
                    }
                }
            };
            produceSingleCollectionSections = this.this$0.produceSingleCollectionSections(shareIn, this.$parentUIModel, this.$selectedAssetType);
            produceCollectionGroupSections = this.this$0.produceCollectionGroupSections(shareIn);
            final Flow[] flowArr = {this.this$0.producePromoSection(), this.this$0.produceCuratedCollectionsSection(shareIn, this.$selectedAssetType), produceSingleCollectionSections, flow, produceCollectionGroupSections};
            final XODiscoveryParentModel xODiscoveryParentModel2 = this.$parentUIModel;
            final AssetTypeEntity assetTypeEntity2 = this.$selectedAssetType;
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(shareIn);
            this.L$2 = SpillingKt.nullOutSpilledVariable(flow);
            this.label = 1;
            if (new Flow<LiveDataResult.Success<XODiscoveryHomeUIModel>>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$combine$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super LiveDataResult.Success<XODiscoveryHomeUIModel>> flowCollector, Continuation continuation) {
                    Flow[] flowArr2 = flowArr;
                    final Flow[] flowArr3 = flowArr;
                    Object combineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new Function0<List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>[]>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$combine$1.2
                        @Override // kotlin.jvm.functions.Function0
                        public final List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>[] invoke() {
                            return new List[flowArr3.length];
                        }
                    }, new AnonymousClass3(null, xODiscoveryParentModel2, assetTypeEntity2), continuation);
                    return combineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? combineInternal : Unit.INSTANCE;
                }

                /* compiled from: Zip.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$combine$1$3", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0}, l = {234}, m = "invokeSuspend", n = {"$this$combineInternal", g.h}, s = {"L$0", "L$1"})
                /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$invokeSuspend$$inlined$combine$1$3, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super LiveDataResult.Success<XODiscoveryHomeUIModel>>, List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>[], Continuation<? super Unit>, Object> {
                    final /* synthetic */ XODiscoveryParentModel $parentUIModel$inlined;
                    final /* synthetic */ AssetTypeEntity $selectedAssetType$inlined;
                    private /* synthetic */ Object L$0;
                    /* synthetic */ Object L$1;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(Continuation continuation, XODiscoveryParentModel xODiscoveryParentModel, AssetTypeEntity assetTypeEntity) {
                        super(3, continuation);
                        this.$parentUIModel$inlined = xODiscoveryParentModel;
                        this.$selectedAssetType$inlined = assetTypeEntity;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(FlowCollector<? super LiveDataResult.Success<XODiscoveryHomeUIModel>> flowCollector, List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>[] listArr, Continuation<? super Unit> continuation) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.$parentUIModel$inlined, this.$selectedAssetType$inlined);
                        anonymousClass3.L$0 = flowCollector;
                        anonymousClass3.L$1 = listArr;
                        return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            FlowCollector flowCollector = (FlowCollector) this.L$0;
                            Object[] objArr = (Object[]) this.L$1;
                            AnonymousClass3 anonymousClass3 = this;
                            List[] listArr = (List[]) objArr;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(listArr.length);
                            ArrayList<Pair> arrayList = new ArrayList();
                            for (List list : listArr) {
                                CollectionsKt.addAll(arrayList, list);
                            }
                            for (Pair pair : arrayList) {
                                UUID value = ((XODiscoveryHomeUIModel.SectionId) pair.component1()).getValue();
                                XODiscoveryHomeUIModel.SectionUIModel sectionUIModel = (XODiscoveryHomeUIModel.SectionUIModel) pair.component2();
                                if (sectionUIModel != null) {
                                    linkedHashMap.put(XODiscoveryHomeUIModel.SectionId.m19240boximpl(value), sectionUIModel);
                                }
                            }
                            LiveDataResult.Success success = new LiveDataResult.Success(new XODiscoveryHomeUIModel(this.$parentUIModel$inlined.getSupportedAssetTypesConfig(), this.$selectedAssetType$inlined, linkedHashMap));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                            this.label = 1;
                            if (flowCollector.emit(success, anonymousClass3) == coroutine_suspended) {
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
            }.collect(new AnonymousClass2(producerScope), this) == coroutine_suspended) {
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
    public static final Flow invokeSuspend$lambda$0(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, XODiscoveryParentModel xODiscoveryParentModel, AssetTypeEntity assetTypeEntity) {
        SingleCollectionUIFlowProducer singleCollectionUIFlowProducer;
        Flow produce;
        XODiscoveryHomePageViewModelImpl.Companion companion = XODiscoveryHomePageViewModelImpl.INSTANCE;
        singleCollectionUIFlowProducer = xODiscoveryHomePageViewModelImpl.singleCollectionUIFlowProducer;
        produce = companion.produce(singleCollectionUIFlowProducer, xODiscoveryParentModel, assetTypeEntity, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, null);
        return produce;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XODiscoveryHomePageViewModelImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceUIModel$1$2, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass2 implements FlowCollector, FunctionAdapter {
        final /* synthetic */ ProducerScope<LiveDataResult.Success<XODiscoveryHomeUIModel>> $tmp0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ProducerScope<? super LiveDataResult.Success<XODiscoveryHomeUIModel>> producerScope) {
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

        public final Object emit(LiveDataResult.Success<XODiscoveryHomeUIModel> success, Continuation<? super Unit> continuation) {
            Object send = this.$tmp0.send(success, continuation);
            return send == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? send : Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((LiveDataResult.Success<XODiscoveryHomeUIModel>) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
