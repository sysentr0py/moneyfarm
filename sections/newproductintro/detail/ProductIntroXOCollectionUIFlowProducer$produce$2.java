package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.discovery.SingleCollectionUIFlowProducer;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XOPageViewModelCommon;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.salesforce.marketingcloud.push.g;
import io.sentry.SentryBaseEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroXOCollectionUIFlowProducer.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroXOCollectionUIFlowProducer$produce$2", f = "ProductIntroXOCollectionUIFlowProducer.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {36, 50, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF, 82, AppRoute.RouteToRecurringOrderDetails.REQUEST_CODE}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductIntroXOCollectionUIFlowProducer$produce$2$1", "$this$flow", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", SentryBaseEvent.JsonKeys.USER, "assetTypes", "collectionToShowId", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductIntroXOCollectionUIFlowProducer$produce$2$1", "$i$a$-let-ProductIntroXOCollectionUIFlowProducer$produce$2$1$collectionEntity$1", "$this$flow", "this_$iv", "collectionUIFlow", "$i$f$fold", "$i$a$-fold-ProductIntroXOCollectionUIFlowProducer$produce$2$3", "$this$flow", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-ProductIntroXOCollectionUIFlowProducer$produce$2$2"}, s = {"L$0", "L$0", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class ProductIntroXOCollectionUIFlowProducer$produce$2 extends SuspendLambda implements Function2<FlowCollector<? super ProductIntro.InstrumentsCollection>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProductIntro.InstrumentsCollection $baseSection;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ ProductIntroXOCollectionUIFlowProducer this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroXOCollectionUIFlowProducer$produce$2(ProductIntro.InstrumentsCollection instrumentsCollection, ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer, Continuation<? super ProductIntroXOCollectionUIFlowProducer$produce$2> continuation) {
        super(2, continuation);
        this.$baseSection = instrumentsCollection;
        this.this$0 = productIntroXOCollectionUIFlowProducer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProductIntroXOCollectionUIFlowProducer$produce$2 productIntroXOCollectionUIFlowProducer$produce$2 = new ProductIntroXOCollectionUIFlowProducer$produce$2(this.$baseSection, this.this$0, continuation);
        productIntroXOCollectionUIFlowProducer$produce$2.L$0 = obj;
        return productIntroXOCollectionUIFlowProducer$produce$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super ProductIntro.InstrumentsCollection> flowCollector, Continuation<? super Unit> continuation) {
        return ((ProductIntroXOCollectionUIFlowProducer$produce$2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0236, code lost:
    
        if (r5.collect(r6, r27) == r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0283, code lost:
    
        if (r2.emit(r0, r27) == r3) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c5, code lost:
    
        if (r2.emit(com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.InstrumentsCollection.copy$default(r27.$baseSection, null, new com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.SingleCollection(com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, null, null, 0, com.moneyfarm.sections.instrument.discovery.XOUIStateModel.Loading.INSTANCE), 1, null), r27) == r3) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x015a A[Catch: all -> 0x005e, RaiseCancellationException -> 0x0061, TryCatch #3 {RaiseCancellationException -> 0x0061, all -> 0x005e, blocks: (B:18:0x0056, B:20:0x0154, B:22:0x015a, B:23:0x0168, B:25:0x016e, B:29:0x0181, B:31:0x0191, B:32:0x01a9, B:49:0x018b, B:51:0x019e, B:52:0x01a3, B:57:0x00ff, B:59:0x0117, B:73:0x00d2), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0191 A[Catch: all -> 0x005e, RaiseCancellationException -> 0x0061, TryCatch #3 {RaiseCancellationException -> 0x0061, all -> 0x005e, blocks: (B:18:0x0056, B:20:0x0154, B:22:0x015a, B:23:0x0168, B:25:0x016e, B:29:0x0181, B:31:0x0191, B:32:0x01a9, B:49:0x018b, B:51:0x019e, B:52:0x01a3, B:57:0x00ff, B:59:0x0117, B:73:0x00d2), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018b A[Catch: all -> 0x005e, RaiseCancellationException -> 0x0061, TryCatch #3 {RaiseCancellationException -> 0x0061, all -> 0x005e, blocks: (B:18:0x0056, B:20:0x0154, B:22:0x015a, B:23:0x0168, B:25:0x016e, B:29:0x0181, B:31:0x0191, B:32:0x01a9, B:49:0x018b, B:51:0x019e, B:52:0x01a3, B:57:0x00ff, B:59:0x0117, B:73:0x00d2), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0117 A[Catch: all -> 0x005e, RaiseCancellationException -> 0x0061, TryCatch #3 {RaiseCancellationException -> 0x0061, all -> 0x005e, blocks: (B:18:0x0056, B:20:0x0154, B:22:0x015a, B:23:0x0168, B:25:0x016e, B:29:0x0181, B:31:0x0191, B:32:0x01a9, B:49:0x018b, B:51:0x019e, B:52:0x01a3, B:57:0x00ff, B:59:0x0117, B:73:0x00d2), top: B:2:0x0014 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Either.Left left;
        DefaultRaise defaultRaise;
        UserDataSource userDataSource;
        Object user;
        ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer;
        int i;
        int i2;
        int i3;
        Raise raise;
        Raise raise2;
        ProductIntro.InstrumentsCollection instrumentsCollection;
        int i4;
        UserEntity userEntity;
        List<AssetTypeEntity> supportedAssetTypes;
        String collectionId;
        TradingRepository tradingRepository;
        Object tradingCollections;
        List<AssetTypeEntity> list;
        ProductIntro.InstrumentsCollection instrumentsCollection2;
        ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer2;
        List<AssetTypeEntity> list2;
        InstrumentCollectionEntity instrumentCollectionEntity;
        SingleCollectionUIFlowProducer singleCollectionUIFlowProducer;
        Either.Right right;
        Object obj2;
        final FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        try {
        } catch (RaiseCancellationException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = flowCollector;
            this.label = 1;
        } else if (i5 == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i5 == 2) {
            i = this.I$3;
            int i6 = this.I$2;
            int i7 = this.I$1;
            int i8 = this.I$0;
            Raise raise3 = (Raise) this.L$5;
            Raise raise4 = (Raise) this.L$4;
            DefaultRaise defaultRaise2 = (DefaultRaise) this.L$3;
            ProductIntro.InstrumentsCollection instrumentsCollection3 = (ProductIntro.InstrumentsCollection) this.L$2;
            ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer3 = (ProductIntroXOCollectionUIFlowProducer) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                instrumentsCollection = instrumentsCollection3;
                i4 = i6;
                raise = raise4;
                i3 = i8;
                i2 = i7;
                defaultRaise = defaultRaise2;
                raise2 = raise3;
                productIntroXOCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer3;
                user = obj;
                userEntity = (UserEntity) raise2.bind((Either) user);
                supportedAssetTypes = XOPageViewModelCommon.INSTANCE.supportedAssetTypes(userEntity.getPlatform());
                collectionId = productIntroXOCollectionUIFlowProducer.getCollectionId(instrumentsCollection);
            } catch (RaiseCancellationException e2) {
                e = e2;
                defaultRaise2.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                final ProductIntro.InstrumentsCollection instrumentsCollection4 = this.$baseSection;
                if (left instanceof Either.Right) {
                }
            } catch (Throwable th2) {
                th = th2;
                defaultRaise2.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            if (collectionId != null) {
                tradingRepository = productIntroXOCollectionUIFlowProducer.tradingRepository;
                String key = instrumentsCollection.getProduct().getValue().getKey();
                this.L$0 = flowCollector;
                this.L$1 = productIntroXOCollectionUIFlowProducer;
                this.L$2 = instrumentsCollection;
                this.L$3 = defaultRaise;
                this.L$4 = raise;
                this.L$5 = SpillingKt.nullOutSpilledVariable(userEntity);
                this.L$6 = supportedAssetTypes;
                this.L$7 = collectionId;
                this.I$0 = i3;
                this.I$1 = i2;
                this.I$2 = i4;
                this.I$3 = i;
                this.I$4 = 0;
                this.label = 3;
                tradingCollections = tradingRepository.getTradingCollections(key, supportedAssetTypes, this);
                if (tradingCollections == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = supportedAssetTypes;
                instrumentsCollection2 = instrumentsCollection;
                productIntroXOCollectionUIFlowProducer2 = productIntroXOCollectionUIFlowProducer;
                right = (Either) tradingCollections;
                if (!(right instanceof Either.Right)) {
                }
                if (right != null) {
                }
            }
            list2 = supportedAssetTypes;
            instrumentsCollection2 = instrumentsCollection;
            instrumentCollectionEntity = null;
            productIntroXOCollectionUIFlowProducer2 = productIntroXOCollectionUIFlowProducer;
            singleCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer2.singleCollectionUIFlowProducer;
            XOProductEntity product = instrumentsCollection2.getProduct();
            InstrumentsSortFieldEntity instrumentsSortFieldEntity = (InstrumentsSortFieldEntity) CollectionsKt.first((List) XOPageViewModelCommon.INSTANCE.findSortingOptions(null, instrumentCollectionEntity));
            Flow<XODiscoveryHomeUIModel.SectionUIModel.SingleCollection> produce = singleCollectionUIFlowProducer.produce(product, new SortTypeEntity<>(instrumentsSortFieldEntity, instrumentsSortFieldEntity.getPreferredOrder()), list2, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, instrumentCollectionEntity);
            defaultRaise.complete();
            left = new Either.Right(produce);
            final ProductIntro.InstrumentsCollection instrumentsCollection42 = this.$baseSection;
            if (left instanceof Either.Right) {
            }
        } else if (i5 == 3) {
            String str = (String) this.L$7;
            list = (List) this.L$6;
            raise = (Raise) this.L$4;
            defaultRaise = (DefaultRaise) this.L$3;
            instrumentsCollection2 = (ProductIntro.InstrumentsCollection) this.L$2;
            productIntroXOCollectionUIFlowProducer2 = (ProductIntroXOCollectionUIFlowProducer) this.L$1;
            ResultKt.throwOnFailure(obj);
            collectionId = str;
            tradingCollections = obj;
            right = (Either) tradingCollections;
            if (!(right instanceof Either.Right)) {
                Iterator it = ((List) ((Either.Right) right).getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((InstrumentCollectionEntity) obj2).getId(), collectionId)) {
                        break;
                    }
                }
                right = new Either.Right((InstrumentCollectionEntity) obj2);
            } else if (!(right instanceof Either.Left)) {
                throw new NoWhenBranchMatchedException();
            }
            if (right != null) {
                supportedAssetTypes = list;
                productIntroXOCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer2;
                instrumentsCollection = instrumentsCollection2;
                list2 = supportedAssetTypes;
                instrumentsCollection2 = instrumentsCollection;
                instrumentCollectionEntity = null;
                productIntroXOCollectionUIFlowProducer2 = productIntroXOCollectionUIFlowProducer;
                singleCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer2.singleCollectionUIFlowProducer;
                XOProductEntity product2 = instrumentsCollection2.getProduct();
                InstrumentsSortFieldEntity instrumentsSortFieldEntity2 = (InstrumentsSortFieldEntity) CollectionsKt.first((List) XOPageViewModelCommon.INSTANCE.findSortingOptions(null, instrumentCollectionEntity));
                Flow<XODiscoveryHomeUIModel.SectionUIModel.SingleCollection> produce2 = singleCollectionUIFlowProducer.produce(product2, new SortTypeEntity<>(instrumentsSortFieldEntity2, instrumentsSortFieldEntity2.getPreferredOrder()), list2, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, instrumentCollectionEntity);
                defaultRaise.complete();
                left = new Either.Right(produce2);
                final ProductIntro.InstrumentsCollection instrumentsCollection422 = this.$baseSection;
                if (left instanceof Either.Right) {
                }
            } else {
                instrumentCollectionEntity = (InstrumentCollectionEntity) raise.bind(right);
                list2 = list;
                singleCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer2.singleCollectionUIFlowProducer;
                XOProductEntity product22 = instrumentsCollection2.getProduct();
                InstrumentsSortFieldEntity instrumentsSortFieldEntity22 = (InstrumentsSortFieldEntity) CollectionsKt.first((List) XOPageViewModelCommon.INSTANCE.findSortingOptions(null, instrumentCollectionEntity));
                Flow<XODiscoveryHomeUIModel.SectionUIModel.SingleCollection> produce22 = singleCollectionUIFlowProducer.produce(product22, new SortTypeEntity<>(instrumentsSortFieldEntity22, instrumentsSortFieldEntity22.getPreferredOrder()), list2, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, instrumentCollectionEntity);
                defaultRaise.complete();
                left = new Either.Right(produce22);
                final ProductIntro.InstrumentsCollection instrumentsCollection4222 = this.$baseSection;
                if (left instanceof Either.Right) {
                    Flow flow = (Flow) ((Either.Right) left).getValue();
                    FlowCollector flowCollector2 = new FlowCollector() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroXOCollectionUIFlowProducer$produce$2$3$1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj3, Continuation continuation) {
                            return emit((XODiscoveryHomeUIModel.SectionUIModel.SingleCollection) obj3, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection singleCollection, Continuation<? super Unit> continuation) {
                            Object emit = flowCollector.emit(ProductIntro.InstrumentsCollection.copy$default(instrumentsCollection4222, null, singleCollection, 1, null), continuation);
                            return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
                        }
                    };
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(left);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(flow);
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 4;
                } else if (left instanceof Either.Left) {
                    MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) left).getValue();
                    ProductIntro.InstrumentsCollection copy$default = ProductIntro.InstrumentsCollection.copy$default(instrumentsCollection4222, null, new XODiscoveryHomeUIModel.SectionUIModel.SingleCollection(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, null, null, 0, XOUIStateModel.Error.INSTANCE), 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(left);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 5;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            if (i5 == 4) {
            } else {
                if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer4 = this.this$0;
        ProductIntro.InstrumentsCollection instrumentsCollection5 = this.$baseSection;
        defaultRaise = new DefaultRaise(false);
        DefaultRaise defaultRaise3 = defaultRaise;
        userDataSource = productIntroXOCollectionUIFlowProducer4.userDataSource;
        this.L$0 = flowCollector;
        this.L$1 = productIntroXOCollectionUIFlowProducer4;
        this.L$2 = instrumentsCollection5;
        this.L$3 = defaultRaise;
        this.L$4 = defaultRaise3;
        this.L$5 = defaultRaise3;
        this.I$0 = 0;
        this.I$1 = 0;
        this.I$2 = 0;
        this.I$3 = 0;
        this.label = 2;
        user = userDataSource.getUser(this);
        if (user == coroutine_suspended) {
            return coroutine_suspended;
        }
        productIntroXOCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer4;
        i = 0;
        i2 = 0;
        i3 = 0;
        raise = defaultRaise3;
        raise2 = raise;
        instrumentsCollection = instrumentsCollection5;
        i4 = 0;
        userEntity = (UserEntity) raise2.bind((Either) user);
        supportedAssetTypes = XOPageViewModelCommon.INSTANCE.supportedAssetTypes(userEntity.getPlatform());
        collectionId = productIntroXOCollectionUIFlowProducer.getCollectionId(instrumentsCollection);
        if (collectionId != null) {
        }
        list2 = supportedAssetTypes;
        instrumentsCollection2 = instrumentsCollection;
        instrumentCollectionEntity = null;
        productIntroXOCollectionUIFlowProducer2 = productIntroXOCollectionUIFlowProducer;
        singleCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer2.singleCollectionUIFlowProducer;
        XOProductEntity product222 = instrumentsCollection2.getProduct();
        InstrumentsSortFieldEntity instrumentsSortFieldEntity222 = (InstrumentsSortFieldEntity) CollectionsKt.first((List) XOPageViewModelCommon.INSTANCE.findSortingOptions(null, instrumentCollectionEntity));
        Flow<XODiscoveryHomeUIModel.SectionUIModel.SingleCollection> produce222 = singleCollectionUIFlowProducer.produce(product222, new SortTypeEntity<>(instrumentsSortFieldEntity222, instrumentsSortFieldEntity222.getPreferredOrder()), list2, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large, instrumentCollectionEntity);
        defaultRaise.complete();
        left = new Either.Right(produce222);
        final ProductIntro.InstrumentsCollection instrumentsCollection42222 = this.$baseSection;
        if (left instanceof Either.Right) {
        }
    }
}
