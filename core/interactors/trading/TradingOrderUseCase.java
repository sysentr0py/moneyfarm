package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.CancellationOperation;
import com.moneyfarm.domain.entities.trading.TradingCancellation;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.order.model.OrderMapperKt;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderUseCase.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u00112\u0006\u0010\u0013\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/TradingOrderUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/domain/repository/TradingRepository;)V", "defaultTradingCancellation", "Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "getDefaultTradingCancellation", "()Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "defaultTradingCancellation$delegate", "Lkotlin/Lazy;", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingOrderUseCase implements UseCase<String, OrderUIModel> {
    public static final int $stable = 8;

    /* renamed from: defaultTradingCancellation$delegate, reason: from kotlin metadata */
    private final Lazy defaultTradingCancellation;
    private final InstrumentRepository instrumentRepository;
    private final TradingRepository tradingRepository;

    /* compiled from: TradingOrderUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    public TradingOrderUseCase(InstrumentRepository instrumentRepository, TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.instrumentRepository = instrumentRepository;
        this.tradingRepository = tradingRepository;
        this.defaultTradingCancellation = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.core.interactors.trading.TradingOrderUseCase$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TradingCancellation defaultTradingCancellation_delegate$lambda$0;
                defaultTradingCancellation_delegate$lambda$0 = TradingOrderUseCase.defaultTradingCancellation_delegate$lambda$0();
                return defaultTradingCancellation_delegate$lambda$0;
            }
        });
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends OrderUIModel>> continuation) {
        return execute2(str, (Continuation<? super Either<? extends MfErrorEntity, OrderUIModel>>) continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TradingCancellation defaultTradingCancellation_delegate$lambda$0() {
        return new TradingCancellation(null, null, CancellationOperation.None);
    }

    private final TradingCancellation getDefaultTradingCancellation() {
        return (TradingCancellation) this.defaultTradingCancellation.getValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x013c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00a9: MOVE (r4 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:67:0x00a9 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00ad: MOVE (r4 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:65:0x00ad */
    /* JADX WARN: Removed duplicated region for block: B:16:0x017e A[Catch: all -> 0x0052, RaiseCancellationException -> 0x0055, TryCatch #5 {RaiseCancellationException -> 0x0055, all -> 0x0052, blocks: (B:13:0x004d, B:14:0x0178, B:16:0x017e, B:18:0x019d, B:21:0x018c, B:23:0x0190, B:24:0x01ac, B:25:0x01b1, B:32:0x0128, B:33:0x013c, B:34:0x013f, B:35:0x01b2, B:36:0x01b5, B:37:0x0143, B:38:0x0148), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x018c A[Catch: all -> 0x0052, RaiseCancellationException -> 0x0055, TryCatch #5 {RaiseCancellationException -> 0x0055, all -> 0x0052, blocks: (B:13:0x004d, B:14:0x0178, B:16:0x017e, B:18:0x019d, B:21:0x018c, B:23:0x0190, B:24:0x01ac, B:25:0x01b1, B:32:0x0128, B:33:0x013c, B:34:0x013f, B:35:0x01b2, B:36:0x01b5, B:37:0x0143, B:38:0x0148), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013f A[Catch: all -> 0x0052, RaiseCancellationException -> 0x0055, TryCatch #5 {RaiseCancellationException -> 0x0055, all -> 0x0052, blocks: (B:13:0x004d, B:14:0x0178, B:16:0x017e, B:18:0x019d, B:21:0x018c, B:23:0x0190, B:24:0x01ac, B:25:0x01b1, B:32:0x0128, B:33:0x013c, B:34:0x013f, B:35:0x01b2, B:36:0x01b5, B:37:0x0143, B:38:0x0148), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0143 A[Catch: all -> 0x0052, RaiseCancellationException -> 0x0055, TryCatch #5 {RaiseCancellationException -> 0x0055, all -> 0x0052, blocks: (B:13:0x004d, B:14:0x0178, B:16:0x017e, B:18:0x019d, B:21:0x018c, B:23:0x0190, B:24:0x01ac, B:25:0x01b1, B:32:0x0128, B:33:0x013c, B:34:0x013f, B:35:0x01b2, B:36:0x01b5, B:37:0x0143, B:38:0x0148), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0148 A[Catch: all -> 0x0052, RaiseCancellationException -> 0x0055, TryCatch #5 {RaiseCancellationException -> 0x0055, all -> 0x0052, blocks: (B:13:0x004d, B:14:0x0178, B:16:0x017e, B:18:0x019d, B:21:0x018c, B:23:0x0190, B:24:0x01ac, B:25:0x01b1, B:32:0x0128, B:33:0x013c, B:34:0x013f, B:35:0x01b2, B:36:0x01b5, B:37:0x0143, B:38:0x0148), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r11v5, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r4v4, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(String str, Continuation<? super Either<? extends MfErrorEntity, OrderUIModel>> continuation) {
        TradingOrderUseCase$execute$1 tradingOrderUseCase$execute$1;
        Object coroutine_suspended;
        int i;
        ?? r4;
        ?? r12;
        ?? r122;
        ?? r42;
        String str2;
        int i2;
        int i3;
        DefaultRaise defaultRaise;
        Raise raise;
        DefaultRaise defaultRaise2;
        int i4;
        int i5;
        Raise raise2;
        Object instrumentDetails$default;
        TradingOrderEntity tradingOrderEntity;
        Raise raise3;
        int i6;
        int i7;
        DefaultRaise defaultRaise3;
        DetailedInstrumentEntity detailedInstrumentEntity;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        TradingCancellation defaultTradingCancellation;
        Either either;
        TradingCancellation defaultTradingCancellation2;
        try {
            try {
                if (continuation instanceof TradingOrderUseCase$execute$1) {
                    tradingOrderUseCase$execute$1 = (TradingOrderUseCase$execute$1) continuation;
                    if ((tradingOrderUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                        tradingOrderUseCase$execute$1.label -= Integer.MIN_VALUE;
                        TradingOrderUseCase$execute$1 tradingOrderUseCase$execute$12 = tradingOrderUseCase$execute$1;
                        Object obj = tradingOrderUseCase$execute$12.result;
                        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        i = tradingOrderUseCase$execute$12.label;
                        r4 = 1;
                        r42 = 1;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj);
                            DefaultRaise defaultRaise4 = new DefaultRaise(false);
                            try {
                                DefaultRaise defaultRaise5 = defaultRaise4;
                                TradingRepository tradingRepository = this.tradingRepository;
                                tradingOrderUseCase$execute$12.L$0 = str;
                                tradingOrderUseCase$execute$12.L$1 = defaultRaise4;
                                tradingOrderUseCase$execute$12.L$2 = defaultRaise5;
                                tradingOrderUseCase$execute$12.L$3 = defaultRaise5;
                                tradingOrderUseCase$execute$12.I$0 = 0;
                                tradingOrderUseCase$execute$12.I$1 = 0;
                                tradingOrderUseCase$execute$12.I$2 = 0;
                                tradingOrderUseCase$execute$12.I$3 = 0;
                                tradingOrderUseCase$execute$12.label = 1;
                                Object tradingOrderById$default = TradingRepository.getTradingOrderById$default(tradingRepository, str, null, tradingOrderUseCase$execute$12, 2, null);
                                if (tradingOrderById$default != coroutine_suspended) {
                                    str2 = str;
                                    i2 = 0;
                                    i3 = 0;
                                    defaultRaise = defaultRaise5;
                                    raise = defaultRaise;
                                    obj = tradingOrderById$default;
                                    defaultRaise2 = defaultRaise4;
                                    i4 = 0;
                                    i5 = 0;
                                }
                                return coroutine_suspended;
                            } catch (RaiseCancellationException e) {
                                e = e;
                                r42 = defaultRaise4;
                                r42.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, r42));
                            } catch (Throwable th) {
                                th = th;
                                r4 = defaultRaise4;
                                r4.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                        }
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i8 = tradingOrderUseCase$execute$12.I$3;
                                int i9 = tradingOrderUseCase$execute$12.I$2;
                                int i10 = tradingOrderUseCase$execute$12.I$1;
                                int i11 = tradingOrderUseCase$execute$12.I$0;
                                detailedInstrumentEntity2 = (DetailedInstrumentEntity) tradingOrderUseCase$execute$12.L$4;
                                tradingOrderEntity = (TradingOrderEntity) tradingOrderUseCase$execute$12.L$3;
                                defaultRaise3 = (DefaultRaise) tradingOrderUseCase$execute$12.L$1;
                                ResultKt.throwOnFailure(obj);
                                either = (Either) obj;
                                if (!(either instanceof Either.Right)) {
                                    defaultTradingCancellation2 = (TradingCancellation) ((Either.Right) either).getValue();
                                } else if (either instanceof Either.Left) {
                                    defaultTradingCancellation2 = getDefaultTradingCancellation();
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                                DetailedInstrumentEntity detailedInstrumentEntity3 = detailedInstrumentEntity2;
                                defaultTradingCancellation = defaultTradingCancellation2;
                                detailedInstrumentEntity = detailedInstrumentEntity3;
                                OrderUIModel orderUIModel = OrderMapperKt.toOrderUIModel(tradingOrderEntity, detailedInstrumentEntity, defaultTradingCancellation);
                                defaultRaise3.complete();
                                return new Either.Right(orderUIModel);
                            }
                            int i12 = tradingOrderUseCase$execute$12.I$3;
                            int i13 = tradingOrderUseCase$execute$12.I$2;
                            i6 = tradingOrderUseCase$execute$12.I$1;
                            i7 = tradingOrderUseCase$execute$12.I$0;
                            TradingOrderEntity tradingOrderEntity2 = (TradingOrderEntity) tradingOrderUseCase$execute$12.L$4;
                            raise2 = (Raise) tradingOrderUseCase$execute$12.L$3;
                            Raise raise4 = (Raise) tradingOrderUseCase$execute$12.L$2;
                            defaultRaise2 = (DefaultRaise) tradingOrderUseCase$execute$12.L$1;
                            str2 = (String) tradingOrderUseCase$execute$12.L$0;
                            ResultKt.throwOnFailure(obj);
                            i5 = i12;
                            tradingOrderEntity = tradingOrderEntity2;
                            raise3 = raise4;
                            i2 = i13;
                            defaultRaise3 = defaultRaise2;
                            detailedInstrumentEntity = (DetailedInstrumentEntity) raise2.bind((Either) obj);
                            switch (WhenMappings.$EnumSwitchMapping$0[detailedInstrumentEntity.getAssetType().ordinal()]) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    TradingRepository tradingRepository2 = this.tradingRepository;
                                    TradingStatus status = tradingOrderEntity.getOrderStatus().getStatus();
                                    tradingOrderUseCase$execute$12.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                    tradingOrderUseCase$execute$12.L$1 = defaultRaise3;
                                    tradingOrderUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(raise3);
                                    tradingOrderUseCase$execute$12.L$3 = tradingOrderEntity;
                                    tradingOrderUseCase$execute$12.L$4 = detailedInstrumentEntity;
                                    tradingOrderUseCase$execute$12.I$0 = i7;
                                    tradingOrderUseCase$execute$12.I$1 = i6;
                                    tradingOrderUseCase$execute$12.I$2 = i2;
                                    tradingOrderUseCase$execute$12.I$3 = i5;
                                    tradingOrderUseCase$execute$12.label = 3;
                                    Object tradingCancellationRequest = tradingRepository2.getTradingCancellationRequest(str2, status, null, tradingOrderUseCase$execute$12);
                                    if (tradingCancellationRequest != coroutine_suspended) {
                                        detailedInstrumentEntity2 = detailedInstrumentEntity;
                                        obj = tradingCancellationRequest;
                                        either = (Either) obj;
                                        if (!(either instanceof Either.Right)) {
                                        }
                                        DetailedInstrumentEntity detailedInstrumentEntity32 = detailedInstrumentEntity2;
                                        defaultTradingCancellation = defaultTradingCancellation2;
                                        detailedInstrumentEntity = detailedInstrumentEntity32;
                                        OrderUIModel orderUIModel2 = OrderMapperKt.toOrderUIModel(tradingOrderEntity, detailedInstrumentEntity, defaultTradingCancellation);
                                        defaultRaise3.complete();
                                        return new Either.Right(orderUIModel2);
                                    }
                                    return coroutine_suspended;
                                case 7:
                                    defaultTradingCancellation = getDefaultTradingCancellation();
                                    OrderUIModel orderUIModel22 = OrderMapperKt.toOrderUIModel(tradingOrderEntity, detailedInstrumentEntity, defaultTradingCancellation);
                                    defaultRaise3.complete();
                                    return new Either.Right(orderUIModel22);
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                        }
                        int i14 = tradingOrderUseCase$execute$12.I$3;
                        int i15 = tradingOrderUseCase$execute$12.I$2;
                        int i16 = tradingOrderUseCase$execute$12.I$1;
                        int i17 = tradingOrderUseCase$execute$12.I$0;
                        raise = (Raise) tradingOrderUseCase$execute$12.L$3;
                        ?? r11 = (Raise) tradingOrderUseCase$execute$12.L$2;
                        defaultRaise2 = (DefaultRaise) tradingOrderUseCase$execute$12.L$1;
                        str2 = (String) tradingOrderUseCase$execute$12.L$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i15;
                        i3 = i16;
                        defaultRaise = r11;
                        i5 = i14;
                        i4 = i17;
                        TradingOrderEntity tradingOrderEntity3 = (TradingOrderEntity) raise.bind((Either) obj);
                        InstrumentRepository instrumentRepository = this.instrumentRepository;
                        String instrumentId = tradingOrderEntity3.getInstrumentId();
                        tradingOrderUseCase$execute$12.L$0 = str2;
                        tradingOrderUseCase$execute$12.L$1 = defaultRaise2;
                        tradingOrderUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                        tradingOrderUseCase$execute$12.L$3 = defaultRaise;
                        tradingOrderUseCase$execute$12.L$4 = tradingOrderEntity3;
                        tradingOrderUseCase$execute$12.I$0 = i4;
                        tradingOrderUseCase$execute$12.I$1 = i3;
                        tradingOrderUseCase$execute$12.I$2 = i2;
                        tradingOrderUseCase$execute$12.I$3 = i5;
                        tradingOrderUseCase$execute$12.label = 2;
                        int i18 = i4;
                        raise2 = defaultRaise;
                        instrumentDetails$default = InstrumentRepository.getInstrumentDetails$default(instrumentRepository, instrumentId, null, tradingOrderUseCase$execute$12, 2, null);
                        if (instrumentDetails$default != coroutine_suspended) {
                            tradingOrderEntity = tradingOrderEntity3;
                            obj = instrumentDetails$default;
                            raise3 = raise2;
                            i6 = i3;
                            i7 = i18;
                            defaultRaise3 = defaultRaise2;
                            detailedInstrumentEntity = (DetailedInstrumentEntity) raise2.bind((Either) obj);
                            switch (WhenMappings.$EnumSwitchMapping$0[detailedInstrumentEntity.getAssetType().ordinal()]) {
                            }
                        }
                        return coroutine_suspended;
                    }
                }
                if (i != 0) {
                }
                TradingOrderEntity tradingOrderEntity32 = (TradingOrderEntity) raise.bind((Either) obj);
                InstrumentRepository instrumentRepository2 = this.instrumentRepository;
                String instrumentId2 = tradingOrderEntity32.getInstrumentId();
                tradingOrderUseCase$execute$12.L$0 = str2;
                tradingOrderUseCase$execute$12.L$1 = defaultRaise2;
                tradingOrderUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                tradingOrderUseCase$execute$12.L$3 = defaultRaise;
                tradingOrderUseCase$execute$12.L$4 = tradingOrderEntity32;
                tradingOrderUseCase$execute$12.I$0 = i4;
                tradingOrderUseCase$execute$12.I$1 = i3;
                tradingOrderUseCase$execute$12.I$2 = i2;
                tradingOrderUseCase$execute$12.I$3 = i5;
                tradingOrderUseCase$execute$12.label = 2;
                int i182 = i4;
                raise2 = defaultRaise;
                instrumentDetails$default = InstrumentRepository.getInstrumentDetails$default(instrumentRepository2, instrumentId2, null, tradingOrderUseCase$execute$12, 2, null);
                if (instrumentDetails$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            } catch (RaiseCancellationException e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (RaiseCancellationException e3) {
            e = e3;
            r42 = r122;
        } catch (Throwable th3) {
            th = th3;
            r4 = r12;
        }
        tradingOrderUseCase$execute$1 = new TradingOrderUseCase$execute$1(this, continuation);
        TradingOrderUseCase$execute$1 tradingOrderUseCase$execute$122 = tradingOrderUseCase$execute$1;
        Object obj2 = tradingOrderUseCase$execute$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = tradingOrderUseCase$execute$122.label;
        r4 = 1;
        r42 = 1;
    }
}
