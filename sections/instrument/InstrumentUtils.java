package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import defpackage.isNotAttached;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentUtils.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\t\u001a\u00020\b*\u00020\nJ\n\u0010\u000b\u001a\u00020\b*\u00020\fJ\n\u0010\t\u001a\u00020\b*\u00020\rJ\f\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u000eJ\n\u0010\t\u001a\u00020\b*\u00020\u000fJ\"\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\bJ.\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\bJ\"\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentUtils;", "", "<init>", "()V", "PERCENTAGE_BASED_INSTRUMENT_PRICE_DECIMALS", "", "CURRENCY_BASED_INSTRUMENT_PRICE_DECIMALS", "INSTRUMENT_VALUE_PLACEHOLDER", "", "toDescription", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getAssetTypeDescription", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "formatInstrumentPrice", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "assetType", "currencyCode", "formatCurrencyBasedInstrumentPrice", "minDecimals", "maxDecimals", "formatPercentageBasedInstrumentPrice", "percentage", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentUtils {
    public static final int $stable = 0;
    public static final int CURRENCY_BASED_INSTRUMENT_PRICE_DECIMALS = 4;
    public static final InstrumentUtils INSTANCE = new InstrumentUtils();
    public static final String INSTRUMENT_VALUE_PLACEHOLDER = "-";
    private static final int PERCENTAGE_BASED_INSTRUMENT_PRICE_DECIMALS = 2;

    /* compiled from: InstrumentUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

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
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DetailedInstrumentEntity.EtpType.values().length];
            try {
                iArr2[DetailedInstrumentEntity.EtpType.NOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[DetailedInstrumentEntity.EtpType.COMMODITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[DetailedInstrumentEntity.EtpType.FUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DetailedInstrumentEntity.BondDayCountConvention.values().length];
            try {
                iArr3[DetailedInstrumentEntity.BondDayCountConvention.CONV_30_360.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[DetailedInstrumentEntity.BondDayCountConvention.CONV_30E_360.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[DetailedInstrumentEntity.BondDayCountConvention.CONV_ACT_ACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[DetailedInstrumentEntity.BondDayCountConvention.CONV_ACT_360.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[DetailedInstrumentEntity.BondDayCountConvention.CONV_ACT_365.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[DetailedInstrumentEntity.BondDayCountConvention.CONV_1_1.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[DetailedInstrumentEntity.InterestType.values().length];
            try {
                iArr4[DetailedInstrumentEntity.InterestType.ShortTermDiscount.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[DetailedInstrumentEntity.InterestType.FixedRate.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[DetailedInstrumentEntity.InterestType.ZeroCoupon.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[DetailedInstrumentEntity.InterestType.FloatingRate.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[DetailedInstrumentEntity.InterestType.StepReset.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[DetailedInstrumentEntity.InterestType.IndexLinked.ordinal()] = 6;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[DetailedInstrumentEntity.InterestType.Unknown.ordinal()] = 7;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[DetailedInstrumentEntity.DateFrequency.values().length];
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.YEARLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.SEMIANNUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.BIENNIALLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.QUARTERLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.THRICE_ANNUALLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.MONTHLY.ordinal()] = 6;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.SEMIMONTHLY.ordinal()] = 7;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.BIMONTHLY.ordinal()] = 8;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.WEEKLY.ordinal()] = 9;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.DAILY.ordinal()] = 10;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr5[DetailedInstrumentEntity.DateFrequency.UNKNOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused34) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    private InstrumentUtils() {
    }

    public final String toDescription(AssetTypeEntity assetTypeEntity) {
        Intrinsics.checkNotNullParameter(assetTypeEntity, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[assetTypeEntity.ordinal()]) {
            case 1:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13956getInstrumentAssetTypeBondNameJxLJQgU(), new MfSParam[0]);
            case 2:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13959getInstrumentAssetTypeEtfNameJxLJQgU(), new MfSParam[0]);
            case 3:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13957getInstrumentAssetTypeCertificateNameJxLJQgU(), new MfSParam[0]);
            case 4:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13961getInstrumentAssetTypeMutualFundNameJxLJQgU(), new MfSParam[0]);
            case 5:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13962getInstrumentAssetTypeRightNameJxLJQgU(), new MfSParam[0]);
            case 6:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13963getInstrumentAssetTypeStockNameJxLJQgU(), new MfSParam[0]);
            case 7:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getAssetTypeDescription(DetailedInstrumentEntity detailedInstrumentEntity) {
        Intrinsics.checkNotNullParameter(detailedInstrumentEntity, "<this>");
        if (detailedInstrumentEntity.getAssetType() == AssetTypeEntity.ETF) {
            String str = (String) detailedInstrumentEntity.getDetails().asEtpDetail(new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentUtils$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String assetTypeDescription$lambda$0;
                    assetTypeDescription$lambda$0 = InstrumentUtils.getAssetTypeDescription$lambda$0((DetailedInstrumentEntity.Detail.Etp) obj);
                    return assetTypeDescription$lambda$0;
                }
            });
            return str == null ? toDescription(detailedInstrumentEntity.getAssetType()) : str;
        }
        return toDescription(detailedInstrumentEntity.getAssetType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getAssetTypeDescription$lambda$0(DetailedInstrumentEntity.Detail.Etp etp) {
        Intrinsics.checkNotNullParameter(etp, "etp");
        int i = WhenMappings.$EnumSwitchMapping$1[etp.getEtpType().ordinal()];
        if (i == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13960getInstrumentAssetTypeEtnNameJxLJQgU(), new MfSParam[0]);
        }
        if (i == 2) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13958getInstrumentAssetTypeEtcNameJxLJQgU(), new MfSParam[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13959getInstrumentAssetTypeEtfNameJxLJQgU(), new MfSParam[0]);
    }

    public final String toDescription(DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention) {
        String m15001x1af21f82;
        String m4toTextrcJrKQc;
        Intrinsics.checkNotNullParameter(bondDayCountConvention, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[bondDayCountConvention.ordinal()]) {
            case 1:
                m15001x1af21f82 = MfSSmithersKey.INSTANCE.m15001x1af21f82();
                break;
            case 2:
                m15001x1af21f82 = MfSSmithersKey.INSTANCE.m15001x1af21f82();
                break;
            case 3:
                m15001x1af21f82 = MfSSmithersKey.INSTANCE.m15005x7213d1ba();
                break;
            case 4:
                m15001x1af21f82 = MfSSmithersKey.INSTANCE.m15003xc37b075();
                break;
            case 5:
                m15001x1af21f82 = MfSSmithersKey.INSTANCE.m15004xf18ddb7a();
                break;
            case 6:
                m15001x1af21f82 = MfSSmithersKey.INSTANCE.m15000x6c742f1a();
                break;
            default:
                m15001x1af21f82 = null;
                break;
        }
        return (m15001x1af21f82 == null || (m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(m15001x1af21f82, new MfSParam[0])) == null) ? INSTRUMENT_VALUE_PLACEHOLDER : m4toTextrcJrKQc;
    }

    public final String toDescription(DetailedInstrumentEntity.InterestType interestType) {
        String m15022xadbc26b0;
        Intrinsics.checkNotNullParameter(interestType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$3[interestType.ordinal()]) {
            case 1:
                m15022xadbc26b0 = MfSSmithersKey.INSTANCE.m15022xadbc26b0();
                break;
            case 2:
                m15022xadbc26b0 = MfSSmithersKey.INSTANCE.m15018xa63a7abb();
                break;
            case 3:
                m15022xadbc26b0 = MfSSmithersKey.INSTANCE.m15024xd614ad13();
                break;
            case 4:
                m15022xadbc26b0 = MfSSmithersKey.INSTANCE.m15019x5ffd026b();
                break;
            case 5:
                m15022xadbc26b0 = MfSSmithersKey.INSTANCE.m15023x1e20532a();
                break;
            case 6:
                m15022xadbc26b0 = MfSSmithersKey.INSTANCE.m15020x65c0b692();
                break;
            case 7:
                m15022xadbc26b0 = null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (m15022xadbc26b0 != null) {
            return isNotAttached.m4toTextrcJrKQc(m15022xadbc26b0, new MfSParam[0]);
        }
        return null;
    }

    public final String toDescription(DetailedInstrumentEntity.DateFrequency dateFrequency) {
        String m14086getInstrumentPayoutFrequencyYearlyJxLJQgU;
        Intrinsics.checkNotNullParameter(dateFrequency, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$4[dateFrequency.ordinal()]) {
            case 1:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14086getInstrumentPayoutFrequencyYearlyJxLJQgU();
                break;
            case 2:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14082getInstrumentPayoutFrequencySemiannualJxLJQgU();
                break;
            case 3:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14076getInstrumentPayoutFrequencyBienniallyJxLJQgU();
                break;
            case 4:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14081getInstrumentPayoutFrequencyQuarterlyJxLJQgU();
                break;
            case 5:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14084getInstrumentPayoutFrequencyThriceAnnuallyJxLJQgU();
                break;
            case 6:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14079getInstrumentPayoutFrequencyMonthlyJxLJQgU();
                break;
            case 7:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14083getInstrumentPayoutFrequencySemimonthlyJxLJQgU();
                break;
            case 8:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14077getInstrumentPayoutFrequencyBimonthlyJxLJQgU();
                break;
            case 9:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14085getInstrumentPayoutFrequencyWeeklyJxLJQgU();
                break;
            case 10:
                m14086getInstrumentPayoutFrequencyYearlyJxLJQgU = MfSSmithersKey.INSTANCE.m14078getInstrumentPayoutFrequencyDailyJxLJQgU();
                break;
            case 11:
                return INSTRUMENT_VALUE_PLACEHOLDER;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return isNotAttached.m4toTextrcJrKQc(m14086getInstrumentPayoutFrequencyYearlyJxLJQgU, new MfSParam[0]);
    }

    public static /* synthetic */ String formatInstrumentPrice$default(InstrumentUtils instrumentUtils, Number number, AssetTypeEntity assetTypeEntity, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return instrumentUtils.formatInstrumentPrice(number, assetTypeEntity, str);
    }

    public static /* synthetic */ String formatCurrencyBasedInstrumentPrice$default(InstrumentUtils instrumentUtils, Number number, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 2;
        }
        if ((i3 & 4) != 0) {
            i2 = 4;
        }
        if ((i3 & 8) != 0) {
            str = null;
        }
        return instrumentUtils.formatCurrencyBasedInstrumentPrice(number, i, i2, str);
    }

    public final String formatCurrencyBasedInstrumentPrice(Number amount, int minDecimals, int maxDecimals, String currencyCode) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        return MfStringUtils.INSTANCE.formatAmount(amount, minDecimals, maxDecimals, currencyCode);
    }

    public static /* synthetic */ String formatPercentageBasedInstrumentPrice$default(InstrumentUtils instrumentUtils, Number number, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 2;
        }
        if ((i3 & 4) != 0) {
            i2 = 2;
        }
        return instrumentUtils.formatPercentageBasedInstrumentPrice(number, i, i2);
    }

    public final String formatPercentageBasedInstrumentPrice(Number percentage, int minDecimals, int maxDecimals) {
        Intrinsics.checkNotNullParameter(percentage, "percentage");
        NumberFormat numberFormat = NumberFormat.getInstance(I18n.INSTANCE.getPlatformData().getLocale());
        numberFormat.setMinimumFractionDigits(minDecimals);
        numberFormat.setMaximumFractionDigits(maxDecimals);
        String format = numberFormat.format(percentage.doubleValue() * 100);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String formatInstrumentPrice(Number amount, AssetTypeEntity assetType, String currencyCode) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        if (assetType == AssetTypeEntity.BOND) {
            return formatPercentageBasedInstrumentPrice$default(this, amount, 0, 0, 6, null);
        }
        return formatCurrencyBasedInstrumentPrice$default(this, amount, 0, 0, currencyCode, 6, null);
    }
}
