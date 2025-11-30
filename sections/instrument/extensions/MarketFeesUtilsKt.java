package com.moneyfarm.sections.instrument.extensions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.MarketFeeTypeEntity;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.order.model.OrderStatus;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MarketFeesUtils.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001d\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0002¨\u0006\n"}, d2 = {"toTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "orderStatus", "Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;", "(Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;)Ljava/lang/String;", "toInfo", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "order", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MarketFeesUtilsKt {

    /* compiled from: MarketFeesUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MarketFeeTypeEntity.values().length];
            try {
                iArr[MarketFeeTypeEntity.StampDuty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MarketFeeTypeEntity.MyStampDuty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MarketFeeTypeEntity.GBStampDuty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MarketFeeTypeEntity.IEStampDuty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MarketFeeTypeEntity.HKStampDuty.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MarketFeeTypeEntity.GBPTMLevy.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MarketFeeTypeEntity.IEIrishPTML.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MarketFeeTypeEntity.ItFinancialTransactionTax.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MarketFeeTypeEntity.EsFinancialTransactionTax.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MarketFeeTypeEntity.FrFinancialTransactionTax.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MarketFeeTypeEntity.BeStockExchangeTax012.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[MarketFeeTypeEntity.BeStockExchangeTax035.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[MarketFeeTypeEntity.BeStockExchangeTax132.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[MarketFeeTypeEntity.ZASecurityTransferTax.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MarketFeeTypeEntity.AccruedInterest.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[MarketFeeTypeEntity.AdvisoryFee.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[MarketFeeTypeEntity.CurrencyConversionFee.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[MarketFeeTypeEntity.TradingFee.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[MarketFeeTypeEntity.Unknown.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[MarketFeeTypeEntity.AccruedInterestWithholdingTax.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[MarketFeeTypeEntity.IssueDiscountWithholdingTax.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toTitle(MarketFeeTypeEntity marketFeeTypeEntity, OrderStatus orderStatus) {
        Intrinsics.checkNotNullParameter(marketFeeTypeEntity, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[marketFeeTypeEntity.ordinal()]) {
            case 1:
                return MfSSmithersKey.INSTANCE.m17352getTaxUkStampOfDutyJxLJQgU();
            case 2:
                return MfSSmithersKey.INSTANCE.m17350getTaxMyStampOfDutyJxLJQgU();
            case 3:
                return MfSSmithersKey.INSTANCE.m17352getTaxUkStampOfDutyJxLJQgU();
            case 4:
                return MfSSmithersKey.INSTANCE.m17333getTaxIeStampOfDutyJxLJQgU();
            case 5:
                return MfSSmithersKey.INSTANCE.m17332getTaxHkgStampOfDutyJxLJQgU();
            case 6:
                return MfSSmithersKey.INSTANCE.m17353getTaxUkptmLevyJxLJQgU();
            case 7:
                return MfSSmithersKey.INSTANCE.m17334getTaxIeptmLevyJxLJQgU();
            case 8:
                return MfSSmithersKey.INSTANCE.m17335getTaxItFTTtaxationJxLJQgU();
            case 9:
                return MfSSmithersKey.INSTANCE.m17330getTaxEsFTTtaxationJxLJQgU();
            case 10:
                return MfSSmithersKey.INSTANCE.m17331getTaxFrFTTtaxationJxLJQgU();
            case 11:
                return MfSSmithersKey.INSTANCE.m17327getTaxBeStockEchange012JxLJQgU();
            case 12:
                return MfSSmithersKey.INSTANCE.m17328getTaxBeStockEchange035JxLJQgU();
            case 13:
                return MfSSmithersKey.INSTANCE.m17329getTaxBeStockEchange132JxLJQgU();
            case 14:
                return MfSSmithersKey.INSTANCE.m17351getTaxSaSecurityTransferTaxJxLJQgU();
            case 15:
                return MfSSmithersKey.INSTANCE.m17326getTaxAccruedInterestJxLJQgU();
            case 16:
                return MfSSmithersKey.INSTANCE.m13167getCertificateBuyPageReviewAdvisoryFeeJxLJQgU();
            case 17:
                if (orderStatus == OrderStatus.Filled) {
                    return MfSSmithersKey.INSTANCE.m14001getInstrumentOrderFxRateFeesJxLJQgU();
                }
                return MfSSmithersKey.INSTANCE.m14002getInstrumentOrderFxRateFeesEstJxLJQgU();
            case 18:
            case 19:
                return MfSSmithersKey.INSTANCE.m13997getInstrumentOrderFeesJxLJQgU();
            case 20:
            case 21:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ String toTitle$default(MarketFeeTypeEntity marketFeeTypeEntity, OrderStatus orderStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            orderStatus = null;
        }
        return toTitle(marketFeeTypeEntity, orderStatus);
    }

    public static final TradingInfoModalUIModel toInfo(MarketFeeTypeEntity marketFeeTypeEntity) {
        Intrinsics.checkNotNullParameter(marketFeeTypeEntity, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[marketFeeTypeEntity.ordinal()];
        if (i == 1) {
            return TradingInfoModalUIModel.UKStampOfDuty.INSTANCE;
        }
        if (i == 6) {
            return TradingInfoModalUIModel.UKptmLevy.INSTANCE;
        }
        if (i == 3) {
            return TradingInfoModalUIModel.UKStampOfDuty.INSTANCE;
        }
        if (i == 4) {
            return TradingInfoModalUIModel.IEStampOfDuty.INSTANCE;
        }
        switch (i) {
            case 8:
                return TradingInfoModalUIModel.ITFTT.INSTANCE;
            case 9:
                return TradingInfoModalUIModel.ESFTT.INSTANCE;
            case 10:
                return TradingInfoModalUIModel.FRFTT.INSTANCE;
            default:
                switch (i) {
                    case 15:
                        return TradingInfoModalUIModel.AccruedInterestCost.INSTANCE;
                    case 16:
                        return TradingInfoModalUIModel.AdvisoryFee.INSTANCE;
                    case 17:
                        return TradingInfoModalUIModel.CurrencyConversionFee.INSTANCE;
                    default:
                        return null;
                }
        }
    }

    public static final int order(MarketFeeTypeEntity marketFeeTypeEntity) {
        Intrinsics.checkNotNullParameter(marketFeeTypeEntity, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[marketFeeTypeEntity.ordinal()]) {
            case 1:
            case 3:
                return 3;
            case 2:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                return 5;
            case 6:
                return 4;
            case 15:
                return 1;
            case 18:
                return 6;
            case 20:
            case 21:
                return 2;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
