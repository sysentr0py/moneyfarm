package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.trading.TradingTypeMapper;
import com.moneyfarm.data.publicApi.instruments.AssetType;
import com.moneyfarm.data.publicApi.instruments.DetailedInstrument;
import com.moneyfarm.data.publicApi.instruments.InstrumentPrice;
import com.moneyfarm.data.publicApi.instruments.InstrumentPriceHistory;
import com.moneyfarm.data.publicApi.trading.TradingType;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.MalformedContractException;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentComponentWeightEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
import com.moneyfarm.domain.mapper.Mapper;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* compiled from: DetailedInstrumentMapper.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0002J\u000e\u0010\u0014\u001a\u00020\u0017*\u0004\u0018\u00010\u0018H\u0002J\f\u0010\u0014\u001a\u00020\u0019*\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/DetailedInstrumentMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "instrumentAssetTypeMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;", "tradingTypeMapper", "Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/portfolioInstrument/InstrumentAssetTypeMapper;Lcom/moneyfarm/data/mappers/trading/TradingTypeMapper;)V", "mapFrom", "from", "groupDataBelowOnePercent", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentComponentWeightEntity;", "data", "isBelowThreshold", "", "weight", "", "toEnumEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$DateFrequency;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$RedemptionType;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$RedemptionType;", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DetailedInstrumentMapper implements Mapper<DetailedInstrument, DetailedInstrumentEntity> {
    private final InstrumentAssetTypeMapper instrumentAssetTypeMapper;
    private final TradingTypeMapper tradingTypeMapper;

    /* compiled from: DetailedInstrumentMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$10;
        public static final /* synthetic */ int[] $EnumSwitchMapping$11;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[DetailedInstrument.Complexity.values().length];
            try {
                iArr[DetailedInstrument.Complexity.COMPLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailedInstrument.Complexity.SIMPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DetailedInstrument.EtpType.values().length];
            try {
                iArr2[DetailedInstrument.EtpType.NOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DetailedInstrument.EtpType.COMMODITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DetailedInstrument.EtpType.FUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DetailedInstrument.MutualFundType.values().length];
            try {
                iArr3[DetailedInstrument.MutualFundType.OEIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[DetailedInstrument.MutualFundType.UNIT_TRUST.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[DetailedInstrument.MutualFundIncomePreference.values().length];
            try {
                iArr4[DetailedInstrument.MutualFundIncomePreference.INCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[DetailedInstrument.MutualFundIncomePreference.ACCUMULATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[DetailedInstrument.CertificateBarrierType.values().length];
            try {
                iArr5[DetailedInstrument.CertificateBarrierType.MONTHLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr5[DetailedInstrument.CertificateBarrierType.QUARTERLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr5[DetailedInstrument.CertificateBarrierType.SEMIANNUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr5[DetailedInstrument.CertificateBarrierType.YEARLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[DetailedInstrument.CertificateBarrierType.MATURITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[DetailedInstrument.CouponType.values().length];
            try {
                iArr6[DetailedInstrument.CouponType.ZERO_COUPON.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr6[DetailedInstrument.CouponType.RECURRING_COUPON.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr6[DetailedInstrument.CouponType.ONE_OFF_COUPON.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[DetailedInstrument.InterestType.values().length];
            try {
                iArr7[DetailedInstrument.InterestType.SHORT_TERM_DISCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr7[DetailedInstrument.InterestType.FIXED_RATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr7[DetailedInstrument.InterestType.ZERO_COUPON.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr7[DetailedInstrument.InterestType.FLOATING_RATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr7[DetailedInstrument.InterestType.STEP_RESET.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr7[DetailedInstrument.InterestType.INDEX_LINKED.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr7[DetailedInstrument.InterestType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[DetailedInstrument.BondDayCountConvention.values().length];
            try {
                iArr8[DetailedInstrument.BondDayCountConvention.CONV_30_360.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr8[DetailedInstrument.BondDayCountConvention.CONV_30E_360.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr8[DetailedInstrument.BondDayCountConvention.CONV_ACT_ACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr8[DetailedInstrument.BondDayCountConvention.CONV_ACT_360.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr8[DetailedInstrument.BondDayCountConvention.CONV_ACT_365.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr8[DetailedInstrument.BondDayCountConvention.CONV_1_1.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr8[DetailedInstrument.BondDayCountConvention.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[AssetType.values().length];
            try {
                iArr9[AssetType.ETF.ordinal()] = 1;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr9[AssetType.MUTUAL_FUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr9[AssetType.STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr9[AssetType.CERTIFICATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr9[AssetType.BOND.ordinal()] = 5;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[DetailedInstrument.InstrumentProductType.values().length];
            try {
                iArr10[DetailedInstrument.InstrumentProductType.INCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr10[DetailedInstrument.InstrumentProductType.GROWTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused38) {
            }
            $EnumSwitchMapping$9 = iArr10;
            int[] iArr11 = new int[DetailedInstrument.DateFrequency.values().length];
            try {
                iArr11[DetailedInstrument.DateFrequency.YEARLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.SEMIANNUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.BIENNIALLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.QUARTERLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.THRICE_ANNUALLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.MONTHLY.ordinal()] = 6;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.SEMIMONTHLY.ordinal()] = 7;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.BIMONTHLY.ordinal()] = 8;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.WEEKLY.ordinal()] = 9;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr11[DetailedInstrument.DateFrequency.DAILY.ordinal()] = 10;
            } catch (NoSuchFieldError unused48) {
            }
            $EnumSwitchMapping$10 = iArr11;
            int[] iArr12 = new int[DetailedInstrument.RedemptionType.values().length];
            try {
                iArr12[DetailedInstrument.RedemptionType.MATURITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr12[DetailedInstrument.RedemptionType.EARLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr12[DetailedInstrument.RedemptionType.PARTIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused51) {
            }
            $EnumSwitchMapping$11 = iArr12;
        }
    }

    public DetailedInstrumentMapper(InstrumentAssetTypeMapper instrumentAssetTypeMapper, TradingTypeMapper tradingTypeMapper) {
        Intrinsics.checkNotNullParameter(instrumentAssetTypeMapper, "instrumentAssetTypeMapper");
        Intrinsics.checkNotNullParameter(tradingTypeMapper, "tradingTypeMapper");
        this.instrumentAssetTypeMapper = instrumentAssetTypeMapper;
        this.tradingTypeMapper = tradingTypeMapper;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:104:0x02a2. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02cc A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x030a A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x031f A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x034e A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0351 A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0371 A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0354 A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0357 A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x035a A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x035d A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0360 A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0363 A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0343 A[Catch: Exception -> 0x06e4, TryCatch #0 {Exception -> 0x06e4, blocks: (B:3:0x0009, B:4:0x0015, B:6:0x001b, B:8:0x002b, B:11:0x005d, B:14:0x006d, B:16:0x0075, B:20:0x008f, B:22:0x0095, B:23:0x0097, B:25:0x00ba, B:26:0x00d6, B:27:0x00ed, B:29:0x00f3, B:31:0x011a, B:32:0x0144, B:34:0x014a, B:36:0x016d, B:37:0x01ad, B:39:0x01b3, B:41:0x01c1, B:43:0x01cb, B:44:0x01e2, B:47:0x01f4, B:48:0x01ff, B:58:0x0223, B:60:0x066b, B:62:0x0671, B:64:0x0679, B:65:0x0686, B:67:0x068c, B:68:0x0699, B:70:0x069f, B:71:0x06ac, B:73:0x06b2, B:74:0x06bf, B:76:0x06c5, B:77:0x06d2, B:78:0x06da, B:87:0x022d, B:97:0x0261, B:98:0x0272, B:100:0x027a, B:101:0x028e, B:104:0x02a2, B:105:0x02a5, B:106:0x0389, B:107:0x038c, B:108:0x02a9, B:110:0x02c2, B:112:0x02cc, B:113:0x02e2, B:115:0x030a, B:116:0x0313, B:118:0x031f, B:119:0x0323, B:122:0x034b, B:123:0x034e, B:124:0x0385, B:125:0x0388, B:126:0x0351, B:127:0x0365, B:129:0x0371, B:130:0x037a, B:132:0x0354, B:133:0x0357, B:134:0x035a, B:135:0x035d, B:136:0x0360, B:137:0x0363, B:138:0x0343, B:141:0x02ac, B:142:0x02af, B:143:0x02b2, B:144:0x02b5, B:145:0x02b8, B:146:0x02bb, B:148:0x029a, B:150:0x0264, B:151:0x0269, B:152:0x026a, B:153:0x026d, B:154:0x0270, B:155:0x024e, B:156:0x038d, B:158:0x03b3, B:159:0x03bc, B:161:0x03cc, B:162:0x03d0, B:176:0x0455, B:178:0x046e, B:181:0x0485, B:184:0x0494, B:186:0x04bc, B:188:0x04c4, B:189:0x04c2, B:192:0x0458, B:193:0x045d, B:194:0x045e, B:195:0x0461, B:196:0x0464, B:197:0x0467, B:199:0x043c, B:201:0x04d3, B:203:0x04df, B:204:0x04ec, B:206:0x04f6, B:207:0x0503, B:209:0x050d, B:210:0x051a, B:212:0x053c, B:213:0x0549, B:218:0x0560, B:221:0x0581, B:222:0x058c, B:225:0x05a3, B:226:0x05ae, B:229:0x05c7, B:231:0x05a6, B:232:0x05ab, B:233:0x05ac, B:234:0x0584, B:235:0x0589, B:236:0x058a, B:237:0x05e4, B:242:0x05fe, B:243:0x060c, B:246:0x063d, B:248:0x0653, B:249:0x0660, B:252:0x0601, B:253:0x0606, B:254:0x0607, B:255:0x060a, B:256:0x0209, B:257:0x01f7, B:258:0x01fc, B:259:0x01fd, B:263:0x0086), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02e0  */
    @Override // com.moneyfarm.domain.mapper.Mapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DetailedInstrumentEntity mapFrom(DetailedInstrument from) {
        double d;
        DetailedInstrumentEntity.ExchangeSource exchangeSource;
        List list;
        DetailedInstrumentEntity.Complexity complexity;
        List<InstrumentComponentWeightEntity> list2;
        DetailedInstrumentEntity.EtpType etpType;
        DetailedInstrumentEntity.Detail.Etp etp;
        DetailedInstrumentEntity.InstrumentPriceHistory instrumentPriceHistory;
        DetailedInstrumentEntity.MutualFundType mutualFundType;
        DetailedInstrumentEntity.MutualFundIncomePreference mutualFundIncomePreference;
        DetailedInstrumentEntity.CertificateBarrierType certificateBarrierType;
        DetailedInstrumentEntity.RedemptionType redemptionType;
        DetailedInstrumentEntity.CertificateBarrierType certificateBarrierType2;
        DetailedInstrumentEntity.CouponType couponType;
        DetailedInstrument.FlattedDetails flattedDetails;
        DetailedInstrumentEntity.Detail.Bond.AccruedInterest accruedInterest;
        DetailedInstrumentEntity.InterestType interestType;
        DetailedInstrumentEntity.InterestType interestType2;
        DetailedInstrument.BondDayCountConvention dayCountConvention;
        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention;
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            Iterator<T> it = from.getGeographies().iterator();
            double d2 = 0.0d;
            while (it.hasNext()) {
                d2 += ((DetailedInstrument.InstrumentExtra) it.next()).getWeight().doubleValue();
            }
            AssetTypeEntity mapFrom = this.instrumentAssetTypeMapper.mapFrom(from.getAssetType());
            String currency = from.getCurrency();
            String isin = from.getIsin();
            String name = from.getName();
            String displayName = from.getDisplayName();
            String logo = from.getLogo();
            String id = from.getId();
            String description = from.getDescription();
            String str = description.length() > 0 ? description : null;
            String exchange = from.getExchange();
            DetailedInstrumentEntity.ExchangeSource[] values = DetailedInstrumentEntity.ExchangeSource.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    d = d2;
                    exchangeSource = null;
                    break;
                }
                exchangeSource = values[i];
                DetailedInstrumentEntity.ExchangeSource exchangeSource2 = exchangeSource;
                if (exchange != null) {
                    d = d2;
                    if (StringsKt.equals(exchange, exchangeSource2.getKey(), true)) {
                        break;
                    }
                } else {
                    d = d2;
                }
                i++;
                d2 = d;
            }
            DetailedInstrumentEntity.ExchangeSource exchangeSource3 = exchangeSource;
            if (exchangeSource3 == null) {
                exchangeSource3 = DetailedInstrumentEntity.ExchangeSource.UNKNOWN;
            }
            DetailedInstrumentEntity.ExchangeSource exchangeSource4 = exchangeSource3;
            String assetClassID = from.getAssetClassID();
            String assetClassName = from.getAssetClassName();
            String assetClassSpecification = from.getAssetClassSpecification();
            double d3 = d;
            String issuer = from.getIssuer();
            String issuerCountryCode = from.getIssuerCountryCode();
            Double averageBidOfferSpread = from.getAverageBidOfferSpread();
            InstrumentPrice price = from.getPrice();
            DetailedInstrumentEntity.InstrumentPrice instrumentPrice = price != null ? new DetailedInstrumentEntity.InstrumentPrice(price.getCurrent(), price.getEndOfDay(), price.getPreviousEndOfDay(), price.getOpening(), price.getUpdatedAt()) : null;
            List<DetailedInstrument.InstrumentExtra> geographies = from.getGeographies();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(geographies, 10));
            Iterator it2 = geographies.iterator();
            while (it2.hasNext()) {
                DetailedInstrument.InstrumentExtra instrumentExtra = (DetailedInstrument.InstrumentExtra) it2.next();
                double d4 = d3;
                arrayList.add(new InstrumentComponentWeightEntity(instrumentExtra.getCode(), instrumentExtra.getWeight().doubleValue() / d4));
                it2 = it2;
                d3 = d4;
            }
            List<InstrumentComponentWeightEntity> groupDataBelowOnePercent = groupDataBelowOnePercent(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.moneyfarm.data.mappers.portfolioInstrument.DetailedInstrumentMapper$mapFrom$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((InstrumentComponentWeightEntity) t2).getWeight()), Double.valueOf(((InstrumentComponentWeightEntity) t).getWeight()));
                }
            }));
            List<DetailedInstrument.InstrumentExtra> sectors = from.getSectors();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sectors, 10));
            for (DetailedInstrument.InstrumentExtra instrumentExtra2 : sectors) {
                arrayList2.add(new InstrumentComponentWeightEntity(instrumentExtra2.getCode(), instrumentExtra2.getWeight().doubleValue()));
                mapFrom = mapFrom;
                currency = currency;
            }
            AssetTypeEntity assetTypeEntity = mapFrom;
            String str2 = currency;
            List<InstrumentComponentWeightEntity> groupDataBelowOnePercent2 = groupDataBelowOnePercent(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.moneyfarm.data.mappers.portfolioInstrument.DetailedInstrumentMapper$mapFrom$$inlined$sortedByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((InstrumentComponentWeightEntity) t2).getWeight()), Double.valueOf(((InstrumentComponentWeightEntity) t).getWeight()));
                }
            }));
            int fractionalQuantityPrecision = from.getFractionalQuantityPrecision();
            Number minimumInitialAmount = from.getMinimumInitialAmount();
            Number minimumAdditionalAmount = from.getMinimumAdditionalAmount();
            List<TradingType> supportedOrderTypes = from.getSupportedOrderTypes();
            TradingTypeMapper tradingTypeMapper = this.tradingTypeMapper;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(supportedOrderTypes, 10));
            Iterator<T> it3 = supportedOrderTypes.iterator();
            while (it3.hasNext()) {
                arrayList3.add(tradingTypeMapper.mapFrom((TradingType) it3.next()));
            }
            ArrayList arrayList4 = arrayList3;
            BigDecimal tickSize = from.getTickSize();
            if (tickSize != null) {
                BigDecimal ZERO = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                list = CollectionsKt.listOf(new InstrumentTickSize(ZERO, null, tickSize));
            } else {
                list = null;
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[from.getComplexityClassification().ordinal()];
            if (i2 == 1) {
                complexity = DetailedInstrumentEntity.Complexity.COMPLEX;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                complexity = DetailedInstrumentEntity.Complexity.SIMPLE;
            }
            DetailedInstrumentEntity.Complexity complexity2 = complexity;
            AssetType assetType = from.getAssetType();
            int i3 = assetType == null ? -1 : WhenMappings.$EnumSwitchMapping$8[assetType.ordinal()];
            if (i3 == 1) {
                list2 = groupDataBelowOnePercent2;
                int i4 = WhenMappings.$EnumSwitchMapping$1[from.getDetails().getEtpType().ordinal()];
                if (i4 == 1) {
                    etpType = DetailedInstrumentEntity.EtpType.NOTE;
                } else if (i4 == 2) {
                    etpType = DetailedInstrumentEntity.EtpType.COMMODITY;
                } else {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    etpType = DetailedInstrumentEntity.EtpType.FUND;
                }
                DetailedInstrumentEntity.EtpType etpType2 = etpType;
                String issuerCountry = from.getDetails().getIssuerCountry();
                String position = from.getDetails().getPosition();
                long assetsUnderManagement = from.getDetails().getAssetsUnderManagement();
                String keyInformationDocumentUrl = from.getDetails().getKeyInformationDocumentUrl();
                String keyInvestorInformationDocumentUrl = from.getDetails().getKeyInvestorInformationDocumentUrl();
                String str3 = keyInvestorInformationDocumentUrl == null ? "" : keyInvestorInformationDocumentUrl;
                double doubleValue = from.getDetails().getTotalExpenseRatio().doubleValue();
                Number wlPercentage = from.getDetails().getWlPercentage();
                etp = new DetailedInstrumentEntity.Detail.Etp(etpType2, issuerCountry, wlPercentage != null ? Float.valueOf(wlPercentage.floatValue()) : null, doubleValue, str3, keyInformationDocumentUrl, assetsUnderManagement, position);
            } else if (i3 == 2) {
                list2 = groupDataBelowOnePercent2;
                long assetsUnderManagement2 = from.getDetails().getAssetsUnderManagement();
                int i5 = WhenMappings.$EnumSwitchMapping$2[from.getDetails().getFundType().ordinal()];
                if (i5 == 1) {
                    mutualFundType = DetailedInstrumentEntity.MutualFundType.OEIC;
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mutualFundType = DetailedInstrumentEntity.MutualFundType.UNIT_TRUST;
                }
                DetailedInstrumentEntity.MutualFundType mutualFundType2 = mutualFundType;
                int i6 = WhenMappings.$EnumSwitchMapping$3[from.getDetails().getIncomePreference().ordinal()];
                if (i6 == 1) {
                    mutualFundIncomePreference = DetailedInstrumentEntity.MutualFundIncomePreference.INCOME;
                } else {
                    if (i6 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    mutualFundIncomePreference = DetailedInstrumentEntity.MutualFundIncomePreference.ACCUMULATION;
                }
                DetailedInstrumentEntity.MutualFundIncomePreference mutualFundIncomePreference2 = mutualFundIncomePreference;
                String keyInformationDocumentUrl2 = from.getDetails().getKeyInformationDocumentUrl();
                String keyInvestorInformationDocumentUrl2 = from.getDetails().getKeyInvestorInformationDocumentUrl();
                etp = new DetailedInstrumentEntity.Detail.MutualFunds(assetsUnderManagement2, mutualFundType2, mutualFundIncomePreference2, keyInformationDocumentUrl2, keyInvestorInformationDocumentUrl2 == null ? "" : keyInvestorInformationDocumentUrl2, from.getDetails().getRiskLevel(), from.getDetails().getTotalExpenseRatio().doubleValue());
            } else if (i3 == 3) {
                list2 = groupDataBelowOnePercent2;
                Number averageTargetPrice = from.getDetails().getAverageTargetPrice();
                Double valueOf = averageTargetPrice != null ? Double.valueOf(averageTargetPrice.doubleValue()) : null;
                Number beta = from.getDetails().getBeta();
                Float valueOf2 = beta != null ? Float.valueOf(beta.floatValue()) : null;
                Number dividendYield = from.getDetails().getDividendYield();
                Double valueOf3 = dividendYield != null ? Double.valueOf(dividendYield.doubleValue()) : null;
                double doubleValue2 = from.getDetails().getCapitalization().doubleValue();
                double doubleValue3 = from.getDetails().getNetIncome().doubleValue();
                Number peRatio = from.getDetails().getPeRatio();
                etp = new DetailedInstrumentEntity.Detail.Stock(valueOf2, peRatio != null ? Float.valueOf(peRatio.floatValue()) : null, valueOf, doubleValue2, doubleValue3, valueOf3, from.getDetails().getRevenue().doubleValue());
            } else if (i3 == 4) {
                list2 = groupDataBelowOnePercent2;
                float barrier = from.getDetails().getBarrier();
                DetailedInstrumentEntity.InstrumentProductType enumEntity = toEnumEntity(from.getDetails().getCertificateType());
                Long parseServerDateToLong = MfDateUtils.INSTANCE.parseServerDateToLong(from.getDetails().getIssuanceDate());
                long longValue = parseServerDateToLong != null ? parseServerDateToLong.longValue() : 0L;
                Long parseServerDateToLong2 = MfDateUtils.INSTANCE.parseServerDateToLong(from.getDetails().getMaturityDate());
                long longValue2 = parseServerDateToLong2 != null ? parseServerDateToLong2.longValue() : 0L;
                DetailedInstrumentEntity.DateFrequency enumEntity2 = toEnumEntity(from.getDetails().getPayFrequency());
                DetailedInstrumentEntity.CertificateOutcome certificateOutcome = new DetailedInstrumentEntity.CertificateOutcome(from.getDetails().getOutcome().getMaxCap(), from.getDetails().getOutcome().getMaxInterest(), from.getDetails().getOutcome().getMinInterest());
                Float protection = from.getDetails().getProtection();
                int risk = from.getDetails().getRisk();
                String underlyingDescription = from.getDetails().getUnderlyingDescription();
                Float annualEquivalentCost = from.getDetails().getAnnualEquivalentCost();
                Float autoCall = from.getDetails().getAutoCall();
                DetailedInstrument.CertificateBarrierType barrierType = from.getDetails().getBarrierType();
                int i7 = barrierType == null ? -1 : WhenMappings.$EnumSwitchMapping$4[barrierType.ordinal()];
                if (i7 != -1) {
                    if (i7 == 1) {
                        certificateBarrierType2 = DetailedInstrumentEntity.CertificateBarrierType.MONTHLY;
                    } else if (i7 == 2) {
                        certificateBarrierType2 = DetailedInstrumentEntity.CertificateBarrierType.QUARTERLY;
                    } else if (i7 == 3) {
                        certificateBarrierType2 = DetailedInstrumentEntity.CertificateBarrierType.SEMIANNUAL;
                    } else if (i7 == 4) {
                        certificateBarrierType2 = DetailedInstrumentEntity.CertificateBarrierType.YEARLY;
                    } else {
                        if (i7 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        certificateBarrierType2 = DetailedInstrumentEntity.CertificateBarrierType.MATURITY;
                    }
                    certificateBarrierType = certificateBarrierType2;
                } else {
                    certificateBarrierType = null;
                }
                Float interestTrigger = from.getDetails().getInterestTrigger();
                String keyInvestorInformationDocumentUrl3 = from.getDetails().getKeyInvestorInformationDocumentUrl();
                String str4 = keyInvestorInformationDocumentUrl3 == null ? "" : keyInvestorInformationDocumentUrl3;
                String productBrochureAndTargetMarketUrl = from.getDetails().getProductBrochureAndTargetMarketUrl();
                String str5 = productBrochureAndTargetMarketUrl == null ? "" : productBrochureAndTargetMarketUrl;
                Boolean memoryFeature = from.getDetails().getMemoryFeature();
                Float participationLevel = from.getDetails().getParticipationLevel();
                Long parseServerDateToLong3 = MfDateUtils.INSTANCE.parseServerDateToLong(from.getDetails().getReserveByDate());
                DetailedInstrument.RedemptionType redemptionType2 = from.getDetails().getRedemptionType();
                if (redemptionType2 == null || (redemptionType = toEnumEntity(redemptionType2)) == null) {
                    redemptionType = DetailedInstrumentEntity.RedemptionType.UNKNOWN;
                }
                etp = new DetailedInstrumentEntity.Detail.Certificate(barrier, enumEntity, longValue, longValue2, certificateOutcome, enumEntity2, protection, risk, underlyingDescription, str5, str4, annualEquivalentCost, parseServerDateToLong3, participationLevel, interestTrigger, memoryFeature, autoCall, certificateBarrierType, redemptionType);
            } else if (i3 == 5) {
                DetailedInstrument.FlattedDetails details = from.getDetails();
                DetailedInstrumentEntity.InstrumentProductType enumEntity3 = toEnumEntity(details.getProductType());
                Float outcomeInterestRate = details.getOutcomeInterestRate();
                Float annualEquivalentCost2 = details.getAnnualEquivalentCost();
                Float structuringCost = details.getStructuringCost();
                DetailedInstrument.CouponType couponType2 = details.getCouponType();
                int i8 = couponType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$5[couponType2.ordinal()];
                if (i8 == -1) {
                    couponType = DetailedInstrumentEntity.CouponType.UNKNOWN;
                } else if (i8 == 1) {
                    couponType = DetailedInstrumentEntity.CouponType.ZERO_COUPON;
                } else if (i8 == 2) {
                    couponType = DetailedInstrumentEntity.CouponType.RECURRING_COUPON;
                } else {
                    if (i8 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    couponType = DetailedInstrumentEntity.CouponType.ONE_OFF_COUPON;
                }
                DetailedInstrumentEntity.CouponType couponType3 = couponType;
                DetailedInstrument.AccruedInterest accruedInterest2 = details.getAccruedInterest();
                if (accruedInterest2 != null) {
                    list2 = groupDataBelowOnePercent2;
                    flattedDetails = details;
                    accruedInterest = new DetailedInstrumentEntity.Detail.Bond.AccruedInterest(accruedInterest2.getAmount());
                } else {
                    list2 = groupDataBelowOnePercent2;
                    flattedDetails = details;
                    accruedInterest = null;
                }
                DetailedInstrument.InterestType interestType3 = from.getDetails().getInterestType();
                switch (interestType3 == null ? -1 : WhenMappings.$EnumSwitchMapping$6[interestType3.ordinal()]) {
                    case -1:
                        interestType = null;
                        DetailedInstrument.BondYield yield = from.getDetails().getYield();
                        DetailedInstrumentEntity.Detail.Bond.Yield yield2 = yield == null ? new DetailedInstrumentEntity.Detail.Bond.Yield(yield.getAsk(), yield.getBid(), yield.getMid()) : null;
                        DetailedInstrumentEntity.DateFrequency enumEntity4 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl4 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl2 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection2 = flattedDetails.getProtection();
                        float issuePrice = flattedDetails.getIssuePrice();
                        String issuerCountry2 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong4 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        long longValue3 = parseServerDateToLong4 == null ? parseServerDateToLong4.longValue() : 0L;
                        Long parseServerDateToLong5 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue4 = parseServerDateToLong5 != null ? parseServerDateToLong5.longValue() : 0L;
                        double nominalAmount = flattedDetails.getNominalAmount();
                        float redemptionPrice = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong6 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk2 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                            case -1:
                            case 7:
                                bondDayCountConvention = DetailedInstrumentEntity.BondDayCountConvention.UNKNOWN;
                                break;
                            case 0:
                            default:
                                throw new NoWhenBranchMatchedException();
                            case 1:
                                bondDayCountConvention = DetailedInstrumentEntity.BondDayCountConvention.CONV_30_360;
                                break;
                            case 2:
                                bondDayCountConvention = DetailedInstrumentEntity.BondDayCountConvention.CONV_30E_360;
                                break;
                            case 3:
                                bondDayCountConvention = DetailedInstrumentEntity.BondDayCountConvention.CONV_ACT_ACT;
                                break;
                            case 4:
                                bondDayCountConvention = DetailedInstrumentEntity.BondDayCountConvention.CONV_ACT_360;
                                break;
                            case 5:
                                bondDayCountConvention = DetailedInstrumentEntity.BondDayCountConvention.CONV_ACT_365;
                                break;
                            case 6:
                                bondDayCountConvention = DetailedInstrumentEntity.BondDayCountConvention.CONV_1_1;
                                break;
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention2 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType3 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue4, outcomeInterestRate, enumEntity4, protection2, risk2, productBrochureAndTargetMarketUrl2, keyInvestorInformationDocumentUrl4, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong6, issuePrice, issuerCountry2, redemptionPrice, nominalAmount, bondDayCountConvention2, redemptionType3 == null ? toEnumEntity(redemptionType3) : null, yield2);
                        break;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        interestType2 = DetailedInstrumentEntity.InterestType.ShortTermDiscount;
                        interestType = interestType2;
                        DetailedInstrument.BondYield yield3 = from.getDetails().getYield();
                        if (yield3 == null) {
                        }
                        DetailedInstrumentEntity.DateFrequency enumEntity42 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl42 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl22 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection22 = flattedDetails.getProtection();
                        float issuePrice2 = flattedDetails.getIssuePrice();
                        String issuerCountry22 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong42 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        if (parseServerDateToLong42 == null) {
                        }
                        Long parseServerDateToLong52 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue42 = parseServerDateToLong52 != null ? parseServerDateToLong52.longValue() : 0L;
                        double nominalAmount2 = flattedDetails.getNominalAmount();
                        float redemptionPrice2 = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong62 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk22 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention22 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType32 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue42, outcomeInterestRate, enumEntity42, protection22, risk22, productBrochureAndTargetMarketUrl22, keyInvestorInformationDocumentUrl42, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong62, issuePrice2, issuerCountry22, redemptionPrice2, nominalAmount2, bondDayCountConvention22, redemptionType32 == null ? toEnumEntity(redemptionType32) : null, yield2);
                        break;
                    case 2:
                        interestType2 = DetailedInstrumentEntity.InterestType.FixedRate;
                        interestType = interestType2;
                        DetailedInstrument.BondYield yield32 = from.getDetails().getYield();
                        if (yield32 == null) {
                        }
                        DetailedInstrumentEntity.DateFrequency enumEntity422 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl422 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl222 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection222 = flattedDetails.getProtection();
                        float issuePrice22 = flattedDetails.getIssuePrice();
                        String issuerCountry222 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong422 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        if (parseServerDateToLong422 == null) {
                        }
                        Long parseServerDateToLong522 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue422 = parseServerDateToLong522 != null ? parseServerDateToLong522.longValue() : 0L;
                        double nominalAmount22 = flattedDetails.getNominalAmount();
                        float redemptionPrice22 = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong622 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk222 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention222 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType322 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue422, outcomeInterestRate, enumEntity422, protection222, risk222, productBrochureAndTargetMarketUrl222, keyInvestorInformationDocumentUrl422, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong622, issuePrice22, issuerCountry222, redemptionPrice22, nominalAmount22, bondDayCountConvention222, redemptionType322 == null ? toEnumEntity(redemptionType322) : null, yield2);
                        break;
                    case 3:
                        interestType2 = DetailedInstrumentEntity.InterestType.ZeroCoupon;
                        interestType = interestType2;
                        DetailedInstrument.BondYield yield322 = from.getDetails().getYield();
                        if (yield322 == null) {
                        }
                        DetailedInstrumentEntity.DateFrequency enumEntity4222 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl4222 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl2222 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection2222 = flattedDetails.getProtection();
                        float issuePrice222 = flattedDetails.getIssuePrice();
                        String issuerCountry2222 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong4222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        if (parseServerDateToLong4222 == null) {
                        }
                        Long parseServerDateToLong5222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue4222 = parseServerDateToLong5222 != null ? parseServerDateToLong5222.longValue() : 0L;
                        double nominalAmount222 = flattedDetails.getNominalAmount();
                        float redemptionPrice222 = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong6222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk2222 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention2222 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType3222 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue4222, outcomeInterestRate, enumEntity4222, protection2222, risk2222, productBrochureAndTargetMarketUrl2222, keyInvestorInformationDocumentUrl4222, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong6222, issuePrice222, issuerCountry2222, redemptionPrice222, nominalAmount222, bondDayCountConvention2222, redemptionType3222 == null ? toEnumEntity(redemptionType3222) : null, yield2);
                        break;
                    case 4:
                        interestType2 = DetailedInstrumentEntity.InterestType.FloatingRate;
                        interestType = interestType2;
                        DetailedInstrument.BondYield yield3222 = from.getDetails().getYield();
                        if (yield3222 == null) {
                        }
                        DetailedInstrumentEntity.DateFrequency enumEntity42222 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl42222 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl22222 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection22222 = flattedDetails.getProtection();
                        float issuePrice2222 = flattedDetails.getIssuePrice();
                        String issuerCountry22222 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong42222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        if (parseServerDateToLong42222 == null) {
                        }
                        Long parseServerDateToLong52222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue42222 = parseServerDateToLong52222 != null ? parseServerDateToLong52222.longValue() : 0L;
                        double nominalAmount2222 = flattedDetails.getNominalAmount();
                        float redemptionPrice2222 = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong62222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk22222 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention22222 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType32222 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue42222, outcomeInterestRate, enumEntity42222, protection22222, risk22222, productBrochureAndTargetMarketUrl22222, keyInvestorInformationDocumentUrl42222, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong62222, issuePrice2222, issuerCountry22222, redemptionPrice2222, nominalAmount2222, bondDayCountConvention22222, redemptionType32222 == null ? toEnumEntity(redemptionType32222) : null, yield2);
                        break;
                    case 5:
                        interestType2 = DetailedInstrumentEntity.InterestType.StepReset;
                        interestType = interestType2;
                        DetailedInstrument.BondYield yield32222 = from.getDetails().getYield();
                        if (yield32222 == null) {
                        }
                        DetailedInstrumentEntity.DateFrequency enumEntity422222 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl422222 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl222222 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection222222 = flattedDetails.getProtection();
                        float issuePrice22222 = flattedDetails.getIssuePrice();
                        String issuerCountry222222 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong422222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        if (parseServerDateToLong422222 == null) {
                        }
                        Long parseServerDateToLong522222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue422222 = parseServerDateToLong522222 != null ? parseServerDateToLong522222.longValue() : 0L;
                        double nominalAmount22222 = flattedDetails.getNominalAmount();
                        float redemptionPrice22222 = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong622222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk222222 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention222222 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType322222 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue422222, outcomeInterestRate, enumEntity422222, protection222222, risk222222, productBrochureAndTargetMarketUrl222222, keyInvestorInformationDocumentUrl422222, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong622222, issuePrice22222, issuerCountry222222, redemptionPrice22222, nominalAmount22222, bondDayCountConvention222222, redemptionType322222 == null ? toEnumEntity(redemptionType322222) : null, yield2);
                        break;
                    case 6:
                        interestType2 = DetailedInstrumentEntity.InterestType.IndexLinked;
                        interestType = interestType2;
                        DetailedInstrument.BondYield yield322222 = from.getDetails().getYield();
                        if (yield322222 == null) {
                        }
                        DetailedInstrumentEntity.DateFrequency enumEntity4222222 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl4222222 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl2222222 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection2222222 = flattedDetails.getProtection();
                        float issuePrice222222 = flattedDetails.getIssuePrice();
                        String issuerCountry2222222 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong4222222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        if (parseServerDateToLong4222222 == null) {
                        }
                        Long parseServerDateToLong5222222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue4222222 = parseServerDateToLong5222222 != null ? parseServerDateToLong5222222.longValue() : 0L;
                        double nominalAmount222222 = flattedDetails.getNominalAmount();
                        float redemptionPrice222222 = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong6222222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk2222222 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention2222222 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType3222222 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue4222222, outcomeInterestRate, enumEntity4222222, protection2222222, risk2222222, productBrochureAndTargetMarketUrl2222222, keyInvestorInformationDocumentUrl4222222, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong6222222, issuePrice222222, issuerCountry2222222, redemptionPrice222222, nominalAmount222222, bondDayCountConvention2222222, redemptionType3222222 == null ? toEnumEntity(redemptionType3222222) : null, yield2);
                        break;
                    case 7:
                        interestType2 = DetailedInstrumentEntity.InterestType.Unknown;
                        interestType = interestType2;
                        DetailedInstrument.BondYield yield3222222 = from.getDetails().getYield();
                        if (yield3222222 == null) {
                        }
                        DetailedInstrumentEntity.DateFrequency enumEntity42222222 = toEnumEntity(flattedDetails.getPayFrequency());
                        String keyInvestorInformationDocumentUrl42222222 = flattedDetails.getKeyInvestorInformationDocumentUrl();
                        String productBrochureAndTargetMarketUrl22222222 = flattedDetails.getProductBrochureAndTargetMarketUrl();
                        Float protection22222222 = flattedDetails.getProtection();
                        float issuePrice2222222 = flattedDetails.getIssuePrice();
                        String issuerCountry22222222 = flattedDetails.getIssuerCountry();
                        Long parseServerDateToLong42222222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getIssuanceDate());
                        if (parseServerDateToLong42222222 == null) {
                        }
                        Long parseServerDateToLong52222222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getMaturityDate());
                        long longValue42222222 = parseServerDateToLong52222222 != null ? parseServerDateToLong52222222.longValue() : 0L;
                        double nominalAmount2222222 = flattedDetails.getNominalAmount();
                        float redemptionPrice2222222 = flattedDetails.getRedemptionPrice();
                        Long parseServerDateToLong62222222 = MfDateUtils.INSTANCE.parseServerDateToLong(flattedDetails.getReserveByDate());
                        int risk22222222 = flattedDetails.getRisk();
                        dayCountConvention = flattedDetails.getDayCountConvention();
                        switch (dayCountConvention != null ? -1 : WhenMappings.$EnumSwitchMapping$7[dayCountConvention.ordinal()]) {
                        }
                        DetailedInstrumentEntity.BondDayCountConvention bondDayCountConvention22222222 = bondDayCountConvention;
                        DetailedInstrument.RedemptionType redemptionType32222222 = from.getDetails().getRedemptionType();
                        etp = new DetailedInstrumentEntity.Detail.Bond(enumEntity3, longValue3, longValue42222222, outcomeInterestRate, enumEntity42222222, protection22222222, risk22222222, productBrochureAndTargetMarketUrl22222222, keyInvestorInformationDocumentUrl42222222, annualEquivalentCost2, structuringCost, couponType3, accruedInterest, interestType, parseServerDateToLong62222222, issuePrice2222222, issuerCountry22222222, redemptionPrice2222222, nominalAmount2222222, bondDayCountConvention22222222, redemptionType32222222 == null ? toEnumEntity(redemptionType32222222) : null, yield2);
                        break;
                }
            } else {
                etp = DetailedInstrumentEntity.Detail.Unknown.INSTANCE;
                list2 = groupDataBelowOnePercent2;
            }
            DetailedInstrumentEntity.Detail detail = etp;
            InstrumentPriceHistory priceHistory = from.getPriceHistory();
            if (priceHistory != null) {
                Number dayHigh = priceHistory.getDayHigh();
                Double valueOf4 = dayHigh != null ? Double.valueOf(dayHigh.doubleValue()) : null;
                Number dayLow = priceHistory.getDayLow();
                Double valueOf5 = dayLow != null ? Double.valueOf(dayLow.doubleValue()) : null;
                Number yearChange = priceHistory.getYearChange();
                Double valueOf6 = yearChange != null ? Double.valueOf(yearChange.doubleValue()) : null;
                Number yearHigh = priceHistory.getYearHigh();
                Double valueOf7 = yearHigh != null ? Double.valueOf(yearHigh.doubleValue()) : null;
                Number yearLow = priceHistory.getYearLow();
                instrumentPriceHistory = new DetailedInstrumentEntity.InstrumentPriceHistory(valueOf4, valueOf5, valueOf6, valueOf7, yearLow != null ? Double.valueOf(yearLow.doubleValue()) : null);
            } else {
                instrumentPriceHistory = null;
            }
            return new DetailedInstrumentEntity(assetTypeEntity, str2, isin, name, displayName, str, id, exchangeSource4, logo, assetClassID, assetClassName, assetClassSpecification, issuer, issuerCountryCode, groupDataBelowOnePercent, list2, averageBidOfferSpread, instrumentPrice, instrumentPriceHistory, fractionalQuantityPrecision, minimumInitialAmount, minimumAdditionalAmount, arrayList4, list, complexity2, detail);
        } catch (Exception e) {
            e.printStackTrace();
            throw new MalformedContractException(e);
        }
    }

    private final List<InstrumentComponentWeightEntity> groupDataBelowOnePercent(List<InstrumentComponentWeightEntity> data) {
        Object obj;
        List<InstrumentComponentWeightEntity> list = data;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (isBelowThreshold(Double.valueOf(((InstrumentComponentWeightEntity) obj2).getWeight()))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((InstrumentComponentWeightEntity) obj).getCode(), "XX")) {
                break;
            }
        }
        InstrumentComponentWeightEntity instrumentComponentWeightEntity = (InstrumentComponentWeightEntity) obj;
        if (arrayList2.isEmpty() && instrumentComponentWeightEntity == null) {
            return data;
        }
        Iterator it2 = arrayList2.iterator();
        double d = 0.0d;
        while (it2.hasNext()) {
            d += ((InstrumentComponentWeightEntity) it2.next()).getWeight();
        }
        double weight = d + (instrumentComponentWeightEntity != null ? instrumentComponentWeightEntity.getWeight() : 0.0d);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            InstrumentComponentWeightEntity instrumentComponentWeightEntity2 = (InstrumentComponentWeightEntity) obj3;
            if (!Intrinsics.areEqual(instrumentComponentWeightEntity2.getCode(), "XX") && !isBelowThreshold(Double.valueOf(instrumentComponentWeightEntity2.getWeight()))) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = arrayList3;
        return isBelowThreshold(Double.valueOf(weight)) ? arrayList4 : CollectionsKt.plus((Collection<? extends InstrumentComponentWeightEntity>) arrayList4, new InstrumentComponentWeightEntity(Request.JsonKeys.OTHER, weight));
    }

    private final boolean isBelowThreshold(Number weight) {
        return MathKt.roundToInt(weight.doubleValue() * ((double) 100)) < 1;
    }

    private final DetailedInstrumentEntity.InstrumentProductType toEnumEntity(DetailedInstrument.InstrumentProductType instrumentProductType) {
        int i = WhenMappings.$EnumSwitchMapping$9[instrumentProductType.ordinal()];
        if (i == 1) {
            return DetailedInstrumentEntity.InstrumentProductType.INCOME;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return DetailedInstrumentEntity.InstrumentProductType.GROWTH;
    }

    private final DetailedInstrumentEntity.DateFrequency toEnumEntity(DetailedInstrument.DateFrequency dateFrequency) {
        switch (dateFrequency == null ? -1 : WhenMappings.$EnumSwitchMapping$10[dateFrequency.ordinal()]) {
            case -1:
                return DetailedInstrumentEntity.DateFrequency.UNKNOWN;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return DetailedInstrumentEntity.DateFrequency.YEARLY;
            case 2:
                return DetailedInstrumentEntity.DateFrequency.SEMIANNUAL;
            case 3:
                return DetailedInstrumentEntity.DateFrequency.BIENNIALLY;
            case 4:
                return DetailedInstrumentEntity.DateFrequency.QUARTERLY;
            case 5:
                return DetailedInstrumentEntity.DateFrequency.THRICE_ANNUALLY;
            case 6:
                return DetailedInstrumentEntity.DateFrequency.MONTHLY;
            case 7:
                return DetailedInstrumentEntity.DateFrequency.SEMIMONTHLY;
            case 8:
                return DetailedInstrumentEntity.DateFrequency.BIMONTHLY;
            case 9:
                return DetailedInstrumentEntity.DateFrequency.WEEKLY;
            case 10:
                return DetailedInstrumentEntity.DateFrequency.DAILY;
        }
    }

    private final DetailedInstrumentEntity.RedemptionType toEnumEntity(DetailedInstrument.RedemptionType redemptionType) {
        int i = WhenMappings.$EnumSwitchMapping$11[redemptionType.ordinal()];
        if (i == 1) {
            return DetailedInstrumentEntity.RedemptionType.MATURITY;
        }
        if (i == 2) {
            return DetailedInstrumentEntity.RedemptionType.EARLY;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return DetailedInstrumentEntity.RedemptionType.PARTIAL;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public DetailedInstrument mapTo(DetailedInstrumentEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("This mapper is unsupported");
    }
}
