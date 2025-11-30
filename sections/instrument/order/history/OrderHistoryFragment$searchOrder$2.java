package com.moneyfarm.sections.instrument.order.history;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.paging.CombinedLoadStates;
import androidx.paging.LoadState;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.Metadata;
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
/* compiled from: OrderHistoryFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$searchOrder$2", f = "OrderHistoryFragment.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class OrderHistoryFragment$searchOrder$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OrderHistoryFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderHistoryFragment$searchOrder$2(OrderHistoryFragment orderHistoryFragment, Continuation<? super OrderHistoryFragment$searchOrder$2> continuation) {
        super(2, continuation);
        this.this$0 = orderHistoryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderHistoryFragment$searchOrder$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderHistoryFragment$searchOrder$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OrderHistoryFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$searchOrder$2$1", f = "OrderHistoryFragment.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment$searchOrder$2$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OrderHistoryFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrderHistoryFragment orderHistoryFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = orderHistoryFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OrderHistoryAdapter orderHistoryAdapter;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                orderHistoryAdapter = this.this$0.searchAdapter;
                if (orderHistoryAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchAdapter");
                    orderHistoryAdapter = null;
                }
                Flow<CombinedLoadStates> loadStateFlow = orderHistoryAdapter.getLoadStateFlow();
                final OrderHistoryFragment orderHistoryFragment = this.this$0;
                this.label = 1;
                if (loadStateFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryFragment.searchOrder.2.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CombinedLoadStates) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CombinedLoadStates combinedLoadStates, Continuation<? super Unit> continuation) {
                        OrderHistoryAdapter orderHistoryAdapter2;
                        LinearProgressIndicator prependProgress = OrderHistoryFragment.this.getBinding().prependProgress;
                        Intrinsics.checkNotNullExpressionValue(prependProgress, "prependProgress");
                        prependProgress.setVisibility(combinedLoadStates.getSource().getPrepend() instanceof LoadState.Loading ? 0 : 8);
                        LinearProgressIndicator appendProgress = OrderHistoryFragment.this.getBinding().appendProgress;
                        Intrinsics.checkNotNullExpressionValue(appendProgress, "appendProgress");
                        appendProgress.setVisibility(combinedLoadStates.getSource().getAppend() instanceof LoadState.Loading ? 0 : 8);
                        if (!(combinedLoadStates.getSource().getRefresh() instanceof LoadState.Loading)) {
                            OrderHistoryFragment orderHistoryFragment2 = OrderHistoryFragment.this;
                            orderHistoryAdapter2 = orderHistoryFragment2.searchAdapter;
                            if (orderHistoryAdapter2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("searchAdapter");
                                orderHistoryAdapter2 = null;
                            }
                            orderHistoryFragment2.emptyState(orderHistoryAdapter2.getGlobalSize() > 0);
                        }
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.STARTED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
