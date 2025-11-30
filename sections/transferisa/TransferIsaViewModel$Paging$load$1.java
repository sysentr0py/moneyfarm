package com.moneyfarm.sections.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.transferisa.TransferIsaViewModel;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.protocol.Message;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferIsaViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.TransferIsaViewModel$Paging", f = "TransferIsaViewModel.kt", i = {0, 0}, l = {978}, m = "load", n = {Message.JsonKeys.PARAMS, MessageType.PAGE}, s = {"L$0", "I$0"})
/* loaded from: classes11.dex */
public final class TransferIsaViewModel$Paging$load$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TransferIsaViewModel.Paging this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaViewModel$Paging$load$1(TransferIsaViewModel.Paging paging, Continuation<? super TransferIsaViewModel$Paging$load$1> continuation) {
        super(continuation);
        this.this$0 = paging;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.load(null, this);
    }
}
