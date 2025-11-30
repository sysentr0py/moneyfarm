package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.material.ModalBottomSheetState;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanIntent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RecurringPlanRootScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$RecurringPlanRootScreen$5$1", f = "RecurringPlanRootScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class RecurringPlanRootScreenKt$RecurringPlanRootScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModalBottomSheetState $sheetState;
    final /* synthetic */ RecurringPlanViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanRootScreenKt$RecurringPlanRootScreen$5$1(ModalBottomSheetState modalBottomSheetState, RecurringPlanViewModel recurringPlanViewModel, Continuation<? super RecurringPlanRootScreenKt$RecurringPlanRootScreen$5$1> continuation) {
        super(2, continuation);
        this.$sheetState = modalBottomSheetState;
        this.$viewModel = recurringPlanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringPlanRootScreenKt$RecurringPlanRootScreen$5$1(this.$sheetState, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringPlanRootScreenKt$RecurringPlanRootScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$sheetState.isVisible()) {
            this.$viewModel.onIntent$app_playStoreRelease(RecurringPlanIntent.DismissBottomSheet.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
