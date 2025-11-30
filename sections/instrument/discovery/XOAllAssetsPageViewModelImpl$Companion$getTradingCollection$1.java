package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XOAllAssetsPageViewModelImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOAllAssetsPageViewModelImpl$Companion", f = "XOAllAssetsPageViewModelImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {255}, m = "getTradingCollection", n = {"$this$getTradingCollection", "productId", "id", "raise$iv$iv$iv", "$this$getTradingCollection_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1 extends ContinuationImpl {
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
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ XOAllAssetsPageViewModelImpl.Companion this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1(XOAllAssetsPageViewModelImpl.Companion companion, Continuation<? super XOAllAssetsPageViewModelImpl$Companion$getTradingCollection$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTradingCollection(null, null, null, this);
    }
}
