package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsRecapViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel", f = "ThematicsRecapViewModel.kt", i = {0, 0, 0, 1}, l = {292, 294}, m = "renderBreakdownSection", n = {"modelPortfolioEntity", g.h, "$i$a$-let-ThematicsRecapViewModel$renderBreakdownSection$2", "modelPortfolioEntity"}, s = {"L$0", "L$1", "I$0", "L$0"})
/* loaded from: classes11.dex */
public final class ThematicsRecapViewModel$renderBreakdownSection$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ThematicsRecapViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapViewModel$renderBreakdownSection$1(ThematicsRecapViewModel thematicsRecapViewModel, Continuation<? super ThematicsRecapViewModel$renderBreakdownSection$1> continuation) {
        super(continuation);
        this.this$0 = thematicsRecapViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object renderBreakdownSection;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        renderBreakdownSection = this.this$0.renderBreakdownSection(null, this);
        return renderBreakdownSection;
    }
}
