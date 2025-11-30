package com.moneyfarm.sections.newproductintro.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "baseSection", "<unused var>"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2", f = "ProductIntroDetailViewModel.kt", i = {0, 0, 1, 1, 2, 2}, l = {96, 100, 100}, m = "invokeSuspend", n = {"$this$combineTransform", "baseSection", "$this$combineTransform", "baseSection", "$this$combineTransform", "baseSection"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2 extends SuspendLambda implements Function4<FlowCollector<? super ProductIntro.InstrumentsCollection>, ProductIntro.InstrumentsCollection, Unit, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2(ProductIntroDetailViewModel productIntroDetailViewModel, Continuation<? super ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2> continuation) {
        super(4, continuation);
        this.this$0 = productIntroDetailViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(FlowCollector<? super ProductIntro.InstrumentsCollection> flowCollector, ProductIntro.InstrumentsCollection instrumentsCollection, Unit unit, Continuation<? super Unit> continuation) {
        ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2 productIntroDetailViewModel$enrichedCollectionSectionFlow$2 = new ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2(this.this$0, continuation);
        productIntroDetailViewModel$enrichedCollectionSectionFlow$2.L$0 = flowCollector;
        productIntroDetailViewModel$enrichedCollectionSectionFlow$2.L$1 = instrumentsCollection;
        return productIntroDetailViewModel$enrichedCollectionSectionFlow$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0086, code lost:
    
        if (((kotlinx.coroutines.flow.Flow) r8).collect(new com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2.AnonymousClass1(r0), r7) == r2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r0.emit(null, r7) == r2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r8 == r2) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        ProductIntro.InstrumentsCollection instrumentsCollection = (ProductIntro.InstrumentsCollection) this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (instrumentsCollection == null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(instrumentsCollection);
                this.label = 1;
            } else {
                productIntroXOCollectionUIFlowProducer = this.this$0.productIntroXOCollectionUIFlowProducer;
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(instrumentsCollection);
                this.label = 2;
                obj = productIntroXOCollectionUIFlowProducer.produce(instrumentsCollection, this);
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
        this.L$1 = SpillingKt.nullOutSpilledVariable(instrumentsCollection);
        this.label = 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
        final /* synthetic */ FlowCollector<ProductIntro.InstrumentsCollection> $tmp0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(FlowCollector<? super ProductIntro.InstrumentsCollection> flowCollector) {
            this.$tmp0 = flowCollector;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, this.$tmp0, FlowCollector.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final Object emit(ProductIntro.InstrumentsCollection instrumentsCollection, Continuation<? super Unit> continuation) {
            Object emit = this.$tmp0.emit(instrumentsCollection, continuation);
            return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((ProductIntro.InstrumentsCollection) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
