package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TradingOrderUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.TradingOrderUseCase", f = "TradingOrderUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {20, 21, 28}, m = "execute", n = {"input", "raise$iv$iv$iv", "$this$execute_u24lambda_u243", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingOrderUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u243", "order", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingOrderUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u243", "order", "instrument", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingOrderUseCase$execute$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class TradingOrderUseCase$execute$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TradingOrderUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingOrderUseCase$execute$1(TradingOrderUseCase tradingOrderUseCase, Continuation<? super TradingOrderUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = tradingOrderUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((String) null, (Continuation<? super Either<? extends MfErrorEntity, OrderUIModel>>) this);
    }
}
