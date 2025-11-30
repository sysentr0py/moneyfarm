package com.moneyfarm.sections.instrument.trading;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderWithBankAccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.navigation.routing.RouteById;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.InstrumentForeignTaxFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingBondAmountFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.polling.InstrumentDetailTradingPollingFragmentArgs;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragmentArgs;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import com.moneyfarm.sections.instrument.trading.model.RecurringOrderResultUIModel;
import com.moneyfarm.sections.instrument.trading.model.StockDetailResultUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentArgs;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentArgs;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragmentArgs;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs;
import com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetFragmentArgs;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRouting.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\r\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\r\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "Lcom/moneyfarm/navigation/routing/RouteById;", "actionId", "", "<init>", "(I)V", "Start", "BondEstimatedAmount", "LimitOrder", "ExpireOrder", "Review", "Polling", "Result", "TradingRulesInfo", "OrderTypePicker", "RecurringSchedule", "RecurringOrderResult", "W8Ben", "UpdateRecurringPayment", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$BondEstimatedAmount;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$ExpireOrder;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$LimitOrder;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$OrderTypePicker;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Polling;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$RecurringOrderResult;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$RecurringSchedule;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Result;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Review;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Start;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$TradingRulesInfo;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$UpdateRecurringPayment;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting$W8Ben;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class TradingRouting extends RouteById {
    public static final int $stable = 0;

    public /* synthetic */ TradingRouting(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Start;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Start extends TradingRouting {
        public static final int $stable = 0;
        public static final Start INSTANCE = new Start();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Start)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1916328882;
        }

        public String toString() {
            return "Start";
        }

        private Start() {
            super(R.id.instrumentDetailTradingFragment, null);
        }
    }

    private TradingRouting(int i) {
        super(i);
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\t\u0010\b\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$BondEstimatedAmount;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "estimate", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$Bond;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel$Bond;)V", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class BondEstimatedAmount extends TradingRouting {
        public static final int $stable = 8;
        private final TradingEstimateUIModel.Bond estimate;

        /* renamed from: component1, reason: from getter */
        private final TradingEstimateUIModel.Bond getEstimate() {
            return this.estimate;
        }

        public static /* synthetic */ BondEstimatedAmount copy$default(BondEstimatedAmount bondEstimatedAmount, TradingEstimateUIModel.Bond bond, int i, Object obj) {
            if ((i & 1) != 0) {
                bond = bondEstimatedAmount.estimate;
            }
            return bondEstimatedAmount.copy(bond);
        }

        public final BondEstimatedAmount copy(TradingEstimateUIModel.Bond estimate) {
            Intrinsics.checkNotNullParameter(estimate, "estimate");
            return new BondEstimatedAmount(estimate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BondEstimatedAmount) && Intrinsics.areEqual(this.estimate, ((BondEstimatedAmount) other).estimate);
        }

        public int hashCode() {
            return this.estimate.hashCode();
        }

        public String toString() {
            return "BondEstimatedAmount(estimate=" + this.estimate + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BondEstimatedAmount(TradingEstimateUIModel.Bond estimate) {
            super(R.id.instrumentDetailTradingBondAmountFragment, null);
            Intrinsics.checkNotNullParameter(estimate, "estimate");
            this.estimate = estimate;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentDetailTradingBondAmountFragmentArgs.Builder(this.estimate).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$LimitOrder;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", InstrumentTradingActivity.INITIAL_LIMIT_PRICE, "Ljava/math/BigDecimal;", "stockDetail", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "<init>", "(Ljava/math/BigDecimal;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;)V", "getInitialLimitPrice", "()Ljava/math/BigDecimal;", "getStockDetail", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LimitOrder extends TradingRouting {
        public static final int $stable = 8;
        private final BigDecimal initialLimitPrice;
        private final StockDetailUIModel stockDetail;
        private final InstrumentTradingFlowTypeUI type;

        public static /* synthetic */ LimitOrder copy$default(LimitOrder limitOrder, BigDecimal bigDecimal, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = limitOrder.initialLimitPrice;
            }
            if ((i & 2) != 0) {
                stockDetailUIModel = limitOrder.stockDetail;
            }
            if ((i & 4) != 0) {
                instrumentTradingFlowTypeUI = limitOrder.type;
            }
            return limitOrder.copy(bigDecimal, stockDetailUIModel, instrumentTradingFlowTypeUI);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getInitialLimitPrice() {
            return this.initialLimitPrice;
        }

        /* renamed from: component2, reason: from getter */
        public final StockDetailUIModel getStockDetail() {
            return this.stockDetail;
        }

        /* renamed from: component3, reason: from getter */
        public final InstrumentTradingFlowTypeUI getType() {
            return this.type;
        }

        public final LimitOrder copy(BigDecimal initialLimitPrice, StockDetailUIModel stockDetail, InstrumentTradingFlowTypeUI type) {
            Intrinsics.checkNotNullParameter(stockDetail, "stockDetail");
            Intrinsics.checkNotNullParameter(type, "type");
            return new LimitOrder(initialLimitPrice, stockDetail, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LimitOrder)) {
                return false;
            }
            LimitOrder limitOrder = (LimitOrder) other;
            return Intrinsics.areEqual(this.initialLimitPrice, limitOrder.initialLimitPrice) && Intrinsics.areEqual(this.stockDetail, limitOrder.stockDetail) && this.type == limitOrder.type;
        }

        public int hashCode() {
            BigDecimal bigDecimal = this.initialLimitPrice;
            return ((((bigDecimal == null ? 0 : bigDecimal.hashCode()) * 31) + this.stockDetail.hashCode()) * 31) + this.type.hashCode();
        }

        public String toString() {
            return "LimitOrder(initialLimitPrice=" + this.initialLimitPrice + ", stockDetail=" + this.stockDetail + ", type=" + this.type + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LimitOrder(BigDecimal bigDecimal, StockDetailUIModel stockDetail, InstrumentTradingFlowTypeUI type) {
            super(R.id.instrumentDetailLimitOrderFragment, null);
            Intrinsics.checkNotNullParameter(stockDetail, "stockDetail");
            Intrinsics.checkNotNullParameter(type, "type");
            this.initialLimitPrice = bigDecimal;
            this.stockDetail = stockDetail;
            this.type = type;
        }

        public final BigDecimal getInitialLimitPrice() {
            return this.initialLimitPrice;
        }

        public final StockDetailUIModel getStockDetail() {
            return this.stockDetail;
        }

        public final InstrumentTradingFlowTypeUI getType() {
            return this.type;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentDetailLimitOrderFragmentArgs.Builder(this.initialLimitPrice, this.stockDetail, this.type).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$ExpireOrder;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "initialSelection", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)V", "getInitialSelection", "()Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ExpireOrder extends TradingRouting {
        public static final int $stable = 0;
        private final AssetTypeEntity assetType;
        private final OrderExpiryConfigModel initialSelection;

        public static /* synthetic */ ExpireOrder copy$default(ExpireOrder expireOrder, OrderExpiryConfigModel orderExpiryConfigModel, AssetTypeEntity assetTypeEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                orderExpiryConfigModel = expireOrder.initialSelection;
            }
            if ((i & 2) != 0) {
                assetTypeEntity = expireOrder.assetType;
            }
            return expireOrder.copy(orderExpiryConfigModel, assetTypeEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final OrderExpiryConfigModel getInitialSelection() {
            return this.initialSelection;
        }

        /* renamed from: component2, reason: from getter */
        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        public final ExpireOrder copy(OrderExpiryConfigModel initialSelection, AssetTypeEntity assetType) {
            Intrinsics.checkNotNullParameter(initialSelection, "initialSelection");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            return new ExpireOrder(initialSelection, assetType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpireOrder)) {
                return false;
            }
            ExpireOrder expireOrder = (ExpireOrder) other;
            return Intrinsics.areEqual(this.initialSelection, expireOrder.initialSelection) && this.assetType == expireOrder.assetType;
        }

        public int hashCode() {
            return (this.initialSelection.hashCode() * 31) + this.assetType.hashCode();
        }

        public String toString() {
            return "ExpireOrder(initialSelection=" + this.initialSelection + ", assetType=" + this.assetType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpireOrder(OrderExpiryConfigModel initialSelection, AssetTypeEntity assetType) {
            super(R.id.instrumentDetailExpireOrderFragment, null);
            Intrinsics.checkNotNullParameter(initialSelection, "initialSelection");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            this.initialSelection = initialSelection;
            this.assetType = assetType;
        }

        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        public final OrderExpiryConfigModel getInitialSelection() {
            return this.initialSelection;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentDetailExpireOrderFragmentArgs.Builder(this.initialSelection, this.assetType).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Review;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "isRecurring", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Z)V", "getPortfolioType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "()Z", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Review extends TradingRouting {
        public static final int $stable = 0;
        private final boolean isRecurring;
        private final PortfolioTypeEntity portfolioType;

        public static /* synthetic */ Review copy$default(Review review, PortfolioTypeEntity portfolioTypeEntity, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioTypeEntity = review.portfolioType;
            }
            if ((i & 2) != 0) {
                z = review.isRecurring;
            }
            return review.copy(portfolioTypeEntity, z);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioTypeEntity getPortfolioType() {
            return this.portfolioType;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsRecurring() {
            return this.isRecurring;
        }

        public final Review copy(PortfolioTypeEntity portfolioType, boolean isRecurring) {
            Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
            return new Review(portfolioType, isRecurring);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            Review review = (Review) other;
            return this.portfolioType == review.portfolioType && this.isRecurring == review.isRecurring;
        }

        public int hashCode() {
            return (this.portfolioType.hashCode() * 31) + Boolean.hashCode(this.isRecurring);
        }

        public String toString() {
            return "Review(portfolioType=" + this.portfolioType + ", isRecurring=" + this.isRecurring + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Review(PortfolioTypeEntity portfolioType, boolean z) {
            super(R.id.instrumentReviewOrderFragment, null);
            Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
            this.portfolioType = portfolioType;
            this.isRecurring = z;
        }

        public final PortfolioTypeEntity getPortfolioType() {
            return this.portfolioType;
        }

        public final boolean isRecurring() {
            return this.isRecurring;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentDetailReviewOrderFragmentArgs.Builder(this.portfolioType, this.isRecurring).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Polling;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "flowType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "orderId", "", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Ljava/lang/String;)V", "getFlowType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getOrderId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Polling extends TradingRouting {
        public static final int $stable = 0;
        private final InstrumentTradingFlowTypeUI flowType;
        private final String orderId;

        public static /* synthetic */ Polling copy$default(Polling polling, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                instrumentTradingFlowTypeUI = polling.flowType;
            }
            if ((i & 2) != 0) {
                str = polling.orderId;
            }
            return polling.copy(instrumentTradingFlowTypeUI, str);
        }

        /* renamed from: component1, reason: from getter */
        public final InstrumentTradingFlowTypeUI getFlowType() {
            return this.flowType;
        }

        /* renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        public final Polling copy(InstrumentTradingFlowTypeUI flowType, String orderId) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            return new Polling(flowType, orderId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Polling)) {
                return false;
            }
            Polling polling = (Polling) other;
            return this.flowType == polling.flowType && Intrinsics.areEqual(this.orderId, polling.orderId);
        }

        public int hashCode() {
            return (this.flowType.hashCode() * 31) + this.orderId.hashCode();
        }

        public String toString() {
            return "Polling(flowType=" + this.flowType + ", orderId=" + this.orderId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Polling(InstrumentTradingFlowTypeUI flowType, String orderId) {
            super(R.id.instrumentDetailTradingPollingFragment, null);
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            this.flowType = flowType;
            this.orderId = orderId;
        }

        public final InstrumentTradingFlowTypeUI getFlowType() {
            return this.flowType;
        }

        public final String getOrderId() {
            return this.orderId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentDetailTradingPollingFragmentArgs.Builder(this.flowType, this.orderId).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$Result;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/sections/instrument/trading/model/StockDetailResultUIModel;", "stockDetail", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/StockDetailResultUIModel;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;)V", "getResult", "()Lcom/moneyfarm/sections/instrument/trading/model/StockDetailResultUIModel;", "getStockDetail", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Result extends TradingRouting {
        public static final int $stable = 8;
        private final StockDetailResultUIModel result;
        private final StockDetailUIModel stockDetail;
        private final InstrumentTradingFlowTypeUI type;

        public static /* synthetic */ Result copy$default(Result result, StockDetailResultUIModel stockDetailResultUIModel, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, int i, Object obj) {
            if ((i & 1) != 0) {
                stockDetailResultUIModel = result.result;
            }
            if ((i & 2) != 0) {
                stockDetailUIModel = result.stockDetail;
            }
            if ((i & 4) != 0) {
                instrumentTradingFlowTypeUI = result.type;
            }
            return result.copy(stockDetailResultUIModel, stockDetailUIModel, instrumentTradingFlowTypeUI);
        }

        /* renamed from: component1, reason: from getter */
        public final StockDetailResultUIModel getResult() {
            return this.result;
        }

        /* renamed from: component2, reason: from getter */
        public final StockDetailUIModel getStockDetail() {
            return this.stockDetail;
        }

        /* renamed from: component3, reason: from getter */
        public final InstrumentTradingFlowTypeUI getType() {
            return this.type;
        }

        public final Result copy(StockDetailResultUIModel result, StockDetailUIModel stockDetail, InstrumentTradingFlowTypeUI type) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(stockDetail, "stockDetail");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Result(result, stockDetail, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.result, result.result) && Intrinsics.areEqual(this.stockDetail, result.stockDetail) && this.type == result.type;
        }

        public int hashCode() {
            return (((this.result.hashCode() * 31) + this.stockDetail.hashCode()) * 31) + this.type.hashCode();
        }

        public String toString() {
            return "Result(result=" + this.result + ", stockDetail=" + this.stockDetail + ", type=" + this.type + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(StockDetailResultUIModel result, StockDetailUIModel stockDetail, InstrumentTradingFlowTypeUI type) {
            super(R.id.instrumentDetailTradingResultFragment, null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(stockDetail, "stockDetail");
            Intrinsics.checkNotNullParameter(type, "type");
            this.result = result;
            this.stockDetail = stockDetail;
            this.type = type;
        }

        public final StockDetailResultUIModel getResult() {
            return this.result;
        }

        public final StockDetailUIModel getStockDetail() {
            return this.stockDetail;
        }

        public final InstrumentTradingFlowTypeUI getType() {
            return this.type;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentDetailTradingResultFragmentArgs.Builder(this.result, this.stockDetail, this.type).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$TradingRulesInfo;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "tradingRulesModel", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;)V", "getTradingRulesModel", "()Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TradingRulesInfo extends TradingRouting {
        public static final int $stable = 8;
        private final TradingRulesUIModel.Detailed tradingRulesModel;

        public static /* synthetic */ TradingRulesInfo copy$default(TradingRulesInfo tradingRulesInfo, TradingRulesUIModel.Detailed detailed, int i, Object obj) {
            if ((i & 1) != 0) {
                detailed = tradingRulesInfo.tradingRulesModel;
            }
            return tradingRulesInfo.copy(detailed);
        }

        /* renamed from: component1, reason: from getter */
        public final TradingRulesUIModel.Detailed getTradingRulesModel() {
            return this.tradingRulesModel;
        }

        public final TradingRulesInfo copy(TradingRulesUIModel.Detailed tradingRulesModel) {
            Intrinsics.checkNotNullParameter(tradingRulesModel, "tradingRulesModel");
            return new TradingRulesInfo(tradingRulesModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TradingRulesInfo) && Intrinsics.areEqual(this.tradingRulesModel, ((TradingRulesInfo) other).tradingRulesModel);
        }

        public int hashCode() {
            return this.tradingRulesModel.hashCode();
        }

        public String toString() {
            return "TradingRulesInfo(tradingRulesModel=" + this.tradingRulesModel + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TradingRulesInfo(TradingRulesUIModel.Detailed tradingRulesModel) {
            super(R.id.tradingRulesInfoSheetFragment, null);
            Intrinsics.checkNotNullParameter(tradingRulesModel, "tradingRulesModel");
            this.tradingRulesModel = tradingRulesModel;
        }

        public final TradingRulesUIModel.Detailed getTradingRulesModel() {
            return this.tradingRulesModel;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new TradingRulesInfoSheetFragmentArgs.Builder(this.tradingRulesModel).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$OrderTypePicker;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "flowType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "config", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;)V", "getConfig", "()Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OrderTypePicker extends TradingRouting {
        public static final int $stable = 8;
        private final TradingOrderTypeConfigUIState config;
        private final InstrumentTradingFlowTypeUI flowType;

        /* renamed from: component1, reason: from getter */
        private final InstrumentTradingFlowTypeUI getFlowType() {
            return this.flowType;
        }

        public static /* synthetic */ OrderTypePicker copy$default(OrderTypePicker orderTypePicker, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, int i, Object obj) {
            if ((i & 1) != 0) {
                instrumentTradingFlowTypeUI = orderTypePicker.flowType;
            }
            if ((i & 2) != 0) {
                tradingOrderTypeConfigUIState = orderTypePicker.config;
            }
            return orderTypePicker.copy(instrumentTradingFlowTypeUI, tradingOrderTypeConfigUIState);
        }

        /* renamed from: component2, reason: from getter */
        public final TradingOrderTypeConfigUIState getConfig() {
            return this.config;
        }

        public final OrderTypePicker copy(InstrumentTradingFlowTypeUI flowType, TradingOrderTypeConfigUIState config) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Intrinsics.checkNotNullParameter(config, "config");
            return new OrderTypePicker(flowType, config);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderTypePicker)) {
                return false;
            }
            OrderTypePicker orderTypePicker = (OrderTypePicker) other;
            return this.flowType == orderTypePicker.flowType && Intrinsics.areEqual(this.config, orderTypePicker.config);
        }

        public int hashCode() {
            return (this.flowType.hashCode() * 31) + this.config.hashCode();
        }

        public String toString() {
            return "OrderTypePicker(flowType=" + this.flowType + ", config=" + this.config + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderTypePicker(InstrumentTradingFlowTypeUI flowType, TradingOrderTypeConfigUIState config) {
            super(R.id.instrumentTradingOrderTypePickerSheetFragment, null);
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            Intrinsics.checkNotNullParameter(config, "config");
            this.flowType = flowType;
            this.config = config;
        }

        public final TradingOrderTypeConfigUIState getConfig() {
            return this.config;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentTradingOrderTypePickerSheetFragmentArgs.Builder(this.flowType, this.config).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$RecurringSchedule;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;)V", "getPortfolioType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RecurringSchedule extends TradingRouting {
        public static final int $stable = 0;
        private final PortfolioTypeEntity portfolioType;

        public static /* synthetic */ RecurringSchedule copy$default(RecurringSchedule recurringSchedule, PortfolioTypeEntity portfolioTypeEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioTypeEntity = recurringSchedule.portfolioType;
            }
            return recurringSchedule.copy(portfolioTypeEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioTypeEntity getPortfolioType() {
            return this.portfolioType;
        }

        public final RecurringSchedule copy(PortfolioTypeEntity portfolioType) {
            Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
            return new RecurringSchedule(portfolioType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecurringSchedule) && this.portfolioType == ((RecurringSchedule) other).portfolioType;
        }

        public int hashCode() {
            return this.portfolioType.hashCode();
        }

        public String toString() {
            return "RecurringSchedule(portfolioType=" + this.portfolioType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecurringSchedule(PortfolioTypeEntity portfolioType) {
            super(R.id.instrumentTradingRecurringScheduleFragment, null);
            Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
            this.portfolioType = portfolioType;
        }

        public final PortfolioTypeEntity getPortfolioType() {
            return this.portfolioType;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentTradingRecurringScheduleFragmentArgs.Builder(this.portfolioType).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$RecurringOrderResult;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "uiModel", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel;)V", "getUiModel", "()Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class RecurringOrderResult extends TradingRouting {
        public static final int $stable = 0;
        private final RecurringOrderResultUIModel uiModel;

        public static /* synthetic */ RecurringOrderResult copy$default(RecurringOrderResult recurringOrderResult, RecurringOrderResultUIModel recurringOrderResultUIModel, int i, Object obj) {
            if ((i & 1) != 0) {
                recurringOrderResultUIModel = recurringOrderResult.uiModel;
            }
            return recurringOrderResult.copy(recurringOrderResultUIModel);
        }

        /* renamed from: component1, reason: from getter */
        public final RecurringOrderResultUIModel getUiModel() {
            return this.uiModel;
        }

        public final RecurringOrderResult copy(RecurringOrderResultUIModel uiModel) {
            Intrinsics.checkNotNullParameter(uiModel, "uiModel");
            return new RecurringOrderResult(uiModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecurringOrderResult) && Intrinsics.areEqual(this.uiModel, ((RecurringOrderResult) other).uiModel);
        }

        public int hashCode() {
            return this.uiModel.hashCode();
        }

        public String toString() {
            return "RecurringOrderResult(uiModel=" + this.uiModel + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecurringOrderResult(RecurringOrderResultUIModel uiModel) {
            super(R.id.instrumentTradingRecurringOrderResultFragment, null);
            Intrinsics.checkNotNullParameter(uiModel, "uiModel");
            this.uiModel = uiModel;
        }

        public final RecurringOrderResultUIModel getUiModel() {
            return this.uiModel;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentTradingRecurringOrderResultFragmentArgs.Builder(this.uiModel).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$W8Ben;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "<init>", "()V", "getBundle", "Landroid/os/Bundle;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class W8Ben extends TradingRouting {
        public static final int $stable = 0;
        public static final W8Ben INSTANCE = new W8Ben();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof W8Ben)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1918205306;
        }

        public String toString() {
            return "W8Ben";
        }

        private W8Ben() {
            super(R.id.foreignTaxFragment, null);
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentForeignTaxFragmentArgs.Builder(ForeignTaxFormActivity.ForeignTaxSource.FROM_INSTRUMENT_PAGE).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: TradingRouting.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/TradingRouting$UpdateRecurringPayment;", "Lcom/moneyfarm/sections/instrument/trading/TradingRouting;", "investmentOrders", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", "paymentOrdersWithBankInfo", "", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderWithBankAccountEntity;", "recurringPlanTotalCost", "Ljava/math/BigDecimal;", "<init>", "(Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;Ljava/util/Collection;Ljava/math/BigDecimal;)V", "getInvestmentOrders", "()Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity;", "getPaymentOrdersWithBankInfo", "()Ljava/util/Collection;", "getRecurringPlanTotalCost", "()Ljava/math/BigDecimal;", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UpdateRecurringPayment extends TradingRouting {
        public static final int $stable = 8;
        private final InvestmentOrdersEntity investmentOrders;
        private final Collection<PaymentOrderWithBankAccountEntity> paymentOrdersWithBankInfo;
        private final BigDecimal recurringPlanTotalCost;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdateRecurringPayment copy$default(UpdateRecurringPayment updateRecurringPayment, InvestmentOrdersEntity investmentOrdersEntity, Collection collection, BigDecimal bigDecimal, int i, Object obj) {
            if ((i & 1) != 0) {
                investmentOrdersEntity = updateRecurringPayment.investmentOrders;
            }
            if ((i & 2) != 0) {
                collection = updateRecurringPayment.paymentOrdersWithBankInfo;
            }
            if ((i & 4) != 0) {
                bigDecimal = updateRecurringPayment.recurringPlanTotalCost;
            }
            return updateRecurringPayment.copy(investmentOrdersEntity, collection, bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final InvestmentOrdersEntity getInvestmentOrders() {
            return this.investmentOrders;
        }

        public final Collection<PaymentOrderWithBankAccountEntity> component2() {
            return this.paymentOrdersWithBankInfo;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getRecurringPlanTotalCost() {
            return this.recurringPlanTotalCost;
        }

        public final UpdateRecurringPayment copy(InvestmentOrdersEntity investmentOrders, Collection<PaymentOrderWithBankAccountEntity> paymentOrdersWithBankInfo, BigDecimal recurringPlanTotalCost) {
            Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
            Intrinsics.checkNotNullParameter(paymentOrdersWithBankInfo, "paymentOrdersWithBankInfo");
            Intrinsics.checkNotNullParameter(recurringPlanTotalCost, "recurringPlanTotalCost");
            return new UpdateRecurringPayment(investmentOrders, paymentOrdersWithBankInfo, recurringPlanTotalCost);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateRecurringPayment)) {
                return false;
            }
            UpdateRecurringPayment updateRecurringPayment = (UpdateRecurringPayment) other;
            return Intrinsics.areEqual(this.investmentOrders, updateRecurringPayment.investmentOrders) && Intrinsics.areEqual(this.paymentOrdersWithBankInfo, updateRecurringPayment.paymentOrdersWithBankInfo) && Intrinsics.areEqual(this.recurringPlanTotalCost, updateRecurringPayment.recurringPlanTotalCost);
        }

        public int hashCode() {
            return (((this.investmentOrders.hashCode() * 31) + this.paymentOrdersWithBankInfo.hashCode()) * 31) + this.recurringPlanTotalCost.hashCode();
        }

        public String toString() {
            return "UpdateRecurringPayment(investmentOrders=" + this.investmentOrders + ", paymentOrdersWithBankInfo=" + this.paymentOrdersWithBankInfo + ", recurringPlanTotalCost=" + this.recurringPlanTotalCost + ")";
        }

        public final InvestmentOrdersEntity getInvestmentOrders() {
            return this.investmentOrders;
        }

        public final Collection<PaymentOrderWithBankAccountEntity> getPaymentOrdersWithBankInfo() {
            return this.paymentOrdersWithBankInfo;
        }

        public final BigDecimal getRecurringPlanTotalCost() {
            return this.recurringPlanTotalCost;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateRecurringPayment(InvestmentOrdersEntity investmentOrders, Collection<PaymentOrderWithBankAccountEntity> paymentOrdersWithBankInfo, BigDecimal recurringPlanTotalCost) {
            super(R.id.instrumentTradingUpdateRecurringPaymentSheetFragment, null);
            Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
            Intrinsics.checkNotNullParameter(paymentOrdersWithBankInfo, "paymentOrdersWithBankInfo");
            Intrinsics.checkNotNullParameter(recurringPlanTotalCost, "recurringPlanTotalCost");
            this.investmentOrders = investmentOrders;
            this.paymentOrdersWithBankInfo = paymentOrdersWithBankInfo;
            this.recurringPlanTotalCost = recurringPlanTotalCost;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new InstrumentTradingUpdateRecurringPaymentSheetFragmentArgs.Builder(this.investmentOrders, (PaymentOrderWithBankAccountEntity[]) this.paymentOrdersWithBankInfo.toArray(new PaymentOrderWithBankAccountEntity[0]), this.recurringPlanTotalCost).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }
}
