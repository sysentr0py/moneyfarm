package com.moneyfarm.sections.recurringOrder;

import androidx.activity.ComponentActivity;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.recurringOrder.RecurringOrderCancelSideEffect;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringOrderCancelScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$SideEffectHandler$1$1", f = "RecurringOrderCancelScreen.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecurringOrderCancelScreenKt$SideEffectHandler$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ComponentActivity> $activity$delegate;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ RecurringOrderCancelViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecurringOrderCancelScreenKt$SideEffectHandler$1$1(RecurringOrderCancelViewModel recurringOrderCancelViewModel, Lifecycle lifecycle, State<? extends ComponentActivity> state, Continuation<? super RecurringOrderCancelScreenKt$SideEffectHandler$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = recurringOrderCancelViewModel;
        this.$lifecycle = lifecycle;
        this.$activity$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringOrderCancelScreenKt$SideEffectHandler$1$1(this.$viewModel, this.$lifecycle, this.$activity$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringOrderCancelScreenKt$SideEffectHandler$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<RecurringOrderCancelSideEffect> sideEffectFlow = this.$viewModel.getSideEffectFlow();
            Lifecycle lifecycle = this.$lifecycle;
            final State<ComponentActivity> state = this.$activity$delegate;
            this.label = 1;
            if (isNotAttached.collectLifecycleAware(sideEffectFlow, lifecycle, new FlowCollector() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$SideEffectHandler$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((RecurringOrderCancelSideEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(RecurringOrderCancelSideEffect recurringOrderCancelSideEffect, Continuation<? super Unit> continuation) {
                    ComponentActivity SideEffectHandler$lambda$16;
                    ComponentActivity SideEffectHandler$lambda$162;
                    if (!Intrinsics.areEqual(recurringOrderCancelSideEffect, RecurringOrderCancelSideEffect.OrderCancelled.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AppRoute.RouteToRecurringOrderDetails.Companion companion = AppRoute.RouteToRecurringOrderDetails.INSTANCE;
                    SideEffectHandler$lambda$16 = RecurringOrderCancelScreenKt.SideEffectHandler$lambda$16(state);
                    companion.setResult(SideEffectHandler$lambda$16, AppRoute.RouteToRecurringOrderDetails.Result.OrderCancelled);
                    SideEffectHandler$lambda$162 = RecurringOrderCancelScreenKt.SideEffectHandler$lambda$16(state);
                    SideEffectHandler$lambda$162.finish();
                    return Unit.INSTANCE;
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
