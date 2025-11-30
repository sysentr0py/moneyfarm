package com.moneyfarm.sections.recurringOrder;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModel;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsScreenState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: RecurringOrderDetailsMain.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringOrderDetailsMainKt {
    public static final ComposableSingletons$RecurringOrderDetailsMainKt INSTANCE = new ComposableSingletons$RecurringOrderDetailsMainKt();

    /* renamed from: lambda$-1773147164, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f805lambda$1773147164 = ComposableLambdaKt.composableLambdaInstance(-1773147164, false, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1773147164$lambda$0;
            lambda__1773147164$lambda$0 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda__1773147164$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1773147164$lambda$0;
        }
    });

    /* renamed from: lambda$-797131596, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f807lambda$797131596 = ComposableLambdaKt.composableLambdaInstance(-797131596, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__797131596$lambda$3;
            lambda__797131596$lambda$3 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda__797131596$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__797131596$lambda$3;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1650198128 = ComposableLambdaKt.composableLambdaInstance(1650198128, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1650198128$lambda$4;
            lambda_1650198128$lambda$4 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda_1650198128$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1650198128$lambda$4;
        }
    });

    /* renamed from: lambda$-562138800, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f806lambda$562138800 = ComposableLambdaKt.composableLambdaInstance(-562138800, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__562138800$lambda$5;
            lambda__562138800$lambda$5 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda__562138800$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__562138800$lambda$5;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$928186112 = ComposableLambdaKt.composableLambdaInstance(928186112, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_928186112$lambda$6;
            lambda_928186112$lambda$6 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda_928186112$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda_928186112$lambda$6;
        }
    });

    /* renamed from: lambda$-830027332, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f808lambda$830027332 = ComposableLambdaKt.composableLambdaInstance(-830027332, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__830027332$lambda$7;
            lambda__830027332$lambda$7 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda__830027332$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda__830027332$lambda$7;
        }
    });

    /* renamed from: lambda$-877003620, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f809lambda$877003620 = ComposableLambdaKt.composableLambdaInstance(-877003620, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__877003620$lambda$8;
            lambda__877003620$lambda$8 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda__877003620$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__877003620$lambda$8;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$349979235 = ComposableLambdaKt.composableLambdaInstance(349979235, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_349979235$lambda$15;
            lambda_349979235$lambda$15 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda_349979235$lambda$15((Composer) obj, ((Integer) obj2).intValue());
            return lambda_349979235$lambda$15;
        }
    });

    /* renamed from: lambda$-1408234209, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f803lambda$1408234209 = ComposableLambdaKt.composableLambdaInstance(-1408234209, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1408234209$lambda$16;
            lambda__1408234209$lambda$16 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda__1408234209$lambda$16((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1408234209$lambda$16;
        }
    });

    /* renamed from: lambda$-1455210497, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f804lambda$1455210497 = ComposableLambdaKt.composableLambdaInstance(-1455210497, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1455210497$lambda$17;
            lambda__1455210497$lambda$17 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda__1455210497$lambda$17((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1455210497$lambda$17;
        }
    });

    /* renamed from: getLambda$-1408234209$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20794getLambda$1408234209$app_playStoreRelease() {
        return f803lambda$1408234209;
    }

    /* renamed from: getLambda$-1455210497$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20795getLambda$1455210497$app_playStoreRelease() {
        return f804lambda$1455210497;
    }

    /* renamed from: getLambda$-1773147164$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m20796getLambda$1773147164$app_playStoreRelease() {
        return f805lambda$1773147164;
    }

    /* renamed from: getLambda$-562138800$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20797getLambda$562138800$app_playStoreRelease() {
        return f806lambda$562138800;
    }

    /* renamed from: getLambda$-797131596$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20798getLambda$797131596$app_playStoreRelease() {
        return f807lambda$797131596;
    }

    /* renamed from: getLambda$-830027332$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20799getLambda$830027332$app_playStoreRelease() {
        return f808lambda$830027332;
    }

    /* renamed from: getLambda$-877003620$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20800getLambda$877003620$app_playStoreRelease() {
        return f809lambda$877003620;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1650198128$app_playStoreRelease() {
        return lambda$1650198128;
    }

    public final Function2<Composer, Integer, Unit> getLambda$349979235$app_playStoreRelease() {
        return lambda$349979235;
    }

    public final Function2<Composer, Integer, Unit> getLambda$928186112$app_playStoreRelease() {
        return lambda$928186112;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1773147164$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C128@5532L26:RecurringOrderDetailsMain.kt#hafpbo");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1773147164, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$-1773147164.<anonymous> (RecurringOrderDetailsMain.kt:128)");
            }
            InstrumentHeaderKt.InstrumentHeaderSkeleton(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__562138800$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C225@8969L108:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-562138800, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$-562138800.<anonymous> (RecurringOrderDetailsMain.kt:225)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1650198128, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1650198128$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C226@8995L76:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1650198128, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$1650198128.<anonymous> (RecurringOrderDetailsMain.kt:226)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f807lambda$797131596, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__797131596$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C227@9058L2,227@9017L44:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-797131596, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$-797131596.<anonymous> (RecurringOrderDetailsMain.kt:227)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1539283306, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringOrderDetailsMainKt.RecurringOrderDetailsMainError((Function0) rememberedValue, null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__877003620$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C236@9199L98:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-877003620, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$-877003620.<anonymous> (RecurringOrderDetailsMain.kt:236)");
            }
            SmithersContextKt.SmithersContext(null, f808lambda$830027332, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__830027332$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C237@9225L66:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-830027332, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$-830027332.<anonymous> (RecurringOrderDetailsMain.kt:237)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$928186112, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_928186112$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C238@9247L34:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(928186112, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$928186112.<anonymous> (RecurringOrderDetailsMain.kt:238)");
            }
            RecurringOrderDetailsMainKt.RecurringOrderDetailsMainLoading(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1455210497$lambda$17(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C247@9419L2203:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1455210497, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$-1455210497.<anonymous> (RecurringOrderDetailsMain.kt:247)");
            }
            SmithersContextKt.SmithersContext(null, f803lambda$1408234209, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1408234209$lambda$16(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C248@9445L2171:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1408234209, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$-1408234209.<anonymous> (RecurringOrderDetailsMain.kt:248)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$349979235, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_349979235$lambda$15(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C289@11510L2,291@11561L2,292@11590L2,249@9467L2139:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(349979235, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt.lambda$349979235.<anonymous> (RecurringOrderDetailsMain.kt:249)");
            }
            RecurringOrderDetailsScreenState.Header header = new RecurringOrderDetailsScreenState.Header(AbstractJsonLexerKt.NULL, R.drawable.ic_placeholder_mf, "Mf damn", Instant.ofEpochMilli(105434L));
            List listOf = CollectionsKt.listOf((Object[]) new TradingBreakdownItemUIModel[]{new TradingBreakdownItemUIModel("Some info", "fj23d", TradingBreakdownItemUIModel.InfoAction.InfoModal.m19523boximpl(TradingBreakdownItemUIModel.InfoAction.InfoModal.m19524constructorimpl(TradingInfoModalUIModel.AccruedInterest.INSTANCE)), false, null, new TradingBreakdownSliceTextStyle(false, TradingBreakdownSliceTextStyle.Color.Positive, 1, null), false, 88, null), new TradingBreakdownItemUIModel("ie0923e", "fj23d", null, false, null, null, false, 124, null), new TradingBreakdownItemUIModel("Total", "fj23d", null, true, new TradingBreakdownSliceTextStyle(true, null, 2, null), null, false, 96, null), new TradingBreakdownItemUIModel("Next order est", "jd10932", TradingBreakdownItemUIModel.InfoAction.InfoModal.m19523boximpl(TradingBreakdownItemUIModel.InfoAction.InfoModal.m19524constructorimpl(TradingInfoModalUIModel.WithholdingTax.INSTANCE)), true, null, null, false, b.p, null)});
            ComposerKt.sourceInformationMarkerStart(composer, 1322661573, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringOrderDetailsScreenState recurringOrderDetailsScreenState = new RecurringOrderDetailsScreenState("id", null, header, listOf, "fooooooooooter", (Function0) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1322663205, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_349979235$lambda$15$lambda$12$lambda$11;
                        lambda_349979235$lambda$15$lambda$12$lambda$11 = ComposableSingletons$RecurringOrderDetailsMainKt.lambda_349979235$lambda$15$lambda$12$lambda$11((String) obj);
                        return lambda_349979235$lambda$15$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1322664133, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsMainKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent(recurringOrderDetailsScreenState, function1, (Function0) rememberedValue3, null, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_349979235$lambda$15$lambda$12$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
