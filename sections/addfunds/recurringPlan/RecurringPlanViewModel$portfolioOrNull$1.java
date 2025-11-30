package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringPlanViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanViewModel", f = "RecurringPlanViewModel.kt", i = {0, 0}, l = {104}, m = "portfolioOrNull$app_playStoreRelease", n = {g.h, "$i$a$-let-RecurringPlanViewModel$portfolioOrNull$2"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class RecurringPlanViewModel$portfolioOrNull$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecurringPlanViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanViewModel$portfolioOrNull$1(RecurringPlanViewModel recurringPlanViewModel, Continuation<? super RecurringPlanViewModel$portfolioOrNull$1> continuation) {
        super(continuation);
        this.this$0 = recurringPlanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.portfolioOrNull$app_playStoreRelease(this);
    }
}
