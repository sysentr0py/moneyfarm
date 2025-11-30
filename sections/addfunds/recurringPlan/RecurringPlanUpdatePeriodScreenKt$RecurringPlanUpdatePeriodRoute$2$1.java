package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: RecurringPlanUpdatePeriodScreen.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", g.h}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1", f = "RecurringPlanUpdatePeriodScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onNavigateBack;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1(Function0<Unit> function0, Continuation<? super RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1> continuation) {
        super(2, continuation);
        this.$onNavigateBack = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1(this.$onNavigateBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$onNavigateBack.invoke();
        return Unit.INSTANCE;
    }
}
