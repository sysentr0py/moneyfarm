package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.InstrumentTradingRulesMapper;
import com.moneyfarm.data.mappers.trading.InstrumentTradingRulesRequestMapper;
import com.moneyfarm.data.publicApi.trading.InstrumentTradingRules;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesEntity;
import com.moneyfarm.domain.entities.trading.InstrumentTradingRulesRequestEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/trading/InstrumentTradingRulesEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$calculateInstrumentTradingRules$2", f = "TradingRepositoryImpl.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingRepositoryImpl$calculateInstrumentTradingRules$2 extends SuspendLambda implements Function1<Continuation<? super InstrumentTradingRulesEntity>, Object> {
    final /* synthetic */ InstrumentTradingRulesRequestEntity $request;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$calculateInstrumentTradingRules$2(TradingRepositoryImpl tradingRepositoryImpl, InstrumentTradingRulesRequestEntity instrumentTradingRulesRequestEntity, Continuation<? super TradingRepositoryImpl$calculateInstrumentTradingRules$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$request = instrumentTradingRulesRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$calculateInstrumentTradingRules$2(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super InstrumentTradingRulesEntity> continuation) {
        return ((TradingRepositoryImpl$calculateInstrumentTradingRules$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        InstrumentTradingRulesRequestMapper instrumentTradingRulesRequestMapper;
        InstrumentTradingRulesMapper instrumentTradingRulesMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            instrumentTradingRulesRequestMapper = this.this$0.instrumentTradingRulesRequestMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.calculateInstrumentTradingRules(instrumentTradingRulesRequestMapper.mapTo(this.$request), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        instrumentTradingRulesMapper = this.this$0.instrumentTradingRulesMapper;
        return instrumentTradingRulesMapper.mapFrom((InstrumentTradingRules) obj);
    }
}
