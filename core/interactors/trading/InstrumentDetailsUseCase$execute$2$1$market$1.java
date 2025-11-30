package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InstrumentDetailsUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase$execute$2$1$market$1", f = "InstrumentDetailsUseCase.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class InstrumentDetailsUseCase$execute$2$1$market$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UIMarketStatus>, Object> {
    final /* synthetic */ DetailedInstrumentEntity $instrument;
    int label;
    final /* synthetic */ InstrumentDetailsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsUseCase$execute$2$1$market$1(InstrumentDetailsUseCase instrumentDetailsUseCase, DetailedInstrumentEntity detailedInstrumentEntity, Continuation<? super InstrumentDetailsUseCase$execute$2$1$market$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentDetailsUseCase;
        this.$instrument = detailedInstrumentEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentDetailsUseCase$execute$2$1$market$1(this.this$0, this.$instrument, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UIMarketStatus> continuation) {
        return ((InstrumentDetailsUseCase$execute$2$1$market$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lazy lazy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            lazy = this.this$0.uiMarketStatusUseCase;
            this.label = 1;
            obj = ((UIMarketStatusUseCase) lazy.getValue()).invoke(this.$instrument.getExchange(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ((Either) obj).getOrNull();
    }
}
