package com.moneyfarm.core.interactors.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RequiredActionsUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase", f = "RequiredActionsUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {188, 189, 190, 191, 192, 193, 194, 195}, m = "invoke", n = {"appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1", "appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1", "appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1", "appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1", "appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1", "appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1", "appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1", "appRouterNavigationLiveEvent", "showBottomSheetWithOptionsLiveEvent", "activityEventLiveEvent", "$this$invoke_u24lambda_u248", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$a$-buildList-RequiredActionsUseCase$invoke$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-RequiredActionsUseCase$invoke$2$1"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class RequiredActionsUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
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
    final /* synthetic */ RequiredActionsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequiredActionsUseCase$invoke$1(RequiredActionsUseCase requiredActionsUseCase, Continuation<? super RequiredActionsUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = requiredActionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(null, null, null, this);
    }
}
