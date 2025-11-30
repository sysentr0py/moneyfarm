package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.trading.MarketFeeType;
import com.moneyfarm.domain.entities.trading.MarketFeeTypeEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MarketFeeTypeMapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/MarketFeeTypeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/MarketFeeType;", "Lcom/moneyfarm/domain/entities/trading/MarketFeeTypeEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarketFeeTypeMapper implements Mapper<MarketFeeType, MarketFeeTypeEntity> {

    /* compiled from: MarketFeeTypeMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MarketFeeType.values().length];
            try {
                iArr[MarketFeeType.StampDuty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MarketFeeType.MyStampDuty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MarketFeeType.GBStampDuty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MarketFeeType.IEStampDuty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MarketFeeType.HKStampDuty.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MarketFeeType.GBPTMLevy.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MarketFeeType.IEIrishPTML.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MarketFeeType.ItFinancialTransactionTax.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MarketFeeType.EsFinancialTransactionTax.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MarketFeeType.FrFinancialTransactionTax.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MarketFeeType.BeStockExchangeTax012.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[MarketFeeType.BeStockExchangeTax035.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[MarketFeeType.BeStockExchangeTax132.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[MarketFeeType.ZASecurityTransferTax.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MarketFeeType.AccruedInterestWithholdingTax.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[MarketFeeType.IssueDiscountWithholdingTax.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[MarketFeeType.TradingFee.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[MarketFeeType.CurrencyConversionFee.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[MarketFeeType.AdvisoryFee.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[MarketFeeType.AccruedInterest.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public MarketFeeTypeEntity mapFrom(MarketFeeType from) {
        switch (from == null ? -1 : WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case -1:
                return MarketFeeTypeEntity.Unknown;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return MarketFeeTypeEntity.StampDuty;
            case 2:
                return MarketFeeTypeEntity.MyStampDuty;
            case 3:
                return MarketFeeTypeEntity.GBStampDuty;
            case 4:
                return MarketFeeTypeEntity.IEStampDuty;
            case 5:
                return MarketFeeTypeEntity.HKStampDuty;
            case 6:
                return MarketFeeTypeEntity.GBPTMLevy;
            case 7:
                return MarketFeeTypeEntity.IEIrishPTML;
            case 8:
                return MarketFeeTypeEntity.ItFinancialTransactionTax;
            case 9:
                return MarketFeeTypeEntity.EsFinancialTransactionTax;
            case 10:
                return MarketFeeTypeEntity.FrFinancialTransactionTax;
            case 11:
                return MarketFeeTypeEntity.BeStockExchangeTax012;
            case 12:
                return MarketFeeTypeEntity.BeStockExchangeTax035;
            case 13:
                return MarketFeeTypeEntity.BeStockExchangeTax132;
            case 14:
                return MarketFeeTypeEntity.ZASecurityTransferTax;
            case 15:
                return MarketFeeTypeEntity.AccruedInterestWithholdingTax;
            case 16:
                return MarketFeeTypeEntity.IssueDiscountWithholdingTax;
            case 17:
                return MarketFeeTypeEntity.TradingFee;
            case 18:
                return MarketFeeTypeEntity.CurrencyConversionFee;
            case 19:
                return MarketFeeTypeEntity.AdvisoryFee;
            case 20:
                return MarketFeeTypeEntity.AccruedInterest;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(MarketFeeTypeEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("This direction is not supported");
    }
}
