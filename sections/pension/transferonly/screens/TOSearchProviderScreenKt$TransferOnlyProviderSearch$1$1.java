package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: TOSearchProviderScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1", f = "TOSearchProviderScreen.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1(MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> mviViewModel, Function0<Unit> function0, Continuation<? super TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = mviViewModel;
        this.$onDismiss = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1(this.$viewModel, this.$onDismiss, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<String> navigationEvent = this.$viewModel.getNavigationEvent();
            final Function0<Unit> function0 = this.$onDismiss;
            this.label = 1;
            if (navigationEvent.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(String str, Continuation<? super Unit> continuation) {
                    function0.invoke();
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
