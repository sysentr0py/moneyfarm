package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$onViewCreated$5$1", f = "InvestmentsFragment.kt", i = {0}, l = {303}, m = "emit", n = {"variant"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class InvestmentsFragment$onViewCreated$5$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InvestmentsFragment$onViewCreated$5.AnonymousClass1<T> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InvestmentsFragment$onViewCreated$5$1$emit$1(InvestmentsFragment$onViewCreated$5.AnonymousClass1<? super T> anonymousClass1, Continuation<? super InvestmentsFragment$onViewCreated$5$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((AppRoute.RouteToDashboard.VariantType) null, (Continuation<? super Unit>) this);
    }
}
