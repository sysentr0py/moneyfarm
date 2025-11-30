package com.moneyfarm.sections.certificates.selection;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: Emitters.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1", f = "ProductSelectionViewModel.kt", i = {0}, l = {36}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends ProductSelectionViewHolderModel>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ DetailedInstrumentEntity.InstrumentProductType $certificateType$inlined;
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1(Flow flow, Continuation continuation, DetailedInstrumentEntity.InstrumentProductType instrumentProductType) {
        super(2, continuation);
        this.$this_transform = flow;
        this.$certificateType$inlined = instrumentProductType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1 productSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1 = new ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1(this.$this_transform, continuation, this.$certificateType$inlined);
        productSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1.L$0 = obj;
        return productSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super List<? extends ProductSelectionViewHolderModel>> flowCollector, Continuation<? super Unit> continuation) {
        return ((ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ FlowCollector<List<? extends ProductSelectionViewHolderModel>> $$this$flow;
        final /* synthetic */ DetailedInstrumentEntity.InstrumentProductType $certificateType$inlined;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1$1", f = "ProductSelectionViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {41, 46}, m = "emit", n = {"value", "$completion", g.h, "$this$invokeSuspend_u24lambda_u240", "$i$a$-transform-ProductSelectionViewModel$setGSProductType$2$certificatesUIModel$1", "value", "$completion", g.h, "$this$invokeSuspend_u24lambda_u240", "$i$a$-transform-ProductSelectionViewModel$setGSProductType$2$certificatesUIModel$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
        /* renamed from: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$setGSProductType$2$invokeSuspend$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C02411 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public C02411(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, DetailedInstrumentEntity.InstrumentProductType instrumentProductType) {
            this.$certificateType$inlined = instrumentProductType;
            this.$$this$flow = flowCollector;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0098, code lost:
        
            if (r12.emit(r3, r0) == r1) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00db, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00d9, code lost:
        
            if (r12.emit(r4, r0) == r1) goto L37;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            C02411 c02411;
            int i;
            if (continuation instanceof C02411) {
                c02411 = (C02411) continuation;
                if ((c02411.label & Integer.MIN_VALUE) != 0) {
                    c02411.label -= Integer.MIN_VALUE;
                    Object obj = c02411.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = c02411.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector<List<? extends ProductSelectionViewHolderModel>> flowCollector = this.$$this$flow;
                        C02411 c024112 = c02411;
                        LiveDataResult liveDataResult = (LiveDataResult) t;
                        if ((liveDataResult instanceof LiveDataResult.ErrorException) || (liveDataResult instanceof LiveDataResult.Failure)) {
                            List listOf = CollectionsKt.listOf(new ProductSelectionViewHolderModel(ViewHolderState.ERROR, null, 2, null));
                            c02411.L$0 = SpillingKt.nullOutSpilledVariable(t);
                            c02411.L$1 = SpillingKt.nullOutSpilledVariable(c024112);
                            c02411.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                            c02411.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            c02411.I$0 = 0;
                            c02411.label = 1;
                        } else if (!(liveDataResult instanceof LiveDataResult.Loading) && liveDataResult != null) {
                            if (!(liveDataResult instanceof LiveDataResult.Success)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Object obj2 = ((Map) ((LiveDataResult.Success) liveDataResult).getData()).get(this.$certificateType$inlined);
                            if (obj2 != null) {
                                c02411.L$0 = SpillingKt.nullOutSpilledVariable(t);
                                c02411.L$1 = SpillingKt.nullOutSpilledVariable(c024112);
                                c02411.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                                c02411.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                c02411.I$0 = 0;
                                c02411.label = 2;
                            } else {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                        }
                    } else {
                        if (i != 1 && i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = c02411.I$0;
                        Object obj3 = c02411.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }
            c02411 = new C02411(continuation);
            Object obj4 = c02411.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = c02411.label;
            if (i != 0) {
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (this.$this_transform.collect(new AnonymousClass1(flowCollector, this.$certificateType$inlined), this) == coroutine_suspended) {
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
