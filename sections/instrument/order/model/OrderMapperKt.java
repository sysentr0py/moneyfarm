package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingCancellation;
import com.moneyfarm.domain.entities.trading.TradingCostEntity;
import com.moneyfarm.domain.entities.trading.TradingCreditEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderStatusCancelEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.order.model.OrderUIModel;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.RejectionType;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.utils.MfTimeUtil;
import defpackage.isNotAttached;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: OrderMapper.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\t\u001a\n\u0010\n\u001a\u00020\t*\u00020\b\u001a\n\u0010\u000b\u001a\u00020\f*\u00020\r\u001a\u0012\u0010\u000e\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011\u001a\n\u0010\u0012\u001a\u00020\u0011*\u00020\u0013\u001a\u0012\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000f¨\u0006\u0018"}, d2 = {"toOrderUIModel", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "instrument", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "tradingCancellation", "Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "toInstrumentFlowType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "toTradingSide", "toTradingAmountType", "Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "getTypeLabel", "", "type", "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "toTradingType", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "toOrderResultUIModel", "Lcom/moneyfarm/sections/instrument/order/model/OrderResultUIModel;", "Lcom/moneyfarm/domain/entities/trading/TradingOrderStatusCancelEntity;", "side", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderMapperKt {

    /* compiled from: OrderMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[TradingSideEntity.values().length];
            try {
                iArr[TradingSideEntity.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingSideEntity.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr2[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InstrumentTradingInputTypeUI.values().length];
            try {
                iArr3[InstrumentTradingInputTypeUI.Unit.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[InstrumentTradingInputTypeUI.Amount.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TradingTypeEntity.values().length];
            try {
                iArr4[TradingTypeEntity.Market.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[TradingTypeEntity.Limit.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static final OrderUIModel toOrderUIModel(TradingOrderEntity tradingOrderEntity, DetailedInstrumentEntity instrument, TradingCancellation tradingCancellation) {
        String str;
        String str2;
        OrderUIModel.InstrumentUiModel.None none;
        RejectionType rejectionType;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(tradingOrderEntity, "<this>");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(tradingCancellation, "tradingCancellation");
        String id = tradingOrderEntity.getId();
        String portfolioId = tradingOrderEntity.getPortfolioId();
        String logo = instrument.getLogo();
        int logoPlaceholderRes = InstrumentUtilsKt.getLogoPlaceholderRes(instrument);
        String instrumentId = tradingOrderEntity.getInstrumentId();
        Date date = new Date(tradingOrderEntity.getCreatedAt());
        Long expiresOn = tradingOrderEntity.getExpiresOn();
        TradingTimeInForce timeInForce = tradingOrderEntity.getTimeInForce();
        DetailedInstrumentEntity.InstrumentPrice price = instrument.getPrice();
        Double valueOf = price != null ? Double.valueOf(price.getCurrent()) : null;
        MfTimeUtil mfTimeUtil = MfTimeUtil.INSTANCE;
        DetailedInstrumentEntity.InstrumentPrice price2 = instrument.getPrice();
        Date dateWithServerTimeStamp = mfTimeUtil.getDateWithServerTimeStamp(price2 != null ? price2.getUpdatedAt() : null);
        Double limitPrice = tradingOrderEntity.getLimitPrice();
        String name = instrument.getName();
        TradingTypeEntity type = tradingOrderEntity.getType();
        String typeLabel = getTypeLabel(instrument, tradingOrderEntity.getType());
        Double filledPrice = tradingOrderEntity.getOrderStatus().getDetails().getFilledPrice();
        double filledQuantity = tradingOrderEntity.getOrderStatus().getDetails().getFilledQuantity();
        Date dateWithServerTimeStamp2 = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(tradingOrderEntity.getOrderStatus().getDetails().getFilledDate());
        TradingAmountEntity amount = tradingOrderEntity.getAmount();
        double filledAmount = tradingOrderEntity.getOrderStatus().getDetails().getFilledAmount();
        int fractionalQuantityPrecision = instrument.getFractionalQuantityPrecision();
        OrderStatus orderResultStatus = OrderResultStatusKt.toOrderResultStatus(tradingOrderEntity.getOrderStatus().getStatus());
        boolean z = tradingOrderEntity.getType() == TradingTypeEntity.Limit;
        InstrumentTradingFlowTypeUI instrumentFlowType = toInstrumentFlowType(tradingOrderEntity.getSide());
        List<TradingCostEntity> costs = tradingOrderEntity.getOrderStatus().getCosts();
        List<TradingCreditEntity> credits = tradingOrderEntity.getOrderStatus().getCredits();
        AssetTypeEntity assetType = instrument.getAssetType();
        DetailedInstrumentEntity.Detail details = instrument.getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Certificate) {
            if (instrument.isGSachs()) {
                DetailedInstrumentEntity.Detail.Certificate certificate = (DetailedInstrumentEntity.Detail.Certificate) details;
                str = id;
                none = new OrderUIModel.InstrumentUiModel.GSBond(new Date(certificate.getIssuanceDate()), new Date(certificate.getMaturityDate()));
            } else {
                str = id;
                none = OrderUIModel.InstrumentUiModel.None.INSTANCE;
            }
            str2 = portfolioId;
        } else {
            str = id;
            if (!(details instanceof DetailedInstrumentEntity.Detail.Bond)) {
                str2 = portfolioId;
                if (!(details instanceof DetailedInstrumentEntity.Detail.Etp) && !(details instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(details instanceof DetailedInstrumentEntity.Detail.Stock) && !(details instanceof DetailedInstrumentEntity.Detail.Unknown)) {
                    throw new NoWhenBranchMatchedException();
                }
                none = OrderUIModel.InstrumentUiModel.None.INSTANCE;
            } else if (instrument.isGSachs()) {
                DetailedInstrumentEntity.Detail.Bond bond = (DetailedInstrumentEntity.Detail.Bond) details;
                str2 = portfolioId;
                none = new OrderUIModel.InstrumentUiModel.GSBond(new Date(bond.getIssuanceDate()), new Date(bond.getMaturityDate()));
            } else {
                str2 = portfolioId;
                none = new OrderUIModel.InstrumentUiModel.SecondaryMarketBond(tradingOrderEntity.getOrderStatus().getDetails().getAccruedInterest());
            }
        }
        String currency = instrument.getCurrency();
        Double fxRate = tradingOrderEntity.getFxRate();
        String rejectionReason = tradingOrderEntity.getOrderStatus().getDetails().getRejectionReason();
        RejectionType[] values = RejectionType.values();
        int length = values.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                rejectionType = null;
                break;
            }
            rejectionType = values[i3];
            RejectionType rejectionType2 = rejectionType;
            if (rejectionReason != null) {
                i = length;
                String key = rejectionType2.getKey();
                i2 = i3;
                if (StringsKt.equals(rejectionReason, key, true)) {
                    break;
                }
            } else {
                i = length;
                i2 = i3;
            }
            i3 = i2 + 1;
            length = i;
        }
        RejectionType rejectionType3 = rejectionType;
        return new OrderUIModel(str, str2, null, logo, logoPlaceholderRes, instrumentId, date, expiresOn, timeInForce, valueOf, limitPrice, name, type, typeLabel, filledPrice, orderResultStatus, z, tradingCancellation, instrumentFlowType, costs, none, assetType, currency, fxRate, dateWithServerTimeStamp, filledQuantity, dateWithServerTimeStamp2, amount, Double.valueOf(filledAmount), fractionalQuantityPrecision, credits, rejectionType3 != null ? rejectionType3.description(InstrumentUtilsKt.parseWithFractional(Double.valueOf(tradingOrderEntity.getAmount().getValue()), instrument.getFractionalQuantityPrecision())) : null, tradingOrderEntity.getOrderStatus().getTradingReservation());
    }

    public static final InstrumentTradingFlowTypeUI toInstrumentFlowType(TradingSideEntity tradingSideEntity) {
        Intrinsics.checkNotNullParameter(tradingSideEntity, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[tradingSideEntity.ordinal()];
        if (i == 1) {
            return InstrumentTradingFlowTypeUI.Buy;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return InstrumentTradingFlowTypeUI.Sell;
    }

    public static final TradingSideEntity toTradingSide(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
        Intrinsics.checkNotNullParameter(instrumentTradingFlowTypeUI, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[instrumentTradingFlowTypeUI.ordinal()];
        if (i == 1) {
            return TradingSideEntity.Buy;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TradingSideEntity.Sell;
    }

    public static final TradingAmountTypeEntity toTradingAmountType(InstrumentTradingInputTypeUI instrumentTradingInputTypeUI) {
        Intrinsics.checkNotNullParameter(instrumentTradingInputTypeUI, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$2[instrumentTradingInputTypeUI.ordinal()];
        if (i == 1) {
            return TradingAmountTypeEntity.Quantity;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return TradingAmountTypeEntity.Money;
    }

    public static final String getTypeLabel(DetailedInstrumentEntity detailedInstrumentEntity, TradingTypeEntity type) {
        String m14074getInstrumentOrderTypeMarketJxLJQgU;
        Intrinsics.checkNotNullParameter(detailedInstrumentEntity, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        if (CollectionsKt.listOf((Object[]) new AssetTypeEntity[]{AssetTypeEntity.CERTIFICATE, AssetTypeEntity.BOND}).contains(detailedInstrumentEntity.getAssetType()) && detailedInstrumentEntity.isGSachs()) {
            m14074getInstrumentOrderTypeMarketJxLJQgU = MfSSmithersKey.INSTANCE.m14075getInstrumentOrderTypeReserveJxLJQgU();
        } else {
            int i = WhenMappings.$EnumSwitchMapping$3[type.ordinal()];
            if (i == 1) {
                m14074getInstrumentOrderTypeMarketJxLJQgU = MfSSmithersKey.INSTANCE.m14074getInstrumentOrderTypeMarketJxLJQgU();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m14074getInstrumentOrderTypeMarketJxLJQgU = MfSSmithersKey.INSTANCE.m14073getInstrumentOrderTypeLimitJxLJQgU();
            }
        }
        return isNotAttached.m4toTextrcJrKQc(m14074getInstrumentOrderTypeMarketJxLJQgU, new MfSParam[0]);
    }

    public static final TradingTypeEntity toTradingType(TradingOrderTypeConfigUIState.Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if ((type instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) || Intrinsics.areEqual(type, TradingOrderTypeConfigUIState.Type.InstantOrder.INSTANCE)) {
            return TradingTypeEntity.Market;
        }
        if (Intrinsics.areEqual(type, TradingOrderTypeConfigUIState.Type.LimitOrder.INSTANCE)) {
            return TradingTypeEntity.Limit;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final OrderResultUIModel toOrderResultUIModel(TradingOrderStatusCancelEntity tradingOrderStatusCancelEntity, String side) {
        Intrinsics.checkNotNullParameter(tradingOrderStatusCancelEntity, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        return new OrderResultUIModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13989getInstrumentOrderCancelResultTitleJxLJQgU(), new MfSParam(MfSParam.Key.Status.INSTANCE, OrderResultStatusKt.toOrderResultStatus(tradingOrderStatusCancelEntity.getStatus()).getLabel()), new MfSParam(MfSParam.Key.Action.INSTANCE, side)), OrderResultStatusKt.toOrderResultStatus(tradingOrderStatusCancelEntity.getStatus()).cancelResultDescription(side), OrderResultStatusKt.toOrderResultStatus(tradingOrderStatusCancelEntity.getStatus()));
    }
}
