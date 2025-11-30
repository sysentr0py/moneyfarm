package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacEffect;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: PotentialOfPacScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$PotentialOfPacScreen$3$1", f = "PotentialOfPacScreen.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class PotentialOfPacScreenKt$PotentialOfPacScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<StockDetailUIModel, Double, Unit> $onSetupRegularPlanClick;
    final /* synthetic */ PotentialOfPacViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PotentialOfPacScreenKt$PotentialOfPacScreen$3$1(PotentialOfPacViewModel potentialOfPacViewModel, Function2<? super StockDetailUIModel, ? super Double, Unit> function2, Continuation<? super PotentialOfPacScreenKt$PotentialOfPacScreen$3$1> continuation) {
        super(2, continuation);
        this.$viewModel = potentialOfPacViewModel;
        this.$onSetupRegularPlanClick = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PotentialOfPacScreenKt$PotentialOfPacScreen$3$1(this.$viewModel, this.$onSetupRegularPlanClick, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PotentialOfPacScreenKt$PotentialOfPacScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<PotentialOfPacEffect> effects = this.$viewModel.getEffects();
            final Function2<StockDetailUIModel, Double, Unit> function2 = this.$onSetupRegularPlanClick;
            this.label = 1;
            if (effects.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$PotentialOfPacScreen$3$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((PotentialOfPacEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(PotentialOfPacEffect potentialOfPacEffect, Continuation<? super Unit> continuation) {
                    if (!Intrinsics.areEqual(potentialOfPacEffect, PotentialOfPacEffect.Idle.INSTANCE)) {
                        if (!(potentialOfPacEffect instanceof PotentialOfPacEffect.NavigateToRecurringPlan)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Trackers.INSTANCE.trackEvent(new TrackableEvent.ShareInvestingRecurringBuyFromPotentialOfPac());
                        PotentialOfPacEffect.NavigateToRecurringPlan navigateToRecurringPlan = (PotentialOfPacEffect.NavigateToRecurringPlan) potentialOfPacEffect;
                        function2.invoke(navigateToRecurringPlan.getStockDetailUIModel(), Boxing.boxDouble(navigateToRecurringPlan.getAmount()));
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
        throw new KotlinNothingValueException();
    }
}
