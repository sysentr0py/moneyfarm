package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.salesforce.marketingcloud.push.g;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: XODiscoveryHomePageViewModelImpl.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionId;", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel;", g.h}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSectionWithId$3", f = "XODiscoveryHomePageViewModelImpl.kt", i = {0}, l = {215}, m = "invokeSuspend", n = {"$this$transformLatest"}, s = {"L$0"})
/* loaded from: classes10.dex */
final class XODiscoveryHomePageViewModelImpl$produceSectionWithId$3 extends SuspendLambda implements Function3<FlowCollector<? super Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>>, XODiscoveryHomeUIModel.SectionId, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Flow<XODiscoveryHomeUIModel.SectionUIModel<?>>> $producer;
    final /* synthetic */ UUID $sectionId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XODiscoveryHomePageViewModelImpl$produceSectionWithId$3(Function0<? extends Flow<? extends XODiscoveryHomeUIModel.SectionUIModel<?>>> function0, UUID uuid, Continuation<? super XODiscoveryHomePageViewModelImpl$produceSectionWithId$3> continuation) {
        super(3, continuation);
        this.$producer = function0;
        this.$sectionId = uuid;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Pair<? extends XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>> flowCollector, XODiscoveryHomeUIModel.SectionId sectionId, Continuation<? super Unit> continuation) {
        return m19239invoke58Fmv10(flowCollector, sectionId.getValue(), continuation);
    }

    /* renamed from: invoke-58Fmv10, reason: not valid java name */
    public final Object m19239invoke58Fmv10(FlowCollector<? super Pair<XODiscoveryHomeUIModel.SectionId, ? extends XODiscoveryHomeUIModel.SectionUIModel<?>>> flowCollector, UUID uuid, Continuation<? super Unit> continuation) {
        XODiscoveryHomePageViewModelImpl$produceSectionWithId$3 xODiscoveryHomePageViewModelImpl$produceSectionWithId$3 = new XODiscoveryHomePageViewModelImpl$produceSectionWithId$3(this.$producer, this.$sectionId, continuation);
        xODiscoveryHomePageViewModelImpl$produceSectionWithId$3.L$0 = flowCollector;
        return xODiscoveryHomePageViewModelImpl$produceSectionWithId$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<XODiscoveryHomeUIModel.SectionUIModel<?>> invoke = this.$producer.invoke();
            final UUID uuid = this.$sectionId;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (invoke.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageViewModelImpl$produceSectionWithId$3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((XODiscoveryHomeUIModel.SectionUIModel<?>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(XODiscoveryHomeUIModel.SectionUIModel<?> sectionUIModel, Continuation<? super Unit> continuation) {
                    Object emit = flowCollector.emit(TuplesKt.to(XODiscoveryHomeUIModel.SectionId.m19240boximpl(uuid), sectionUIModel), continuation);
                    return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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
