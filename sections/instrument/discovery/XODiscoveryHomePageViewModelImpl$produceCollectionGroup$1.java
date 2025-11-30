package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CollectionGroup;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0, 1}, l = {237, 243}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
final class XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1 extends SuspendLambda implements Function2<FlowCollector<? super XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup>, Continuation<? super Unit>, Object> {
    final /* synthetic */ SharedFlow<Either<MfErrorEntity, Map<String, InstrumentCollectionEntity>>> $collectionsFlow;
    final /* synthetic */ XOCollectionGroupUIModel.Type $type;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1(XOCollectionGroupUIModel.Type type, SharedFlow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> sharedFlow, Continuation<? super XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1> continuation) {
        super(2, continuation);
        this.$type = type;
        this.$collectionsFlow = sharedFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1 xODiscoveryHomePageViewModelImpl$produceCollectionGroup$1 = new XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1(this.$type, this.$collectionsFlow, continuation);
        xODiscoveryHomePageViewModelImpl$produceCollectionGroup$1.L$0 = obj;
        return xODiscoveryHomePageViewModelImpl$produceCollectionGroup$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup> flowCollector, Continuation<? super Unit> continuation) {
        return ((XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0060, code lost:
    
        if (r7.collect(new com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceCollectionGroup$1.AnonymousClass1<>(), r6) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r0.emit(com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup.m19250boximpl(com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.CollectionGroup.m19251constructorimpl(new com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel(r6.$type, com.moneyfarm.sections.instrument.discovery.XOUIStateModel.Loading.INSTANCE))), r6) == r1) goto L15;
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
                throw new KotlinNothingValueException();
            }
            ResultKt.throwOnFailure(obj);
        }
        SharedFlow<Either<MfErrorEntity, Map<String, InstrumentCollectionEntity>>> sharedFlow = this.$collectionsFlow;
        final XOCollectionGroupUIModel.Type type = this.$type;
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
        this.label = 2;
    }
}
