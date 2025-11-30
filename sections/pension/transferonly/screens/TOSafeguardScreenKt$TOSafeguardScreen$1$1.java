package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguard;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOSafeguardScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$TOSafeguardScreen$1$1", f = "TOSafeguardScreen.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOSafeguardScreenKt$TOSafeguardScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<TransferOnlyRoute, Unit> $navigateTo;
    final /* synthetic */ MviViewModel<TOSafeguard.State, TransferOnlyRoute, TOSafeguard.UserIntent> $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TOSafeguardScreenKt$TOSafeguardScreen$1$1(MviViewModel<TOSafeguard.State, TransferOnlyRoute, TOSafeguard.UserIntent> mviViewModel, Function1<? super TransferOnlyRoute, Unit> function1, Continuation<? super TOSafeguardScreenKt$TOSafeguardScreen$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = mviViewModel;
        this.$navigateTo = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOSafeguardScreenKt$TOSafeguardScreen$1$1(this.$viewModel, this.$navigateTo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOSafeguardScreenKt$TOSafeguardScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<TransferOnlyRoute> navigationEvent = this.$viewModel.getNavigationEvent();
            final Function1<TransferOnlyRoute, Unit> function1 = this.$navigateTo;
            this.label = 1;
            if (navigationEvent.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$TOSafeguardScreen$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((TransferOnlyRoute) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(TransferOnlyRoute transferOnlyRoute, Continuation<? super Unit> continuation) {
                    function1.invoke(transferOnlyRoute);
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
