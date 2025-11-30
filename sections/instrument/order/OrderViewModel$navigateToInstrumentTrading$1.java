package com.moneyfarm.sections.instrument.order;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import com.moneyfarm.sections.instrument.order.model.OrderSideEffect;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OrderViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.OrderViewModel$navigateToInstrumentTrading$1", f = "OrderViewModel.kt", i = {0, 0, 1, 1, 1}, l = {674, 675}, m = "invokeSuspend", n = {g.h, "$i$a$-let-OrderViewModel$navigateToInstrumentTrading$1$1", g.h, "portfolio", "$i$a$-let-OrderViewModel$navigateToInstrumentTrading$1$1"}, s = {"L$1", "I$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class OrderViewModel$navigateToInstrumentTrading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OrderViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderViewModel$navigateToInstrumentTrading$1(OrderViewModel orderViewModel, Continuation<? super OrderViewModel$navigateToInstrumentTrading$1> continuation) {
        super(2, continuation);
        this.this$0 = orderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderViewModel$navigateToInstrumentTrading$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderViewModel$navigateToInstrumentTrading$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0062, code lost:
    
        if (r4 == r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OrderUIModel order;
        OrderViewModel orderViewModel;
        UserDataSource userDataSource;
        int i;
        Object portfolioDetail;
        InstrumentDetailsUseCase instrumentDetailsUseCase;
        Object execute2;
        PortfolioDefinition portfolioDefinition;
        TradingOrderTypeConfigUIState.Type.InstantOrder instantOrder;
        MutableStateFlow mutableStateFlow;
        String str;
        String name;
        PortfolioDefinition.Account account;
        AccountProductEntity product;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            order = this.this$0.getOrder();
            if (order != null) {
                orderViewModel = this.this$0;
                userDataSource = orderViewModel.userDataSource;
                String portfolioId = order.getPortfolioId();
                this.L$0 = orderViewModel;
                this.L$1 = order;
                i = 0;
                this.I$0 = 0;
                this.label = 1;
                portfolioDetail = userDataSource.getPortfolioDetail(portfolioId, this);
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            portfolioDefinition = (PortfolioDefinition) this.L$2;
            order = (OrderUIModel) this.L$1;
            OrderViewModel orderViewModel2 = (OrderViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            orderViewModel = orderViewModel2;
            execute2 = obj;
            DetailsInstrumentUIModel detailsInstrumentUIModel = (DetailsInstrumentUIModel) ((Either) execute2).getOrNull();
            if (!order.isLimitOrder()) {
                instantOrder = TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE;
            } else {
                instantOrder = TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE;
            }
            TradingOrderTypeConfigUIState.Type type = instantOrder;
            mutableStateFlow = orderViewModel._sideEffectFlow;
            String portfolioId2 = order.getPortfolioId();
            str = null;
            name = portfolioDefinition == null ? portfolioDefinition.getName() : null;
            if (name == null) {
                name = "";
            }
            if (portfolioDefinition != null && (account = portfolioDefinition.getAccount()) != null && (product = account.getProduct()) != null) {
                str = product.getId();
            }
            String str2 = str != null ? "" : str;
            Intrinsics.checkNotNull(detailsInstrumentUIModel);
            mutableStateFlow.tryEmit(new OrderSideEffect.BuyInstrumentAgain(portfolioId2, name, str2, detailsInstrumentUIModel.getPortfolioBasedStock(), type, order.getSide(), Boxing.boxDouble(order.getAmount().getValue()), Boxing.boxDouble(order.quantity()), order.getLimitPrice(), order.getTimeInForce()));
            return Unit.INSTANCE;
        }
        int i3 = this.I$0;
        OrderUIModel orderUIModel = (OrderUIModel) this.L$1;
        orderViewModel = (OrderViewModel) this.L$0;
        ResultKt.throwOnFailure(obj);
        i = i3;
        order = orderUIModel;
        portfolioDetail = obj;
        PortfolioDefinition portfolioDefinition2 = (PortfolioDefinition) ((Either) portfolioDetail).getOrNull();
        instrumentDetailsUseCase = orderViewModel.instrumentDetailsUseCase;
        String instrumentId = order.getInstrumentId();
        if (instrumentId == null) {
            instrumentId = "";
        }
        InstrumentDetailsUseCase.Params params = new InstrumentDetailsUseCase.Params(portfolioDefinition2, instrumentId, FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()));
        this.L$0 = orderViewModel;
        this.L$1 = order;
        this.L$2 = portfolioDefinition2;
        this.I$0 = i;
        this.label = 2;
        execute2 = instrumentDetailsUseCase.execute2(params, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) this);
        if (execute2 != coroutine_suspended) {
            portfolioDefinition = portfolioDefinition2;
            DetailsInstrumentUIModel detailsInstrumentUIModel2 = (DetailsInstrumentUIModel) ((Either) execute2).getOrNull();
            if (!order.isLimitOrder()) {
            }
            TradingOrderTypeConfigUIState.Type type2 = instantOrder;
            mutableStateFlow = orderViewModel._sideEffectFlow;
            String portfolioId22 = order.getPortfolioId();
            str = null;
            if (portfolioDefinition == null) {
            }
            if (name == null) {
            }
            if (portfolioDefinition != null) {
                str = product.getId();
            }
            if (str != null) {
            }
            Intrinsics.checkNotNull(detailsInstrumentUIModel2);
            mutableStateFlow.tryEmit(new OrderSideEffect.BuyInstrumentAgain(portfolioId22, name, str2, detailsInstrumentUIModel2.getPortfolioBasedStock(), type2, order.getSide(), Boxing.boxDouble(order.getAmount().getValue()), Boxing.boxDouble(order.quantity()), order.getLimitPrice(), order.getTimeInForce()));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
