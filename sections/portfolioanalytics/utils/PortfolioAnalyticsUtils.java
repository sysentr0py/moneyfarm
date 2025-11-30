package com.moneyfarm.sections.portfolioanalytics.utils;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.BreakdownIdType;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioAnalyticsUtils.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u00020\r*\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u001e\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/utils/PortfolioAnalyticsUtils;", "", "<init>", "()V", "toColor", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/runtime/Composable;", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "criteria", "Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "(Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;Lcom/moneyfarm/domain/entities/portfolio/Criteria;)Lkotlin/jvm/functions/Function2;", "toLabel", "", "FALLBACK_COLOR", "getFALLBACK_COLOR", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "EMPTY_PIE_CHART_DATA", "", "Lcom/moneyfarm/ds/composables/models/PieChartData;", "getEMPTY_PIE_CHART_DATA", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAnalyticsUtils {
    public static final int $stable;
    private static final List<PieChartData> EMPTY_PIE_CHART_DATA;
    private static final Function2<Composer, Integer, Color> FALLBACK_COLOR;
    public static final PortfolioAnalyticsUtils INSTANCE = new PortfolioAnalyticsUtils();

    /* compiled from: PortfolioAnalyticsUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
                iArr[BreakdownIdType.Certificate.ordinal()] = 5;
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
                iArr[BreakdownIdType.IndividualBond.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BreakdownIdType.EmergingMarketsEquity.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BreakdownIdType.DevelopedMarketsEquity.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BreakdownIdType.CommoditiesAndRealEstate.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BreakdownIdType.Cash.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BreakdownIdType.MultiAsset.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BreakdownIdType.Other.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BreakdownIdType.ConsumerCyclicals.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BreakdownIdType.Energy.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BreakdownIdType.Finance.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BreakdownIdType.ConsumerNonCyclicals.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BreakdownIdType.Industrials.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BreakdownIdType.NonEnergyMaterials.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BreakdownIdType.Technology.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BreakdownIdType.Telecommunications.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BreakdownIdType.Utilities.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BreakdownIdType.NonCorporate.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BreakdownIdType.China.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BreakdownIdType.EmergingExChina.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[BreakdownIdType.Eurozone.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[BreakdownIdType.Global.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[BreakdownIdType.Japan.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[BreakdownIdType.OtherDeveloped.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[BreakdownIdType.UnitedKingdom.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[BreakdownIdType.UnitStates.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[BreakdownIdType.Right.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[BreakdownIdType.Unknown.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Criteria.values().length];
            try {
                iArr2[Criteria.AssetType.ordinal()] = 1;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr2[Criteria.AssetClass.ordinal()] = 2;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr2[Criteria.Sector.ordinal()] = 3;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr2[Criteria.Geography.ordinal()] = 4;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr2[Criteria.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused42) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private PortfolioAnalyticsUtils() {
    }

    public final Function2<Composer, Integer, Color> toColor(BreakdownIdType breakdownIdType, Criteria criteria) {
        Intrinsics.checkNotNullParameter(breakdownIdType, "<this>");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        int i = WhenMappings.$EnumSwitchMapping$1[criteria.ordinal()];
        if (i == 1) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[breakdownIdType.ordinal()];
            if (i2 == 1) {
                return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20469invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20469invokeWaAFU9c(Composer composer, int i3) {
                        composer.startReplaceGroup(1519160530);
                        ComposerKt.sourceInformation(composer, "C16@679L6:PortfolioAnalyticsUtils.kt#yw83z8");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1519160530, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:16)");
                        }
                        long m12467getSecondary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12467getSecondary0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12467getSecondary0d7_KjU;
                    }
                };
            }
            if (i2 == 2) {
                return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20480invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20480invokeWaAFU9c(Composer composer, int i3) {
                        composer.startReplaceGroup(1380063369);
                        ComposerKt.sourceInformation(composer, "C20@804L6:PortfolioAnalyticsUtils.kt#yw83z8");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1380063369, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:20)");
                        }
                        long m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12469getSixth0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12469getSixth0d7_KjU;
                    }
                };
            }
            if (i2 == 3) {
                return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20491invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20491invokeWaAFU9c(Composer composer, int i3) {
                        composer.startReplaceGroup(-705779446);
                        ComposerKt.sourceInformation(composer, "C24@920L6:PortfolioAnalyticsUtils.kt#yw83z8");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-705779446, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:24)");
                        }
                        long m12468getSeventh0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12468getSeventh0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12468getSeventh0d7_KjU;
                    }
                };
            }
            if (i2 == 4) {
                return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20492invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20492invokeWaAFU9c(Composer composer, int i3) {
                        composer.startReplaceGroup(1503345035);
                        ComposerKt.sourceInformation(composer, "C28@1037L6:PortfolioAnalyticsUtils.kt#yw83z8");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1503345035, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:28)");
                        }
                        long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12414getMain0d7_KjU;
                    }
                };
            }
            if (i2 == 5) {
                return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20493invokeWaAFU9c(composer, num.intValue()));
                    }

                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20493invokeWaAFU9c(Composer composer, int i3) {
                        composer.startReplaceGroup(-582497780);
                        ComposerKt.sourceInformation(composer, "C32@1160L6:PortfolioAnalyticsUtils.kt#yw83z8");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-582497780, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:32)");
                        }
                        long m12471getTertiary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12471getTertiary0d7_KjU();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return m12471getTertiary0d7_KjU;
                    }
                };
            }
            return FALLBACK_COLOR;
        }
        if (i == 2) {
            switch (WhenMappings.$EnumSwitchMapping$0[breakdownIdType.ordinal()]) {
                case 5:
                case 16:
                case 17:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20497invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20497invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(-1386015870);
                            ComposerKt.sourceInformation(composer, "C61@2266L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1386015870, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:61)");
                            }
                            long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12430getMain0d7_KjU;
                        }
                    };
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$6
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20494invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20494invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(927772937);
                            ComposerKt.sourceInformation(composer, "C45@1710L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(927772937, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:45)");
                            }
                            long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12414getMain0d7_KjU;
                        }
                    };
                case 12:
                case 13:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$7
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20495invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20495invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(399387392);
                            ComposerKt.sourceInformation(composer, "C50@1895L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(399387392, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:50)");
                            }
                            long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12422getMain0d7_KjU;
                        }
                    };
                case 14:
                case 15:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20496invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20496invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(1654169409);
                            ComposerKt.sourceInformation(composer, "C55@2067L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1654169409, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:55)");
                            }
                            long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12430getMain0d7_KjU;
                        }
                    };
                default:
                    return FALLBACK_COLOR;
            }
        }
        if (i == 3) {
            switch (WhenMappings.$EnumSwitchMapping$0[breakdownIdType.ordinal()]) {
                case 17:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$20
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20481invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20481invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(1858564587);
                            ComposerKt.sourceInformation(composer, "C109@3762L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1858564587, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:109)");
                            }
                            long m12462getEleventh0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12462getEleventh0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12462getEleventh0d7_KjU;
                        }
                    };
                case 18:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$10
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20470invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20470invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(1727347466);
                            ComposerKt.sourceInformation(composer, "C69@2523L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1727347466, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:69)");
                            }
                            long m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12469getSixth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12469getSixth0d7_KjU;
                        }
                    };
                case 19:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$11
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20471invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20471invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(1198961921);
                            ComposerKt.sourceInformation(composer, "C73@2640L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1198961921, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:73)");
                            }
                            long m12463getFifth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12463getFifth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12463getFifth0d7_KjU;
                        }
                    };
                case 20:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$12
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20472invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20472invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(-1841223358);
                            ComposerKt.sourceInformation(composer, "C77@2758L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1841223358, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:77)");
                            }
                            long m12471getTertiary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12471getTertiary0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12471getTertiary0d7_KjU;
                        }
                    };
                case 21:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$13
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20473invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20473invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(-586441341);
                            ComposerKt.sourceInformation(composer, "C81@2892L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-586441341, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:81)");
                            }
                            long m12468getSeventh0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12468getSeventh0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12468getSeventh0d7_KjU;
                        }
                    };
                case 22:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$14
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20474invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20474invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(668340676);
                            ComposerKt.sourceInformation(composer, "C85@3016L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(668340676, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:85)");
                            }
                            long m12464getFourth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12464getFourth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12464getFourth0d7_KjU;
                        }
                    };
                case 23:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$15
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20475invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20475invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(1923122693);
                            ComposerKt.sourceInformation(composer, "C89@3146L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1923122693, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:89)");
                            }
                            long m12461getEighth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12461getEighth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12461getEighth0d7_KjU;
                        }
                    };
                case 24:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$16
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20476invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20476invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(-1117062586);
                            ComposerKt.sourceInformation(composer, "C93@3268L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1117062586, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:93)");
                            }
                            long m12466getPrimary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12466getPrimary0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12466getPrimary0d7_KjU;
                        }
                    };
                case 25:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$17
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20477invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20477invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(137719431);
                            ComposerKt.sourceInformation(composer, "C97@3399L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(137719431, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:97)");
                            }
                            long m12465getNinth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12465getNinth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12465getNinth0d7_KjU;
                        }
                    };
                case 26:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$18
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20478invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20478invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(1392501448);
                            ComposerKt.sourceInformation(composer, "C101@3519L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1392501448, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:101)");
                            }
                            long m12467getSecondary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12467getSecondary0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12467getSecondary0d7_KjU;
                        }
                    };
                case 27:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$19
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20479invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20479invokeWaAFU9c(Composer composer, int i3) {
                            composer.startReplaceGroup(-1647683831);
                            ComposerKt.sourceInformation(composer, "C105@3646L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1647683831, i3, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:105)");
                            }
                            long m12470getTenth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12470getTenth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12470getTenth0d7_KjU;
                        }
                    };
                default:
                    return FALLBACK_COLOR;
            }
        }
        if (i != 4) {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            return FALLBACK_COLOR;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[breakdownIdType.ordinal()];
        if (i3 != 17) {
            switch (i3) {
                case 28:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$21
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20482invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20482invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(-1768045301);
                            ComposerKt.sourceInformation(composer, "C117@4004L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1768045301, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:117)");
                            }
                            long m12464getFourth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12464getFourth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12464getFourth0d7_KjU;
                        }
                    };
                case 29:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$22
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20483invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20483invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(1998536450);
                            ComposerKt.sourceInformation(composer, "C121@4131L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1998536450, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:121)");
                            }
                            long m12463getFifth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12463getFifth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12463getFifth0d7_KjU;
                        }
                    };
                case 30:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$23
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20484invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20484invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(-1041648829);
                            ComposerKt.sourceInformation(composer, "C125@4250L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1041648829, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:125)");
                            }
                            long m12467getSecondary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12467getSecondary0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12467getSecondary0d7_KjU;
                        }
                    };
                case 31:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$24
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20485invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20485invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(213133188);
                            ComposerKt.sourceInformation(composer, "C129@4371L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(213133188, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:129)");
                            }
                            long m12461getEighth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12461getEighth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12461getEighth0d7_KjU;
                        }
                    };
                case 32:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$25
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20486invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20486invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(1467915205);
                            ComposerKt.sourceInformation(composer, "C133@4488L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1467915205, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:133)");
                            }
                            long m12468getSeventh0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12468getSeventh0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12468getSeventh0d7_KjU;
                        }
                    };
                case 33:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$26
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20487invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20487invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(-1572270074);
                            ComposerKt.sourceInformation(composer, "C137@4615L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1572270074, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:137)");
                            }
                            long m12471getTertiary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12471getTertiary0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12471getTertiary0d7_KjU;
                        }
                    };
                case 34:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$27
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20488invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20488invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(-317488057);
                            ComposerKt.sourceInformation(composer, "C141@4742L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-317488057, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:141)");
                            }
                            long m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12469getSixth0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12469getSixth0d7_KjU;
                        }
                    };
                case 35:
                    return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$28
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                            return Color.m6094boximpl(m20489invokeWaAFU9c(composer, num.intValue()));
                        }

                        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                        public final long m20489invokeWaAFU9c(Composer composer, int i4) {
                            composer.startReplaceGroup(937293960);
                            ComposerKt.sourceInformation(composer, "C145@4863L6:PortfolioAnalyticsUtils.kt#yw83z8");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(937293960, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:145)");
                            }
                            long m12466getPrimary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12466getPrimary0d7_KjU();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            composer.endReplaceGroup();
                            return m12466getPrimary0d7_KjU;
                        }
                    };
                default:
                    return FALLBACK_COLOR;
            }
        }
        return new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$toColor$29
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20490invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20490invokeWaAFU9c(Composer composer, int i4) {
                composer.startReplaceGroup(-2102891319);
                ComposerKt.sourceInformation(composer, "C149@4981L6:PortfolioAnalyticsUtils.kt#yw83z8");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2102891319, i4, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.toColor.<anonymous> (PortfolioAnalyticsUtils.kt:149)");
                }
                long m12462getEleventh0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12462getEleventh0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12462getEleventh0d7_KjU;
            }
        };
    }

    public final String toLabel(BreakdownIdType breakdownIdType, Criteria criteria) {
        String m15716getPortfolioInsightTypeEtfJxLJQgU;
        Intrinsics.checkNotNullParameter(breakdownIdType, "<this>");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        MfS.Companion companion = MfS.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[breakdownIdType.ordinal()]) {
            case 1:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15716getPortfolioInsightTypeEtfJxLJQgU();
                break;
            case 2:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15722getPortfolioInsightTypeMutualFundsJxLJQgU();
                break;
            case 3:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15730getPortfolioInsightTypeStocksJxLJQgU();
                break;
            case 4:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15703getPortfolioInsightTypeBondsJxLJQgU();
                break;
            case 5:
                int i = WhenMappings.$EnumSwitchMapping$1[criteria.ordinal()];
                if (i == 1) {
                    m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15708getPortfolioInsightTypeCertificatesJxLJQgU();
                    break;
                } else if (i == 2) {
                    m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15655getPortfolioInsightAssetClassCertificatesJxLJQgU();
                    break;
                } else {
                    m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15708getPortfolioInsightTypeCertificatesJxLJQgU();
                    break;
                }
            case 6:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15654getPortfolioInsightAssetClassCashAndShortGovBondsJxLJQgU();
                break;
            case 7:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15658getPortfolioInsightAssetClassDevelopedMarketsGovBondsJxLJQgU();
                break;
            case 8:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15664x80659ba7();
                break;
            case 9:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15663getPortfolioInsightAssetClassInflationLinkedBondsJxLJQgU();
                break;
            case 10:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15662xb3ec8b6c();
                break;
            case 11:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15651getPortfolioInsightAssetClassBondsJxLJQgU();
                break;
            case 12:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15660getPortfolioInsightAssetClassEmergingMarketsEquityJxLJQgU();
                break;
            case 13:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15657getPortfolioInsightAssetClassDevelopedMarketsEquityJxLJQgU();
                break;
            case 14:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15656getPortfolioInsightAssetClassCommoditiesAndRealEstateJxLJQgU();
                break;
            case 15:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15652getPortfolioInsightAssetClassCashJxLJQgU();
                break;
            case 16:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15665getPortfolioInsightAssetClassMultiAssetJxLJQgU();
                break;
            case 17:
                int i2 = WhenMappings.$EnumSwitchMapping$1[criteria.ordinal()];
                if (i2 == 2) {
                    m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15666getPortfolioInsightAssetClassOtherJxLJQgU();
                    break;
                } else if (i2 == 3) {
                    m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15696getPortfolioInsightSectorOtherJxLJQgU();
                    break;
                } else if (i2 == 4) {
                    m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15682getPortfolioInsightGeographyOtherJxLJQgU();
                    break;
                } else {
                    m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15666getPortfolioInsightAssetClassOtherJxLJQgU();
                    break;
                }
            case 18:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15688getPortfolioInsightSectorConsumerDiscretionaryJxLJQgU();
                break;
            case 19:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15690getPortfolioInsightSectorEnergyJxLJQgU();
                break;
            case 20:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15691getPortfolioInsightSectorFinancialsJxLJQgU();
                break;
            case 21:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15689getPortfolioInsightSectorConsumerStaplesJxLJQgU();
                break;
            case 22:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15692getPortfolioInsightSectorIndustrialJxLJQgU();
                break;
            case 23:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15694getPortfolioInsightSectorMaterialsJxLJQgU();
                break;
            case 24:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15693getPortfolioInsightSectorInformationTechnologyJxLJQgU();
                break;
            case 25:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15687getPortfolioInsightSectorCommunicationServicesJxLJQgU();
                break;
            case 26:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15697getPortfolioInsightSectorUtilitiesJxLJQgU();
                break;
            case 27:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15695getPortfolioInsightSectorNonCorporateJxLJQgU();
                break;
            case 28:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15677getPortfolioInsightGeographyChinaJxLJQgU();
                break;
            case 29:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15678getPortfolioInsightGeographyEmergingMarketsJxLJQgU();
                break;
            case 30:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15679getPortfolioInsightGeographyEurozoneJxLJQgU();
                break;
            case 31:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15680getPortfolioInsightGeographyGlobalJxLJQgU();
                break;
            case 32:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15681getPortfolioInsightGeographyJapanJxLJQgU();
                break;
            case 33:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15683getPortfolioInsightGeographyOtherDevelopedMarketsJxLJQgU();
                break;
            case 34:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15684getPortfolioInsightGeographyUkJxLJQgU();
                break;
            case 35:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15685getPortfolioInsightGeographyUsJxLJQgU();
                break;
            case 36:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15726getPortfolioInsightTypeRightJxLJQgU();
                break;
            case 37:
                m15716getPortfolioInsightTypeEtfJxLJQgU = MfSSmithersKey.INSTANCE.m15666getPortfolioInsightAssetClassOtherJxLJQgU();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return companion.m12700smithersCeaDx_A(m15716getPortfolioInsightTypeEtfJxLJQgU, new MfSParam[0]);
    }

    static {
        PortfolioAnalyticsUtils$FALLBACK_COLOR$1 portfolioAnalyticsUtils$FALLBACK_COLOR$1 = new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils$FALLBACK_COLOR$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20468invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20468invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1979783987);
                ComposerKt.sourceInformation(composer, "C222@10097L6:PortfolioAnalyticsUtils.kt#yw83z8");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1979783987, i, -1, "com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils.FALLBACK_COLOR.<anonymous> (PortfolioAnalyticsUtils.kt:222)");
                }
                long m12472getTwelfth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12472getTwelfth0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12472getTwelfth0d7_KjU;
            }
        };
        FALLBACK_COLOR = portfolioAnalyticsUtils$FALLBACK_COLOR$1;
        EMPTY_PIE_CHART_DATA = CollectionsKt.listOf(new PieChartData("", "", "", 100.0d, portfolioAnalyticsUtils$FALLBACK_COLOR$1));
        $stable = 8;
    }

    public final Function2<Composer, Integer, Color> getFALLBACK_COLOR() {
        return FALLBACK_COLOR;
    }

    public final List<PieChartData> getEMPTY_PIE_CHART_DATA() {
        return EMPTY_PIE_CHART_DATA;
    }
}
