package com.moneyfarm.sections.instrument.order;

import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.instrument.order.model.OrderResultUIModel;
import com.moneyfarm.sections.instrument.order.navigation.OrderRoute;
import kotlin.Metadata;
import kotlin.Result;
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
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragment$onCreateView$1$1$1$1$3$1", f = "InstrumentOrderDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentOrderDetailFragment$onCreateView$1$1$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Result<OrderResultUIModel>> $orderResultState$delegate;
    int label;
    final /* synthetic */ InstrumentOrderDetailFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentOrderDetailFragment$onCreateView$1$1$1$1$3$1(State<Result<OrderResultUIModel>> state, InstrumentOrderDetailFragment instrumentOrderDetailFragment, Continuation<? super InstrumentOrderDetailFragment$onCreateView$1$1$1$1$3$1> continuation) {
        super(2, continuation);
        this.$orderResultState$delegate = state;
        this.this$0 = instrumentOrderDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentOrderDetailFragment$onCreateView$1$1$1$1$3$1(this.$orderResultState$delegate, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentOrderDetailFragment$onCreateView$1$1$1$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Result onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3 = InstrumentOrderDetailFragment.onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3(this.$orderResultState$delegate);
            if (onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3 != null) {
                InstrumentOrderDetailFragment instrumentOrderDetailFragment = this.this$0;
                Object value = onCreateView$lambda$23$lambda$22$lambda$21$lambda$20$lambda$3.getValue();
                if (Result.m22927exceptionOrNullimpl(value) != null) {
                    instrumentOrderDetailFragment.getViewModel().errorOrder();
                    NavigationFlow.goToRoute$default(instrumentOrderDetailFragment, OrderRoute.OrderCancelResult.INSTANCE, null, 2, null);
                }
                if (Result.m22931isSuccessimpl(value)) {
                    OrderViewModel viewModel = instrumentOrderDetailFragment.getViewModel();
                    if (Result.m22930isFailureimpl(value)) {
                        value = null;
                    }
                    viewModel.setOrderResult((OrderResultUIModel) value);
                    NavigationFlow.goToRoute$default(instrumentOrderDetailFragment, OrderRoute.OrderCancelResult.INSTANCE, null, 2, null);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
