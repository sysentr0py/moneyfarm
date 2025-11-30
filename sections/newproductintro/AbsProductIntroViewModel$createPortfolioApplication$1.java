package com.moneyfarm.sections.newproductintro;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsProductIntroViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel", f = "AbsProductIntroViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {64}, m = "createPortfolioApplication", n = {"productIntroType", "portfolioName", ProductIntroRoute.ProductIntroName.IS_TRANSFER, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "instrumentId", "initialOrderType", "initialTargetType", "raise$iv$iv$iv", "$this$createPortfolioApplication_u24lambda_u244", "silentFailures", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-AbsProductIntroViewModel$createPortfolioApplication$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class AbsProductIntroViewModel$createPortfolioApplication$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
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
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsProductIntroViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsProductIntroViewModel$createPortfolioApplication$1(AbsProductIntroViewModel absProductIntroViewModel, Continuation<? super AbsProductIntroViewModel$createPortfolioApplication$1> continuation) {
        super(continuation);
        this.this$0 = absProductIntroViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createPortfolioApplication(null, null, null, null, null, false, null, null, this);
    }
}
