package com.moneyfarm.core.interactors.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionsUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.pension.PensionsUseCase", f = "PensionsUseCase.kt", i = {0, 1, 1, 1, 1, 1, 2, 2}, l = {17, 27, 38}, m = "getOrCreateSippApplicationId", n = {"sippVersion", "sippVersion", "applications", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "applicationId", "$i$a$-let-PensionsUseCase$getOrCreateSippApplicationId$4", "sippVersion", "applications"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1"})
/* loaded from: classes9.dex */
public final class PensionsUseCase$getOrCreateSippApplicationId$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PensionsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionsUseCase$getOrCreateSippApplicationId$1(PensionsUseCase pensionsUseCase, Continuation<? super PensionsUseCase$getOrCreateSippApplicationId$1> continuation) {
        super(continuation);
        this.this$0 = pensionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getOrCreateSippApplicationId(this);
    }
}
