package com.moneyfarm.sections.dashboard.explore;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExploreViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.explore.ExploreViewModel", f = "ExploreViewModel.kt", i = {0, 0, 0}, l = {272}, m = "getInfo", n = {"context", "$this$getInfo_u24lambda_u2414", "$i$a$-buildList-ExploreViewModel$getInfo$2"}, s = {"L$0", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class ExploreViewModel$getInfo$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExploreViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExploreViewModel$getInfo$1(ExploreViewModel exploreViewModel, Continuation<? super ExploreViewModel$getInfo$1> continuation) {
        super(continuation);
        this.this$0 = exploreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object info;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        info = this.this$0.getInfo(null, this);
        return info;
    }
}
