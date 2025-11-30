package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.router.AppRoute;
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
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOSearchProviderScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1", f = "TOSearchProviderScreen.kt", i = {}, l = {AppRoute.RouteToRecurringOrderDetails.REQUEST_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1(MutableState<String> mutableState, MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> mviViewModel, Continuation<? super TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1> continuation) {
        super(2, continuation);
        this.$query$delegate = mutableState;
        this.$viewModel = mviViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1(this.$query$delegate, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final MutableState<String> mutableState = this.$query$delegate;
            Flow debounce = FlowKt.debounce(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String access$TransferOnlyProviderSearch$lambda$2;
                    access$TransferOnlyProviderSearch$lambda$2 = TOSearchProviderScreenKt.access$TransferOnlyProviderSearch$lambda$2(MutableState.this);
                    return access$TransferOnlyProviderSearch$lambda$2;
                }
            }), 300L);
            final MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> mviViewModel = this.$viewModel;
            this.label = 1;
            if (debounce.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(String str, Continuation<? super Unit> continuation) {
                    mviViewModel.onIntent(new TOSearchProvider.UserIntent.Search(str));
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
