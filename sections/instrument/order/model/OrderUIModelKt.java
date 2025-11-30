package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import defpackage.isNotAttached;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: OrderUIModel.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\b\u001a\n\u0010\t\u001a\u00020\n*\u00020\u0004¨\u0006\u000b"}, d2 = {"formatAmountByTypeFlow", "", "", "side", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "showSymbol", "", "orderSubTitle", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "pendingOrderValueLabelColor", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderUIModelKt {

    /* compiled from: OrderUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TradingAmountTypeEntity.values().length];
            try {
                iArr[TradingAmountTypeEntity.Quantity.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingAmountTypeEntity.Money.ordinal()] = 2;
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
        }
    }

    static /* synthetic */ String formatAmountByTypeFlow$default(double d, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return formatAmountByTypeFlow(d, instrumentTradingFlowTypeUI, z);
    }

    public static final String formatAmountByTypeFlow(double d, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, boolean z) {
        if (z) {
            return instrumentTradingFlowTypeUI.toSideSymbol() + StringUtils.SPACE + MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, false, false, (String) null, false, 30, (Object) null);
        }
        return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, false, false, (String) null, false, 30, (Object) null);
    }

    public static final String orderSubTitle(OrderUIModel orderUIModel) {
        Intrinsics.checkNotNullParameter(orderUIModel, "<this>");
        String formatInstrumentPrice = InstrumentUtils.INSTANCE.formatInstrumentPrice(Double.valueOf(orderUIModel.price()), orderUIModel.getAssetType(), orderUIModel.getCurrency());
        if (orderUIModel.getStatus() != OrderStatus.Rejected && orderUIModel.getStatus() != OrderStatus.Expired && orderUIModel.getStatus() != OrderStatus.Cancelled) {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15748getPortfolioPendingOrdersOrderInfoJxLJQgU(), new MfSParam(MfSParam.Key.Type.INSTANCE, orderUIModel.getSide().getLabel()), new MfSParam(MfSParam.Key.Quantity.INSTANCE, OrderUIModel.quantityFormatted$default(orderUIModel, false, 1, null)), new MfSParam(MfSParam.Key.Value.INSTANCE, formatInstrumentPrice));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[orderUIModel.getAmount().getType().ordinal()];
        if (i == 1) {
            String m15751x7b5bb7d4 = MfSSmithersKey.INSTANCE.m15751x7b5bb7d4();
            MfSParam.Key.OrderType orderType = MfSParam.Key.OrderType.INSTANCE;
            String lowerCase = isNotAttached.m4toTextrcJrKQc(orderUIModel.getSide().getLabelKey(), new MfSParam[0]).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return isNotAttached.m4toTextrcJrKQc(m15751x7b5bb7d4, new MfSParam(orderType, lowerCase), new MfSParam(MfSParam.Key.Quantity.INSTANCE, OrderUIModel.quantityFormatted$default(orderUIModel, false, 1, null)));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String m15750getPortfolioPendingOrdersTableCellOrderInfoDeletedAmountJxLJQgU = MfSSmithersKey.INSTANCE.m15750getPortfolioPendingOrdersTableCellOrderInfoDeletedAmountJxLJQgU();
        MfSParam.Key.OrderType orderType2 = MfSParam.Key.OrderType.INSTANCE;
        String lowerCase2 = isNotAttached.m4toTextrcJrKQc(orderUIModel.getSide().getLabelKey(), new MfSParam[0]).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return isNotAttached.m4toTextrcJrKQc(m15750getPortfolioPendingOrdersTableCellOrderInfoDeletedAmountJxLJQgU, new MfSParam(orderType2, lowerCase2), new MfSParam(MfSParam.Key.Amount.INSTANCE, formatInstrumentPrice));
    }

    public static final int pendingOrderValueLabelColor(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
        Intrinsics.checkNotNullParameter(instrumentTradingFlowTypeUI, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[instrumentTradingFlowTypeUI.ordinal()];
        if (i == 1) {
            return R.color.TextLabelRegular;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return R.color.TextParagraphLighter;
    }
}
