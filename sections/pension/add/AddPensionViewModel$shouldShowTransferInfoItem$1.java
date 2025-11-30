package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AddPensionViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.AddPensionViewModel", f = "AddPensionViewModel.kt", i = {0}, l = {104}, m = "shouldShowTransferInfoItem", n = {"isSippV2Disabled"}, s = {"I$0"})
/* loaded from: classes10.dex */
public final class AddPensionViewModel$shouldShowTransferInfoItem$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AddPensionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPensionViewModel$shouldShowTransferInfoItem$1(AddPensionViewModel addPensionViewModel, Continuation<? super AddPensionViewModel$shouldShowTransferInfoItem$1> continuation) {
        super(continuation);
        this.this$0 = addPensionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object shouldShowTransferInfoItem;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        shouldShowTransferInfoItem = this.this$0.shouldShowTransferInfoItem(this);
        return shouldShowTransferInfoItem;
    }
}
