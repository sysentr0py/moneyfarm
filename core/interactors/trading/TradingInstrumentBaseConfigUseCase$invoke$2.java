package com.moneyfarm.core.interactors.trading;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolio.HoldingCurrencyStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.interactor.instrument.GetFxRateUseCase;
import com.moneyfarm.domain.interactor.instrument.GetFxRateUseCaseRequest;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TradingInstrumentBaseConfigUseCase.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.TradingInstrumentBaseConfigUseCase$invoke$2", f = "TradingInstrumentBaseConfigUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {41, 42, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, 62, 64, MenuKt.OutTransitionDuration}, m = "invokeSuspend", n = {"$this$coroutineScope", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioDeferred", "instrumentDeferred", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingInstrumentBaseConfigUseCase$invoke$2$1", "$this$coroutineScope", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioDeferred", "instrumentDeferred", "portfolio", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingInstrumentBaseConfigUseCase$invoke$2$1", "$this$coroutineScope", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioDeferred", "instrumentDeferred", "portfolio", "instrument", "instrumentCurrency", "portfolioCurrency", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingInstrumentBaseConfigUseCase$invoke$2$1", "$this$coroutineScope", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioDeferred", "instrumentDeferred", "portfolio", "instrument", "fxRate", "instrumentCurrency", "portfolioCurrency", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingInstrumentBaseConfigUseCase$invoke$2$1", "$this$coroutineScope", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioDeferred", "instrumentDeferred", "portfolio", "instrument", "fxRate", "holdings", "instrumentCurrency", "portfolioCurrency", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingInstrumentBaseConfigUseCase$invoke$2$1", "$this$coroutineScope", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioDeferred", "instrumentDeferred", "portfolio", "instrument", "fxRate", "holdings", "instrumentCurrency", "portfolioCurrency", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingInstrumentBaseConfigUseCase$invoke$2$1", "$this$coroutineScope", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "portfolioDeferred", "instrumentDeferred", "portfolio", "instrument", "fxRate", "holdings", "instrumentCurrency", "portfolioCurrency", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-TradingInstrumentBaseConfigUseCase$invoke$2$1"}, s = {"L$0", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class TradingInstrumentBaseConfigUseCase$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends TradingInstrumentBaseConfig>>, Object> {
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ boolean $recurringPlanEnabled;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    final /* synthetic */ TradingInstrumentBaseConfigUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingInstrumentBaseConfigUseCase$invoke$2(TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase, String str, boolean z, String str2, Continuation<? super TradingInstrumentBaseConfigUseCase$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = tradingInstrumentBaseConfigUseCase;
        this.$instrumentId = str;
        this.$recurringPlanEnabled = z;
        this.$portfolioId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TradingInstrumentBaseConfigUseCase$invoke$2 tradingInstrumentBaseConfigUseCase$invoke$2 = new TradingInstrumentBaseConfigUseCase$invoke$2(this.this$0, this.$instrumentId, this.$recurringPlanEnabled, this.$portfolioId, continuation);
        tradingInstrumentBaseConfigUseCase$invoke$2.L$0 = obj;
        return tradingInstrumentBaseConfigUseCase$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends TradingInstrumentBaseConfig>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, TradingInstrumentBaseConfig>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, TradingInstrumentBaseConfig>> continuation) {
        return ((TradingInstrumentBaseConfigUseCase$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01f8: MOVE (r8 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:144:0x01f8 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01fd: MOVE (r8 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:142:0x01fd */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x04fe A[Catch: all -> 0x0646, RaiseCancellationException -> 0x0649, TRY_LEAVE, TryCatch #12 {RaiseCancellationException -> 0x0649, all -> 0x0646, blocks: (B:35:0x04f4, B:37:0x04fe), top: B:34:0x04f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0342 A[Catch: all -> 0x0062, RaiseCancellationException -> 0x0065, TryCatch #14 {RaiseCancellationException -> 0x0065, all -> 0x0062, blocks: (B:8:0x0054, B:25:0x0589, B:26:0x05c6, B:54:0x0478, B:61:0x0405, B:62:0x041f, B:70:0x0324, B:72:0x0342, B:74:0x034a, B:78:0x0368, B:80:0x036e, B:81:0x0372, B:83:0x0382, B:85:0x038a, B:89:0x03a8, B:91:0x03ae, B:93:0x03b2, B:99:0x03a2, B:106:0x0362, B:120:0x02e4), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x036e A[Catch: all -> 0x0062, RaiseCancellationException -> 0x0065, TryCatch #14 {RaiseCancellationException -> 0x0065, all -> 0x0062, blocks: (B:8:0x0054, B:25:0x0589, B:26:0x05c6, B:54:0x0478, B:61:0x0405, B:62:0x041f, B:70:0x0324, B:72:0x0342, B:74:0x034a, B:78:0x0368, B:80:0x036e, B:81:0x0372, B:83:0x0382, B:85:0x038a, B:89:0x03a8, B:91:0x03ae, B:93:0x03b2, B:99:0x03a2, B:106:0x0362, B:120:0x02e4), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0382 A[Catch: all -> 0x0062, RaiseCancellationException -> 0x0065, TryCatch #14 {RaiseCancellationException -> 0x0065, all -> 0x0062, blocks: (B:8:0x0054, B:25:0x0589, B:26:0x05c6, B:54:0x0478, B:61:0x0405, B:62:0x041f, B:70:0x0324, B:72:0x0342, B:74:0x034a, B:78:0x0368, B:80:0x036e, B:81:0x0372, B:83:0x0382, B:85:0x038a, B:89:0x03a8, B:91:0x03ae, B:93:0x03b2, B:99:0x03a2, B:106:0x0362, B:120:0x02e4), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03ae A[Catch: all -> 0x0062, RaiseCancellationException -> 0x0065, TryCatch #14 {RaiseCancellationException -> 0x0065, all -> 0x0062, blocks: (B:8:0x0054, B:25:0x0589, B:26:0x05c6, B:54:0x0478, B:61:0x0405, B:62:0x041f, B:70:0x0324, B:72:0x0342, B:74:0x034a, B:78:0x0368, B:80:0x036e, B:81:0x0372, B:83:0x0382, B:85:0x038a, B:89:0x03a8, B:91:0x03ae, B:93:0x03b2, B:99:0x03a2, B:106:0x0362, B:120:0x02e4), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03b2 A[Catch: all -> 0x0062, RaiseCancellationException -> 0x0065, TryCatch #14 {RaiseCancellationException -> 0x0065, all -> 0x0062, blocks: (B:8:0x0054, B:25:0x0589, B:26:0x05c6, B:54:0x0478, B:61:0x0405, B:62:0x041f, B:70:0x0324, B:72:0x0342, B:74:0x034a, B:78:0x0368, B:80:0x036e, B:81:0x0372, B:83:0x0382, B:85:0x038a, B:89:0x03a8, B:91:0x03ae, B:93:0x03b2, B:99:0x03a2, B:106:0x0362, B:120:0x02e4), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0416  */
    /* JADX WARN: Type inference failed for: r9v12, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        DefaultRaise defaultRaise4;
        boolean z;
        Deferred async$default;
        Deferred async$default2;
        Object await;
        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase;
        String str;
        Deferred deferred;
        DefaultRaise defaultRaise5;
        Deferred deferred2;
        int i;
        int i2;
        int i3;
        DefaultRaise defaultRaise6;
        int i4;
        Object await2;
        int i5;
        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase2;
        Deferred deferred3;
        Raise raise;
        PortfolioDefinition portfolioDefinition;
        Deferred deferred4;
        boolean z2;
        int i6;
        int i7;
        int i8;
        DetailedInstrumentEntity detailedInstrumentEntity;
        CoroutineScope coroutineScope;
        Deferred deferred5;
        Deferred deferred6;
        int length;
        int i9;
        Currency currency;
        Currency currency2;
        int length2;
        int i10;
        Currency currency3;
        Currency currency4;
        Raise raise2;
        Double d;
        boolean z3;
        Currency currency5;
        GetFxRateUseCase getFxRateUseCase;
        Currency currency6;
        Object execute2;
        String str2;
        Deferred deferred7;
        int i11;
        int i12;
        int i13;
        int i14;
        HoldingsForInstrumentUseCase holdingsForInstrumentUseCase;
        Currency currency7;
        Object invoke;
        Double d2;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        Deferred deferred8;
        Deferred deferred9;
        StockDetailUIModelUseCase stockDetailUIModelUseCase;
        StockDetailUIModel invoke2;
        PortfolioDefinition.Holding holding;
        UIMarketStatusUseCase uIMarketStatusUseCase;
        Object invoke3;
        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase3;
        boolean z4;
        int i15;
        Double d3;
        PortfolioDefinition portfolioDefinition2;
        int i16;
        DetailedInstrumentEntity detailedInstrumentEntity3;
        int i17;
        String str3;
        DefaultRaise defaultRaise7;
        int i18;
        Raise raise3;
        StockDetailUIModel stockDetailUIModel;
        UIMarketStatus uIMarketStatus;
        DetailedInstrumentEntity detailedInstrumentEntity4;
        TradingRecurringOrderEntity tradingRecurringOrderEntity;
        int i19;
        int i20;
        int i21;
        int i22;
        DefaultRaise defaultRaise8;
        Double d4;
        Raise raise4;
        PortfolioDefinition portfolioDefinition3;
        TradingRepository tradingRepository;
        PortfolioDefinition portfolioDefinition4;
        Object recurringTradingOrders;
        int i23;
        int i24;
        int i25;
        StockDetailUIModel stockDetailUIModel2;
        Raise raise5;
        UIMarketStatus uIMarketStatus2;
        Deferred deferred10;
        Currency currency8;
        PortfolioDefinition.Holding holding2;
        DetailedInstrumentEntity detailedInstrumentEntity5;
        int i26;
        Deferred deferred11;
        CanTradeFxInstrumentUseCase canTradeFxInstrumentUseCase;
        Object execute22;
        TradingRecurringOrderEntity tradingRecurringOrderEntity2;
        PortfolioDefinition portfolioDefinition5;
        Double d5;
        StockDetailUIModel stockDetailUIModel3;
        DetailedInstrumentEntity detailedInstrumentEntity6;
        DefaultRaise defaultRaise9;
        UIMarketStatus uIMarketStatus3;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase4 = this.this$0;
                        String str4 = this.$instrumentId;
                        z = this.$recurringPlanEnabled;
                        String str5 = this.$portfolioId;
                        DefaultRaise defaultRaise10 = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise11 = defaultRaise10;
                            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new TradingInstrumentBaseConfigUseCase$invoke$2$1$portfolioDeferred$1(defaultRaise11, tradingInstrumentBaseConfigUseCase4, str5, null), 3, null);
                            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new TradingInstrumentBaseConfigUseCase$invoke$2$1$instrumentDeferred$1(defaultRaise11, tradingInstrumentBaseConfigUseCase4, str4, null), 3, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
                            this.L$1 = tradingInstrumentBaseConfigUseCase4;
                            this.L$2 = str4;
                            this.L$3 = defaultRaise10;
                            this.L$4 = defaultRaise11;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(async$default);
                            this.L$6 = async$default2;
                            this.Z$0 = z;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.label = 1;
                            await = async$default.await(this);
                            if (await != coroutine_suspended) {
                                tradingInstrumentBaseConfigUseCase = tradingInstrumentBaseConfigUseCase4;
                                str = str4;
                                deferred = async$default;
                                defaultRaise5 = defaultRaise11;
                                deferred2 = async$default2;
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                                defaultRaise6 = defaultRaise10;
                                i4 = 0;
                                PortfolioDefinition portfolioDefinition6 = (PortfolioDefinition) await;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
                                this.L$1 = tradingInstrumentBaseConfigUseCase;
                                this.L$2 = str;
                                this.L$3 = defaultRaise6;
                                this.L$4 = defaultRaise5;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred2);
                                this.L$7 = portfolioDefinition6;
                                this.Z$0 = z;
                                this.I$0 = i4;
                                this.I$1 = i3;
                                this.I$2 = i2;
                                this.I$3 = i;
                                this.label = 2;
                                await2 = deferred2.await(this);
                                if (await2 == coroutine_suspended) {
                                    int i27 = i2;
                                    i5 = i;
                                    tradingInstrumentBaseConfigUseCase2 = tradingInstrumentBaseConfigUseCase;
                                    deferred3 = deferred;
                                    raise = defaultRaise5;
                                    portfolioDefinition = portfolioDefinition6;
                                    deferred4 = deferred2;
                                    z2 = z;
                                    i6 = i4;
                                    i7 = i3;
                                    i8 = i27;
                                    detailedInstrumentEntity = (DetailedInstrumentEntity) await2;
                                    coroutineScope = coroutineScope2;
                                    deferred5 = deferred4;
                                    String currencyCode = I18n.INSTANCE.getCurrencyCode(I18n.INSTANCE.getPlatformData());
                                    Currency[] values = Currency.values();
                                    deferred6 = deferred3;
                                    length = values.length;
                                    i9 = 0;
                                    while (true) {
                                        if (i9 >= length) {
                                            Currency currency9 = values[i9];
                                            Currency currency10 = currency9;
                                            if (currencyCode != null) {
                                                i13 = i9;
                                                String key = currency10.getKey();
                                                i14 = length;
                                                if (StringsKt.equals(currencyCode, key, true)) {
                                                    currency = currency9;
                                                }
                                            } else {
                                                i13 = i9;
                                                i14 = length;
                                            }
                                            i9 = i13 + 1;
                                            length = i14;
                                        } else {
                                            currency = null;
                                        }
                                    }
                                    Currency currency11 = currency;
                                    currency2 = currency11 != null ? Currency.Undefined : currency11;
                                    String currency12 = detailedInstrumentEntity.getCurrency();
                                    Currency[] values2 = Currency.values();
                                    length2 = values2.length;
                                    i10 = 0;
                                    while (true) {
                                        if (i10 >= length2) {
                                            Currency currency13 = values2[i10];
                                            Currency currency14 = currency13;
                                            if (currency12 != null) {
                                                i11 = length2;
                                                String key2 = currency14.getKey();
                                                i12 = i10;
                                                if (StringsKt.equals(currency12, key2, true)) {
                                                    currency3 = currency13;
                                                }
                                            } else {
                                                i11 = length2;
                                                i12 = i10;
                                            }
                                            i10 = i12 + 1;
                                            length2 = i11;
                                        } else {
                                            currency3 = null;
                                        }
                                    }
                                    currency4 = currency3;
                                    if (currency4 == null) {
                                        currency4 = Currency.Undefined;
                                    }
                                    if (currency2 == currency4) {
                                        getFxRateUseCase = tradingInstrumentBaseConfigUseCase2.getFxRateUseCase;
                                        GetFxRateUseCaseRequest getFxRateUseCaseRequest = new GetFxRateUseCaseRequest(currency4, currency2);
                                        currency6 = currency2;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = tradingInstrumentBaseConfigUseCase2;
                                        this.L$2 = str;
                                        this.L$3 = defaultRaise6;
                                        this.L$4 = raise;
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred6);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred5);
                                        this.L$7 = portfolioDefinition;
                                        this.L$8 = detailedInstrumentEntity;
                                        this.L$9 = SpillingKt.nullOutSpilledVariable(currency4);
                                        this.L$10 = SpillingKt.nullOutSpilledVariable(currency6);
                                        this.L$11 = raise;
                                        this.Z$0 = z2;
                                        this.I$0 = i6;
                                        this.I$1 = i7;
                                        this.I$2 = i8;
                                        this.I$3 = i5;
                                        this.label = 3;
                                        execute2 = getFxRateUseCase.execute2(getFxRateUseCaseRequest, (Continuation<? super Either<? extends MfErrorEntity, Double>>) this);
                                        coroutine_suspended = coroutine_suspended;
                                        if (execute2 != coroutine_suspended) {
                                            raise2 = raise;
                                            str2 = str;
                                            deferred7 = deferred5;
                                            d = (Double) raise.bind((Either) execute2);
                                            deferred5 = deferred7;
                                            str = str2;
                                            currency5 = currency6;
                                            z3 = z2;
                                            holdingsForInstrumentUseCase = tradingInstrumentBaseConfigUseCase2.holdingsForInstrumentUseCase;
                                            currency7 = currency4;
                                            String id = portfolioDefinition.getId();
                                            Object obj2 = coroutine_suspended;
                                            HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity = HoldingCurrencyStrategyEntity.InstrumentBased;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = tradingInstrumentBaseConfigUseCase2;
                                            this.L$2 = str;
                                            this.L$3 = defaultRaise6;
                                            this.L$4 = raise2;
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred6);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred5);
                                            this.L$7 = portfolioDefinition;
                                            this.L$8 = detailedInstrumentEntity;
                                            this.L$9 = d;
                                            this.L$10 = SpillingKt.nullOutSpilledVariable(currency7);
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(currency5);
                                            this.Z$0 = z3;
                                            this.I$0 = i6;
                                            this.I$1 = i7;
                                            this.I$2 = i8;
                                            this.I$3 = i5;
                                            this.label = 4;
                                            invoke = holdingsForInstrumentUseCase.invoke(str, id, holdingCurrencyStrategyEntity, this);
                                            coroutine_suspended = obj2;
                                            if (invoke != coroutine_suspended) {
                                                d2 = d;
                                                detailedInstrumentEntity2 = detailedInstrumentEntity;
                                                deferred8 = deferred6;
                                                PortfolioDefinition.Holding holding3 = (PortfolioDefinition.Holding) invoke;
                                                deferred9 = deferred8;
                                                stockDetailUIModelUseCase = tradingInstrumentBaseConfigUseCase2.stockDetailUIModelUseCase;
                                                invoke2 = stockDetailUIModelUseCase.invoke(portfolioDefinition, detailedInstrumentEntity2, holding3);
                                                holding = holding3;
                                                uIMarketStatusUseCase = tradingInstrumentBaseConfigUseCase2.uiMarketStatusUseCase;
                                                Object obj3 = coroutine_suspended;
                                                DetailedInstrumentEntity.ExchangeSource exchange = detailedInstrumentEntity2.getExchange();
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = tradingInstrumentBaseConfigUseCase2;
                                                this.L$2 = str;
                                                this.L$3 = defaultRaise6;
                                                this.L$4 = raise2;
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred9);
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred5);
                                                this.L$7 = portfolioDefinition;
                                                this.L$8 = detailedInstrumentEntity2;
                                                this.L$9 = d2;
                                                this.L$10 = SpillingKt.nullOutSpilledVariable(holding);
                                                this.L$11 = invoke2;
                                                this.L$12 = SpillingKt.nullOutSpilledVariable(currency7);
                                                this.L$13 = SpillingKt.nullOutSpilledVariable(currency5);
                                                this.L$14 = raise2;
                                                this.Z$0 = z3;
                                                this.I$0 = i6;
                                                this.I$1 = i7;
                                                this.I$2 = i8;
                                                this.I$3 = i5;
                                                this.label = 5;
                                                invoke3 = uIMarketStatusUseCase.invoke(exchange, this);
                                                coroutine_suspended = obj3;
                                                if (invoke3 != coroutine_suspended) {
                                                    boolean z5 = z3;
                                                    tradingInstrumentBaseConfigUseCase3 = tradingInstrumentBaseConfigUseCase2;
                                                    z4 = z5;
                                                    Double d6 = d2;
                                                    i15 = i8;
                                                    d3 = d6;
                                                    portfolioDefinition2 = portfolioDefinition;
                                                    i16 = i6;
                                                    detailedInstrumentEntity3 = detailedInstrumentEntity2;
                                                    i17 = i7;
                                                    str3 = str;
                                                    defaultRaise7 = defaultRaise6;
                                                    i18 = i5;
                                                    raise3 = raise2;
                                                    try {
                                                        UIMarketStatus uIMarketStatus4 = (UIMarketStatus) raise3.bind((Either) invoke3);
                                                        if (z4) {
                                                            DetailedInstrumentEntity detailedInstrumentEntity7 = detailedInstrumentEntity3;
                                                            stockDetailUIModel = invoke2;
                                                            uIMarketStatus = uIMarketStatus4;
                                                            detailedInstrumentEntity4 = detailedInstrumentEntity7;
                                                            tradingRecurringOrderEntity = null;
                                                            i19 = i16;
                                                            i20 = i17;
                                                            i21 = i15;
                                                            i22 = i18;
                                                            defaultRaise8 = defaultRaise7;
                                                            d4 = d3;
                                                            raise4 = raise2;
                                                            portfolioDefinition3 = portfolioDefinition2;
                                                            canTradeFxInstrumentUseCase = tradingInstrumentBaseConfigUseCase3.canTradeFxInstrumentUseCase;
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = defaultRaise8;
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(raise4);
                                                            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred9);
                                                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred5);
                                                            this.L$5 = portfolioDefinition3;
                                                            this.L$6 = detailedInstrumentEntity4;
                                                            this.L$7 = SpillingKt.nullOutSpilledVariable(d4);
                                                            this.L$8 = SpillingKt.nullOutSpilledVariable(holding);
                                                            this.L$9 = stockDetailUIModel;
                                                            this.L$10 = uIMarketStatus;
                                                            this.L$11 = tradingRecurringOrderEntity;
                                                            this.L$12 = d4;
                                                            this.L$13 = SpillingKt.nullOutSpilledVariable(currency7);
                                                            this.L$14 = SpillingKt.nullOutSpilledVariable(currency5);
                                                            this.L$15 = raise4;
                                                            this.I$0 = i19;
                                                            this.I$1 = i20;
                                                            this.I$2 = i21;
                                                            this.I$3 = i22;
                                                            this.label = 7;
                                                            execute22 = canTradeFxInstrumentUseCase.execute2(d4, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) this);
                                                            if (execute22 != coroutine_suspended) {
                                                            }
                                                        } else {
                                                            tradingRepository = tradingInstrumentBaseConfigUseCase3.tradingRepository;
                                                            String id2 = portfolioDefinition2.getId();
                                                            RecurringOrderStatusEntity recurringOrderStatusEntity = RecurringOrderStatusEntity.Active;
                                                            Integer boxInt = Boxing.boxInt(0);
                                                            Integer boxInt2 = Boxing.boxInt(1);
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = tradingInstrumentBaseConfigUseCase3;
                                                            this.L$2 = defaultRaise7;
                                                            this.L$3 = raise2;
                                                            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred9);
                                                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred5);
                                                            PortfolioDefinition portfolioDefinition7 = portfolioDefinition2;
                                                            this.L$6 = portfolioDefinition7;
                                                            this.L$7 = detailedInstrumentEntity3;
                                                            this.L$8 = d3;
                                                            portfolioDefinition4 = portfolioDefinition7;
                                                            this.L$9 = SpillingKt.nullOutSpilledVariable(holding);
                                                            this.L$10 = invoke2;
                                                            this.L$11 = uIMarketStatus4;
                                                            this.L$12 = SpillingKt.nullOutSpilledVariable(currency7);
                                                            this.L$13 = SpillingKt.nullOutSpilledVariable(currency5);
                                                            this.L$14 = raise2;
                                                            this.I$0 = i16;
                                                            this.I$1 = i17;
                                                            this.I$2 = i15;
                                                            this.I$3 = i18;
                                                            this.label = 6;
                                                            DetailedInstrumentEntity detailedInstrumentEntity8 = detailedInstrumentEntity3;
                                                            Double d7 = d3;
                                                            recurringTradingOrders = tradingRepository.getRecurringTradingOrders(id2, recurringOrderStatusEntity, str3, boxInt, boxInt2, this);
                                                            if (recurringTradingOrders != coroutine_suspended) {
                                                                i23 = i15;
                                                                i24 = i17;
                                                                i25 = i16;
                                                                stockDetailUIModel2 = invoke2;
                                                                raise5 = raise2;
                                                                uIMarketStatus2 = uIMarketStatus4;
                                                                deferred10 = deferred5;
                                                                currency8 = currency5;
                                                                holding2 = holding;
                                                                detailedInstrumentEntity5 = detailedInstrumentEntity8;
                                                                i26 = i18;
                                                                defaultRaise8 = defaultRaise7;
                                                                d4 = d7;
                                                                deferred11 = deferred9;
                                                                TradingRecurringOrderEntity tradingRecurringOrderEntity3 = (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) raise5.bind((Either) recurringTradingOrders)).getItems());
                                                                currency5 = currency8;
                                                                stockDetailUIModel = stockDetailUIModel2;
                                                                holding = holding2;
                                                                detailedInstrumentEntity4 = detailedInstrumentEntity5;
                                                                deferred5 = deferred10;
                                                                deferred9 = deferred11;
                                                                i21 = i23;
                                                                i20 = i24;
                                                                i19 = i25;
                                                                uIMarketStatus = uIMarketStatus2;
                                                                i22 = i26;
                                                                tradingRecurringOrderEntity = tradingRecurringOrderEntity3;
                                                                portfolioDefinition3 = portfolioDefinition4;
                                                                raise4 = raise2;
                                                                canTradeFxInstrumentUseCase = tradingInstrumentBaseConfigUseCase3.canTradeFxInstrumentUseCase;
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = defaultRaise8;
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(raise4);
                                                                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred9);
                                                                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred5);
                                                                this.L$5 = portfolioDefinition3;
                                                                this.L$6 = detailedInstrumentEntity4;
                                                                this.L$7 = SpillingKt.nullOutSpilledVariable(d4);
                                                                this.L$8 = SpillingKt.nullOutSpilledVariable(holding);
                                                                this.L$9 = stockDetailUIModel;
                                                                this.L$10 = uIMarketStatus;
                                                                this.L$11 = tradingRecurringOrderEntity;
                                                                this.L$12 = d4;
                                                                this.L$13 = SpillingKt.nullOutSpilledVariable(currency7);
                                                                this.L$14 = SpillingKt.nullOutSpilledVariable(currency5);
                                                                this.L$15 = raise4;
                                                                this.I$0 = i19;
                                                                this.I$1 = i20;
                                                                this.I$2 = i21;
                                                                this.I$3 = i22;
                                                                this.label = 7;
                                                                execute22 = canTradeFxInstrumentUseCase.execute2(d4, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) this);
                                                                if (execute22 != coroutine_suspended) {
                                                                    tradingRecurringOrderEntity2 = tradingRecurringOrderEntity;
                                                                    portfolioDefinition5 = portfolioDefinition3;
                                                                    d5 = d4;
                                                                    stockDetailUIModel3 = stockDetailUIModel;
                                                                    detailedInstrumentEntity6 = detailedInstrumentEntity4;
                                                                    defaultRaise9 = defaultRaise8;
                                                                    uIMarketStatus3 = uIMarketStatus;
                                                                    try {
                                                                        TradingInstrumentBaseConfig tradingInstrumentBaseConfig = new TradingInstrumentBaseConfig(false, stockDetailUIModel3, detailedInstrumentEntity6, uIMarketStatus3, tradingRecurringOrderEntity2, portfolioDefinition5, d5, ((Boolean) raise4.bind((Either) execute22)).booleanValue());
                                                                        defaultRaise9.complete();
                                                                        return new Either.Right(tradingInstrumentBaseConfig);
                                                                    } catch (RaiseCancellationException e) {
                                                                        e = e;
                                                                        defaultRaise4 = defaultRaise9;
                                                                        defaultRaise4.complete();
                                                                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        defaultRaise2 = defaultRaise9;
                                                                        defaultRaise2.complete();
                                                                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (RaiseCancellationException e2) {
                                                        e = e2;
                                                        defaultRaise4 = defaultRaise7;
                                                        defaultRaise4.complete();
                                                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        defaultRaise2 = defaultRaise7;
                                                        defaultRaise2.complete();
                                                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        Currency currency15 = currency2;
                                        coroutine_suspended = coroutine_suspended;
                                        raise2 = raise;
                                        d = null;
                                        z3 = z2;
                                        currency5 = currency15;
                                        holdingsForInstrumentUseCase = tradingInstrumentBaseConfigUseCase2.holdingsForInstrumentUseCase;
                                        currency7 = currency4;
                                        String id3 = portfolioDefinition.getId();
                                        Object obj22 = coroutine_suspended;
                                        HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity2 = HoldingCurrencyStrategyEntity.InstrumentBased;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = tradingInstrumentBaseConfigUseCase2;
                                        this.L$2 = str;
                                        this.L$3 = defaultRaise6;
                                        this.L$4 = raise2;
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred6);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred5);
                                        this.L$7 = portfolioDefinition;
                                        this.L$8 = detailedInstrumentEntity;
                                        this.L$9 = d;
                                        this.L$10 = SpillingKt.nullOutSpilledVariable(currency7);
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(currency5);
                                        this.Z$0 = z3;
                                        this.I$0 = i6;
                                        this.I$1 = i7;
                                        this.I$2 = i8;
                                        this.I$3 = i5;
                                        this.label = 4;
                                        invoke = holdingsForInstrumentUseCase.invoke(str, id3, holdingCurrencyStrategyEntity2, this);
                                        coroutine_suspended = obj22;
                                        if (invoke != coroutine_suspended) {
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e3) {
                            e = e3;
                            defaultRaise4 = defaultRaise10;
                            defaultRaise4.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                        } catch (Throwable th3) {
                            th = th3;
                            defaultRaise2 = defaultRaise10;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    case 1:
                        i = this.I$3;
                        i2 = this.I$2;
                        i3 = this.I$1;
                        i4 = this.I$0;
                        z = this.Z$0;
                        deferred2 = (Deferred) this.L$6;
                        Deferred deferred12 = (Deferred) this.L$5;
                        ?? r9 = (Raise) this.L$4;
                        DefaultRaise defaultRaise12 = (DefaultRaise) this.L$3;
                        String str6 = (String) this.L$2;
                        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase5 = (TradingInstrumentBaseConfigUseCase) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            deferred = deferred12;
                            defaultRaise6 = defaultRaise12;
                            tradingInstrumentBaseConfigUseCase = tradingInstrumentBaseConfigUseCase5;
                            str = str6;
                            defaultRaise5 = r9;
                            await = obj;
                            PortfolioDefinition portfolioDefinition62 = (PortfolioDefinition) await;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope2);
                            this.L$1 = tradingInstrumentBaseConfigUseCase;
                            this.L$2 = str;
                            this.L$3 = defaultRaise6;
                            this.L$4 = defaultRaise5;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(deferred2);
                            this.L$7 = portfolioDefinition62;
                            this.Z$0 = z;
                            this.I$0 = i4;
                            this.I$1 = i3;
                            this.I$2 = i2;
                            this.I$3 = i;
                            this.label = 2;
                            await2 = deferred2.await(this);
                            if (await2 == coroutine_suspended) {
                            }
                        } catch (RaiseCancellationException e4) {
                            e = e4;
                            defaultRaise4 = defaultRaise12;
                            defaultRaise4.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                        } catch (Throwable th4) {
                            th = th4;
                            defaultRaise2 = defaultRaise12;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        break;
                    case 2:
                        int i28 = this.I$3;
                        int i29 = this.I$2;
                        int i30 = this.I$1;
                        int i31 = this.I$0;
                        boolean z6 = this.Z$0;
                        PortfolioDefinition portfolioDefinition8 = (PortfolioDefinition) this.L$7;
                        Deferred deferred13 = (Deferred) this.L$6;
                        Deferred deferred14 = (Deferred) this.L$5;
                        raise = (Raise) this.L$4;
                        DefaultRaise defaultRaise13 = (DefaultRaise) this.L$3;
                        str = (String) this.L$2;
                        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase6 = (TradingInstrumentBaseConfigUseCase) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            deferred3 = deferred14;
                            deferred4 = deferred13;
                            defaultRaise6 = defaultRaise13;
                            portfolioDefinition = portfolioDefinition8;
                            z2 = z6;
                            i6 = i31;
                            i7 = i30;
                            i8 = i29;
                            i5 = i28;
                            tradingInstrumentBaseConfigUseCase2 = tradingInstrumentBaseConfigUseCase6;
                            await2 = obj;
                            detailedInstrumentEntity = (DetailedInstrumentEntity) await2;
                            coroutineScope = coroutineScope2;
                            deferred5 = deferred4;
                            String currencyCode2 = I18n.INSTANCE.getCurrencyCode(I18n.INSTANCE.getPlatformData());
                            Currency[] values3 = Currency.values();
                            deferred6 = deferred3;
                            length = values3.length;
                            i9 = 0;
                            while (true) {
                                if (i9 >= length) {
                                }
                                i9 = i13 + 1;
                                length = i14;
                            }
                            Currency currency112 = currency;
                            if (currency112 != null) {
                            }
                            String currency122 = detailedInstrumentEntity.getCurrency();
                            Currency[] values22 = Currency.values();
                            length2 = values22.length;
                            i10 = 0;
                            while (true) {
                                if (i10 >= length2) {
                                }
                                i10 = i12 + 1;
                                length2 = i11;
                            }
                            currency4 = currency3;
                            if (currency4 == null) {
                            }
                            if (currency2 == currency4) {
                            }
                        } catch (RaiseCancellationException e5) {
                            e = e5;
                            defaultRaise4 = defaultRaise13;
                            defaultRaise4.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                        } catch (Throwable th5) {
                            th = th5;
                            defaultRaise2 = defaultRaise13;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        break;
                    case 3:
                        int i32 = this.I$3;
                        int i33 = this.I$2;
                        int i34 = this.I$1;
                        int i35 = this.I$0;
                        boolean z7 = this.Z$0;
                        Raise raise6 = (Raise) this.L$11;
                        Currency currency16 = (Currency) this.L$10;
                        currency4 = (Currency) this.L$9;
                        DetailedInstrumentEntity detailedInstrumentEntity9 = (DetailedInstrumentEntity) this.L$8;
                        portfolioDefinition = (PortfolioDefinition) this.L$7;
                        deferred7 = (Deferred) this.L$6;
                        Deferred deferred15 = (Deferred) this.L$5;
                        raise2 = (Raise) this.L$4;
                        DefaultRaise defaultRaise14 = (DefaultRaise) this.L$3;
                        str2 = (String) this.L$2;
                        tradingInstrumentBaseConfigUseCase2 = (TradingInstrumentBaseConfigUseCase) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        execute2 = obj;
                        coroutineScope = coroutineScope2;
                        i8 = i33;
                        i5 = i32;
                        deferred6 = deferred15;
                        detailedInstrumentEntity = detailedInstrumentEntity9;
                        raise = raise6;
                        z2 = z7;
                        i6 = i35;
                        i7 = i34;
                        currency6 = currency16;
                        defaultRaise6 = defaultRaise14;
                        d = (Double) raise.bind((Either) execute2);
                        deferred5 = deferred7;
                        str = str2;
                        currency5 = currency6;
                        z3 = z2;
                        holdingsForInstrumentUseCase = tradingInstrumentBaseConfigUseCase2.holdingsForInstrumentUseCase;
                        currency7 = currency4;
                        String id32 = portfolioDefinition.getId();
                        Object obj222 = coroutine_suspended;
                        HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity22 = HoldingCurrencyStrategyEntity.InstrumentBased;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = tradingInstrumentBaseConfigUseCase2;
                        this.L$2 = str;
                        this.L$3 = defaultRaise6;
                        this.L$4 = raise2;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred6);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred5);
                        this.L$7 = portfolioDefinition;
                        this.L$8 = detailedInstrumentEntity;
                        this.L$9 = d;
                        this.L$10 = SpillingKt.nullOutSpilledVariable(currency7);
                        this.L$11 = SpillingKt.nullOutSpilledVariable(currency5);
                        this.Z$0 = z3;
                        this.I$0 = i6;
                        this.I$1 = i7;
                        this.I$2 = i8;
                        this.I$3 = i5;
                        this.label = 4;
                        invoke = holdingsForInstrumentUseCase.invoke(str, id32, holdingCurrencyStrategyEntity22, this);
                        coroutine_suspended = obj222;
                        if (invoke != coroutine_suspended) {
                        }
                        break;
                    case 4:
                        int i36 = this.I$3;
                        int i37 = this.I$2;
                        int i38 = this.I$1;
                        int i39 = this.I$0;
                        boolean z8 = this.Z$0;
                        Currency currency17 = (Currency) this.L$11;
                        Currency currency18 = (Currency) this.L$10;
                        d2 = (Double) this.L$9;
                        detailedInstrumentEntity2 = (DetailedInstrumentEntity) this.L$8;
                        portfolioDefinition = (PortfolioDefinition) this.L$7;
                        Deferred deferred16 = (Deferred) this.L$6;
                        deferred8 = (Deferred) this.L$5;
                        raise2 = (Raise) this.L$4;
                        DefaultRaise defaultRaise15 = (DefaultRaise) this.L$3;
                        String str7 = (String) this.L$2;
                        tradingInstrumentBaseConfigUseCase2 = (TradingInstrumentBaseConfigUseCase) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        currency7 = currency18;
                        defaultRaise6 = defaultRaise15;
                        deferred5 = deferred16;
                        str = str7;
                        currency5 = currency17;
                        invoke = obj;
                        coroutineScope = coroutineScope2;
                        z3 = z8;
                        i6 = i39;
                        i7 = i38;
                        i8 = i37;
                        i5 = i36;
                        PortfolioDefinition.Holding holding32 = (PortfolioDefinition.Holding) invoke;
                        deferred9 = deferred8;
                        stockDetailUIModelUseCase = tradingInstrumentBaseConfigUseCase2.stockDetailUIModelUseCase;
                        invoke2 = stockDetailUIModelUseCase.invoke(portfolioDefinition, detailedInstrumentEntity2, holding32);
                        holding = holding32;
                        uIMarketStatusUseCase = tradingInstrumentBaseConfigUseCase2.uiMarketStatusUseCase;
                        Object obj32 = coroutine_suspended;
                        DetailedInstrumentEntity.ExchangeSource exchange2 = detailedInstrumentEntity2.getExchange();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = tradingInstrumentBaseConfigUseCase2;
                        this.L$2 = str;
                        this.L$3 = defaultRaise6;
                        this.L$4 = raise2;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(deferred9);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(deferred5);
                        this.L$7 = portfolioDefinition;
                        this.L$8 = detailedInstrumentEntity2;
                        this.L$9 = d2;
                        this.L$10 = SpillingKt.nullOutSpilledVariable(holding);
                        this.L$11 = invoke2;
                        this.L$12 = SpillingKt.nullOutSpilledVariable(currency7);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(currency5);
                        this.L$14 = raise2;
                        this.Z$0 = z3;
                        this.I$0 = i6;
                        this.I$1 = i7;
                        this.I$2 = i8;
                        this.I$3 = i5;
                        this.label = 5;
                        invoke3 = uIMarketStatusUseCase.invoke(exchange2, this);
                        coroutine_suspended = obj32;
                        if (invoke3 != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 5:
                        int i40 = this.I$3;
                        int i41 = this.I$2;
                        int i42 = this.I$1;
                        int i43 = this.I$0;
                        boolean z9 = this.Z$0;
                        Raise raise7 = (Raise) this.L$14;
                        Currency currency19 = (Currency) this.L$13;
                        Currency currency20 = (Currency) this.L$12;
                        invoke2 = (StockDetailUIModel) this.L$11;
                        PortfolioDefinition.Holding holding4 = (PortfolioDefinition.Holding) this.L$10;
                        d3 = (Double) this.L$9;
                        DetailedInstrumentEntity detailedInstrumentEntity10 = (DetailedInstrumentEntity) this.L$8;
                        PortfolioDefinition portfolioDefinition9 = (PortfolioDefinition) this.L$7;
                        deferred5 = (Deferred) this.L$6;
                        Deferred deferred17 = (Deferred) this.L$5;
                        Raise raise8 = (Raise) this.L$4;
                        DefaultRaise defaultRaise16 = (DefaultRaise) this.L$3;
                        String str8 = (String) this.L$2;
                        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase7 = (TradingInstrumentBaseConfigUseCase) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            invoke3 = obj;
                            coroutineScope = coroutineScope2;
                            tradingInstrumentBaseConfigUseCase3 = tradingInstrumentBaseConfigUseCase7;
                            z4 = z9;
                            i15 = i41;
                            detailedInstrumentEntity3 = detailedInstrumentEntity10;
                            raise3 = raise7;
                            i17 = i42;
                            portfolioDefinition2 = portfolioDefinition9;
                            str3 = str8;
                            i16 = i43;
                            i18 = i40;
                            deferred9 = deferred17;
                            currency5 = currency19;
                            currency7 = currency20;
                            defaultRaise7 = defaultRaise16;
                            holding = holding4;
                            raise2 = raise8;
                            UIMarketStatus uIMarketStatus42 = (UIMarketStatus) raise3.bind((Either) invoke3);
                            if (z4) {
                            }
                        } catch (RaiseCancellationException e6) {
                            e = e6;
                            defaultRaise4 = defaultRaise16;
                            defaultRaise4.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise4));
                        } catch (Throwable th6) {
                            th = th6;
                            defaultRaise2 = defaultRaise16;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        break;
                    case 6:
                        int i44 = this.I$3;
                        i23 = this.I$2;
                        i24 = this.I$1;
                        i25 = this.I$0;
                        raise5 = (Raise) this.L$14;
                        currency8 = (Currency) this.L$13;
                        Currency currency21 = (Currency) this.L$12;
                        uIMarketStatus2 = (UIMarketStatus) this.L$11;
                        stockDetailUIModel2 = (StockDetailUIModel) this.L$10;
                        holding2 = (PortfolioDefinition.Holding) this.L$9;
                        d4 = (Double) this.L$8;
                        detailedInstrumentEntity5 = (DetailedInstrumentEntity) this.L$7;
                        PortfolioDefinition portfolioDefinition10 = (PortfolioDefinition) this.L$6;
                        i26 = i44;
                        deferred10 = (Deferred) this.L$5;
                        deferred11 = (Deferred) this.L$4;
                        Raise raise9 = (Raise) this.L$3;
                        DefaultRaise defaultRaise17 = (DefaultRaise) this.L$2;
                        TradingInstrumentBaseConfigUseCase tradingInstrumentBaseConfigUseCase8 = (TradingInstrumentBaseConfigUseCase) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        recurringTradingOrders = obj;
                        coroutineScope = coroutineScope2;
                        tradingInstrumentBaseConfigUseCase3 = tradingInstrumentBaseConfigUseCase8;
                        currency7 = currency21;
                        portfolioDefinition4 = portfolioDefinition10;
                        raise2 = raise9;
                        defaultRaise8 = defaultRaise17;
                        TradingRecurringOrderEntity tradingRecurringOrderEntity32 = (TradingRecurringOrderEntity) CollectionsKt.firstOrNull(((PaginateEntity) raise5.bind((Either) recurringTradingOrders)).getItems());
                        currency5 = currency8;
                        stockDetailUIModel = stockDetailUIModel2;
                        holding = holding2;
                        detailedInstrumentEntity4 = detailedInstrumentEntity5;
                        deferred5 = deferred10;
                        deferred9 = deferred11;
                        i21 = i23;
                        i20 = i24;
                        i19 = i25;
                        uIMarketStatus = uIMarketStatus2;
                        i22 = i26;
                        tradingRecurringOrderEntity = tradingRecurringOrderEntity32;
                        portfolioDefinition3 = portfolioDefinition4;
                        raise4 = raise2;
                        canTradeFxInstrumentUseCase = tradingInstrumentBaseConfigUseCase3.canTradeFxInstrumentUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = defaultRaise8;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(raise4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred9);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(deferred5);
                        this.L$5 = portfolioDefinition3;
                        this.L$6 = detailedInstrumentEntity4;
                        this.L$7 = SpillingKt.nullOutSpilledVariable(d4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(holding);
                        this.L$9 = stockDetailUIModel;
                        this.L$10 = uIMarketStatus;
                        this.L$11 = tradingRecurringOrderEntity;
                        this.L$12 = d4;
                        this.L$13 = SpillingKt.nullOutSpilledVariable(currency7);
                        this.L$14 = SpillingKt.nullOutSpilledVariable(currency5);
                        this.L$15 = raise4;
                        this.I$0 = i19;
                        this.I$1 = i20;
                        this.I$2 = i21;
                        this.I$3 = i22;
                        this.label = 7;
                        execute22 = canTradeFxInstrumentUseCase.execute2(d4, (Continuation<? super Either<? extends MfErrorEntity, Boolean>>) this);
                        if (execute22 != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 7:
                        raise4 = (Raise) this.L$15;
                        Double d8 = (Double) this.L$12;
                        TradingRecurringOrderEntity tradingRecurringOrderEntity4 = (TradingRecurringOrderEntity) this.L$11;
                        UIMarketStatus uIMarketStatus5 = (UIMarketStatus) this.L$10;
                        StockDetailUIModel stockDetailUIModel4 = (StockDetailUIModel) this.L$9;
                        DetailedInstrumentEntity detailedInstrumentEntity11 = (DetailedInstrumentEntity) this.L$6;
                        PortfolioDefinition portfolioDefinition11 = (PortfolioDefinition) this.L$5;
                        DefaultRaise defaultRaise18 = (DefaultRaise) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        d5 = d8;
                        tradingRecurringOrderEntity2 = tradingRecurringOrderEntity4;
                        portfolioDefinition5 = portfolioDefinition11;
                        execute22 = obj;
                        uIMarketStatus3 = uIMarketStatus5;
                        stockDetailUIModel3 = stockDetailUIModel4;
                        detailedInstrumentEntity6 = detailedInstrumentEntity11;
                        defaultRaise9 = defaultRaise18;
                        TradingInstrumentBaseConfig tradingInstrumentBaseConfig2 = new TradingInstrumentBaseConfig(false, stockDetailUIModel3, detailedInstrumentEntity6, uIMarketStatus3, tradingRecurringOrderEntity2, portfolioDefinition5, d5, ((Boolean) raise4.bind((Either) execute22)).booleanValue());
                        defaultRaise9.complete();
                        return new Either.Right(tradingInstrumentBaseConfig2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (RaiseCancellationException e7) {
                e = e7;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (RaiseCancellationException e8) {
            e = e8;
            defaultRaise4 = defaultRaise3;
        } catch (Throwable th8) {
            th = th8;
            defaultRaise2 = defaultRaise;
        }
    }
}
