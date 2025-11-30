package com.moneyfarm.core.facilities.implementations;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BandyerFacility.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.facilities.implementations.BandyerFacility", f = "BandyerFacility.kt", i = {0}, l = {191}, m = "trackUser$fetchVideoCallParams", n = {"this$0"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class BandyerFacility$trackUser$fetchVideoCallParams$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BandyerFacility$trackUser$fetchVideoCallParams$1(Continuation<? super BandyerFacility$trackUser$fetchVideoCallParams$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object trackUser$fetchVideoCallParams;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        trackUser$fetchVideoCallParams = BandyerFacility.trackUser$fetchVideoCallParams(null, this);
        return trackUser$fetchVideoCallParams;
    }
}
