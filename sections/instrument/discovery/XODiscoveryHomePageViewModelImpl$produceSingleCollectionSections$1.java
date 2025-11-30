package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.salesforce.marketingcloud.push.g;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00030\u00020\u00012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u0007H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", "collections", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1", f = "XODiscoveryHomePageViewModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1 extends SuspendLambda implements Function2<Either<? extends MfErrorEntity, ? extends Map<String, ? extends InstrumentCollectionEntity>>, Continuation<? super Flow<? extends List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>>, Object> {
    final /* synthetic */ XODiscoveryParentModel $parentUIModel;
    final /* synthetic */ AssetTypeEntity $selectedAssetType;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ XODiscoveryHomePageViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1(AssetTypeEntity assetTypeEntity, XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, XODiscoveryParentModel xODiscoveryParentModel, Continuation<? super XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1> continuation) {
        super(2, continuation);
        this.$selectedAssetType = assetTypeEntity;
        this.this$0 = xODiscoveryHomePageViewModelImpl;
        this.$parentUIModel = xODiscoveryParentModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1 xODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1 = new XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1(this.$selectedAssetType, this.this$0, this.$parentUIModel, continuation);
        xODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1.L$0 = obj;
        return xODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>> either, Continuation<? super Flow<? extends List<? extends Pair<XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>> continuation) {
        return ((XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1) create(either, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Either<? extends MfErrorEntity, ? extends Map<String, ? extends InstrumentCollectionEntity>> either, Continuation<? super Flow<? extends List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>> continuation) {
        return invoke2((Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>) either, (Continuation<? super Flow<? extends List<? extends Pair<XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow[] flowArr;
        Either either = (Either) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final AssetTypeEntity assetTypeEntity = this.$selectedAssetType;
        final XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl = this.this$0;
        final XODiscoveryParentModel xODiscoveryParentModel = this.$parentUIModel;
        if (either instanceof Either.Right) {
            final List<InstrumentCollectionEntity> filterSingle = XODiscoveryHomePageViewModelImpl.INSTANCE.filterSingle((Map) ((Either.Right) either).getValue(), assetTypeEntity, (Feature.CuratedCollections.Config[]) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.CuratedCollections(), Reflection.getOrCreateKotlinClass(Feature.CuratedCollections.Config[].class)));
            int size = filterSingle.size();
            flowArr = new Flow[size];
            for (final int i = 0; i < size; i++) {
                flowArr[i] = XODiscoveryHomePageViewModelImpl.m19238produceSectionWithId3hTZFzY$default(xODiscoveryHomePageViewModelImpl, null, new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Flow invokeSuspend$lambda$2$lambda$1;
                        invokeSuspend$lambda$2$lambda$1 = XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1.invokeSuspend$lambda$2$lambda$1(XODiscoveryHomePageViewModelImpl.this, xODiscoveryParentModel, assetTypeEntity, i, filterSingle);
                        return invokeSuspend$lambda$2$lambda$1;
                    }
                }, 1, null);
            }
        } else if (either instanceof Either.Left) {
            flowArr = new Flow[0];
        } else {
            throw new NoWhenBranchMatchedException();
        }
        final Flow[] flowArr2 = (Flow[]) Arrays.copyOf(flowArr, flowArr.length);
        return new Flow<List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1$invokeSuspend$$inlined$combine$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Continuation continuation) {
                Flow[] flowArr3 = flowArr2;
                final Flow[] flowArr4 = flowArr2;
                Object combineInternal = CombineKt.combineInternal(flowCollector, flowArr3, new Function0<Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[]>() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1$invokeSuspend$$inlined$combine$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[] invoke() {
                        return new Pair[flowArr4.length];
                    }
                }, new AnonymousClass3(null), continuation);
                return combineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? combineInternal : Unit.INSTANCE;
            }

            /* compiled from: Zip.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1$invokeSuspend$$inlined$combine$1$3", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 0}, l = {234}, m = "invokeSuspend", n = {"$this$combineInternal", g.h}, s = {"L$0", "L$1"})
            /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$1$invokeSuspend$$inlined$combine$1$3, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>, Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public AnonymousClass3(Continuation continuation) {
                    super(3, continuation);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>[] pairArr, Continuation<? super Unit> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                    anonymousClass3.L$0 = flowCollector;
                    anonymousClass3.L$1 = pairArr;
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
                        Pair[] pairArr = (Pair[]) objArr;
                        List listOf = CollectionsKt.listOf(Arrays.copyOf(pairArr, pairArr.length));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                        this.label = 1;
                        if (flowCollector.emit(listOf, this) == coroutine_suspended) {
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
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Flow invokeSuspend$lambda$2$lambda$1(XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, XODiscoveryParentModel xODiscoveryParentModel, AssetTypeEntity assetTypeEntity, int i, List list) {
        SingleCollectionUIFlowProducer singleCollectionUIFlowProducer;
        XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode;
        Flow produce;
        XODiscoveryHomePageViewModelImpl.Companion companion = XODiscoveryHomePageViewModelImpl.INSTANCE;
        singleCollectionUIFlowProducer = xODiscoveryHomePageViewModelImpl.singleCollectionUIFlowProducer;
        if (i % 2 == 0) {
            viewMode = XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large;
        } else {
            viewMode = XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Small;
        }
        produce = companion.produce(singleCollectionUIFlowProducer, xODiscoveryParentModel, assetTypeEntity, viewMode, (InstrumentCollectionEntity) list.get(i));
        return produce;
    }
}
