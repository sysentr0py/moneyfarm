package com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.AdditionalInformationUseCase;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.PortfolioAdditionalInformation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AdditionalInformationUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.AdditionalInformationUseCase", f = "AdditionalInformationUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {16, 20, 29}, m = "execute", n = {"input", "raise$iv$iv$iv", "$this$execute_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-AdditionalInformationUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u242", "modelPortfolio", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-AdditionalInformationUseCase$execute$2", "marketValueOrPromisedAmount", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u242", "modelPortfolio", "projectedValuesBefore", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-AdditionalInformationUseCase$execute$2", "marketValueOrPromisedAmount"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "D$0", "L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "D$0"})
/* loaded from: classes11.dex */
public final class AdditionalInformationUseCase$execute$1 extends ContinuationImpl {
    double D$0;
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
    final /* synthetic */ AdditionalInformationUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdditionalInformationUseCase$execute$1(AdditionalInformationUseCase additionalInformationUseCase, Continuation<? super AdditionalInformationUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = additionalInformationUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((AdditionalInformationUseCase.Input) null, (Continuation<? super Either<? extends MfErrorEntity, PortfolioAdditionalInformation>>) this);
    }
}
