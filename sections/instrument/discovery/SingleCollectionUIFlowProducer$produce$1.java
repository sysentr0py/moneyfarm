package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.interactors.fees.PromoFreeFeesUseCase;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SingleCollectionUIFlowProducer.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.SingleCollectionUIFlowProducer$produce$1", f = "SingleCollectionUIFlowProducer.kt", i = {0, 1, 2, 2, 3, 3}, l = {28, 38, 41, 40}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "promoFees", "$this$flow", "promoFees"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class SingleCollectionUIFlowProducer$produce$1 extends SuspendLambda implements Function2<FlowCollector<? super XODiscoveryHomeUIModel.SectionUIModel.SingleCollection>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<AssetTypeEntity> $assetTypes;
    final /* synthetic */ InstrumentCollectionEntity $collection;
    final /* synthetic */ XOProductEntity $product;
    final /* synthetic */ SortTypeEntity<InstrumentsSortFieldEntity> $sort;
    final /* synthetic */ XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode $type;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SingleCollectionUIFlowProducer this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleCollectionUIFlowProducer$produce$1(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode, InstrumentCollectionEntity instrumentCollectionEntity, SingleCollectionUIFlowProducer singleCollectionUIFlowProducer, XOProductEntity xOProductEntity, SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity, List<? extends AssetTypeEntity> list, Continuation<? super SingleCollectionUIFlowProducer$produce$1> continuation) {
        super(2, continuation);
        this.$type = viewMode;
        this.$collection = instrumentCollectionEntity;
        this.this$0 = singleCollectionUIFlowProducer;
        this.$product = xOProductEntity;
        this.$sort = sortTypeEntity;
        this.$assetTypes = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SingleCollectionUIFlowProducer$produce$1 singleCollectionUIFlowProducer$produce$1 = new SingleCollectionUIFlowProducer$produce$1(this.$type, this.$collection, this.this$0, this.$product, this.$sort, this.$assetTypes, continuation);
        singleCollectionUIFlowProducer$produce$1.L$0 = obj;
        return singleCollectionUIFlowProducer$produce$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super XODiscoveryHomeUIModel.SectionUIModel.SingleCollection> flowCollector, Continuation<? super Unit> continuation) {
        return ((SingleCollectionUIFlowProducer$produce$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0182, code lost:
    
        if (r3.emit(r10, r21) != r2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009d, code lost:
    
        if (r3 == r2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0088, code lost:
    
        if (r1.emit(new com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.SingleCollection(r11, r12, r13, r14, com.moneyfarm.sections.instrument.discovery.XOUIStateModel.Loading.INSTANCE), r21) == r2) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0142  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Integer instrumentCount;
        PromoFreeFeesUseCase promoFreeFeesUseCase;
        Object invoke;
        TradingRepository tradingRepository;
        int pageSize;
        Object tradingOrderInstrument$default;
        PromoFreeFeesEntity promoFreeFeesEntity;
        FlowCollector flowCollector;
        Either either;
        XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection;
        List mapToCollectionItems;
        Integer instrumentCount2;
        FlowCollector flowCollector2 = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode = this.$type;
            InstrumentCollectionEntity instrumentCollectionEntity = this.$collection;
            String name = instrumentCollectionEntity != null ? instrumentCollectionEntity.getName() : null;
            InstrumentCollectionEntity instrumentCollectionEntity2 = this.$collection;
            String id = instrumentCollectionEntity2 != null ? instrumentCollectionEntity2.getId() : null;
            InstrumentCollectionEntity instrumentCollectionEntity3 = this.$collection;
            int intValue = (instrumentCollectionEntity3 == null || (instrumentCount = instrumentCollectionEntity3.getInstrumentCount()) == null) ? 0 : instrumentCount.intValue();
            this.L$0 = flowCollector2;
            this.label = 1;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                invoke = obj;
                PromoFreeFeesEntity promoFreeFeesEntity2 = (PromoFreeFeesEntity) ((Either) invoke).getOrNull();
                tradingRepository = this.this$0.repository;
                String key = this.$product.getValue().getKey();
                InstrumentCollectionEntity instrumentCollectionEntity4 = this.$collection;
                String id2 = instrumentCollectionEntity4 != null ? instrumentCollectionEntity4.getId() : null;
                Integer boxInt = Boxing.boxInt(0);
                pageSize = this.this$0.getPageSize(this.$type);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                this.L$1 = promoFreeFeesEntity2;
                this.L$2 = flowCollector2;
                this.label = 3;
                tradingOrderInstrument$default = TradingRepository.getTradingOrderInstrument$default(tradingRepository, key, id2, boxInt, Boxing.boxInt(pageSize), this.$sort, this.$assetTypes, null, this, 64, null);
                if (tradingOrderInstrument$default != coroutine_suspended) {
                    promoFreeFeesEntity = promoFreeFeesEntity2;
                    flowCollector = flowCollector2;
                    either = (Either) tradingOrderInstrument$default;
                    XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode2 = this.$type;
                    InstrumentCollectionEntity instrumentCollectionEntity5 = this.$collection;
                    SingleCollectionUIFlowProducer singleCollectionUIFlowProducer = this.this$0;
                    if (!(either instanceof Either.Right)) {
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(promoFreeFeesEntity);
                    this.L$2 = null;
                    this.label = 4;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            flowCollector = (FlowCollector) this.L$2;
            PromoFreeFeesEntity promoFreeFeesEntity3 = (PromoFreeFeesEntity) this.L$1;
            ResultKt.throwOnFailure(obj);
            promoFreeFeesEntity = promoFreeFeesEntity3;
            tradingOrderInstrument$default = obj;
            either = (Either) tradingOrderInstrument$default;
            XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode22 = this.$type;
            InstrumentCollectionEntity instrumentCollectionEntity52 = this.$collection;
            SingleCollectionUIFlowProducer singleCollectionUIFlowProducer2 = this.this$0;
            if (!(either instanceof Either.Right)) {
                PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getValue();
                String name2 = instrumentCollectionEntity52 != null ? instrumentCollectionEntity52.getName() : null;
                String id3 = instrumentCollectionEntity52 != null ? instrumentCollectionEntity52.getId() : null;
                int totalItems = (instrumentCollectionEntity52 == null || (instrumentCount2 = instrumentCollectionEntity52.getInstrumentCount()) == null) ? paginateEntity.getTotalItems() : instrumentCount2.intValue();
                mapToCollectionItems = singleCollectionUIFlowProducer2.mapToCollectionItems(paginateEntity, promoFreeFeesEntity);
                singleCollection = new XODiscoveryHomeUIModel.SectionUIModel.SingleCollection(viewMode22, name2, id3, totalItems, new XOUIStateModel.Success(mapToCollectionItems));
            } else if (either instanceof Either.Left) {
                singleCollection = new XODiscoveryHomeUIModel.SectionUIModel.SingleCollection(viewMode22, instrumentCollectionEntity52 != null ? instrumentCollectionEntity52.getName() : null, instrumentCollectionEntity52 != null ? instrumentCollectionEntity52.getId() : null, 0, XOUIStateModel.Error.INSTANCE);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(promoFreeFeesEntity);
            this.L$2 = null;
            this.label = 4;
        }
        promoFreeFeesUseCase = this.this$0.promoFreeFeesUseCase;
        this.L$0 = flowCollector2;
        this.label = 2;
        invoke = promoFreeFeesUseCase.invoke(this);
    }
}
