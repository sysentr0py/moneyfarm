package com.moneyfarm.sections.disinvestment.composables;

import androidx.activity.ComponentActivity;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.disinvestment.DisinvestmentViewModel;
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
/* compiled from: DisinvestmentScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$1$1$1", f = "DisinvestmentScreen.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentActivity $activity;
    final /* synthetic */ MutableState<String> $onTrackPrevious$delegate;
    final /* synthetic */ ModalBottomSheetState $sheetState;
    final /* synthetic */ DisinvestmentViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$1$1$1(ModalBottomSheetState modalBottomSheetState, ComponentActivity componentActivity, MutableState<String> mutableState, DisinvestmentViewModel disinvestmentViewModel, Continuation<? super DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$sheetState = modalBottomSheetState;
        this.$activity = componentActivity;
        this.$onTrackPrevious$delegate = mutableState;
        this.$viewModel = disinvestmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$1$1$1(this.$sheetState, this.$activity, this.$onTrackPrevious$delegate, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String DisinvestmentScreen$lambda$5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DisinvestmentScreen$lambda$5 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$5(this.$onTrackPrevious$delegate);
            if (DisinvestmentScreen$lambda$5 != null) {
                this.$viewModel.trackAction(DisinvestmentScreen$lambda$5);
            }
            this.label = 1;
            if (this.$sheetState.hide(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$activity.finish();
        return Unit.INSTANCE;
    }
}
