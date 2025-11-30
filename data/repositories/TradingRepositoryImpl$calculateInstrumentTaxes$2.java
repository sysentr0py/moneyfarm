package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.trading.InstrumentTaxesRequestMapper;
import com.moneyfarm.data.publicApi.trading.InstrumentTaxesResponse;
import com.moneyfarm.domain.entities.trading.InstrumentTaxesRequestEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TradingRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesResponse;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TradingRepositoryImpl$calculateInstrumentTaxes$2", f = "TradingRepositoryImpl.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class TradingRepositoryImpl$calculateInstrumentTaxes$2 extends SuspendLambda implements Function1<Continuation<? super InstrumentTaxesResponse>, Object> {
    final /* synthetic */ InstrumentTaxesRequestEntity $request;
    int label;
    final /* synthetic */ TradingRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingRepositoryImpl$calculateInstrumentTaxes$2(TradingRepositoryImpl tradingRepositoryImpl, InstrumentTaxesRequestEntity instrumentTaxesRequestEntity, Continuation<? super TradingRepositoryImpl$calculateInstrumentTaxes$2> continuation) {
        super(1, continuation);
        this.this$0 = tradingRepositoryImpl;
        this.$request = instrumentTaxesRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TradingRepositoryImpl$calculateInstrumentTaxes$2(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super InstrumentTaxesResponse> continuation) {
        return ((TradingRepositoryImpl$calculateInstrumentTaxes$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        InstrumentTaxesRequestMapper instrumentTaxesRequestMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        mfClientManagerDelegate = this.this$0.mfClientManager;
        instrumentTaxesRequestMapper = this.this$0.instrumentTaxesRequestMapper;
        this.label = 1;
        Object calculateInstrumentTaxes = mfClientManagerDelegate.calculateInstrumentTaxes(instrumentTaxesRequestMapper.mapTo(this.$request), this);
        return calculateInstrumentTaxes == coroutine_suspended ? coroutine_suspended : calculateInstrumentTaxes;
    }
}
