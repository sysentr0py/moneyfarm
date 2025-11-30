package com.moneyfarm.sections.dashboard.explore;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExploreViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.explore.ExploreViewModel", f = "ExploreViewModel.kt", i = {0, 0, 0, 0, 0}, l = {340}, m = "getProductInterests", n = {SentryBaseEvent.JsonKeys.USER, "accounts", "applications", "$this$getProductInterests_u24lambda_u2424", "$i$a$-buildList-ExploreViewModel$getProductInterests$2"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0"})
/* loaded from: classes10.dex */
public final class ExploreViewModel$getProductInterests$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExploreViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExploreViewModel$getProductInterests$1(ExploreViewModel exploreViewModel, Continuation<? super ExploreViewModel$getProductInterests$1> continuation) {
        super(continuation);
        this.this$0 = exploreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object productInterests;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        productInterests = this.this$0.getProductInterests(null, null, null, this);
        return productInterests;
    }
}
