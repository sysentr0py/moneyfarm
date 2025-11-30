package com.moneyfarm.sections.addfunds.recurringPlan;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEffect;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: RecurringPlanRootScreen.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1", f = "RecurringPlanRootScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1 extends SuspendLambda implements Function2<RecurringPlanEffect, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1<String, Unit> $navigateToSeeMore;
    final /* synthetic */ Function2<String, Integer, Unit> $onNavigateToUpdatePeriod;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1(AppRouter appRouter, Context context, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Continuation<? super RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1> continuation) {
        super(2, continuation);
        this.$appRouter = appRouter;
        this.$context = context;
        this.$onNavigateToUpdatePeriod = function2;
        this.$navigateToSeeMore = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1 recurringPlanRootScreenKt$RecurringPlanRootScreen$3$1 = new RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1(this.$appRouter, this.$context, this.$onNavigateToUpdatePeriod, this.$navigateToSeeMore, continuation);
        recurringPlanRootScreenKt$RecurringPlanRootScreen$3$1.L$0 = obj;
        return recurringPlanRootScreenKt$RecurringPlanRootScreen$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecurringPlanEffect recurringPlanEffect, Continuation<? super Unit> continuation) {
        return ((RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1) create(recurringPlanEffect, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecurringPlanEffect recurringPlanEffect = (RecurringPlanEffect) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (recurringPlanEffect instanceof RecurringPlanEffect.AppNavigation) {
            AppRouter.navigateTo$default(this.$appRouter, this.$context, ((RecurringPlanEffect.AppNavigation) recurringPlanEffect).getRoute(), false, 4, null);
        } else if (recurringPlanEffect instanceof RecurringPlanEffect.NavigateToUpdatePeriod) {
            RecurringPlanEffect.NavigateToUpdatePeriod navigateToUpdatePeriod = (RecurringPlanEffect.NavigateToUpdatePeriod) recurringPlanEffect;
            this.$onNavigateToUpdatePeriod.invoke(navigateToUpdatePeriod.getPortfolioId(), Boxing.boxInt(navigateToUpdatePeriod.getDayOfMonth()));
        } else {
            if (!(recurringPlanEffect instanceof RecurringPlanEffect.NavigateSeeMore)) {
                throw new NoWhenBranchMatchedException();
            }
            this.$navigateToSeeMore.invoke(((RecurringPlanEffect.NavigateSeeMore) recurringPlanEffect).getPortfolioId());
        }
        return Unit.INSTANCE;
    }
}
