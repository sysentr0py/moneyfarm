package com.moneyfarm.sections.certificates.buy.review;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderDetailEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderRequestEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.buy.review.models.ProductReviewState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.review.ProductReviewViewModel$onClickConfirm$2", f = "ProductReviewViewModel.kt", i = {0, 1, 1}, l = {74, 77}, m = "invokeSuspend", n = {"tradingRequest", "tradingRequest", "order"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class ProductReviewViewModel$onClickConfirm$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ProductReviewViewModel this$0;

    /* compiled from: ProductReviewViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TradingOrderDetailEntity.MissingResource.values().length];
            try {
                iArr[TradingOrderDetailEntity.MissingResource.EX_ANTE_REPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TradingStatus.values().length];
            try {
                iArr2[TradingStatus.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[TradingStatus.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilled.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TradingStatus.Filled.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TradingStatus.Rejected.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TradingStatus.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilledExpired.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TradingStatus.Cancelled.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilledCancelled.ordinal()] = 9;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TradingStatus.Unknown.ordinal()] = 10;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TradingStatus.MissingResource.ordinal()] = 11;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductReviewViewModel$onClickConfirm$2(ProductReviewViewModel productReviewViewModel, Continuation<? super ProductReviewViewModel$onClickConfirm$2> continuation) {
        super(2, continuation);
        this.this$0 = productReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductReviewViewModel$onClickConfirm$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductReviewViewModel$onClickConfirm$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d8, code lost:
    
        if (r4.send(new com.moneyfarm.sections.certificates.buy.review.models.ProductReviewSideEffect.Error((com.moneyfarm.domain.entities.error.MfErrorEntity) ((arrow.core.Either.Left) r2).getValue()), r28) == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00da, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x006e, code lost:
    
        if (r2 == r1) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProductReviewState state;
        TradingOrderRequestEntity tradingOrderRequestEntity;
        TradingRepository tradingRepository;
        Object createTradingOrder;
        MutableStateFlow mutableStateFlow;
        Object value;
        DetailedInstrumentEntity detailedInstrumentEntity;
        GsRoute.ProductOrderExecution productOrderExecution;
        NavigationFlow navigationFlow;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            state = this.this$0.getState();
            tradingOrderRequestEntity = new TradingOrderRequestEntity(state.getPortfolioId(), state.getInstrumentId(), TradingSideEntity.Buy, TradingTypeEntity.Market, null, new TradingAmountEntity(TradingAmountTypeEntity.Quantity, state.getTradingRequestQuantity()), null, TradingTimeInForce.GoodTillCancel);
            tradingRepository = this.this$0.tradingRepository;
            this.L$0 = SpillingKt.nullOutSpilledVariable(tradingOrderRequestEntity);
            this.label = 1;
            createTradingOrder = tradingRepository.createTradingOrder(tradingOrderRequestEntity, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            TradingOrderRequestEntity tradingOrderRequestEntity2 = (TradingOrderRequestEntity) this.L$0;
            ResultKt.throwOnFailure(obj);
            tradingOrderRequestEntity = tradingOrderRequestEntity2;
            createTradingOrder = obj;
        }
        Either either = (Either) createTradingOrder;
        if (either instanceof Either.Left) {
            mutableStateFlow2 = this.this$0._productReviewStateFlow;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, ProductReviewState.copy$default((ProductReviewState) value2, null, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, false, 131071, null)));
            channel = this.this$0.sideEffectChannel;
            this.L$0 = SpillingKt.nullOutSpilledVariable(tradingOrderRequestEntity);
            this.L$1 = SpillingKt.nullOutSpilledVariable(either);
            this.label = 2;
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            TradingOrderEntity tradingOrderEntity = (TradingOrderEntity) ((Either.Right) either).getValue();
            mutableStateFlow = this.this$0._productReviewStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ProductReviewState.copy$default((ProductReviewState) value, null, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, false, 131071, null)));
            switch (WhenMappings.$EnumSwitchMapping$1[tradingOrderEntity.getOrderStatus().getStatus().ordinal()]) {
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
                    productOrderExecution = new GsRoute.ProductOrderExecution(detailedInstrumentEntity, id, GsRoute.ProductOrderExecution.Side.BUY);
                    break;
                case 11:
                    if (WhenMappings.$EnumSwitchMapping$0[((TradingOrderDetailEntity.MissingResource) CollectionsKt.first((List) tradingOrderEntity.getOrderStatus().getDetails().getMissingResources())).ordinal()] != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String id2 = tradingOrderEntity.getId();
                    detailedInstrumentEntity2 = this.this$0.instrumentDetail;
                    if (detailedInstrumentEntity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("instrumentDetail");
                        detailedInstrumentEntity2 = null;
                    }
                    productOrderExecution = new GsRoute.ProductExAnteReport(detailedInstrumentEntity2, id2);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            navigationFlow = this.this$0.navigationFlow;
            NavigationFlow.goToRoute$default(navigationFlow, productOrderExecution, null, 2, null);
        }
        return Unit.INSTANCE;
    }
}
