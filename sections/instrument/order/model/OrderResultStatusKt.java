package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.TradingCancellationStatus;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderResultStatus.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0003\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0006¨\u0006\b"}, d2 = {"toOrderResultStatus", "Lcom/moneyfarm/sections/instrument/order/model/OrderResultStatus;", "Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;", "Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;", "Lcom/moneyfarm/domain/entities/trading/TradingStatus;", "toOrderHistoryStatus", "Lcom/moneyfarm/sections/instrument/order/model/OrderHistoryStatus;", "toTradingStatus", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderResultStatusKt {

    /* compiled from: OrderResultStatus.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[TradingCancellationStatus.values().length];
            try {
                iArr[TradingCancellationStatus.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingCancellationStatus.Sent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TradingCancellationStatus.Requested.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TradingCancellationStatus.Active.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TradingCancellationStatus.Complete.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TradingCancellationStatus.Rejected.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TradingCancellationStatus.Acknowledged.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TradingStatus.values().length];
            try {
                iArr2[TradingStatus.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TradingStatus.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilled.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TradingStatus.Filled.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TradingStatus.Rejected.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TradingStatus.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[TradingStatus.MissingResource.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilledExpired.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[TradingStatus.Cancelled.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilledCancelled.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[TradingStatus.Unknown.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[OrderStatus.values().length];
            try {
                iArr3[OrderStatus.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[OrderStatus.PartiallyFilled.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[OrderStatus.Rejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[OrderStatus.PartiallyFilledExpired.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[OrderStatus.MissingResource.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[OrderStatus.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[OrderStatus.Cancelled.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[OrderStatus.PartiallyFilledCancelled.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[OrderStatus.Accepted.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[OrderStatus.Pending.ordinal()] = 10;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[OrderStatus.Unknown.ordinal()] = 11;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[OrderHistoryStatus.values().length];
            try {
                iArr4[OrderHistoryStatus.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[OrderHistoryStatus.PartiallyFilled.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr4[OrderHistoryStatus.Rejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr4[OrderHistoryStatus.Cancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr4[OrderHistoryStatus.Expired.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr4[OrderHistoryStatus.PartiallyFilledExpired.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr4[OrderHistoryStatus.PartiallyFilledCancelled.ordinal()] = 7;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr4[OrderHistoryStatus.Pending.ordinal()] = 8;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr4[OrderHistoryStatus.Accepted.ordinal()] = 9;
            } catch (NoSuchFieldError unused38) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static final OrderResultStatus toOrderResultStatus(TradingCancellationStatus tradingCancellationStatus) {
        Intrinsics.checkNotNullParameter(tradingCancellationStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[tradingCancellationStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return OrderResultStatus.Pending;
            case 5:
                return OrderResultStatus.Executed;
            case 6:
                return OrderResultStatus.Rejected;
            case 7:
                return OrderResultStatus.Accepted;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final OrderStatus toOrderResultStatus(TradingStatus tradingStatus) {
        Intrinsics.checkNotNullParameter(tradingStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[tradingStatus.ordinal()]) {
            case 1:
                return OrderStatus.Pending;
            case 2:
                return OrderStatus.Accepted;
            case 3:
                return OrderStatus.PartiallyFilled;
            case 4:
                return OrderStatus.Filled;
            case 5:
                return OrderStatus.Rejected;
            case 6:
                return OrderStatus.Expired;
            case 7:
                return OrderStatus.MissingResource;
            case 8:
                return OrderStatus.PartiallyFilledExpired;
            case 9:
                return OrderStatus.Cancelled;
            case 10:
                return OrderStatus.PartiallyFilledCancelled;
            case 11:
                return OrderStatus.Unknown;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final OrderHistoryStatus toOrderHistoryStatus(OrderStatus orderStatus) {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[orderStatus.ordinal()]) {
            case 1:
                return OrderHistoryStatus.Filled;
            case 2:
                return OrderHistoryStatus.PartiallyFilled;
            case 3:
                return OrderHistoryStatus.Rejected;
            case 4:
                return OrderHistoryStatus.PartiallyFilledExpired;
            case 5:
            case 6:
                return OrderHistoryStatus.Expired;
            case 7:
                return OrderHistoryStatus.Cancelled;
            case 8:
                return OrderHistoryStatus.PartiallyFilledCancelled;
            case 9:
                return OrderHistoryStatus.Accepted;
            case 10:
            case 11:
                return OrderHistoryStatus.Pending;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final TradingStatus toTradingStatus(OrderHistoryStatus orderHistoryStatus) {
        Intrinsics.checkNotNullParameter(orderHistoryStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$3[orderHistoryStatus.ordinal()]) {
            case 1:
                return TradingStatus.Filled;
            case 2:
                return TradingStatus.PartiallyFilled;
            case 3:
                return TradingStatus.Rejected;
            case 4:
                return TradingStatus.Cancelled;
            case 5:
                return TradingStatus.Expired;
            case 6:
                return TradingStatus.PartiallyFilledExpired;
            case 7:
                return TradingStatus.PartiallyFilledCancelled;
            case 8:
                return TradingStatus.Pending;
            case 9:
                return TradingStatus.Accepted;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
