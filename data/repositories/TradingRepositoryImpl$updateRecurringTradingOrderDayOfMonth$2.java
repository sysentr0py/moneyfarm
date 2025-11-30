package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrderDayOfMonthRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$updateRecurringTradingOrderDayOfMonth$2", f = "TradingRepositoryImpl.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$updateRecurringTradingOrderDayOfMonth$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ int $dayOfMonth;
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$updateRecurringTradingOrderDayOfMonth$2(TradingRepositoryImpl tradingRepositoryImpl, String str, int i, Continuation<? super TradingRepositoryImpl$updateRecurringTradingOrderDayOfMonth$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$portfolioId = str;
        this.$dayOfMonth = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$updateRecurringTradingOrderDayOfMonth$2(this.this$0, this.$portfolioId, this.$dayOfMonth, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((TradingRepositoryImpl$updateRecurringTradingOrderDayOfMonth$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            if (mfClientManagerDelegate.updateRecurringTradingOrderDayOfMonth(new TradingRecurringOrderDayOfMonthRequest(this.$portfolioId, this.$dayOfMonth), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
