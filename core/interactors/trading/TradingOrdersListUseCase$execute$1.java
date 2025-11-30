package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TradingOrdersListUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.TradingOrdersListUseCase", f = "TradingOrdersListUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {21, 32, 35}, m = "execute", n = {"input", "raise$iv$iv$iv", "$this$execute_u24lambda_u244", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingOrdersListUseCase$execute$2", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u244", "order", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "item", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingOrdersListUseCase$execute$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-TradingOrdersListUseCase$execute$2$1", "input", "raise$iv$iv$iv", "$this$execute_u24lambda_u244", "order", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "item", "instrument", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingOrdersListUseCase$execute$2", "$i$f$map", "$i$f$mapTo", "$i$a$-map-TradingOrdersListUseCase$execute$2$1"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
/* loaded from: classes9.dex */
public final class TradingOrdersListUseCase$execute$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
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
    final /* synthetic */ TradingOrdersListUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingOrdersListUseCase$execute$1(TradingOrdersListUseCase tradingOrdersListUseCase, Continuation<? super TradingOrdersListUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = tradingOrdersListUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((OrderFilter) null, (Continuation<? super Either<? extends MfErrorEntity, PageOrderList>>) this);
    }
}
