package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingEstimateUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingInstrumentBaseConfig;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailTradingState.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u001d\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eJ\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b#¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentDetailTradingStateUtils;", "", "<init>", "()V", "enableOnlyQuantity", "", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "enableOnlyQuantity$app_playStoreRelease", "getEstimatedTotalBasedOnPortfolioCurrency", "", "estimate", "Lcom/moneyfarm/sections/instrument/trading/model/TradingEstimateUIModel;", "getEstimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease", "availableUnitFormatted", "stockDetail", "quantity", "Ljava/math/BigDecimal;", "availableUnitFormatted$app_playStoreRelease", "availableUnit", "availableUnit$app_playStoreRelease", "minimumInvestmentLabel", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/instrument/trading/model/TradingInstrumentBaseConfig;", "minimumInvestmentLabel$app_playStoreRelease", "isUpdateRecurringOrder", "config", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", "isUpdateRecurringOrder$app_playStoreRelease", "fractionalTitle", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "fractional", "", "fractionalTitle$app_playStoreRelease", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingStateUtils {
    public static final int $stable = 0;
    public static final InstrumentDetailTradingStateUtils INSTANCE = new InstrumentDetailTradingStateUtils();

    /* compiled from: InstrumentDetailTradingState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentTradingInputTypeUI.values().length];
            try {
                iArr2[InstrumentTradingInputTypeUI.Unit.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private InstrumentDetailTradingStateUtils() {
    }

    public final boolean enableOnlyQuantity$app_playStoreRelease(StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI type) {
        Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = WhenMappings.$EnumSwitchMapping$0[stockDetailUIModel.getAssetType().ordinal()];
        if (i != 1) {
            return (i == 2 || i == 3 || i == 4 || i == 5) ? type == InstrumentTradingFlowTypeUI.Sell : type == InstrumentTradingFlowTypeUI.Sell;
        }
        return true;
    }

    public final String getEstimatedTotalBasedOnPortfolioCurrency$app_playStoreRelease(TradingEstimateUIModel estimate) {
        Intrinsics.checkNotNullParameter(estimate, "estimate");
        BigDecimal estimatePortfolioTotal = estimate.estimatePortfolioTotal();
        String formatAmount$default = estimatePortfolioTotal != null ? MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, estimatePortfolioTotal.doubleValue(), 2, true, (RoundingMode) null, I18n.INSTANCE.getCurrencyCode(I18n.INSTANCE.getPlatformData()), 8, (Object) null) : null;
        String formatAmount$default2 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, estimate.getEstimatedTotal(), false, estimate.getInstrumentCurrency(), 2, null);
        StringBuilder sb = new StringBuilder();
        if (formatAmount$default != null) {
            sb.append(formatAmount$default);
            sb.append(" = ");
        }
        sb.append(formatAmount$default2);
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15295getPortfolioAssetsInstrumentTradingEstimatedAmountJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, sb.toString()));
    }

    public final String availableUnitFormatted$app_playStoreRelease(StockDetailUIModel stockDetail, BigDecimal quantity) {
        Intrinsics.checkNotNullParameter(stockDetail, "stockDetail");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15282getPortfolioAssetsInstrumentTradingAvailableSharesJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, InstrumentUtilsKt.parseWithFractional(Double.valueOf(availableUnit$app_playStoreRelease(stockDetail, quantity).doubleValue()), stockDetail.getFractionalQuantityPrecision())));
    }

    public final BigDecimal availableUnit$app_playStoreRelease(StockDetailUIModel stockDetail, BigDecimal quantity) {
        Intrinsics.checkNotNullParameter(stockDetail, "stockDetail");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        BigDecimal subtract = new BigDecimal(stockDetail.getTradableQuantity().toString()).subtract(quantity);
        Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
        return subtract;
    }

    public final String minimumInvestmentLabel$app_playStoreRelease(TradingInstrumentBaseConfig model) {
        DetailedInstrumentEntity.Detail details;
        Double d;
        Intrinsics.checkNotNullParameter(model, "model");
        double minimumInvestment = model.getInstrument().getMinimumInvestment();
        switch (WhenMappings.$EnumSwitchMapping$0[model.getInstrument().getAssetType().ordinal()]) {
            case 1:
                DetailedInstrumentEntity detailedInstrumentEntity = model.getDetailedInstrumentEntity();
                if (detailedInstrumentEntity == null || (details = detailedInstrumentEntity.getDetails()) == null || (d = (Double) details.asBondDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingStateUtils$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        double minimumInvestmentLabel$lambda$3;
                        minimumInvestmentLabel$lambda$3 = InstrumentDetailTradingStateUtils.minimumInvestmentLabel$lambda$3((DetailedInstrumentEntity.Detail.Bond) obj);
                        return Double.valueOf(minimumInvestmentLabel$lambda$3);
                    }
                })) == null) {
                    return null;
                }
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15283getPortfolioAssetsInstrumentTradingBondMinimumJxLJQgU(), new MfSParam(MfSParam.Key.Min.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(minimumInvestment), 0, 0, 6, null)), new MfSParam(MfSParam.Key.Multiple.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(d.doubleValue()), 0, 0, 6, null)));
            case 2:
                if (minimumInvestment > 1.0d) {
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15342getPortfolioAssetsInstrumentTradingMinimumUnitsJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(minimumInvestment), 0, 0, 6, null)));
                }
                return null;
            case 3:
            case 6:
                if (minimumInvestment > 1.0d) {
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15341getPortfolioAssetsInstrumentTradingMinimumSharesJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(minimumInvestment), 0, 0, 6, null)));
                }
                return null;
            case 5:
                if (minimumInvestment > 0.0d) {
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15340getPortfolioAssetsInstrumentTradingMinimumJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, minimumInvestment, false, false, (String) null, false, 30, (Object) null)));
                }
            case 4:
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double minimumInvestmentLabel$lambda$3(DetailedInstrumentEntity.Detail.Bond it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNominalAmount();
    }

    public final boolean isUpdateRecurringOrder$app_playStoreRelease(TradingOrderTypeConfigUIState config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (config.getSelectedType() instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) && ((TradingOrderTypeConfigUIState.Type.RecurringOrder) config.getSelectedType()).getUpdate();
    }

    public final String fractionalTitle$app_playStoreRelease(InstrumentTradingInputTypeUI type, int fractional) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (WhenMappings.$EnumSwitchMapping$1[type.ordinal()] != 1) {
            return type.getLabel();
        }
        if (fractional > 0) {
            return type.getLabel();
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15311getPortfolioAssetsInstrumentTradingInputOrderQuantityJxLJQgU(), new MfSParam[0]);
    }
}
