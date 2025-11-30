package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel", f = "InvestmentsViewModel.kt", i = {}, l = {393}, m = "fetchInAppCuratedContents", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$fetchInAppCuratedContents$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchInAppCuratedContents$1(InvestmentsViewModel investmentsViewModel, Continuation<? super InvestmentsViewModel$fetchInAppCuratedContents$1> continuation) {
        super(continuation);
        this.this$0 = investmentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchInAppCuratedContents;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchInAppCuratedContents = this.this$0.fetchInAppCuratedContents(this);
        return fetchInAppCuratedContents;
    }
}
