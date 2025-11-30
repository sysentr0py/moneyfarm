package com.moneyfarm.sections.instrument.trading.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RejectionType.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u001f\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/RejectionType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "LimitPriceTooFar", "NoCashAvailable", "NoAssetsAvailable", "ExchangeClosed", "IncorrectQuantity", "InvalidPriceIncrement", "OrderExceedsLimit", "PriceExceedsCurrentPriceBand", "StaleOrder", "TooLateToEnter", "UnknownSymbol", "UnsupportedOrderCharacteristic", "AmountBelowMinimumLotSize", "AmountNotInLotSize", "InsufficientCash", "InsufficientCashOvernightAddOn", "InvalidExpiryTime", "InvalidOrderDurationCombination", "MarketClosed", "OrderTypeNotSupported", "PriceNotInTickSizeIncrements", "TooFarFromMarket", "description", "value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RejectionType implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RejectionType[] $VALUES;
    private final String key;
    public static final RejectionType LimitPriceTooFar = new RejectionType("LimitPriceTooFar", 0, "limit-price-too-far-from-market");
    public static final RejectionType NoCashAvailable = new RejectionType("NoCashAvailable", 1, "not-enough-cash-available");
    public static final RejectionType NoAssetsAvailable = new RejectionType("NoAssetsAvailable", 2, "not-enough-assets-available");
    public static final RejectionType ExchangeClosed = new RejectionType("ExchangeClosed", 3, "exchange-closed");
    public static final RejectionType IncorrectQuantity = new RejectionType("IncorrectQuantity", 4, "incorrect-quantity");
    public static final RejectionType InvalidPriceIncrement = new RejectionType("InvalidPriceIncrement", 5, "invalid-price-increment");
    public static final RejectionType OrderExceedsLimit = new RejectionType("OrderExceedsLimit", 6, "order-exceeds-limit");
    public static final RejectionType PriceExceedsCurrentPriceBand = new RejectionType("PriceExceedsCurrentPriceBand", 7, "price-exceeds-current-price-band");
    public static final RejectionType StaleOrder = new RejectionType("StaleOrder", 8, "stale-order");
    public static final RejectionType TooLateToEnter = new RejectionType("TooLateToEnter", 9, "too-late-to-enter");
    public static final RejectionType UnknownSymbol = new RejectionType("UnknownSymbol", 10, "unknown-symbol");
    public static final RejectionType UnsupportedOrderCharacteristic = new RejectionType("UnsupportedOrderCharacteristic", 11, "unsupported-order-characteristic");
    public static final RejectionType AmountBelowMinimumLotSize = new RejectionType("AmountBelowMinimumLotSize", 12, "amount-below-minimum-lot-size");
    public static final RejectionType AmountNotInLotSize = new RejectionType("AmountNotInLotSize", 13, "amount-not-in-lot-size");
    public static final RejectionType InsufficientCash = new RejectionType("InsufficientCash", 14, "insufficient-cash");
    public static final RejectionType InsufficientCashOvernightAddOn = new RejectionType("InsufficientCashOvernightAddOn", 15, "insufficient-cash-overnight-add-on");
    public static final RejectionType InvalidExpiryTime = new RejectionType("InvalidExpiryTime", 16, "invalid-expiry-time");
    public static final RejectionType InvalidOrderDurationCombination = new RejectionType("InvalidOrderDurationCombination", 17, "invalid-order-duration-combination");
    public static final RejectionType MarketClosed = new RejectionType("MarketClosed", 18, "market-closed");
    public static final RejectionType OrderTypeNotSupported = new RejectionType("OrderTypeNotSupported", 19, "order-type-not-supported");
    public static final RejectionType PriceNotInTickSizeIncrements = new RejectionType("PriceNotInTickSizeIncrements", 20, "price-not-in-tick-size-increments");
    public static final RejectionType TooFarFromMarket = new RejectionType("TooFarFromMarket", 21, "too-far-from-market");

    /* compiled from: RejectionType.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RejectionType.values().length];
            try {
                iArr[RejectionType.LimitPriceTooFar.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RejectionType.NoCashAvailable.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RejectionType.NoAssetsAvailable.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RejectionType.ExchangeClosed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RejectionType.IncorrectQuantity.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RejectionType.InvalidPriceIncrement.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RejectionType.OrderExceedsLimit.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RejectionType.PriceExceedsCurrentPriceBand.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RejectionType.StaleOrder.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RejectionType.TooLateToEnter.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[RejectionType.UnknownSymbol.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[RejectionType.UnsupportedOrderCharacteristic.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[RejectionType.AmountBelowMinimumLotSize.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[RejectionType.AmountNotInLotSize.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[RejectionType.InsufficientCash.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[RejectionType.InsufficientCashOvernightAddOn.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[RejectionType.InvalidExpiryTime.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[RejectionType.InvalidOrderDurationCombination.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[RejectionType.MarketClosed.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[RejectionType.OrderTypeNotSupported.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[RejectionType.PriceNotInTickSizeIncrements.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[RejectionType.TooFarFromMarket.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ RejectionType[] $values() {
        return new RejectionType[]{LimitPriceTooFar, NoCashAvailable, NoAssetsAvailable, ExchangeClosed, IncorrectQuantity, InvalidPriceIncrement, OrderExceedsLimit, PriceExceedsCurrentPriceBand, StaleOrder, TooLateToEnter, UnknownSymbol, UnsupportedOrderCharacteristic, AmountBelowMinimumLotSize, AmountNotInLotSize, InsufficientCash, InsufficientCashOvernightAddOn, InvalidExpiryTime, InvalidOrderDurationCombination, MarketClosed, OrderTypeNotSupported, PriceNotInTickSizeIncrements, TooFarFromMarket};
    }

    public static EnumEntries<RejectionType> getEntries() {
        return $ENTRIES;
    }

    public static RejectionType valueOf(String str) {
        return (RejectionType) Enum.valueOf(RejectionType.class, str);
    }

    public static RejectionType[] values() {
        return (RejectionType[]) $VALUES.clone();
    }

    private RejectionType(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        RejectionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String description(String value) {
        String m15440xeae6c125;
        MfS.Companion companion = MfS.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15440xeae6c125();
                break;
            case 2:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15435x4a3e15c0();
                break;
            case 3:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15434xea974050();
                break;
            case 4:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15425x17c42d71();
                break;
            case 5:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15426xe50b191a();
                break;
            case 6:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15431xa27e3cc7();
                break;
            case 7:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15436x3fe141f4();
                break;
            case 8:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15438xdbf58a0d();
                break;
            case 9:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15439x5d358b37();
                break;
            case 10:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15442x338c09a5();
                break;
            case 11:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15443x6cb91c4c();
                break;
            case 12:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15444xb9cf78fa();
                break;
            case 13:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15423x97a7182();
                break;
            case 14:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15424xd3351353();
                break;
            case 15:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15427x3ed1efd8();
                break;
            case 16:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15428xd3ea9258();
                break;
            case 17:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15430x2734aec1();
                break;
            case 18:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15429x3cc2e626();
                break;
            case 19:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15433xc0ebdaca();
                break;
            case 20:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15437x3bfa2bad();
                break;
            case 21:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15432xf0b4501f();
                break;
            case 22:
                m15440xeae6c125 = MfSSmithersKey.INSTANCE.m15441x371950b();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return companion.m12700smithersCeaDx_A(m15440xeae6c125, new MfSParam(MfSParam.Key.Quantity.INSTANCE, value));
    }
}
