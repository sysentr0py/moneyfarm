package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.i18n.Formatters;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentTradingUiState;
import com.moneyfarm.sections.instrument.trading.model.EtpAlert;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.InputNumericField;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: InstrumentDetailTradingState.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a¡\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"rememberUiState", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "quantity", "flowType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", "input", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "tradingRules", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel;", "isDetailed", "", "tradingEstimate", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "marketAlert", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/instrument/trading/model/MarketAlertModel;", "etpAlert", "Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;", "stockDetail", "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "validationError", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "sendOrderEnabled", "limitPrice", "limitOrderExpiry", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;Lcom/moneyfarm/domain/entities/LiveDataResult;ZLcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;Lkotlin/Pair;Lcom/moneyfarm/sections/instrument/trading/model/EtpAlert;Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;ZLjava/math/BigDecimal;Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;Landroidx/compose/runtime/Composer;II)Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingStateKt {

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x051d, code lost:
    
        if (r51.getCanTradeFxInstruments() != false) goto L165;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04e3 A[LOOP:0: B:91:0x04dd->B:93:0x04e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x050b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InstrumentTradingUiState rememberUiState(BigDecimal amount, BigDecimal quantity, InstrumentTradingFlowTypeUI flowType, TradingOrderTypeConfigUIState orderType, InstrumentTradingInputTypeUI input, LiveDataResult<TradingRulesUIModel> liveDataResult, boolean z, TradingEstimateUIModel tradingEstimateUIModel, Pair<MarketAlertModel, Boolean> pair, EtpAlert etpAlert, TradingInstrumentBaseConfig stockDetail, InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI, boolean z2, BigDecimal limitPrice, OrderExpiryConfigModel limitOrderExpiry, Composer composer, int i, int i2) {
        boolean z3;
        boolean z4;
        boolean changed;
        Object rememberedValue;
        boolean isUpdateRecurringOrder$app_playStoreRelease;
        Boolean bool;
        String formatAmount$default;
        InstrumentTradingUiState.ToolbarState toolbarState;
        String str;
        int i3;
        InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon;
        BigDecimal bigDecimal;
        Pair pair2;
        TradingRulesUIModel tradingRulesUIModel;
        Pair pair3;
        InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon2;
        int i4;
        String mo10998smithersCeaDx_A;
        boolean z5;
        int i5;
        InstrumentTradingUiState.ErrorModel errorModel;
        InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI;
        boolean z6;
        InstrumentTradingUiState.InstrumentHeading instrumentHeading;
        MarketAlertModel marketAlertModel;
        TradingOrderTypeConfigUIState.Type selectedType;
        String m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU;
        boolean z7;
        String mo10998smithersCeaDx_A2;
        String estimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease;
        String m15296getPortfolioAssetsInstrumentTradingEstimatedSharesJxLJQgU;
        TradingAmountEntity amount2;
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(stockDetail, "stockDetail");
        Intrinsics.checkNotNullParameter(limitPrice, "limitPrice");
        Intrinsics.checkNotNullParameter(limitOrderExpiry, "limitOrderExpiry");
        ComposerKt.sourceInformationMarkerStart(composer, 1858841026, "C(rememberUiState)N(amount,quantity,flowType,orderType,input,tradingRules,isDetailed,tradingEstimate,marketAlert,etpAlert,stockDetail,validationError,sendOrderEnabled,limitPrice,limitOrderExpiry)88@3923L7,89@3942L9774:InstrumentDetailTradingState.kt#ktw3la");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1858841026, i, i2, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.rememberUiState (InstrumentDetailTradingState.kt:87)");
        }
        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localSmithers);
        ComposerKt.sourceInformationMarkerEnd(composer);
        SmithersContext smithersContext = (SmithersContext) consume;
        ComposerKt.sourceInformationMarkerStart(composer, -360136944, "CC(remember):InstrumentDetailTradingState.kt#9igjgp");
        boolean changed2 = ((((i & 3670016) ^ 1572864) > 1048576 && composer.changed(z)) || (i & 1572864) == 1048576) | composer.changed(amount) | composer.changed(quantity) | composer.changed(orderType) | ((((i & 57344) ^ 24576) > 16384 && composer.changed(input.ordinal())) || (i & 24576) == 16384) | composer.changed(liveDataResult) | ((((29360128 & i) ^ 12582912) > 8388608 && composer.changed(tradingEstimateUIModel)) || (i & 12582912) == 8388608) | composer.changed(pair) | composer.changed(stockDetail) | composer.changed(instrumentAlertErrorTypeUI);
        if (((i2 & 896) ^ 384) > 256 && composer.changed(z2)) {
            z3 = changed2;
            z4 = true;
            changed = z3 | z4 | composer.changed(limitPrice) | ((((i2 & 57344) ^ 24576) <= 16384 && composer.changed(limitOrderExpiry)) || (i2 & 24576) == 16384) | composer.changed(etpAlert);
            rememberedValue = composer.rememberedValue();
            if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                isUpdateRecurringOrder$app_playStoreRelease = InstrumentDetailTradingStateUtils.INSTANCE.isUpdateRecurringOrder$app_playStoreRelease(orderType);
                boolean areEqual = Intrinsics.areEqual(orderType.getSelectedType(), TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE);
                int fractionalQuantityPrecision = stockDetail.getInstrument().getFractionalQuantityPrecision();
                String label = orderType.getSelectedType().getLabel();
                if (orderType.getSupportedTypes().size() > 1) {
                    bool = true;
                } else {
                    bool = isUpdateRecurringOrder$app_playStoreRelease ? false : null;
                }
                InstrumentTradingUiState.ToolbarState toolbarState2 = new InstrumentTradingUiState.ToolbarState(label, bool);
                TradingRecurringOrderEntity activeRecurringOrder = stockDetail.getActiveRecurringOrder();
                formatAmount$default = (activeRecurringOrder != null || (amount2 = activeRecurringOrder.getAmount()) == null) ? null : MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, amount2.getValue(), false, false, (String) null, false, 30, (Object) null);
                if (!isUpdateRecurringOrder$app_playStoreRelease) {
                    formatAmount$default = null;
                }
                if (formatAmount$default != null) {
                    toolbarState = toolbarState2;
                    str = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15394xd54f62d3(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount$default));
                } else {
                    toolbarState = toolbarState2;
                    str = null;
                }
                InstrumentTradingUiState.InstrumentHeading instrumentHeading2 = new InstrumentTradingUiState.InstrumentHeading(stockDetail.getInstrument().getNameStock(), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15315getPortfolioAssetsInstrumentTradingLatestPriceJxLJQgU(), new MfSParam[0]) + StringUtils.SPACE + stockDetail.getInstrument().getLatestPriceFormatted(), stockDetail.getInstrument().getIconUrl(), stockDetail.getInstrument().getIconPlaceholderRes(), stockDetail.getFxRateFormatted());
                i3 = WhenMappings.$EnumSwitchMapping$0[flowType.ordinal()];
                if (i3 == 1) {
                    String m15281getPortfolioAssetsInstrumentTradingAvailableJxLJQgU = MfSSmithersKey.INSTANCE.m15281getPortfolioAssetsInstrumentTradingAvailableJxLJQgU();
                    MfSParam[] mfSParamArr = new MfSParam[1];
                    MfSParam.Key.Price price = MfSParam.Key.Price.INSTANCE;
                    MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                    LiveDataResult.Success success = liveDataResult instanceof LiveDataResult.Success ? (LiveDataResult.Success) liveDataResult : null;
                    if (success == null || (tradingRulesUIModel = (TradingRulesUIModel) success.getData()) == null || (bigDecimal = tradingRulesUIModel.getAvailableForTradingCash()) == null) {
                        bigDecimal = BigDecimal.ZERO;
                    }
                    mfSParamArr[0] = new MfSParam(price, MfStringUtils.formatAmount$default(mfStringUtils, bigDecimal, false, null, 6, null));
                    boolean z8 = liveDataResult instanceof LiveDataResult.Loading;
                    shimmerTextWithIcon = new InstrumentTradingUiState.ShimmerTextWithIcon(smithersContext.mo10998smithersCeaDx_A(m15281getPortfolioAssetsInstrumentTradingAvailableJxLJQgU, mfSParamArr), z8, z);
                    pair2 = TuplesKt.to(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15288getPortfolioAssetsInstrumentTradingBuyMaxJxLJQgU(), new MfSParam[0]), Boolean.valueOf(!z8));
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InstrumentDetailTradingStateUtils instrumentDetailTradingStateUtils = InstrumentDetailTradingStateUtils.INSTANCE;
                    StockDetailUIModel instrument = stockDetail.getInstrument();
                    BigDecimal ZERO = BigDecimal.ZERO;
                    Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                    shimmerTextWithIcon = new InstrumentTradingUiState.ShimmerTextWithIcon(instrumentDetailTradingStateUtils.availableUnitFormatted$app_playStoreRelease(instrument, ZERO), false, false);
                    pair2 = TuplesKt.to(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15509getPortfolioAssetsInstrumentTradingSellMaxJxLJQgU(), new MfSParam[0]), Boolean.valueOf(!(liveDataResult instanceof LiveDataResult.Loading)));
                }
                InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon3 = shimmerTextWithIcon;
                Pair pair4 = pair2;
                if (tradingEstimateUIModel != null) {
                    AssetTypeEntity assetType = stockDetail.getInstrument().getAssetType();
                    if ((tradingEstimateUIModel instanceof TradingEstimateUIModel.ByQuantity) || (tradingEstimateUIModel instanceof TradingEstimateUIModel.Bond)) {
                        pair3 = pair4;
                        estimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease = InstrumentDetailTradingStateUtils.INSTANCE.getEstimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease(tradingEstimateUIModel);
                    } else {
                        if (!(tradingEstimateUIModel instanceof TradingEstimateUIModel.ByAmount)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        StringBuilder sb = new StringBuilder();
                        if (stockDetail.getInstrument().getAssetType() == AssetTypeEntity.MUTUAL_FUND) {
                            m15296getPortfolioAssetsInstrumentTradingEstimatedSharesJxLJQgU = MfSSmithersKey.INSTANCE.m15297getPortfolioAssetsInstrumentTradingEstimatedUnitsJxLJQgU();
                        } else {
                            m15296getPortfolioAssetsInstrumentTradingEstimatedSharesJxLJQgU = MfSSmithersKey.INSTANCE.m15296getPortfolioAssetsInstrumentTradingEstimatedSharesJxLJQgU();
                        }
                        TradingEstimateUIModel.ByAmount byAmount = (TradingEstimateUIModel.ByAmount) tradingEstimateUIModel;
                        pair3 = pair4;
                        sb.append(isNotAttached.m4toTextrcJrKQc(m15296getPortfolioAssetsInstrumentTradingEstimatedSharesJxLJQgU, new MfSParam(MfSParam.Key.Value.INSTANCE, InstrumentUtilsKt.parseWithFractional(byAmount.getQuantity(), fractionalQuantityPrecision))));
                        if (byAmount.getFxRate() != null) {
                            sb.append(StringUtils.LF);
                            sb.append(InstrumentDetailTradingStateUtils.INSTANCE.getEstimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease(tradingEstimateUIModel));
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        estimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease = sb.toString();
                    }
                    shimmerTextWithIcon2 = new InstrumentTradingUiState.ShimmerTextWithIcon(estimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease, false, assetType == AssetTypeEntity.BOND);
                } else {
                    pair3 = pair4;
                    shimmerTextWithIcon2 = null;
                }
                if (limitPrice.compareTo(BigDecimal.ZERO) > 0) {
                    i4 = 0;
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15324getPortfolioAssetsInstrumentTradingLimitOrderButtonHintJxLJQgU(), new MfSParam(MfSParam.Key.Price.INSTANCE, InstrumentUtils.formatInstrumentPrice$default(InstrumentUtils.INSTANCE, limitPrice, stockDetail.getInstrument().getAssetType(), null, 4, null)));
                } else {
                    i4 = 0;
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15293getPortfolioAssetsInstrumentTradingEditLimitOrderJxLJQgU(), new MfSParam[0]);
                }
                String str2 = areEqual ? mo10998smithersCeaDx_A : null;
                String str3 = areEqual ? smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15303getPortfolioAssetsInstrumentTradingExpiryJxLJQgU(), new MfSParam[i4]) + ": " + limitOrderExpiry.getLabel() : null;
                if (instrumentAlertErrorTypeUI != null) {
                    if (Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.NoAvailable.INSTANCE)) {
                        mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(instrumentAlertErrorTypeUI.getLabel(), new MfSParam(MfSParam.Key.Value.INSTANCE, stockDetail.getInstrument().getTradableQuantityFormatted()));
                    } else {
                        if (Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.GenericError.INSTANCE) || Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.NoFunds.INSTANCE) || Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.QuantityLessThanMinimum.INSTANCE) || Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.RecurringAmountInsufficient.INSTANCE) || Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.BondBelowMinimumAmount.INSTANCE)) {
                            z7 = true;
                            i5 = 0;
                            mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(instrumentAlertErrorTypeUI.getLabel(), new MfSParam[0]);
                        } else if (instrumentAlertErrorTypeUI instanceof InstrumentAlertErrorTypeUI.NoMultiplesAmount) {
                            mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(instrumentAlertErrorTypeUI.getLabel(), new MfSParam(MfSParam.Key.Multiple.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, ((InstrumentAlertErrorTypeUI.NoMultiplesAmount) instrumentAlertErrorTypeUI).getNominalAmount(), 0, 0, 6, null)));
                        } else {
                            if (!Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.AmountUnderValue.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            z7 = true;
                            i5 = 0;
                            mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(instrumentAlertErrorTypeUI.getLabel(), new MfSParam(MfSParam.Key.Value.INSTANCE, Formatters.CURRENCY.Simple.getSymbol()));
                        }
                        errorModel = new InstrumentTradingUiState.ErrorModel(instrumentAlertErrorTypeUI, mo10998smithersCeaDx_A2);
                        z5 = z7;
                    }
                    z7 = true;
                    i5 = 0;
                    errorModel = new InstrumentTradingUiState.ErrorModel(instrumentAlertErrorTypeUI, mo10998smithersCeaDx_A2);
                    z5 = z7;
                } else {
                    z5 = true;
                    i5 = 0;
                    errorModel = null;
                }
                EnumEntries<InstrumentTradingInputTypeUI> entries = InstrumentTradingInputTypeUI.getEntries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                for (InstrumentTradingInputTypeUI instrumentTradingInputTypeUI : entries) {
                    arrayList.add(TuplesKt.to(instrumentTradingInputTypeUI, InstrumentDetailTradingStateUtils.INSTANCE.fractionalTitle$app_playStoreRelease(instrumentTradingInputTypeUI, stockDetail.getInstrument().getFractionalQuantityPrecision())));
                }
                ArrayList arrayList2 = arrayList;
                if (orderType.getSelectedType().getRequiredInputType() == null) {
                    instrumentTradingFlowTypeUI = flowType;
                    if (!InstrumentDetailTradingStateUtils.INSTANCE.enableOnlyQuantity$app_playStoreRelease(stockDetail.getInstrument(), instrumentTradingFlowTypeUI)) {
                        z6 = z5;
                    }
                } else {
                    instrumentTradingFlowTypeUI = flowType;
                }
                z6 = i5;
                InstrumentTradingUiState.SegmentTradingMode segmentTradingMode = new InstrumentTradingUiState.SegmentTradingMode(input, arrayList2, z6);
                if (pair != null) {
                    instrumentHeading = instrumentHeading2;
                    marketAlertModel = pair.getFirst();
                } else {
                    instrumentHeading = instrumentHeading2;
                    marketAlertModel = null;
                }
                String minimumInvestmentLabel$app_playStoreRelease = instrumentTradingFlowTypeUI != InstrumentTradingFlowTypeUI.Sell ? InstrumentDetailTradingStateUtils.INSTANCE.minimumInvestmentLabel$app_playStoreRelease(stockDetail) : null;
                InstrumentTradingUiState.InputField inputField = new InstrumentTradingUiState.InputField(instrumentTradingFlowTypeUI.getLabel() + StringUtils.SPACE + stockDetail.getInstrument().getNameStock(), amount, quantity, InputNumericField.InputFieldSpec.Amount.INSTANCE, new InputNumericField.InputFieldSpec.NumericFractional(fractionalQuantityPrecision));
                Object first = pair3.getFirst();
                String str4 = (String) (orderType.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder ? null : first);
                boolean booleanValue = ((Boolean) pair3.getSecond()).booleanValue();
                selectedType = orderType.getSelectedType();
                if (!Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE) || Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
                    m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU = MfSSmithersKey.INSTANCE.m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU();
                } else {
                    if (!(selectedType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!((TradingOrderTypeConfigUIState.Type.RecurringOrder) orderType.getSelectedType()).getUpdate()) {
                        m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU = MfSSmithersKey.INSTANCE.m15285getPortfolioAssetsInstrumentTradingButtonScheduleOrderJxLJQgU();
                    } else {
                        m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU = MfSSmithersKey.INSTANCE.m15286getPortfolioAssetsInstrumentTradingButtonUpdateOrderJxLJQgU();
                    }
                }
                rememberedValue = new InstrumentTradingUiState(toolbarState, str, marketAlertModel, etpAlert, instrumentHeading, segmentTradingMode, minimumInvestmentLabel$app_playStoreRelease, shimmerTextWithIcon3, shimmerTextWithIcon2, errorModel, inputField, str2, str3, str4, booleanValue, smithersContext.mo10998smithersCeaDx_A(m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU, new MfSParam[i5]), z2);
                composer.updateRememberedValue(rememberedValue);
            }
            InstrumentTradingUiState instrumentTradingUiState = (InstrumentTradingUiState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return instrumentTradingUiState;
        }
        z3 = changed2;
        if ((i2 & 384) != 256) {
            z4 = false;
            changed = z3 | z4 | composer.changed(limitPrice) | ((((i2 & 57344) ^ 24576) <= 16384 && composer.changed(limitOrderExpiry)) || (i2 & 24576) == 16384) | composer.changed(etpAlert);
            rememberedValue = composer.rememberedValue();
            if (!changed) {
            }
            isUpdateRecurringOrder$app_playStoreRelease = InstrumentDetailTradingStateUtils.INSTANCE.isUpdateRecurringOrder$app_playStoreRelease(orderType);
            boolean areEqual2 = Intrinsics.areEqual(orderType.getSelectedType(), TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE);
            int fractionalQuantityPrecision2 = stockDetail.getInstrument().getFractionalQuantityPrecision();
            String label2 = orderType.getSelectedType().getLabel();
            if (orderType.getSupportedTypes().size() > 1) {
            }
            InstrumentTradingUiState.ToolbarState toolbarState22 = new InstrumentTradingUiState.ToolbarState(label2, bool);
            TradingRecurringOrderEntity activeRecurringOrder2 = stockDetail.getActiveRecurringOrder();
            if (activeRecurringOrder2 != null) {
            }
            if (!isUpdateRecurringOrder$app_playStoreRelease) {
            }
            if (formatAmount$default != null) {
            }
            InstrumentTradingUiState.InstrumentHeading instrumentHeading22 = new InstrumentTradingUiState.InstrumentHeading(stockDetail.getInstrument().getNameStock(), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15315getPortfolioAssetsInstrumentTradingLatestPriceJxLJQgU(), new MfSParam[0]) + StringUtils.SPACE + stockDetail.getInstrument().getLatestPriceFormatted(), stockDetail.getInstrument().getIconUrl(), stockDetail.getInstrument().getIconPlaceholderRes(), stockDetail.getFxRateFormatted());
            i3 = WhenMappings.$EnumSwitchMapping$0[flowType.ordinal()];
            if (i3 == 1) {
            }
            InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon32 = shimmerTextWithIcon;
            Pair pair42 = pair2;
            if (tradingEstimateUIModel != null) {
            }
            if (limitPrice.compareTo(BigDecimal.ZERO) > 0) {
            }
            if (areEqual2) {
            }
            if (areEqual2) {
            }
            if (instrumentAlertErrorTypeUI != null) {
            }
            EnumEntries<InstrumentTradingInputTypeUI> entries2 = InstrumentTradingInputTypeUI.getEntries();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
            while (r1.hasNext()) {
            }
            ArrayList arrayList22 = arrayList3;
            if (orderType.getSelectedType().getRequiredInputType() == null) {
            }
            z6 = i5;
            InstrumentTradingUiState.SegmentTradingMode segmentTradingMode2 = new InstrumentTradingUiState.SegmentTradingMode(input, arrayList22, z6);
            if (pair != null) {
            }
            if (instrumentTradingFlowTypeUI != InstrumentTradingFlowTypeUI.Sell) {
            }
            InstrumentTradingUiState.InputField inputField2 = new InstrumentTradingUiState.InputField(instrumentTradingFlowTypeUI.getLabel() + StringUtils.SPACE + stockDetail.getInstrument().getNameStock(), amount, quantity, InputNumericField.InputFieldSpec.Amount.INSTANCE, new InputNumericField.InputFieldSpec.NumericFractional(fractionalQuantityPrecision2));
            Object first2 = pair3.getFirst();
            String str42 = (String) (orderType.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder ? null : first2);
            boolean booleanValue2 = ((Boolean) pair3.getSecond()).booleanValue();
            selectedType = orderType.getSelectedType();
            if (!Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
            }
            m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU = MfSSmithersKey.INSTANCE.m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU();
            rememberedValue = new InstrumentTradingUiState(toolbarState, str, marketAlertModel, etpAlert, instrumentHeading, segmentTradingMode2, minimumInvestmentLabel$app_playStoreRelease, shimmerTextWithIcon32, shimmerTextWithIcon2, errorModel, inputField2, str2, str3, str42, booleanValue2, smithersContext.mo10998smithersCeaDx_A(m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU, new MfSParam[i5]), z2);
            composer.updateRememberedValue(rememberedValue);
            InstrumentTradingUiState instrumentTradingUiState2 = (InstrumentTradingUiState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return instrumentTradingUiState2;
        }
        z4 = true;
        changed = z3 | z4 | composer.changed(limitPrice) | ((((i2 & 57344) ^ 24576) <= 16384 && composer.changed(limitOrderExpiry)) || (i2 & 24576) == 16384) | composer.changed(etpAlert);
        rememberedValue = composer.rememberedValue();
        if (!changed) {
        }
        isUpdateRecurringOrder$app_playStoreRelease = InstrumentDetailTradingStateUtils.INSTANCE.isUpdateRecurringOrder$app_playStoreRelease(orderType);
        boolean areEqual22 = Intrinsics.areEqual(orderType.getSelectedType(), TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE);
        int fractionalQuantityPrecision22 = stockDetail.getInstrument().getFractionalQuantityPrecision();
        String label22 = orderType.getSelectedType().getLabel();
        if (orderType.getSupportedTypes().size() > 1) {
        }
        InstrumentTradingUiState.ToolbarState toolbarState222 = new InstrumentTradingUiState.ToolbarState(label22, bool);
        TradingRecurringOrderEntity activeRecurringOrder22 = stockDetail.getActiveRecurringOrder();
        if (activeRecurringOrder22 != null) {
        }
        if (!isUpdateRecurringOrder$app_playStoreRelease) {
        }
        if (formatAmount$default != null) {
        }
        InstrumentTradingUiState.InstrumentHeading instrumentHeading222 = new InstrumentTradingUiState.InstrumentHeading(stockDetail.getInstrument().getNameStock(), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15315getPortfolioAssetsInstrumentTradingLatestPriceJxLJQgU(), new MfSParam[0]) + StringUtils.SPACE + stockDetail.getInstrument().getLatestPriceFormatted(), stockDetail.getInstrument().getIconUrl(), stockDetail.getInstrument().getIconPlaceholderRes(), stockDetail.getFxRateFormatted());
        i3 = WhenMappings.$EnumSwitchMapping$0[flowType.ordinal()];
        if (i3 == 1) {
        }
        InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon322 = shimmerTextWithIcon;
        Pair pair422 = pair2;
        if (tradingEstimateUIModel != null) {
        }
        if (limitPrice.compareTo(BigDecimal.ZERO) > 0) {
        }
        if (areEqual22) {
        }
        if (areEqual22) {
        }
        if (instrumentAlertErrorTypeUI != null) {
        }
        EnumEntries<InstrumentTradingInputTypeUI> entries22 = InstrumentTradingInputTypeUI.getEntries();
        ArrayList arrayList32 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries22, 10));
        while (r1.hasNext()) {
        }
        ArrayList arrayList222 = arrayList32;
        if (orderType.getSelectedType().getRequiredInputType() == null) {
        }
        z6 = i5;
        InstrumentTradingUiState.SegmentTradingMode segmentTradingMode22 = new InstrumentTradingUiState.SegmentTradingMode(input, arrayList222, z6);
        if (pair != null) {
        }
        if (instrumentTradingFlowTypeUI != InstrumentTradingFlowTypeUI.Sell) {
        }
        InstrumentTradingUiState.InputField inputField22 = new InstrumentTradingUiState.InputField(instrumentTradingFlowTypeUI.getLabel() + StringUtils.SPACE + stockDetail.getInstrument().getNameStock(), amount, quantity, InputNumericField.InputFieldSpec.Amount.INSTANCE, new InputNumericField.InputFieldSpec.NumericFractional(fractionalQuantityPrecision22));
        Object first22 = pair3.getFirst();
        String str422 = (String) (orderType.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder ? null : first22);
        boolean booleanValue22 = ((Boolean) pair3.getSecond()).booleanValue();
        selectedType = orderType.getSelectedType();
        if (!Intrinsics.areEqual(selectedType, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
        }
        m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU = MfSSmithersKey.INSTANCE.m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU();
        rememberedValue = new InstrumentTradingUiState(toolbarState, str, marketAlertModel, etpAlert, instrumentHeading, segmentTradingMode22, minimumInvestmentLabel$app_playStoreRelease, shimmerTextWithIcon322, shimmerTextWithIcon2, errorModel, inputField22, str2, str3, str422, booleanValue22, smithersContext.mo10998smithersCeaDx_A(m15284getPortfolioAssetsInstrumentTradingButtonReviewOrderJxLJQgU, new MfSParam[i5]), z2);
        composer.updateRememberedValue(rememberedValue);
        InstrumentTradingUiState instrumentTradingUiState22 = (InstrumentTradingUiState) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return instrumentTradingUiState22;
    }
}
