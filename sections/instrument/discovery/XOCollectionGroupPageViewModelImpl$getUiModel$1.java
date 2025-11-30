package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XOCollectionGroupPageViewModelImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOCollectionGroupPageViewModelImpl", f = "XOCollectionGroupPageViewModelImpl.kt", i = {0}, l = {49}, m = "getUiModel", n = {"parentUIModel"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class XOCollectionGroupPageViewModelImpl$getUiModel$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ XOCollectionGroupPageViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XOCollectionGroupPageViewModelImpl$getUiModel$1(XOCollectionGroupPageViewModelImpl xOCollectionGroupPageViewModelImpl, Continuation<? super XOCollectionGroupPageViewModelImpl$getUiModel$1> continuation) {
        super(continuation);
        this.this$0 = xOCollectionGroupPageViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object uiModel;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        uiModel = this.this$0.getUiModel(null, this);
        return uiModel;
    }
}
