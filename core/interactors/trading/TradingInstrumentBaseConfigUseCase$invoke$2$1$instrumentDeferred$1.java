package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.raise.Raise;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TradingInstrumentBaseConfigUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.TradingInstrumentBaseConfigUseCase$invoke$2$1$instrumentDeferred$1", f = "TradingInstrumentBaseConfigUseCase.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TradingInstrumentBaseConfigUseCase$invoke$2$1$instrumentDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetailedInstrumentEntity>, Object> {
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ Raise<MfErrorEntity> $this_either;
    Object L$0;
    int label;
    final /* synthetic */ TradingInstrumentBaseConfigUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TradingInstrumentBaseConfigUseCase$invoke$2$1$instrumentDeferred$1(Raise<? super MfErrorEntity> raise, TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase, String str, Continuation<? super TradingInstrumentBaseConfigUseCase$invoke$2$1$instrumentDeferred$1> continuation) {
        super(2, continuation);
        this.$this_either = raise;
        this.this$0 = tradingInstrumentBaseConfigUseCase;
        this.$instrumentId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TradingInstrumentBaseConfigUseCase$invoke$2$1$instrumentDeferred$1(this.$this_either, this.this$0, this.$instrumentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetailedInstrumentEntity> continuation) {
        return ((TradingInstrumentBaseConfigUseCase$invoke$2$1$instrumentDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstrumentRepository instrumentRepository;
        Raise<MfErrorEntity> raise;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Raise<MfErrorEntity> raise2 = this.$this_either;
            instrumentRepository = this.this$0.instrumentRepository;
            this.L$0 = raise2;
            this.label = 1;
            Object instrumentDetails$default = InstrumentRepository.getInstrumentDetails$default(instrumentRepository, this.$instrumentId, null, this, 2, null);
            if (instrumentDetails$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            raise = raise2;
            obj = instrumentDetails$default;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            raise = (Raise) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return raise.bind((Either<? extends MfErrorEntity, ? extends A>) obj);
    }
}
