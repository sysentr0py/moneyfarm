package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview", f = "VMPortfolioRecommendationPreview.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {261, 266}, m = "getRecommendations$getRecommendation", n = {"this$0", "modelPortfolioId", "onSuccess", "onError", "raise$iv$iv$iv", "$this$getRecommendations_u24getRecommendation_u24lambda_u244", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$2", "this$0", "modelPortfolioId", "onSuccess", "onError", "raise$iv$iv$iv", "$this$getRecommendations_u24getRecommendation_u24lambda_u244", Device.JsonKeys.MODEL, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1 extends ContinuationImpl {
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
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1(Continuation<? super VMPortfolioRecommendationPreview$getRecommendations$getRecommendation$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object recommendations$getRecommendation;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        recommendations$getRecommendation = VMPortfolioRecommendationPreview.getRecommendations$getRecommendation(null, null, null, null, this);
        return recommendations$getRecommendation;
    }
}
