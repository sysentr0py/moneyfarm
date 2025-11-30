package com.moneyfarm.core.interactors.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetActivitiesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.activities.GetActivitiesUseCase", f = "GetActivitiesUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {538, 549, 556, 566}, m = "entriesGroupedByReason", n = {"$this$entriesGroupedByReason", "$this$entriesGroupedByReason_u24lambda_u2416", "$this$forEach$iv", "element$iv", "reason", "trades", "$i$a$-buildList-GetActivitiesUseCase$entriesGroupedByReason$2", "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$entriesGroupedByReason$2$2", "$this$entriesGroupedByReason", "$this$entriesGroupedByReason_u24lambda_u2416", "$this$forEach$iv", "element$iv", "reason", "trades", "$this$forEach$iv", "element$iv", "side", "bySide", "$i$a$-buildList-GetActivitiesUseCase$entriesGroupedByReason$2", "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$entriesGroupedByReason$2$2", "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$entriesGroupedByReason$2$2$2", "$this$entriesGroupedByReason", "$this$entriesGroupedByReason_u24lambda_u2416", "$this$forEach$iv", "element$iv", "reason", "trades", "$this$forEach$iv", "element$iv", "side", "bySide", "$i$a$-buildList-GetActivitiesUseCase$entriesGroupedByReason$2", "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$entriesGroupedByReason$2$2", "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$entriesGroupedByReason$2$2$2", "$this$entriesGroupedByReason", "$this$entriesGroupedByReason_u24lambda_u2416", "$this$forEach$iv", "element$iv", "reason", "trades", "$i$a$-buildList-GetActivitiesUseCase$entriesGroupedByReason$2", "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$entriesGroupedByReason$2$2"}, s = {"L$0", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2"})
/* loaded from: classes9.dex */
public final class GetActivitiesUseCase$entriesGroupedByReason$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetActivitiesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetActivitiesUseCase$entriesGroupedByReason$1(GetActivitiesUseCase getActivitiesUseCase, Continuation<? super GetActivitiesUseCase$entriesGroupedByReason$1> continuation) {
        super(continuation);
        this.this$0 = getActivitiesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object entriesGroupedByReason;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        entriesGroupedByReason = this.this$0.entriesGroupedByReason(null, this);
        return entriesGroupedByReason;
    }
}
