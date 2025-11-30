package com.moneyfarm.sections.instrument.trading.tradingRulesInfo;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.model.VolatilityReserveUIModel;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRulesInfoSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TradingRulesInfoSheetContentKt {
    public static final ComposableSingletons$TradingRulesInfoSheetContentKt INSTANCE = new ComposableSingletons$TradingRulesInfoSheetContentKt();

    /* renamed from: lambda$-1680162560, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f689lambda$1680162560 = ComposableLambdaKt.composableLambdaInstance(-1680162560, false, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1680162560$lambda$0;
            lambda__1680162560$lambda$0 = ComposableSingletons$TradingRulesInfoSheetContentKt.lambda__1680162560$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1680162560$lambda$0;
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$661142111 = ComposableLambdaKt.composableLambdaInstance(661142111, false, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_661142111$lambda$1;
            lambda_661142111$lambda$1 = ComposableSingletons$TradingRulesInfoSheetContentKt.lambda_661142111$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_661142111$lambda$1;
        }
    });

    /* renamed from: lambda$-1538733482, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f687lambda$1538733482 = ComposableLambdaKt.composableLambdaInstance(-1538733482, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1538733482$lambda$6;
            lambda__1538733482$lambda$6 = ComposableSingletons$TradingRulesInfoSheetContentKt.lambda__1538733482$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1538733482$lambda$6;
        }
    });

    /* renamed from: lambda$-446217354, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f690lambda$446217354 = ComposableLambdaKt.composableLambdaInstance(-446217354, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__446217354$lambda$7;
            lambda__446217354$lambda$7 = ComposableSingletons$TradingRulesInfoSheetContentKt.lambda__446217354$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda__446217354$lambda$7;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1997217217 = ComposableLambdaKt.composableLambdaInstance(1997217217, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1997217217$lambda$12;
            lambda_1997217217$lambda$12 = ComposableSingletons$TradingRulesInfoSheetContentKt.lambda_1997217217$lambda$12((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1997217217$lambda$12;
        }
    });

    /* renamed from: lambda$-1542977823, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f688lambda$1542977823 = ComposableLambdaKt.composableLambdaInstance(-1542977823, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1542977823$lambda$13;
            lambda__1542977823$lambda$13 = ComposableSingletons$TradingRulesInfoSheetContentKt.lambda__1542977823$lambda$13((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1542977823$lambda$13;
        }
    });

    /* renamed from: getLambda$-1538733482$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19807getLambda$1538733482$app_playStoreRelease() {
        return f687lambda$1538733482;
    }

    /* renamed from: getLambda$-1542977823$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19808getLambda$1542977823$app_playStoreRelease() {
        return f688lambda$1542977823;
    }

    /* renamed from: getLambda$-1680162560$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m19809getLambda$1680162560$app_playStoreRelease() {
        return f689lambda$1680162560;
    }

    /* renamed from: getLambda$-446217354$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19810getLambda$446217354$app_playStoreRelease() {
        return f690lambda$446217354;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1997217217$app_playStoreRelease() {
        return lambda$1997217217;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$661142111$app_playStoreRelease() {
        return lambda$661142111;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1680162560$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C211@8702L30:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1680162560, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt.lambda$-1680162560.<anonymous> (TradingRulesInfoSheetContent.kt:211)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_661142111$lambda$1(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C224@9384L30:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(661142111, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt.lambda$661142111.<anonymous> (TradingRulesInfoSheetContent.kt:224)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__446217354$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C261@10933L290:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-446217354, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt.lambda$-446217354.<anonymous> (TradingRulesInfoSheetContent.kt:261)");
            }
            SmithersContextKt.SmithersContext(null, f687lambda$1538733482, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1542977823$lambda$13(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C276@11365L296:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1542977823, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt.lambda$-1542977823.<anonymous> (TradingRulesInfoSheetContent.kt:276)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1997217217, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1538733482$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C266@11176L3,267@11205L2,262@10959L258:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1538733482, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt.lambda$-1538733482.<anonymous> (TradingRulesInfoSheetContent.kt:262)");
            }
            BigDecimal valueOf = BigDecimal.valueOf(2000);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal valueOf2 = BigDecimal.valueOf(1000);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            BigDecimal valueOf3 = BigDecimal.valueOf(2);
            Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
            BigDecimal valueOf4 = BigDecimal.valueOf(20);
            Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
            VolatilityReserveUIModel volatilityReserveUIModel = new VolatilityReserveUIModel(valueOf3, valueOf4);
            List listOf = CollectionsKt.listOf((Object[]) new TradingRulesUIModel.Detailed.FeeEntry[]{new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m17326getTaxAccruedInterestJxLJQgU(), new BigDecimal(String.valueOf(8.99d)), true, TradingInfoModalUIModel.AccruedInterest.INSTANCE, null), new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m17352getTaxUkStampOfDutyJxLJQgU(), new BigDecimal(String.valueOf(1.05d)), true, TradingInfoModalUIModel.UKStampOfDuty.INSTANCE, null), new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m13997getInstrumentOrderFeesJxLJQgU(), new BigDecimal(String.valueOf(3.95d)), false, null, null)});
            BigDecimal valueOf5 = BigDecimal.valueOf(975);
            Intrinsics.checkNotNullExpressionValue(valueOf5, "valueOf(...)");
            TradingRulesUIModel.Detailed detailed = new TradingRulesUIModel.Detailed(valueOf, valueOf2, volatilityReserveUIModel, listOf, valueOf5, null);
            PlatformEntity platformEntity = PlatformEntity.GB;
            ComposerKt.sourceInformationMarkerStart(composer, -1254119111, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1254118184, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent(detailed, "MSCI Burundi", platformEntity, function0, (Function0) rememberedValue2, null, composer, 28080, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1997217217$lambda$12(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C281@11614L3,282@11643L2,277@11391L264:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1997217217, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt.lambda$1997217217.<anonymous> (TradingRulesInfoSheetContent.kt:277)");
            }
            BigDecimal valueOf = BigDecimal.valueOf(2000);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal valueOf2 = BigDecimal.valueOf(1000);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            List listOf = CollectionsKt.listOf(new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m13167getCertificateBuyPageReviewAdvisoryFeeJxLJQgU(), new BigDecimal(String.valueOf(4.2d)), true, TradingInfoModalUIModel.AdvisoryFee.INSTANCE, null));
            BigDecimal valueOf3 = BigDecimal.valueOf(975);
            Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
            BigDecimal valueOf4 = BigDecimal.valueOf(TypedValues.CycleType.TYPE_EASING);
            Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
            TradingRulesUIModel.Detailed detailed = new TradingRulesUIModel.Detailed(valueOf, valueOf2, null, listOf, valueOf3, valueOf4);
            PlatformEntity platformEntity = PlatformEntity.IT;
            ComposerKt.sourceInformationMarkerStart(composer, -524628316, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -524627389, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ComposableSingletons$TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent(detailed, "Bond bond bond", platformEntity, function0, (Function0) rememberedValue2, null, composer, 28080, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
