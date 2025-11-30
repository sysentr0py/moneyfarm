package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CuratedCollectionsUIFlowProducer.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.CuratedCollectionsUIFlowProducer$produce$1", f = "CuratedCollectionsUIFlowProducer.kt", i = {0, 1}, l = {27, 31}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
public final class CuratedCollectionsUIFlowProducer$produce$1 extends SuspendLambda implements Function2<FlowCollector<? super XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow<Either<MfErrorEntity, Map<String, InstrumentCollectionEntity>>> $collectionsFlow;
    final /* synthetic */ Feature.CuratedCollections.Config[] $curatedCollectionsConfig;
    final /* synthetic */ AssetTypeEntity $selectedAssetType;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CuratedCollectionsUIFlowProducer$produce$1(Flow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> flow, AssetTypeEntity assetTypeEntity, Feature.CuratedCollections.Config[] configArr, Continuation<? super CuratedCollectionsUIFlowProducer$produce$1> continuation) {
        super(2, continuation);
        this.$collectionsFlow = flow;
        this.$selectedAssetType = assetTypeEntity;
        this.$curatedCollectionsConfig = configArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CuratedCollectionsUIFlowProducer$produce$1 curatedCollectionsUIFlowProducer$produce$1 = new CuratedCollectionsUIFlowProducer$produce$1(this.$collectionsFlow, this.$selectedAssetType, this.$curatedCollectionsConfig, continuation);
        curatedCollectionsUIFlowProducer$produce$1.L$0 = obj;
        return curatedCollectionsUIFlowProducer$produce$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections> flowCollector, Continuation<? super Unit> continuation) {
        return ((CuratedCollectionsUIFlowProducer$produce$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
    
        if (r7.collect(new com.moneyfarm.sections.instrument.discovery.CuratedCollectionsUIFlowProducer$produce$1.AnonymousClass1<>(), r6) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r0.emit(com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.m19258boximpl(com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.m19259constructorimpl(com.moneyfarm.sections.instrument.discovery.XOUIStateModel.Loading.INSTANCE)), r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = flowCollector;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Flow<Either<MfErrorEntity, Map<String, InstrumentCollectionEntity>>> flow = this.$collectionsFlow;
        final AssetTypeEntity assetTypeEntity = this.$selectedAssetType;
        final Feature.CuratedCollections.Config[] configArr = this.$curatedCollectionsConfig;
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
        this.label = 2;
    }
}
