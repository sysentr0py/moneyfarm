package com.moneyfarm.sections.instrument.order;

import android.view.View;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.trading.TradingOrderUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.CancellationOperation;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.order.OrderViewModel;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.ui.models.NotificationUiModel;
import com.onfido.android.sdk.capture.ui.OnfidoActivity;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.KotlinNothingValueException;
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
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OrderViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.order.OrderViewModel$getOrderById$2", f = "OrderViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {OnfidoActivity.ONFIDO_RECREATE, 453, 516}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-OrderViewModel$getOrderById$2$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", g.h, "notificationModel", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-OrderViewModel$getOrderById$2$1", "$i$a$-let-OrderViewModel$getOrderById$2$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", g.h, "cancelButton", "notificationModel", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-OrderViewModel$getOrderById$2$1", "$i$a$-let-OrderViewModel$getOrderById$2$1$1"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4"})
/* loaded from: classes10.dex */
public final class OrderViewModel$getOrderById$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $orderId;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ OrderViewModel this$0;

    /* compiled from: OrderViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr2[InvestmentStrategyEntity.Advisory.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[InvestmentStrategyEntity.Discretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[InvestmentStrategyEntity.XO.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[CancellationOperation.values().length];
            try {
                iArr3[CancellationOperation.Cancel.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[CancellationOperation.PlaceOrderAgain.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[CancellationOperation.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderViewModel$getOrderById$2(OrderViewModel orderViewModel, String str, Continuation<? super OrderViewModel$getOrderById$2> continuation) {
        super(2, continuation);
        this.this$0 = orderViewModel;
        this.$orderId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderViewModel$getOrderById$2(this.this$0, this.$orderId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderViewModel$getOrderById$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0345 A[Catch: all -> 0x037c, TryCatch #12 {all -> 0x037c, blocks: (B:15:0x0341, B:17:0x0345, B:18:0x0362, B:19:0x0368, B:27:0x034e, B:29:0x0352, B:30:0x0376, B:31:0x037b, B:39:0x0326, B:40:0x032d, B:36:0x0330, B:135:0x00aa), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x034e A[Catch: all -> 0x037c, TryCatch #12 {all -> 0x037c, blocks: (B:15:0x0341, B:17:0x0345, B:18:0x0362, B:19:0x0368, B:27:0x034e, B:29:0x0352, B:30:0x0376, B:31:0x037b, B:39:0x0326, B:40:0x032d, B:36:0x0330, B:135:0x00aa), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ce  */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.moneyfarm.sections.instrument.order.OrderViewModel$OrderDetailState] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v22, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v4, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r6v5, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        Object obj2;
        OrderViewModel.OrderDetailState.Error error;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        OrderViewModel orderViewModel;
        DefaultRaise defaultRaise;
        TradingOrderUseCase tradingOrderUseCase;
        Object execute2;
        DefaultRaise defaultRaise2;
        int i;
        int i2;
        int i3;
        int i4;
        final OrderViewModel orderViewModel2;
        Raise raise;
        OrderViewModel.OrderDetailState.Error error2;
        NotificationUiModel notificationUiModel;
        UserDataSource userDataSource;
        Object portfolioDetail;
        OrderUIModel orderUIModel;
        int i5;
        Raise raise2;
        NotificationUiModel notificationUiModel2;
        int i6;
        DefaultRaise defaultRaise3;
        Raise raise3;
        OrderViewModel.OperationUiButton operationUiButton;
        DefaultRaise defaultRaise4;
        Raise raise4;
        Object buildOrderDetailsScreenEntries;
        NotificationUiModel notificationUiModel3;
        int i7;
        DefaultRaise defaultRaise5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = this.label;
        ?? r6 = 1;
        r6 = 1;
        int i9 = 0;
        try {
            try {
            } catch (Throwable th) {
                mutableStateFlow = this.this$0.mStateFlow;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, new OrderViewModel.OrderDetailState.Error(new MfErrorEntity.ApplicationError(th, null, 2, null))));
            }
        } catch (RaiseCancellationException e) {
            e = e;
        } catch (Throwable th2) {
            th = th2;
        }
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            orderViewModel = this.this$0;
            String str = this.$orderId;
            DefaultRaise defaultRaise6 = new DefaultRaise(false);
            try {
                defaultRaise = defaultRaise6;
                tradingOrderUseCase = orderViewModel.getTradingOrderUseCase;
                this.L$0 = orderViewModel;
                this.L$1 = defaultRaise6;
                this.L$2 = defaultRaise;
                this.L$3 = defaultRaise;
                this.L$4 = orderViewModel;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                execute2 = tradingOrderUseCase.execute2(str, (Continuation<? super Either<? extends MfErrorEntity, OrderUIModel>>) this);
                if (execute2 != coroutine_suspended) {
                    defaultRaise2 = defaultRaise6;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    orderViewModel2 = orderViewModel;
                    raise = defaultRaise;
                }
                return coroutine_suspended;
            } catch (RaiseCancellationException e2) {
                e = e2;
                r6 = defaultRaise6;
                r6.complete();
                obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r6));
                if (!(obj2 instanceof Either.Right)) {
                }
                mutableStateFlow2 = this.this$0.mStateFlow;
                do {
                    value2 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value2, error));
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                r6 = defaultRaise6;
                r6.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                NotificationUiModel notificationUiModel4 = (NotificationUiModel) this.L$4;
                operationUiButton = (OrderViewModel.OperationUiButton) this.L$3;
                OrderUIModel orderUIModel2 = (OrderUIModel) this.L$2;
                defaultRaise4 = (DefaultRaise) this.L$0;
                ResultKt.throwOnFailure(obj);
                notificationUiModel3 = notificationUiModel4;
                orderUIModel = orderUIModel2;
                buildOrderDetailsScreenEntries = obj;
                OrderViewModel.OperationUiButton operationUiButton2 = operationUiButton;
                defaultRaise5 = defaultRaise4;
                try {
                    error2 = new OrderViewModel.OrderDetailState.Success((List) buildOrderDetailsScreenEntries, orderUIModel.getAssetType(), orderUIModel.getSide(), operationUiButton2, notificationUiModel3);
                    r6 = defaultRaise5;
                    r6.complete();
                    obj2 = new Either.Right(error2);
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    r6 = defaultRaise5;
                    r6.complete();
                    obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r6));
                    if (!(obj2 instanceof Either.Right)) {
                    }
                    mutableStateFlow2 = this.this$0.mStateFlow;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, error));
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th = th4;
                    r6 = defaultRaise5;
                    r6.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                if (!(obj2 instanceof Either.Right)) {
                    error = (OrderViewModel.OrderDetailState) ((Either.Right) obj2).getValue();
                } else if (obj2 instanceof Either.Left) {
                    error = new OrderViewModel.OrderDetailState.Error((MfErrorEntity) ((Either.Left) obj2).getValue());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                mutableStateFlow2 = this.this$0.mStateFlow;
                do {
                    value2 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value2, error));
                return Unit.INSTANCE;
            }
            i5 = this.I$4;
            i2 = this.I$3;
            i6 = this.I$2;
            int i10 = this.I$1;
            int i11 = this.I$0;
            raise3 = (Raise) this.L$5;
            NotificationUiModel notificationUiModel5 = (NotificationUiModel) this.L$4;
            OrderUIModel orderUIModel3 = (OrderUIModel) this.L$3;
            Raise raise5 = (Raise) this.L$2;
            defaultRaise3 = (DefaultRaise) this.L$1;
            orderViewModel2 = (OrderViewModel) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                raise2 = raise5;
                orderUIModel = orderUIModel3;
                notificationUiModel2 = notificationUiModel5;
                i4 = i11;
                i3 = i10;
                portfolioDetail = obj;
                try {
                    i7 = WhenMappings.$EnumSwitchMapping$1[((PortfolioDefinition) raise3.bind((Either) portfolioDetail)).getInvestmentStrategy().ordinal()];
                    try {
                    } catch (RaiseCancellationException e4) {
                        e = e4;
                        r6 = obj;
                        r6.complete();
                        obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r6));
                        if (!(obj2 instanceof Either.Right)) {
                        }
                        mutableStateFlow2 = this.this$0.mStateFlow;
                        do {
                            value2 = mutableStateFlow2.getValue();
                        } while (!mutableStateFlow2.compareAndSet(value2, error));
                        return Unit.INSTANCE;
                    } catch (Throwable th5) {
                        th = th5;
                        r6 = obj;
                        r6.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } catch (RaiseCancellationException e5) {
                    e = e5;
                    obj = defaultRaise3;
                } catch (Throwable th6) {
                    th = th6;
                    obj = defaultRaise3;
                }
            } catch (RaiseCancellationException e6) {
                e = e6;
                r6 = defaultRaise3;
                r6.complete();
                obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r6));
                if (!(obj2 instanceof Either.Right)) {
                }
                mutableStateFlow2 = this.this$0.mStateFlow;
                do {
                    value2 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value2, error));
                return Unit.INSTANCE;
            } catch (Throwable th7) {
                th = th7;
                r6 = defaultRaise3;
                r6.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            if (i7 != 1 || i7 == 2) {
                raise2.raise(MfErrorEntity.IncompatiblePortfolio.INSTANCE);
                throw new KotlinNothingValueException();
            }
            if (i7 == 3) {
                switch (WhenMappings.$EnumSwitchMapping$0[orderUIModel.getAssetType().ordinal()]) {
                    case 1:
                        DefaultRaise defaultRaise7 = defaultRaise3;
                        int i12 = i3;
                        if (Duration.m24295getInWholeDaysimpl(Duration.m24315minusLRDsOJo(DurationKt.toDuration(System.currentTimeMillis(), DurationUnit.MILLISECONDS), DurationKt.toDuration(orderUIModel.getCreationDate().getTime(), DurationUnit.MILLISECONDS))) <= 14) {
                            Raise raise6 = raise2;
                            i9 = i5;
                            operationUiButton = new OrderViewModel.OperationUiButton.CancelButtonUiModel(true);
                            raise4 = raise6;
                            defaultRaise4 = defaultRaise7;
                            i = i6;
                            i3 = i12;
                            break;
                        } else {
                            defaultRaise4 = defaultRaise7;
                            raise4 = raise2;
                            i = i6;
                            i3 = i12;
                            notificationUiModel2 = new NotificationUiModel(NotificationType.Success.INSTANCE, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13971getInstrumentOrderAlertSubscriptionConfirmedTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13970getInstrumentOrderAlertSubscriptionConfirmedTextJxLJQgU(), new MfSParam[0]), null, null, null, null, MenuKt.InTransitionDuration, null);
                            i9 = i5;
                            operationUiButton = null;
                            break;
                        }
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        raise2.raise(MfErrorEntity.IncompatiblePortfolio.INSTANCE);
                        throw new KotlinNothingValueException();
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            } else {
                if (i7 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                switch (WhenMappings.$EnumSwitchMapping$0[orderUIModel.getAssetType().ordinal()]) {
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        boolean isEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.BlockTrading());
                        if (isEnabled) {
                            notificationUiModel2 = new NotificationUiModel(NotificationType.Warning.INSTANCE, null, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13968getInstrumentOrderAlertMarketCloseTextJxLJQgU(), new MfSParam[0]), null, null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.OrderViewModel$getOrderById$2$$ExternalSyntheticLambda0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    OrderViewModel$getOrderById$2.invokeSuspend$lambda$2$lambda$1$lambda$0(OrderViewModel.this, view);
                                }
                            }, 58, null);
                        }
                        defaultRaise4 = defaultRaise3;
                        raise4 = raise2;
                        i = i6;
                        i9 = i5;
                        operationUiButton = new OrderViewModel.OperationUiButton.CancelButtonUiModel(true ^ isEnabled);
                        break;
                    case 2:
                    case 7:
                        raise2.raise(MfErrorEntity.IncompatiblePortfolio.INSTANCE);
                        throw new KotlinNothingValueException();
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            this.L$0 = defaultRaise4;
            this.L$1 = SpillingKt.nullOutSpilledVariable(raise4);
            this.L$2 = orderUIModel;
            this.L$3 = operationUiButton;
            this.L$4 = notificationUiModel2;
            this.L$5 = null;
            this.I$0 = i4;
            this.I$1 = i3;
            this.I$2 = i;
            this.I$3 = i2;
            this.I$4 = i9;
            this.label = 3;
            buildOrderDetailsScreenEntries = orderViewModel2.buildOrderDetailsScreenEntries(orderUIModel, this);
            if (buildOrderDetailsScreenEntries != coroutine_suspended) {
                notificationUiModel3 = notificationUiModel2;
                OrderViewModel.OperationUiButton operationUiButton22 = operationUiButton;
                defaultRaise5 = defaultRaise4;
                error2 = new OrderViewModel.OrderDetailState.Success((List) buildOrderDetailsScreenEntries, orderUIModel.getAssetType(), orderUIModel.getSide(), operationUiButton22, notificationUiModel3);
                r6 = defaultRaise5;
                r6.complete();
                obj2 = new Either.Right(error2);
                if (!(obj2 instanceof Either.Right)) {
                }
                mutableStateFlow2 = this.this$0.mStateFlow;
                do {
                    value2 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value2, error));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        int i13 = this.I$3;
        int i14 = this.I$2;
        int i15 = this.I$1;
        int i16 = this.I$0;
        orderViewModel = (OrderViewModel) this.L$4;
        defaultRaise = (Raise) this.L$3;
        Raise raise7 = (Raise) this.L$2;
        defaultRaise2 = (DefaultRaise) this.L$1;
        OrderViewModel orderViewModel3 = (OrderViewModel) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            raise = raise7;
            i3 = i15;
            i = i14;
            orderViewModel2 = orderViewModel3;
            i4 = i16;
            i2 = i13;
            execute2 = obj;
        } catch (RaiseCancellationException e7) {
            e = e7;
            r6 = defaultRaise2;
            r6.complete();
            obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r6));
            if (!(obj2 instanceof Either.Right)) {
            }
            mutableStateFlow2 = this.this$0.mStateFlow;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, error));
            return Unit.INSTANCE;
        } catch (Throwable th8) {
            th = th8;
            r6 = defaultRaise2;
            r6.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        orderViewModel.setOrder((OrderUIModel) defaultRaise.bind((Either) execute2));
        OrderUIModel order = orderViewModel2.getOrder();
        if (order != null) {
            if (order.getCancellationRequest().getStatus() != null) {
                notificationUiModel = orderViewModel2.toNotification(order.getCancellationRequest());
            } else if (order.getRejectionSubtitle() != null) {
                notificationUiModel = new NotificationUiModel(NotificationType.Info.INSTANCE, null, order.getRejectionSubtitle(), null, null, null, null, 122, null);
            } else {
                notificationUiModel = null;
            }
            int i17 = WhenMappings.$EnumSwitchMapping$2[order.getCancellationRequest().getOperation().ordinal()];
            if (i17 == 1) {
                userDataSource = orderViewModel2.userDataSource;
                String portfolioId = order.getPortfolioId();
                this.L$0 = orderViewModel2;
                this.L$1 = defaultRaise2;
                this.L$2 = raise;
                this.L$3 = order;
                this.L$4 = notificationUiModel;
                this.L$5 = raise;
                this.I$0 = i4;
                this.I$1 = i3;
                this.I$2 = i;
                this.I$3 = i2;
                this.I$4 = 0;
                this.label = 2;
                portfolioDetail = userDataSource.getPortfolioDetail(portfolioId, this);
                if (portfolioDetail != coroutine_suspended) {
                    orderUIModel = order;
                    i5 = 0;
                    raise2 = raise;
                    notificationUiModel2 = notificationUiModel;
                    i6 = i;
                    defaultRaise3 = defaultRaise2;
                    raise3 = raise2;
                    i7 = WhenMappings.$EnumSwitchMapping$1[((PortfolioDefinition) raise3.bind((Either) portfolioDetail)).getInvestmentStrategy().ordinal()];
                    if (i7 != 1) {
                    }
                    raise2.raise(MfErrorEntity.IncompatiblePortfolio.INSTANCE);
                    throw new KotlinNothingValueException();
                }
                return coroutine_suspended;
            }
            if (i17 == 2) {
                orderUIModel = order;
                operationUiButton = OrderViewModel.OperationUiButton.PlaceOrderAgain.INSTANCE;
                defaultRaise4 = defaultRaise2;
                raise4 = raise;
            } else {
                if (i17 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                orderUIModel = order;
                defaultRaise4 = defaultRaise2;
                raise4 = raise;
                operationUiButton = null;
            }
            notificationUiModel2 = notificationUiModel;
            this.L$0 = defaultRaise4;
            this.L$1 = SpillingKt.nullOutSpilledVariable(raise4);
            this.L$2 = orderUIModel;
            this.L$3 = operationUiButton;
            this.L$4 = notificationUiModel2;
            this.L$5 = null;
            this.I$0 = i4;
            this.I$1 = i3;
            this.I$2 = i;
            this.I$3 = i2;
            this.I$4 = i9;
            this.label = 3;
            buildOrderDetailsScreenEntries = orderViewModel2.buildOrderDetailsScreenEntries(orderUIModel, this);
            if (buildOrderDetailsScreenEntries != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        error2 = new OrderViewModel.OrderDetailState.Error(MfErrorEntity.EmptyError.INSTANCE);
        r6 = defaultRaise2;
        r6.complete();
        obj2 = new Either.Right(error2);
        if (!(obj2 instanceof Either.Right)) {
        }
        mutableStateFlow2 = this.this$0.mStateFlow;
        do {
            value2 = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value2, error));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$lambda$1$lambda$0(OrderViewModel orderViewModel, View view) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(orderViewModel), null, null, new OrderViewModel$getOrderById$2$1$1$1$1(orderViewModel, null), 3, null);
    }
}
