package com.moneyfarm.domain.interactor.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FindXOProductPortfolioUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.interactor.portfolio.FindXOProductPortfolioUseCase", f = "FindXOProductPortfolioUseCase.kt", i = {0, 1, 1, 1}, l = {11, 14}, m = "execute", n = {"input", "input", "$this$execute_u24lambda_u241", "$i$a$-run-FindXOProductPortfolioUseCase$execute$2"}, s = {"L$0", "L$0", "L$1", "I$0"})
/* loaded from: classes9.dex */
public final class FindXOProductPortfolioUseCase$execute$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FindXOProductPortfolioUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindXOProductPortfolioUseCase$execute$1(FindXOProductPortfolioUseCase findXOProductPortfolioUseCase, Continuation<? super FindXOProductPortfolioUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = findXOProductPortfolioUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((XOProductEntity) null, (Continuation<? super Either<? extends MfErrorEntity, AccountEntity.PortfolioPreview>>) this);
    }
}
