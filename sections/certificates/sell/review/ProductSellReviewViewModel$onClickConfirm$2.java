package com.moneyfarm.sections.certificates.sell.review;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.sell.review.models.ProductSellOrderCreationState;
import com.moneyfarm.sections.certificates.sell.review.models.ProductSellReviewState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductSellReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.sell.review.ProductSellReviewViewModel$onClickConfirm$2", f = "ProductSellReviewViewModel.kt", i = {0}, l = {87}, m = "invokeSuspend", n = {"tradingRequest"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class ProductSellReviewViewModel$onClickConfirm$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ProductSellReviewViewModel this$0;

    /* compiled from: ProductSellReviewViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TradingStatus.values().length];
            try {
                iArr[TradingStatus.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingStatus.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TradingStatus.PartiallyFilled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TradingStatus.Filled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TradingStatus.Rejected.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TradingStatus.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TradingStatus.PartiallyFilledExpired.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TradingStatus.Cancelled.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TradingStatus.PartiallyFilledCancelled.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TradingStatus.Unknown.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TradingStatus.MissingResource.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSellReviewViewModel$onClickConfirm$2(ProductSellReviewViewModel productSellReviewViewModel, Continuation<? super ProductSellReviewViewModel$onClickConfirm$2> continuation) {
        super(2, continuation);
        this.this$0 = productSellReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductSellReviewViewModel$onClickConfirm$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductSellReviewViewModel$onClickConfirm$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        TradingRepository tradingRepository;
        MutableStateFlow mutableStateFlow2;
        Object value;
        DetailedInstrumentEntity detailedInstrumentEntity;
        GsRoute.ProductOrderExecution productOrderExecution;
        MutableStateFlow mutableStateFlow3;
        Object value2;
        NavigationFlow navigationFlow;
        MutableStateFlow mutableStateFlow4;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._stateFlow;
            ProductSellReviewState productSellReviewState = (ProductSellReviewState) mutableStateFlow.getValue();
            TradingOrderRequestEntity tradingOrderRequestEntity = new TradingOrderRequestEntity(productSellReviewState.getPortfolioId(), productSellReviewState.getInstrumentId(), TradingSideEntity.Sell, TradingTypeEntity.Market, null, new TradingAmountEntity(TradingAmountTypeEntity.Quantity, productSellReviewState.getQuantity()), null, TradingTimeInForce.GoodTillCancel);
            tradingRepository = this.this$0.tradingRepository;
            this.L$0 = SpillingKt.nullOutSpilledVariable(tradingOrderRequestEntity);
            this.label = 1;
            obj = tradingRepository.createTradingOrder(tradingOrderRequestEntity, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            mutableStateFlow4 = this.this$0._orderCreationStateFlow;
            do {
                value3 = mutableStateFlow4.getValue();
            } while (!mutableStateFlow4.compareAndSet(value3, new ProductSellOrderCreationState.Error((MfErrorEntity) ((Either.Left) either).getValue())));
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            TradingOrderEntity tradingOrderEntity = (TradingOrderEntity) ((Either.Right) either).getValue();
            mutableStateFlow2 = this.this$0._orderCreationStateFlow;
            do {
                value = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value, ProductSellOrderCreationState.None.INSTANCE));
            switch (WhenMappings.$EnumSwitchMapping$0[tradingOrderEntity.getOrderStatus().getStatus().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    String id = tradingOrderEntity.getId();
                    detailedInstrumentEntity = this.this$0.instrumentDetail;
                    if (detailedInstrumentEntity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("instrumentDetail");
                        detailedInstrumentEntity = null;
                    }
                    productOrderExecution = new GsRoute.ProductOrderExecution(detailedInstrumentEntity, id, GsRoute.ProductOrderExecution.Side.SELL);
                    break;
                case 11:
                    productOrderExecution = null;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (productOrderExecution != null) {
                navigationFlow = this.this$0.navigationFlow;
                NavigationFlow.goToRoute$default(navigationFlow, productOrderExecution, null, 2, null);
            } else {
                mutableStateFlow3 = this.this$0._orderCreationStateFlow;
                do {
                    value2 = mutableStateFlow3.getValue();
                } while (!mutableStateFlow3.compareAndSet(value2, new ProductSellOrderCreationState.Error(MfErrorEntity.EmptyError.INSTANCE)));
            }
        }
        return Unit.INSTANCE;
    }
}
