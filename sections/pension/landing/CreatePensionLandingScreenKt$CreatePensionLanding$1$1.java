package com.moneyfarm.sections.pension.landing;

import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import kotlin.Metadata;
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
/* compiled from: CreatePensionLandingScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$CreatePensionLanding$1$1", f = "CreatePensionLandingScreen.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CreatePensionLandingScreenKt$CreatePensionLanding$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentActivity $activity;
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ CreatePensionLandingViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatePensionLandingScreenKt$CreatePensionLanding$1$1(CreatePensionLandingViewModel createPensionLandingViewModel, AppRouter appRouter, ComponentActivity componentActivity, Continuation<? super CreatePensionLandingScreenKt$CreatePensionLanding$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = createPensionLandingViewModel;
        this.$appRouter = appRouter;
        this.$activity = componentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreatePensionLandingScreenKt$CreatePensionLanding$1$1(this.$viewModel, this.$appRouter, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CreatePensionLandingScreenKt$CreatePensionLanding$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AppRoute.RouteTo> navigationEvents = this.$viewModel.getNavigationEvents();
            final AppRouter appRouter = this.$appRouter;
            final ComponentActivity componentActivity = this.$activity;
            this.label = 1;
            if (navigationEvents.collect(new FlowCollector() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$CreatePensionLanding$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AppRoute.RouteTo) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(AppRoute.RouteTo routeTo, Continuation<? super Unit> continuation) {
                    AppRouter.navigateTo$default(AppRouter.this, componentActivity, routeTo, false, 4, null);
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
