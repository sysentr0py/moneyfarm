package com.moneyfarm.core.interactors.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.rudderstack.android.sdk.core.MessageType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetActivitiesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.activities.GetActivitiesUseCase", f = "GetActivitiesUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {59, ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT, 72}, m = "fetchEntries", n = {"startDate", "cashFlowMetadataTypes", "destinationFilters", "categoryFilters", RemoteConfigConstants.ResponseFieldKey.ENTRIES, MessageType.PAGE, "itemsPerPage", "startDate", "cashFlowMetadataTypes", "destinationFilters", "categoryFilters", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "res", "totalEntries", MessageType.PAGE, "itemsPerPage", "fetchCompleted", "startDate", "cashFlowMetadataTypes", "destinationFilters", "categoryFilters", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "res", "totalEntries", MessageType.PAGE, "itemsPerPage", "fetchCompleted"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2"})
/* loaded from: classes9.dex */
public final class GetActivitiesUseCase$fetchEntries$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetActivitiesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetActivitiesUseCase$fetchEntries$1(GetActivitiesUseCase getActivitiesUseCase, Continuation<? super GetActivitiesUseCase$fetchEntries$1> continuation) {
        super(continuation);
        this.this$0 = getActivitiesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchEntries;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchEntries = this.this$0.fetchEntries(0, 0, null, null, null, null, null, this);
        return fetchEntries;
    }
}
