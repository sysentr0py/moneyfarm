package com.moneyfarm.sections.contacts.consultant;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.consultant.ConsultantCard;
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
/* compiled from: ConsultantCard.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$ConsultantCard$1$1", f = "ConsultantCard.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ConsultantCardKt$ConsultantCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ Context $context;
    final /* synthetic */ MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultantCardKt$ConsultantCard$1$1(MviViewModel<ConsultantCard.State, AppRoute.RouteTo, ConsultantCard.UserIntent> mviViewModel, AppRouter appRouter, Context context, Continuation<? super ConsultantCardKt$ConsultantCard$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = mviViewModel;
        this.$appRouter = appRouter;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConsultantCardKt$ConsultantCard$1$1(this.$viewModel, this.$appRouter, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConsultantCardKt$ConsultantCard$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AppRoute.RouteTo> navigationEvent = this.$viewModel.getNavigationEvent();
            final AppRouter appRouter = this.$appRouter;
            final Context context = this.$context;
            this.label = 1;
            if (navigationEvent.collect(new FlowCollector() { // from class: com.moneyfarm.sections.contacts.consultant.ConsultantCardKt$ConsultantCard$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AppRoute.RouteTo) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(AppRoute.RouteTo routeTo, Continuation<? super Unit> continuation) {
                    AppRouter appRouter2 = AppRouter.this;
                    if (appRouter2 != null) {
                        AppRouter.navigateTo$default(appRouter2, context, routeTo, false, 4, null);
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
