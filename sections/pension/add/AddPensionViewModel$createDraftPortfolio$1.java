package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AddPensionViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.AddPensionViewModel", f = "AddPensionViewModel.kt", i = {0, 0}, l = {471}, m = "createDraftPortfolio", n = {"onFail", "onSuccess"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class AddPensionViewModel$createDraftPortfolio$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AddPensionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPensionViewModel$createDraftPortfolio$1(AddPensionViewModel addPensionViewModel, Continuation<? super AddPensionViewModel$createDraftPortfolio$1> continuation) {
        super(continuation);
        this.this$0 = addPensionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createDraftPortfolio;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        createDraftPortfolio = this.this$0.createDraftPortfolio(null, null, this);
        return createDraftPortfolio;
    }
}
