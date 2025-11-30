package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionSideEffect;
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

/* compiled from: CorporateActionElectOptionScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$SideEffectHandler$1$1", f = "CorporateActionElectOptionScreen.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class CorporateActionElectOptionScreenKt$SideEffectHandler$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavController $navController;
    final /* synthetic */ CorporateActionElectOptionViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionElectOptionScreenKt$SideEffectHandler$1$1(CorporateActionElectOptionViewModel corporateActionElectOptionViewModel, NavController navController, Continuation<? super CorporateActionElectOptionScreenKt$SideEffectHandler$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = corporateActionElectOptionViewModel;
        this.$navController = navController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionElectOptionScreenKt$SideEffectHandler$1$1(this.$viewModel, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CorporateActionElectOptionScreenKt$SideEffectHandler$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<CorporateActionElectOptionSideEffect> sideEffectFlow = this.$viewModel.getSideEffectFlow();
            final NavController navController = this.$navController;
            final CorporateActionElectOptionViewModel corporateActionElectOptionViewModel = this.$viewModel;
            this.label = 1;
            if (sideEffectFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$SideEffectHandler$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((CorporateActionElectOptionSideEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(CorporateActionElectOptionSideEffect corporateActionElectOptionSideEffect, Continuation<? super Unit> continuation) {
                    if (!(corporateActionElectOptionSideEffect instanceof CorporateActionElectOptionSideEffect.GoToElectResult)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    NavController.navigate$default(NavController.this, CorporateActionDetailsRoute.ElectResult.m19114boximpl(CorporateActionDetailsRoute.ElectResult.INSTANCE.m19124invokeb6qUS2M(corporateActionElectOptionViewModel.getRoute().getInstrumentId(), corporateActionElectOptionViewModel.getRoute().getInstrumentId(), ((CorporateActionElectOptionSideEffect.GoToElectResult) corporateActionElectOptionSideEffect).m19138unboximpl())), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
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
