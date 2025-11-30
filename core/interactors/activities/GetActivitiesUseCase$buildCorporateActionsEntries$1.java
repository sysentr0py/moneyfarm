package com.moneyfarm.core.interactors.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetActivitiesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.activities.GetActivitiesUseCase", f = "GetActivitiesUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {620, 627, 634, 655}, m = "buildCorporateActionsEntries", n = {"$this$buildCorporateActionsEntries", "corporateActionsToGroup", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "$this$forEach$iv", "element$iv", g.h, "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$buildCorporateActionsEntries$2", "$this$buildCorporateActionsEntries", "corporateActionsToGroup", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "$this$forEach$iv", "element$iv", g.h, "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$buildCorporateActionsEntries$2", "$this$buildCorporateActionsEntries", "corporateActionsToGroup", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "$this$forEach$iv", "element$iv", g.h, "$i$f$forEach", "$i$a$-forEach-GetActivitiesUseCase$buildCorporateActionsEntries$2", "$this$buildCorporateActionsEntries", "corporateActionsToGroup", RemoteConfigConstants.ResponseFieldKey.ENTRIES}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class GetActivitiesUseCase$buildCorporateActionsEntries$1 extends ContinuationImpl {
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
    final /* synthetic */ GetActivitiesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetActivitiesUseCase$buildCorporateActionsEntries$1(GetActivitiesUseCase getActivitiesUseCase, Continuation<? super GetActivitiesUseCase$buildCorporateActionsEntries$1> continuation) {
        super(continuation);
        this.this$0 = getActivitiesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object buildCorporateActionsEntries;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        buildCorporateActionsEntries = this.this$0.buildCorporateActionsEntries(null, this);
        return buildCorporateActionsEntries;
    }
}
