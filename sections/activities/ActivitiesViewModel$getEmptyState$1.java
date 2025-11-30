package com.moneyfarm.sections.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActivitiesViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.activities.ActivitiesViewModel", f = "ActivitiesViewModel.kt", i = {0, 0, 1, 1}, l = {176, 187}, m = "getEmptyState", n = {RemoteConfigConstants.ResponseFieldKey.ENTRIES, "onError", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "onError"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
/* loaded from: classes10.dex */
public final class ActivitiesViewModel$getEmptyState$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActivitiesViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivitiesViewModel$getEmptyState$1(ActivitiesViewModel activitiesViewModel, Continuation<? super ActivitiesViewModel$getEmptyState$1> continuation) {
        super(continuation);
        this.this$0 = activitiesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object emptyState;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        emptyState = this.this$0.getEmptyState(null, false, this);
        return emptyState;
    }
}
