package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.HoldingCurrencyStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase$execute$2$1$instrumentHoldings$1", f = "InstrumentDetailsUseCase.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class InstrumentDetailsUseCase$execute$2$1$instrumentHoldings$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PortfolioDefinition.Holding>, Object> {
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ PortfolioDefinition $portfolio;
    int label;
    final /* synthetic */ InstrumentDetailsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailsUseCase$execute$2$1$instrumentHoldings$1(InstrumentDetailsUseCase instrumentDetailsUseCase, String str, PortfolioDefinition portfolioDefinition, Continuation<? super InstrumentDetailsUseCase$execute$2$1$instrumentHoldings$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentDetailsUseCase;
        this.$instrumentId = str;
        this.$portfolio = portfolioDefinition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentDetailsUseCase$execute$2$1$instrumentHoldings$1(this.this$0, this.$instrumentId, this.$portfolio, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PortfolioDefinition.Holding> continuation) {
        return ((InstrumentDetailsUseCase$execute$2$1$instrumentHoldings$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HoldingsForInstrumentUseCase holdingsForInstrumentUseCase;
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
        holdingsForInstrumentUseCase = this.this$0.holdingsForInstrumentUseCase;
        String str = this.$instrumentId;
        PortfolioDefinition portfolioDefinition = this.$portfolio;
        String id = portfolioDefinition != null ? portfolioDefinition.getId() : null;
        this.label = 1;
        Object invoke = holdingsForInstrumentUseCase.invoke(str, id, HoldingCurrencyStrategyEntity.InstrumentBased, this);
        return invoke == coroutine_suspended ? coroutine_suspended : invoke;
    }
}
