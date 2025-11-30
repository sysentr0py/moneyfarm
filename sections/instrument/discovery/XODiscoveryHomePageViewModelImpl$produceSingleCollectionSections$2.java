package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001* \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0}, l = {313}, m = "invokeSuspend", n = {"$this$onStart"}, s = {"L$0"})
/* loaded from: classes10.dex */
final class XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2(Continuation<? super XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2 xODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2 = new XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2(continuation);
        xODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2.L$0 = obj;
        return xODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super List<? extends Pair<XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super List<? extends Pair<XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>> flowCollector, Continuation<? super Unit> continuation) {
        return ((XODiscoveryHomePageViewModelImpl$produceSingleCollectionSections$2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flowCollector.emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
