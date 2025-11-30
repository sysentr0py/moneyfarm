package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioBreakdownEntity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u00062"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Etf", "MutualFund", "Stock", "Bond", "Right", "CashAndShortTermGovernmentBonds", "DevelopedMarketsGovernmentBonds", "InvestmentGradeCorporateBonds", "InflationLinkedBonds", "HighYieldAndEmergingMarketsBonds", "DevelopedMarketsEquity", "EmergingMarketsEquity", "CommoditiesAndRealEstate", "Cash", "MultiAsset", "IndividualBond", "ConsumerCyclicals", "Energy", "Finance", "ConsumerNonCyclicals", "Industrials", "NonEnergyMaterials", "Technology", "Telecommunications", "Utilities", "NonCorporate", "Certificate", "Other", "Unknown", "China", "EmergingExChina", "Eurozone", "Global", "Japan", "OtherDeveloped", "UnitedKingdom", "UnitStates", "filterByCriteria", "", "criteriaId", "Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BreakdownIdType implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BreakdownIdType[] $VALUES;
    private final String key;
    public static final BreakdownIdType Etf = new BreakdownIdType("Etf", 0, "etf");
    public static final BreakdownIdType MutualFund = new BreakdownIdType("MutualFund", 1, "mutual-fund");
    public static final BreakdownIdType Stock = new BreakdownIdType("Stock", 2, InstrumentTradingActivity.PARAM_STOCK_DETAIL);
    public static final BreakdownIdType Bond = new BreakdownIdType("Bond", 3, "bond");
    public static final BreakdownIdType Right = new BreakdownIdType("Right", 4, "right");
    public static final BreakdownIdType CashAndShortTermGovernmentBonds = new BreakdownIdType("CashAndShortTermGovernmentBonds", 5, "cash-and-short-term-government-bonds");
    public static final BreakdownIdType DevelopedMarketsGovernmentBonds = new BreakdownIdType("DevelopedMarketsGovernmentBonds", 6, "developed-markets-government-bonds");
    public static final BreakdownIdType InvestmentGradeCorporateBonds = new BreakdownIdType("InvestmentGradeCorporateBonds", 7, "investment-grade-corporate-bonds");
    public static final BreakdownIdType InflationLinkedBonds = new BreakdownIdType("InflationLinkedBonds", 8, "inflation-linked-bonds");
    public static final BreakdownIdType HighYieldAndEmergingMarketsBonds = new BreakdownIdType("HighYieldAndEmergingMarketsBonds", 9, "high-yield-and-emerging-markets-bonds");
    public static final BreakdownIdType DevelopedMarketsEquity = new BreakdownIdType("DevelopedMarketsEquity", 10, "developed-markets-equity");
    public static final BreakdownIdType EmergingMarketsEquity = new BreakdownIdType("EmergingMarketsEquity", 11, "emerging-markets-equity");
    public static final BreakdownIdType CommoditiesAndRealEstate = new BreakdownIdType("CommoditiesAndRealEstate", 12, "commodities-and-real-estate");
    public static final BreakdownIdType Cash = new BreakdownIdType("Cash", 13, InvestmentStyleKt.CASH_KEY);
    public static final BreakdownIdType MultiAsset = new BreakdownIdType("MultiAsset", 14, "multi-asset");
    public static final BreakdownIdType IndividualBond = new BreakdownIdType("IndividualBond", 15, "individual-bond");
    public static final BreakdownIdType ConsumerCyclicals = new BreakdownIdType("ConsumerCyclicals", 16, "consumer-cyclicals");
    public static final BreakdownIdType Energy = new BreakdownIdType("Energy", 17, "energy");
    public static final BreakdownIdType Finance = new BreakdownIdType("Finance", 18, "finance");
    public static final BreakdownIdType ConsumerNonCyclicals = new BreakdownIdType("ConsumerNonCyclicals", 19, "consumer-non-cyclicals");
    public static final BreakdownIdType Industrials = new BreakdownIdType("Industrials", 20, "industrials");
    public static final BreakdownIdType NonEnergyMaterials = new BreakdownIdType("NonEnergyMaterials", 21, "non-energy-materials");
    public static final BreakdownIdType Technology = new BreakdownIdType("Technology", 22, "technology");
    public static final BreakdownIdType Telecommunications = new BreakdownIdType("Telecommunications", 23, "telecommunications");
    public static final BreakdownIdType Utilities = new BreakdownIdType("Utilities", 24, "utilities");
    public static final BreakdownIdType NonCorporate = new BreakdownIdType("NonCorporate", 25, "non-corporate");
    public static final BreakdownIdType Certificate = new BreakdownIdType("Certificate", 26, "certificate");
    public static final BreakdownIdType Other = new BreakdownIdType("Other", 27, Request.JsonKeys.OTHER);
    public static final BreakdownIdType Unknown = new BreakdownIdType("Unknown", 28, "");
    public static final BreakdownIdType China = new BreakdownIdType("China", 29, "china");
    public static final BreakdownIdType EmergingExChina = new BreakdownIdType("EmergingExChina", 30, "emerging");
    public static final BreakdownIdType Eurozone = new BreakdownIdType("Eurozone", 31, "eurozone");
    public static final BreakdownIdType Global = new BreakdownIdType("Global", 32, "global");
    public static final BreakdownIdType Japan = new BreakdownIdType("Japan", 33, "japan");
    public static final BreakdownIdType OtherDeveloped = new BreakdownIdType("OtherDeveloped", 34, "other-developed");
    public static final BreakdownIdType UnitedKingdom = new BreakdownIdType("UnitedKingdom", 35, "united-kingdom");
    public static final BreakdownIdType UnitStates = new BreakdownIdType("UnitStates", 36, "united-states");

    /* compiled from: PortfolioBreakdownEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BreakdownIdType.values().length];
            try {
                iArr[BreakdownIdType.Etf.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BreakdownIdType.MutualFund.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BreakdownIdType.Stock.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BreakdownIdType.Bond.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BreakdownIdType.Right.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BreakdownIdType.CashAndShortTermGovernmentBonds.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BreakdownIdType.DevelopedMarketsGovernmentBonds.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BreakdownIdType.InvestmentGradeCorporateBonds.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BreakdownIdType.InflationLinkedBonds.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BreakdownIdType.HighYieldAndEmergingMarketsBonds.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BreakdownIdType.DevelopedMarketsEquity.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BreakdownIdType.EmergingMarketsEquity.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BreakdownIdType.CommoditiesAndRealEstate.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BreakdownIdType.Cash.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BreakdownIdType.MultiAsset.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BreakdownIdType.IndividualBond.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BreakdownIdType.ConsumerCyclicals.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BreakdownIdType.Energy.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BreakdownIdType.Finance.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BreakdownIdType.ConsumerNonCyclicals.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BreakdownIdType.Industrials.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BreakdownIdType.NonEnergyMaterials.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BreakdownIdType.Technology.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BreakdownIdType.Telecommunications.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BreakdownIdType.Utilities.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BreakdownIdType.NonCorporate.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BreakdownIdType.Certificate.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BreakdownIdType.Other.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BreakdownIdType.China.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[BreakdownIdType.EmergingExChina.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[BreakdownIdType.Eurozone.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[BreakdownIdType.Global.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[BreakdownIdType.Japan.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[BreakdownIdType.OtherDeveloped.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[BreakdownIdType.UnitedKingdom.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[BreakdownIdType.UnitStates.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[BreakdownIdType.Unknown.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ BreakdownIdType[] $values() {
        return new BreakdownIdType[]{Etf, MutualFund, Stock, Bond, Right, CashAndShortTermGovernmentBonds, DevelopedMarketsGovernmentBonds, InvestmentGradeCorporateBonds, InflationLinkedBonds, HighYieldAndEmergingMarketsBonds, DevelopedMarketsEquity, EmergingMarketsEquity, CommoditiesAndRealEstate, Cash, MultiAsset, IndividualBond, ConsumerCyclicals, Energy, Finance, ConsumerNonCyclicals, Industrials, NonEnergyMaterials, Technology, Telecommunications, Utilities, NonCorporate, Certificate, Other, Unknown, China, EmergingExChina, Eurozone, Global, Japan, OtherDeveloped, UnitedKingdom, UnitStates};
    }

    public static EnumEntries<BreakdownIdType> getEntries() {
        return $ENTRIES;
    }

    public static BreakdownIdType valueOf(String str) {
        return (BreakdownIdType) Enum.valueOf(BreakdownIdType.class, str);
    }

    public static BreakdownIdType[] values() {
        return (BreakdownIdType[]) $VALUES.clone();
    }

    private BreakdownIdType(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        BreakdownIdType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final boolean filterByCriteria(Criteria criteriaId) {
        Intrinsics.checkNotNullParameter(criteriaId, "criteriaId");
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return criteriaId == Criteria.AssetType;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                return criteriaId == Criteria.AssetClass;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return criteriaId == Criteria.Sector;
            case 27:
                return criteriaId == Criteria.AssetType || criteriaId == Criteria.AssetClass;
            case 28:
                return criteriaId == Criteria.AssetClass || criteriaId == Criteria.Sector || criteriaId == Criteria.Geography;
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
                return criteriaId == Criteria.Geography;
            case 37:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
