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
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel", f = "ThematicsRecapViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {230, 233, 235, 247, 253, 284}, m = "renderPerformance", n = {"portfolio", "modelPortfolioId", "state", "promisedAmount", "$i$a$-let-ThematicsRecapViewModel$renderPerformance$2", "portfolio", "modelPortfolioId", "state", "raise$iv$iv$iv", "$this$renderPerformance_u24lambda_u247_u24lambda_u243", "promisedAmount", "$i$a$-let-ThematicsRecapViewModel$renderPerformance$2", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderPerformance$2$1", "portfolio", "modelPortfolioId", "state", "raise$iv$iv$iv", "$this$renderPerformance_u24lambda_u247_u24lambda_u243", "platform", "promisedAmount", "$i$a$-let-ThematicsRecapViewModel$renderPerformance$2", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderPerformance$2$1", "monthlyContributions", "portfolio", "modelPortfolioId", "state", "raise$iv$iv$iv", "$this$renderPerformance_u24lambda_u247_u24lambda_u243", "platform", "expectedPerformance", "$this$flatMap$iv", g.h, "promisedAmount", "$i$a$-let-ThematicsRecapViewModel$renderPerformance$2", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderPerformance$2$1", "monthlyContributions", "$i$f$flatMap", "$i$a$-flatMap-ThematicsRecapViewModel$renderPerformance$2$1$pastPerformance$2", "portfolio", "modelPortfolioId", "state", "raise$iv$iv$iv", "$this$renderPerformance_u24lambda_u247_u24lambda_u243", "platform", "expectedPerformance", "performanceAfter", "pastPerformance", "promisedAmount", "$i$a$-let-ThematicsRecapViewModel$renderPerformance$2", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderPerformance$2$1", "monthlyContributions", "portfolio", "modelPortfolioId", "state", g.h, "promisedAmount", "$i$a$-let-ThematicsRecapViewModel$renderPerformance$2", "$i$a$-let-ThematicsRecapViewModel$renderPerformance$2$4"}, s = {"L$0", "L$1", "L$2", "D$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "D$0", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "D$0", "I$0", "I$1", "I$2", "I$3", "I$4", "D$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "D$0", "I$0", "I$1", "I$2", "I$3", "I$4", "D$1", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "D$0", "I$0", "I$1", "I$2", "I$3", "I$4", "D$1", "L$0", "L$1", "L$2", "L$3", "D$0", "I$0", "I$1"})
/* loaded from: classes11.dex */
public final class ThematicsRecapViewModel$renderPerformance$1 extends ContinuationImpl {
    double D$0;
    double D$1;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ThematicsRecapViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapViewModel$renderPerformance$1(ThematicsRecapViewModel thematicsRecapViewModel, Continuation<? super ThematicsRecapViewModel$renderPerformance$1> continuation) {
        super(continuation);
        this.this$0 = thematicsRecapViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object renderPerformance;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        renderPerformance = this.this$0.renderPerformance(null, null, 0.0d, this);
        return renderPerformance;
    }
}
