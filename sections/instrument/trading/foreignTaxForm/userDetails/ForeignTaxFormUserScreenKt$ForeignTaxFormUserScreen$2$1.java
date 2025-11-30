package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxNavigationEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForeignTaxFormUserScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1", f = "ForeignTaxFormUserScreen.kt", i = {}, l = {AppRoute.RouteToRecurringOrderDetails.REQUEST_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<String, String, Unit> $onConfirmDetail;
    final /* synthetic */ ForeignTaxFormUserDetailViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1(ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel, Function2<? super String, ? super String, Unit> function2, Continuation<? super ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = foreignTaxFormUserDetailViewModel;
        this.$onConfirmDetail = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1(this.$viewModel, this.$onConfirmDetail, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<ForeignTaxNavigationEvent> event = this.$viewModel.getEvent();
            final Function2<String, String, Unit> function2 = this.$onConfirmDetail;
            this.label = 1;
            if (event.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((ForeignTaxNavigationEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(ForeignTaxNavigationEvent foreignTaxNavigationEvent, Continuation<? super Unit> continuation) {
                    if (!(foreignTaxNavigationEvent instanceof ForeignTaxNavigationEvent.MoveOn)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ForeignTaxNavigationEvent.MoveOn moveOn = (ForeignTaxNavigationEvent.MoveOn) foreignTaxNavigationEvent;
                    function2.invoke(moveOn.getRequestId(), moveOn.getDocumentId());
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
