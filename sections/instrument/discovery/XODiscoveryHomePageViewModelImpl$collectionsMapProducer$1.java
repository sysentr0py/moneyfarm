package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeSideEffect;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001* \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 1}, l = {136, 135}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
public final class XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1 extends SuspendLambda implements Function2<FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, ? extends InstrumentCollectionEntity>>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $invocationCount;
    final /* synthetic */ XODiscoveryParentModel $parentUIModel;
    final /* synthetic */ AssetTypeEntity $selectedAssetType;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ XODiscoveryHomePageViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1(XODiscoveryParentModel xODiscoveryParentModel, XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl, AssetTypeEntity assetTypeEntity, int i, Continuation<? super XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1> continuation) {
        super(2, continuation);
        this.$parentUIModel = xODiscoveryParentModel;
        this.this$0 = xODiscoveryHomePageViewModelImpl;
        this.$selectedAssetType = assetTypeEntity;
        this.$invocationCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1 xODiscoveryHomePageViewModelImpl$collectionsMapProducer$1 = new XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1(this.$parentUIModel, this.this$0, this.$selectedAssetType, this.$invocationCount, continuation);
        xODiscoveryHomePageViewModelImpl$collectionsMapProducer$1.L$0 = obj;
        return xODiscoveryHomePageViewModelImpl$collectionsMapProducer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, ? extends InstrumentCollectionEntity>>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> flowCollector, Continuation<? super Unit> continuation) {
        return ((XODiscoveryHomePageViewModelImpl$collectionsMapProducer$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0125, code lost:
    
        if (r2.emit(r9, r8) == r1) goto L37;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TradingRepository tradingRepository;
        FlowCollector flowCollector;
        Channel channel;
        InstrumentCollectionEntity instrumentCollectionEntity;
        Channel channel2;
        FlowCollector flowCollector2 = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$parentUIModel.getLaunchMode() instanceof XODiscoveryRootArgs.LaunchMode.OpenInstrumentInDiscovery) {
                channel = this.this$0._sideEffectFlow;
                channel.mo9388trySendJP2dKIU(new XODiscoveryHomeSideEffect.OpenInstrument(((XODiscoveryRootArgs.LaunchMode.OpenInstrumentInDiscovery) this.$parentUIModel.getLaunchMode()).getId()));
            }
            tradingRepository = this.this$0.repository;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = flowCollector2;
            this.label = 1;
            obj = tradingRepository.getTradingCollections(this.$parentUIModel.getProduct().getValue().getKey(), XOPageViewModelCommon.INSTANCE.resolveAssetTypesFromSelection(this.$selectedAssetType, this.$parentUIModel), this);
            if (obj != coroutine_suspended) {
                flowCollector = flowCollector2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        flowCollector = (FlowCollector) this.L$1;
        ResultKt.throwOnFailure(obj);
        Either.Right right = (Either) obj;
        if (right instanceof Either.Right) {
            List list = (List) ((Either.Right) right).getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj2 : list) {
                linkedHashMap.put(((InstrumentCollectionEntity) obj2).getId(), obj2);
            }
            right = new Either.Right(linkedHashMap);
        } else if (!(right instanceof Either.Left)) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = this.$invocationCount;
        XODiscoveryParentModel xODiscoveryParentModel = this.$parentUIModel;
        XODiscoveryHomePageViewModelImpl xODiscoveryHomePageViewModelImpl = this.this$0;
        if (right.isRight()) {
            Map map = (Map) ((Either.Right) right).getValue();
            if (i2 == 0 && (xODiscoveryParentModel.getLaunchMode() instanceof XODiscoveryRootArgs.LaunchMode.OpenCollectionInDiscovery) && (instrumentCollectionEntity = (InstrumentCollectionEntity) map.get(((XODiscoveryRootArgs.LaunchMode.OpenCollectionInDiscovery) xODiscoveryParentModel.getLaunchMode()).m19293unboximpl())) != null) {
                channel2 = xODiscoveryHomePageViewModelImpl._sideEffectFlow;
                channel2.mo9388trySendJP2dKIU(new XODiscoveryHomeSideEffect.OpenCollection(instrumentCollectionEntity.getId(), instrumentCollectionEntity.getName()));
            }
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
        this.L$1 = null;
        this.label = 2;
    }
}
