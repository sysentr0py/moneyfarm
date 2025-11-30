package com.moneyfarm.sections.instrument;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentTickSize;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderInstrumentPriceEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingSideEntity;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.sections.instrument.InstrumentDetailState;
import com.moneyfarm.sections.instrument.SectionInstrumentDetail;
import com.moneyfarm.sections.instrument.composable.BottomSheetEffect;
import com.moneyfarm.sections.instrument.composable.atoms.InfoBoxItemModel;
import com.moneyfarm.sections.instrument.composable.atoms.SegmentedInformationModel;
import com.moneyfarm.sections.instrument.model.HistoriesUIModel;
import com.moneyfarm.sections.instrument.model.InstrumentInsight;
import com.moneyfarm.sections.instrument.model.InstrumentInsightType;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.ui.models.NotificationUiModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailScreenKt {
    public static final ComposableSingletons$InstrumentDetailScreenKt INSTANCE = new ComposableSingletons$InstrumentDetailScreenKt();

    /* renamed from: lambda$-1587082801, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f571lambda$1587082801 = ComposableLambdaKt.composableLambdaInstance(-1587082801, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1587082801$lambda$0;
            lambda__1587082801$lambda$0 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1587082801$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1587082801$lambda$0;
        }
    });

    /* renamed from: lambda$-1137019526, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f570lambda$1137019526 = ComposableLambdaKt.composableLambdaInstance(-1137019526, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1137019526$lambda$18;
            lambda__1137019526$lambda$18 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1137019526$lambda$18((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1137019526$lambda$18;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$766224026 = ComposableLambdaKt.composableLambdaInstance(766224026, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_766224026$lambda$19;
            lambda_766224026$lambda$19 = ComposableSingletons$InstrumentDetailScreenKt.lambda_766224026$lambda$19((Composer) obj, ((Integer) obj2).intValue());
            return lambda_766224026$lambda$19;
        }
    });

    /* renamed from: lambda$-1796399650, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f572lambda$1796399650 = ComposableLambdaKt.composableLambdaInstance(-1796399650, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda18
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1796399650$lambda$32;
            lambda__1796399650$lambda$32 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1796399650$lambda$32((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1796399650$lambda$32;
        }
    });

    /* renamed from: lambda$-401053506, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f573lambda$401053506 = ComposableLambdaKt.composableLambdaInstance(-401053506, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda19
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__401053506$lambda$33;
            lambda__401053506$lambda$33 = ComposableSingletons$InstrumentDetailScreenKt.lambda__401053506$lambda$33((Composer) obj, ((Integer) obj2).intValue());
            return lambda__401053506$lambda$33;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1818049938 = ComposableLambdaKt.composableLambdaInstance(1818049938, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda20
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1818049938$lambda$46;
            lambda_1818049938$lambda$46 = ComposableSingletons$InstrumentDetailScreenKt.lambda_1818049938$lambda$46((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1818049938$lambda$46;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$228442226 = ComposableLambdaKt.composableLambdaInstance(228442226, false, new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda21
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_228442226$lambda$47;
            lambda_228442226$lambda$47 = ComposableSingletons$InstrumentDetailScreenKt.lambda_228442226$lambda$47((Composer) obj, ((Integer) obj2).intValue());
            return lambda_228442226$lambda$47;
        }
    });

    /* renamed from: getLambda$-1137019526$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18892getLambda$1137019526$app_playStoreRelease() {
        return f570lambda$1137019526;
    }

    /* renamed from: getLambda$-1587082801$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18893getLambda$1587082801$app_playStoreRelease() {
        return f571lambda$1587082801;
    }

    /* renamed from: getLambda$-1796399650$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18894getLambda$1796399650$app_playStoreRelease() {
        return f572lambda$1796399650;
    }

    /* renamed from: getLambda$-401053506$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18895getLambda$401053506$app_playStoreRelease() {
        return f573lambda$401053506;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1818049938$app_playStoreRelease() {
        return lambda$1818049938;
    }

    public final Function2<Composer, Integer, Unit> getLambda$228442226$app_playStoreRelease() {
        return lambda$228442226;
    }

    public final Function2<Composer, Integer, Unit> getLambda$766224026$app_playStoreRelease() {
        return lambda$766224026;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1587082801$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C225@10375L15:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1587082801, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt.lambda$-1587082801.<anonymous> (InstrumentDetailScreen.kt:225)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_766224026$lambda$19(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C760@44801L10873:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(766224026, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt.lambda$766224026.<anonymous> (InstrumentDetailScreen.kt:760)");
            }
            SmithersContextKt.SmithersContext(null, f570lambda$1137019526, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1137019526$lambda$18(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C958@55390L2,961@55529L2,960@55484L2,962@55563L2,963@55601L2,964@55648L2,812@47040L8624:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1137019526, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt.lambda$-1137019526.<anonymous> (InstrumentDetailScreen.kt:761)");
            }
            Instant now = Instant.now();
            now.plusSeconds(60L);
            Unit unit = Unit.INSTANCE;
            Instant now2 = Instant.now();
            now2.plusSeconds(120L);
            Unit unit2 = Unit.INSTANCE;
            Instant now3 = Instant.now();
            now3.plusSeconds(180L);
            Unit unit3 = Unit.INSTANCE;
            Instant now4 = Instant.now();
            now4.plusSeconds(240L);
            Unit unit4 = Unit.INSTANCE;
            Instant now5 = Instant.now();
            now5.plusSeconds(300L);
            Unit unit5 = Unit.INSTANCE;
            List listOf = CollectionsKt.listOf((Object[]) new HistoryMarketPriceEntity[]{new HistoryMarketPriceEntity(Long.valueOf(Instant.now().toEpochMilli()), new BigDecimal(150.5d), false, 4, null), new HistoryMarketPriceEntity(Long.valueOf(now.toEpochMilli()), new BigDecimal(151.2d), false, 4, null), new HistoryMarketPriceEntity(Long.valueOf(now2.toEpochMilli()), new BigDecimal(153.8d), false, 4, null), new HistoryMarketPriceEntity(Long.valueOf(now3.toEpochMilli()), new BigDecimal(154.5d), false, 4, null), new HistoryMarketPriceEntity(Long.valueOf(now4.toEpochMilli()), new BigDecimal(155.5d), false, 4, null), new HistoryMarketPriceEntity(Long.valueOf(now5.toEpochMilli()), new BigDecimal(160.5d), false, 4, null)});
            int i2 = R.drawable.ic_placeholder_stock;
            Double valueOf = Double.valueOf(15.5d);
            Double valueOf2 = Double.valueOf(15.0d);
            Date date = new Date();
            AssetTypeEntity assetTypeEntity = AssetTypeEntity.STOCK;
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            StockDetailUIModel stockDetailUIModel = new StockDetailUIModel("AAPL_US", null, "https://g.foolcdn.com/art/companylogos/square/aapl.png", i2, "US0378331005", "Apple Inc.", valueOf, valueOf2, 4, 189.98d, 1050.75d, 1100.25d, 120.5d, 119.95d, 2944.69d, date, true, assetTypeEntity, 1.0d, CollectionsKt.listOf(new InstrumentTickSize(ZERO, null, new BigDecimal("0.01"))), "USD", null, Double.valueOf(0.92d), 57.66d);
            HistoriesUIModel.Histories histories = new HistoriesUIModel.Histories(new HistoriesUIModel.Histories.PriceUnit.CurrencyValue("USD"), listOf);
            EnumEntries<TimeFrame.Preset> entries = TimeFrame.Preset.getEntries();
            BigDecimal bigDecimal = new BigDecimal("150.0");
            SectionInstrumentDetail.Performance.Button[] buttonArr = {new SectionInstrumentDetail.Performance.Button.Buy("Buy", "prod-123", "port-456", "Dummy Portfolio", true, stockDetailUIModel, true, null, 128, null), new SectionInstrumentDetail.Performance.Button.Sell("Sell", "prod-123", "port-456", "Dummy Portfolio", stockDetailUIModel, true, null, 64, null)};
            AssetTypeEntity assetTypeEntity2 = AssetTypeEntity.STOCK;
            String instant = Instant.now().toString();
            Intrinsics.checkNotNullExpressionValue(instant, "toString(...)");
            TradingOrderInstrumentEntity tradingOrderInstrumentEntity = new TradingOrderInstrumentEntity("AAPL_US", "Apple Inc.", "US0378331005", "USD", "ST", assetTypeEntity2, new TradingOrderInstrumentPriceEntity(189.98d, instant, null), "https://example.com/apple_logo.png");
            TradingAmountEntity tradingAmountEntity = new TradingAmountEntity(TradingAmountTypeEntity.Money, 100.0d);
            TradingSideEntity tradingSideEntity = TradingSideEntity.Buy;
            RecurringOrderStatusEntity recurringOrderStatusEntity = RecurringOrderStatusEntity.Active;
            TradingTimeInForce tradingTimeInForce = TradingTimeInForce.Day;
            String instant2 = Instant.now().toString();
            Intrinsics.checkNotNullExpressionValue(instant2, "toString(...)");
            String instant3 = Instant.now().toString();
            Intrinsics.checkNotNullExpressionValue(instant3, "toString(...)");
            InstrumentDetailState.InstrumentContentState instrumentContentState = new InstrumentDetailState.InstrumentContentState("US0378331005", CollectionsKt.listOf((Object[]) new SectionInstrumentDetail[]{new SectionInstrumentDetail.Header("Apple Inc.", "Technology", "US0378331005", "https://example.com/apple_logo.png", R.drawable.ic_placeholder_stock, "US0378331005"), new SectionInstrumentDetail.PerformanceChart(TimeFrame.Preset.ONE_DAY, bigDecimal, histories, entries, CollectionsKt.listOf((Object[]) new String[]{"150.5", "151.2", "153.8", "154.5", "155.5", "160.5"}), (HistoryMarketPriceEntity) CollectionsKt.last(listOf), Float.valueOf(150.0f), true, true, true, null), new SectionInstrumentDetail.ButtonsSection(SetsKt.setOf((Object[]) buttonArr), "Minimum investment: 1 share"), new SectionInstrumentDetail.Alert(new NotificationUiModel(NotificationType.Info.INSTANCE, null, "This is an informational alert.", null, null, null, null, 122, null), false, 2, null), SectionInstrumentDetail.ActiveRecurringPlan.m18936boximpl(SectionInstrumentDetail.ActiveRecurringPlan.m18937constructorimpl(new TradingRecurringOrderEntity("recurring-1", "port-456", tradingOrderInstrumentEntity, tradingAmountEntity, tradingSideEntity, recurringOrderStatusEntity, tradingTimeInForce, instant2, instant3, CollectionsKt.emptyList(), 1, Date.from(Instant.now().plusSeconds(604800L))))), new SectionInstrumentDetail.YourInvestment(CollectionsKt.listOf(new SegmentedInformationModel("USD", CollectionsKt.listOf((Object[]) new InfoBoxItemModel[]{new InfoBoxItemModel("Shares", "10.5", null, null, false, null, 60, null), new InfoBoxItemModel("Avg. Price", "$150.00", null, null, false, null, 60, null), new InfoBoxItemModel("Market Value", "$1575.00", null, null, false, null, 60, null), new InfoBoxItemModel("Gain/Loss", "+$75.00", null, null, false, null, 60, null)})))), new SectionInstrumentDetail.Overview(CollectionsKt.listOf((Object[]) new InfoBoxItemModel[]{new InfoBoxItemModel("Market Open", "$152.34", null, null, false, null, 60, null), new InfoBoxItemModel("1Y Change", "+25.4%", null, null, false, null, 60, null), new InfoBoxItemModel("Daily Low", "$151.80", null, null, false, null, 60, null), new InfoBoxItemModel("Daily High", "$155.90", null, null, false, null, 60, null)})), new SectionInstrumentDetail.Details(CollectionsKt.listOf((Object[]) new InfoBoxItemModel[]{new InfoBoxItemModel("Market Cap", "$2.5T", null, null, false, null, 60, null), new InfoBoxItemModel("P/E Ratio", "30.5", null, null, false, null, 60, null), new InfoBoxItemModel("Dividend Yield", "0.6%", null, null, false, null, 60, null)})), new SectionInstrumentDetail.About("Apple Inc. designs, manufactures, and markets smartphones, personal computers, tablets, wearables, and accessories worldwide."), new SectionInstrumentDetail.InstrumentContent(null, CollectionsKt.listOf((Object[]) new InstrumentInsightType[]{InstrumentInsightType.Sectors, InstrumentInsightType.Geography}), CollectionsKt.listOf((Object[]) new InstrumentInsight.Sector[]{new InstrumentInsight.Sector(InstrumentCollectionEntity.GroupCriteria.Sector.Technology, 0.8d), new InstrumentInsight.Sector(InstrumentCollectionEntity.GroupCriteria.Sector.Other, 0.2d)}), 1, null), new SectionInstrumentDetail.Kiid("Key Investor Information Document", "https://example.com/kiid.pdf"), new SectionInstrumentDetail.Fees("View fees and charges", new FeesTableBottomSheet.BottomSheetData(null, null, "Fees", null, CollectionsKt.emptyList(), null, null, "", b.m, null))}), false, 4, null);
            BottomSheetEffect.Hide hide = BottomSheetEffect.Hide.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1753732964, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1137019526$lambda$18$lambda$7$lambda$6;
                        lambda__1137019526$lambda$18$lambda$7$lambda$6 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1137019526$lambda$18$lambda$7$lambda$6((TimeFrame) obj);
                        return lambda__1137019526$lambda$18$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1753728516, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit6;
                        unit6 = Unit.INSTANCE;
                        return unit6;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1753729956, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit6;
                        unit6 = Unit.INSTANCE;
                        return unit6;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1753727428, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1137019526$lambda$18$lambda$13$lambda$12;
                        lambda__1137019526$lambda$18$lambda$13$lambda$12 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1137019526$lambda$18$lambda$13$lambda$12((BottomSheetAction) obj);
                        return lambda__1137019526$lambda$18$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function12 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1753726212, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1137019526$lambda$18$lambda$15$lambda$14;
                        lambda__1137019526$lambda$18$lambda$15$lambda$14 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1137019526$lambda$18$lambda$15$lambda$14((InstrumentDetailScreenAction) obj);
                        return lambda__1137019526$lambda$18$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function13 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1753724708, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1137019526$lambda$18$lambda$17$lambda$16;
                        lambda__1137019526$lambda$18$lambda$17$lambda$16 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1137019526$lambda$18$lambda$17$lambda$16((InstrumentInsightType) obj);
                        return lambda__1137019526$lambda$18$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailScreenKt.InstrumentDetailLayout(null, instrumentContentState, hide, function1, function0, function02, function12, function13, (Function1) rememberedValue6, composer, 115043712, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1137019526$lambda$18$lambda$7$lambda$6(TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1137019526$lambda$18$lambda$13$lambda$12(BottomSheetAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1137019526$lambda$18$lambda$15$lambda$14(InstrumentDetailScreenAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1137019526$lambda$18$lambda$17$lambda$16(InstrumentInsightType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__401053506$lambda$33(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C974@55788L429:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-401053506, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt.lambda$-401053506.<anonymous> (InstrumentDetailScreen.kt:974)");
            }
            SmithersContextKt.SmithersContext(null, f572lambda$1796399650, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1796399650$lambda$32(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C977@55933L2,980@56072L2,979@56027L2,981@56106L2,982@56144L2,983@56191L2,975@55818L389:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1796399650, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt.lambda$-1796399650.<anonymous> (InstrumentDetailScreen.kt:975)");
            }
            InstrumentDetailState.Loading loading = InstrumentDetailState.Loading.INSTANCE;
            BottomSheetEffect.Hide hide = BottomSheetEffect.Hide.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 236793472, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1796399650$lambda$32$lambda$21$lambda$20;
                        lambda__1796399650$lambda$32$lambda$21$lambda$20 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1796399650$lambda$32$lambda$21$lambda$20((TimeFrame) obj);
                        return lambda__1796399650$lambda$32$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 236797920, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 236796480, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 236799008, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1796399650$lambda$32$lambda$27$lambda$26;
                        lambda__1796399650$lambda$32$lambda$27$lambda$26 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1796399650$lambda$32$lambda$27$lambda$26((BottomSheetAction) obj);
                        return lambda__1796399650$lambda$32$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function12 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 236800224, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1796399650$lambda$32$lambda$29$lambda$28;
                        lambda__1796399650$lambda$32$lambda$29$lambda$28 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1796399650$lambda$32$lambda$29$lambda$28((InstrumentDetailScreenAction) obj);
                        return lambda__1796399650$lambda$32$lambda$29$lambda$28;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function13 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 236801728, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1796399650$lambda$32$lambda$31$lambda$30;
                        lambda__1796399650$lambda$32$lambda$31$lambda$30 = ComposableSingletons$InstrumentDetailScreenKt.lambda__1796399650$lambda$32$lambda$31$lambda$30((InstrumentInsightType) obj);
                        return lambda__1796399650$lambda$32$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailScreenKt.InstrumentDetailLayout(null, loading, hide, function1, function0, function02, function12, function13, (Function1) rememberedValue6, composer, 115043760, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1796399650$lambda$32$lambda$21$lambda$20(TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1796399650$lambda$32$lambda$27$lambda$26(BottomSheetAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1796399650$lambda$32$lambda$29$lambda$28(InstrumentDetailScreenAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1796399650$lambda$32$lambda$31$lambda$30(InstrumentInsightType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_228442226$lambda$47(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C993@56329L427:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(228442226, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt.lambda$228442226.<anonymous> (InstrumentDetailScreen.kt:993)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1818049938, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1818049938$lambda$46(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C996@56472L2,999@56611L2,998@56566L2,1000@56645L2,1001@56683L2,1002@56730L2,994@56359L387:InstrumentDetailScreen.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1818049938, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt.lambda$1818049938.<anonymous> (InstrumentDetailScreen.kt:994)");
            }
            InstrumentDetailState.Error error = InstrumentDetailState.Error.INSTANCE;
            BottomSheetEffect.Hide hide = BottomSheetEffect.Hide.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -905694988, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1818049938$lambda$46$lambda$35$lambda$34;
                        lambda_1818049938$lambda$46$lambda$35$lambda$34 = ComposableSingletons$InstrumentDetailScreenKt.lambda_1818049938$lambda$46$lambda$35$lambda$34((TimeFrame) obj);
                        return lambda_1818049938$lambda$46$lambda$35$lambda$34;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -905690540, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -905691980, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -905689452, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1818049938$lambda$46$lambda$41$lambda$40;
                        lambda_1818049938$lambda$46$lambda$41$lambda$40 = ComposableSingletons$InstrumentDetailScreenKt.lambda_1818049938$lambda$46$lambda$41$lambda$40((BottomSheetAction) obj);
                        return lambda_1818049938$lambda$46$lambda$41$lambda$40;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function12 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -905688236, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1818049938$lambda$46$lambda$43$lambda$42;
                        lambda_1818049938$lambda$46$lambda$43$lambda$42 = ComposableSingletons$InstrumentDetailScreenKt.lambda_1818049938$lambda$46$lambda$43$lambda$42((InstrumentDetailScreenAction) obj);
                        return lambda_1818049938$lambda$46$lambda$43$lambda$42;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function13 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -905686732, "CC(remember):InstrumentDetailScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1818049938$lambda$46$lambda$45$lambda$44;
                        lambda_1818049938$lambda$46$lambda$45$lambda$44 = ComposableSingletons$InstrumentDetailScreenKt.lambda_1818049938$lambda$46$lambda$45$lambda$44((InstrumentInsightType) obj);
                        return lambda_1818049938$lambda$46$lambda$45$lambda$44;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailScreenKt.InstrumentDetailLayout(null, error, hide, function1, function0, function02, function12, function13, (Function1) rememberedValue6, composer, 115043760, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1818049938$lambda$46$lambda$35$lambda$34(TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1818049938$lambda$46$lambda$41$lambda$40(BottomSheetAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1818049938$lambda$46$lambda$43$lambda$42(InstrumentDetailScreenAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1818049938$lambda$46$lambda$45$lambda$44(InstrumentInsightType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
