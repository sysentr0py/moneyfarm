package com.moneyfarm.sections.instrument.order;

import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.instrument.order.navigation.OrderRoute;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentOrderDetailFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$onCreateView$1$1$1$1$2$1", f = "InstrumentOrderDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentOrderDetailFragment$onCreateView$1$1$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<OrderRoute> $navigationData$delegate;
    int label;
    final /* synthetic */ InstrumentOrderDetailFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentOrderDetailFragment$onCreateView$1$1$1$1$2$1(State<? extends OrderRoute> state, InstrumentOrderDetailFragment instrumentOrderDetailFragment, Continuation<? super InstrumentOrderDetailFragment$onCreateView$1$1$1$1$2$1> continuation) {
        super(2, continuation);
        this.$navigationData$delegate = state;
        this.this$0 = instrumentOrderDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentOrderDetailFragment$onCreateView$1$1$1$1$2$1(this.$navigationData$delegate, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentOrderDetailFragment$onCreateView$1$1$1$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OrderRoute onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1(this.$navigationData$delegate);
            if (onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1 != null) {
                NavigationFlow.goToRoute$default(this.this$0, onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$1, null, 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
