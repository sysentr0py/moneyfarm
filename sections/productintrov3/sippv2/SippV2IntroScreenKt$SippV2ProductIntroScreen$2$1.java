package com.moneyfarm.sections.productintrov3.sippv2;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel;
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
/* compiled from: SippV2IntroScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1", f = "SippV2IntroScreen.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ Context $context;
    final /* synthetic */ ProductIntroViewModel<SippV2IntroIntent> $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1(ProductIntroViewModel<SippV2IntroIntent> productIntroViewModel, AppRouter appRouter, Context context, Continuation<? super SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = productIntroViewModel;
        this.$appRouter = appRouter;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1(this.$viewModel, this.$appRouter, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AppRoute.RouteTo> navigationEvents = this.$viewModel.getNavigationEvents();
            final AppRouter appRouter = this.$appRouter;
            final Context context = this.$context;
            this.label = 1;
            if (navigationEvents.collect(new FlowCollector() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AppRoute.RouteTo) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(AppRoute.RouteTo routeTo, Continuation<? super Unit> continuation) {
                    AppRouter.navigateTo$default(AppRouter.this, context, routeTo, false, 4, null);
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
