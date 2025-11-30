package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderSideEffect.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect;", "", "<init>", "()V", "Idle", "ContactUs", "InstrumentDetails", "BuyInstrumentAgain", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$BuyInstrumentAgain;", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$ContactUs;", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$Idle;", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$InstrumentDetails;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class OrderSideEffect {
    public static final int $stable = 0;

    public /* synthetic */ OrderSideEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrderSideEffect() {
    }

    /* compiled from: OrderSideEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$Idle;", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Idle extends OrderSideEffect {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2054279421;
        }

        public String toString() {
            return "Idle";
        }

        private Idle() {
            super(null);
        }
    }

    /* compiled from: OrderSideEffect.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$ContactUs;", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ContactUs extends OrderSideEffect {
        public static final int $stable = 0;
        public static final ContactUs INSTANCE = new ContactUs();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactUs)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1981323435;
        }

        public String toString() {
            return "ContactUs";
        }

        private ContactUs() {
            super(null);
        }
    }

    /* compiled from: OrderSideEffect.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$InstrumentDetails;", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect;", "instrumentId", "", "portfolioId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInstrumentId", "()Ljava/lang/String;", "getPortfolioId", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InstrumentDetails extends OrderSideEffect {
        public static final int $stable = 0;
        private final String instrumentId;
        private final String portfolioId;

        public static /* synthetic */ InstrumentDetails copy$default(InstrumentDetails instrumentDetails, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = instrumentDetails.instrumentId;
            }
            if ((i & 2) != 0) {
                str2 = instrumentDetails.portfolioId;
            }
            return instrumentDetails.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final InstrumentDetails copy(String instrumentId, String portfolioId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new InstrumentDetails(instrumentId, portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentDetails)) {
                return false;
            }
            InstrumentDetails instrumentDetails = (InstrumentDetails) other;
            return Intrinsics.areEqual(this.instrumentId, instrumentDetails.instrumentId) && Intrinsics.areEqual(this.portfolioId, instrumentDetails.portfolioId);
        }

        public int hashCode() {
            return (this.instrumentId.hashCode() * 31) + this.portfolioId.hashCode();
        }

        public String toString() {
            return "InstrumentDetails(instrumentId=" + this.instrumentId + ", portfolioId=" + this.portfolioId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InstrumentDetails(String instrumentId, String portfolioId) {
            super(null);
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.instrumentId = instrumentId;
            this.portfolioId = portfolioId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: OrderSideEffect.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003J|\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00068"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$BuyInstrumentAgain;", "Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect;", "portfolioId", "", "portfolioName", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "initialOrderType", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", InstrumentTradingActivity.INITIAL_AMOUNT, "", InstrumentTradingActivity.INITIAL_QUANTITY, InstrumentTradingActivity.INITIAL_LIMIT_PRICE, InstrumentTradingActivity.INITIAL_TIME_IN_FORCE, "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;)V", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "getPortfolioProductId", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getInitialOrderType", "()Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "getType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getInitialAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getInitialQuantity", "getInitialLimitPrice", "getInitialTimeInForce", "()Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;)Lcom/moneyfarm/sections/instrument/order/model/OrderSideEffect$BuyInstrumentAgain;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BuyInstrumentAgain extends OrderSideEffect {
        public static final int $stable = 8;
        private final Double initialAmount;
        private final Double initialLimitPrice;
        private final TradingOrderTypeConfigUIState.Type initialOrderType;
        private final Double initialQuantity;
        private final TradingTimeInForce initialTimeInForce;
        private final String portfolioId;
        private final String portfolioName;
        private final String portfolioProductId;
        private final StockDetailUIModel stockDetailUIModel;
        private final InstrumentTradingFlowTypeUI type;

        public static /* synthetic */ BuyInstrumentAgain copy$default(BuyInstrumentAgain buyInstrumentAgain, String str, String str2, String str3, StockDetailUIModel stockDetailUIModel, TradingOrderTypeConfigUIState.Type type, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, Double d, Double d2, Double d3, TradingTimeInForce tradingTimeInForce, int i, Object obj) {
            if ((i & 1) != 0) {
                str = buyInstrumentAgain.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = buyInstrumentAgain.portfolioName;
            }
            if ((i & 4) != 0) {
                str3 = buyInstrumentAgain.portfolioProductId;
            }
            if ((i & 8) != 0) {
                stockDetailUIModel = buyInstrumentAgain.stockDetailUIModel;
            }
            if ((i & 16) != 0) {
                type = buyInstrumentAgain.initialOrderType;
            }
            if ((i & 32) != 0) {
                instrumentTradingFlowTypeUI = buyInstrumentAgain.type;
            }
            if ((i & 64) != 0) {
                d = buyInstrumentAgain.initialAmount;
            }
            if ((i & 128) != 0) {
                d2 = buyInstrumentAgain.initialQuantity;
            }
            if ((i & 256) != 0) {
                d3 = buyInstrumentAgain.initialLimitPrice;
            }
            if ((i & 512) != 0) {
                tradingTimeInForce = buyInstrumentAgain.initialTimeInForce;
            }
            Double d4 = d3;
            TradingTimeInForce tradingTimeInForce2 = tradingTimeInForce;
            Double d5 = d;
            Double d6 = d2;
            TradingOrderTypeConfigUIState.Type type2 = type;
            InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI2 = instrumentTradingFlowTypeUI;
            return buyInstrumentAgain.copy(str, str2, str3, stockDetailUIModel, type2, instrumentTradingFlowTypeUI2, d5, d6, d4, tradingTimeInForce2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component10, reason: from getter */
        public final TradingTimeInForce getInitialTimeInForce() {
            return this.initialTimeInForce;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        /* renamed from: component4, reason: from getter */
        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        /* renamed from: component5, reason: from getter */
        public final TradingOrderTypeConfigUIState.Type getInitialOrderType() {
            return this.initialOrderType;
        }

        /* renamed from: component6, reason: from getter */
        public final InstrumentTradingFlowTypeUI getType() {
            return this.type;
        }

        /* renamed from: component7, reason: from getter */
        public final Double getInitialAmount() {
            return this.initialAmount;
        }

        /* renamed from: component8, reason: from getter */
        public final Double getInitialQuantity() {
            return this.initialQuantity;
        }

        /* renamed from: component9, reason: from getter */
        public final Double getInitialLimitPrice() {
            return this.initialLimitPrice;
        }

        public final BuyInstrumentAgain copy(String portfolioId, String portfolioName, String portfolioProductId, StockDetailUIModel stockDetailUIModel, TradingOrderTypeConfigUIState.Type initialOrderType, InstrumentTradingFlowTypeUI type, Double initialAmount, Double initialQuantity, Double initialLimitPrice, TradingTimeInForce initialTimeInForce) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(type, "type");
            return new BuyInstrumentAgain(portfolioId, portfolioName, portfolioProductId, stockDetailUIModel, initialOrderType, type, initialAmount, initialQuantity, initialLimitPrice, initialTimeInForce);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BuyInstrumentAgain)) {
                return false;
            }
            BuyInstrumentAgain buyInstrumentAgain = (BuyInstrumentAgain) other;
            return Intrinsics.areEqual(this.portfolioId, buyInstrumentAgain.portfolioId) && Intrinsics.areEqual(this.portfolioName, buyInstrumentAgain.portfolioName) && Intrinsics.areEqual(this.portfolioProductId, buyInstrumentAgain.portfolioProductId) && Intrinsics.areEqual(this.stockDetailUIModel, buyInstrumentAgain.stockDetailUIModel) && Intrinsics.areEqual(this.initialOrderType, buyInstrumentAgain.initialOrderType) && this.type == buyInstrumentAgain.type && Intrinsics.areEqual((Object) this.initialAmount, (Object) buyInstrumentAgain.initialAmount) && Intrinsics.areEqual((Object) this.initialQuantity, (Object) buyInstrumentAgain.initialQuantity) && Intrinsics.areEqual((Object) this.initialLimitPrice, (Object) buyInstrumentAgain.initialLimitPrice) && this.initialTimeInForce == buyInstrumentAgain.initialTimeInForce;
        }

        public int hashCode() {
            int hashCode = ((((((this.portfolioId.hashCode() * 31) + this.portfolioName.hashCode()) * 31) + this.portfolioProductId.hashCode()) * 31) + this.stockDetailUIModel.hashCode()) * 31;
            TradingOrderTypeConfigUIState.Type type = this.initialOrderType;
            int hashCode2 = (((hashCode + (type == null ? 0 : type.hashCode())) * 31) + this.type.hashCode()) * 31;
            Double d = this.initialAmount;
            int hashCode3 = (hashCode2 + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.initialQuantity;
            int hashCode4 = (hashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
            Double d3 = this.initialLimitPrice;
            int hashCode5 = (hashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
            TradingTimeInForce tradingTimeInForce = this.initialTimeInForce;
            return hashCode5 + (tradingTimeInForce != null ? tradingTimeInForce.hashCode() : 0);
        }

        public String toString() {
            return "BuyInstrumentAgain(portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", portfolioProductId=" + this.portfolioProductId + ", stockDetailUIModel=" + this.stockDetailUIModel + ", initialOrderType=" + this.initialOrderType + ", type=" + this.type + ", initialAmount=" + this.initialAmount + ", initialQuantity=" + this.initialQuantity + ", initialLimitPrice=" + this.initialLimitPrice + ", initialTimeInForce=" + this.initialTimeInForce + ")";
        }

        public /* synthetic */ BuyInstrumentAgain(String str, String str2, String str3, StockDetailUIModel stockDetailUIModel, TradingOrderTypeConfigUIState.Type type, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, Double d, Double d2, Double d3, TradingTimeInForce tradingTimeInForce, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, stockDetailUIModel, type, instrumentTradingFlowTypeUI, (i & 64) != 0 ? null : d, (i & 128) != 0 ? null : d2, (i & 256) != 0 ? null : d3, (i & 512) != 0 ? null : tradingTimeInForce);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        public final TradingOrderTypeConfigUIState.Type getInitialOrderType() {
            return this.initialOrderType;
        }

        public final InstrumentTradingFlowTypeUI getType() {
            return this.type;
        }

        public final Double getInitialAmount() {
            return this.initialAmount;
        }

        public final Double getInitialQuantity() {
            return this.initialQuantity;
        }

        public final Double getInitialLimitPrice() {
            return this.initialLimitPrice;
        }

        public final TradingTimeInForce getInitialTimeInForce() {
            return this.initialTimeInForce;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BuyInstrumentAgain(String portfolioId, String portfolioName, String portfolioProductId, StockDetailUIModel stockDetailUIModel, TradingOrderTypeConfigUIState.Type type, InstrumentTradingFlowTypeUI type2, Double d, Double d2, Double d3, TradingTimeInForce tradingTimeInForce) {
            super(null);
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(type2, "type");
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.portfolioProductId = portfolioProductId;
            this.stockDetailUIModel = stockDetailUIModel;
            this.initialOrderType = type;
            this.type = type2;
            this.initialAmount = d;
            this.initialQuantity = d2;
            this.initialLimitPrice = d3;
            this.initialTimeInForce = tradingTimeInForce;
        }
    }
}
