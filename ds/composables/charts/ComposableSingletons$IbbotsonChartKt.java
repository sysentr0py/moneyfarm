package com.moneyfarm.ds.composables.charts;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: IbbotsonChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$IbbotsonChartKt {
    public static final ComposableSingletons$IbbotsonChartKt INSTANCE = new ComposableSingletons$IbbotsonChartKt();

    /* renamed from: lambda$-1268149065, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f431lambda$1268149065 = ComposableLambdaKt.composableLambdaInstance(-1268149065, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1268149065$lambda$0;
            lambda__1268149065$lambda$0 = ComposableSingletons$IbbotsonChartKt.lambda__1268149065$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1268149065$lambda$0;
        }
    });

    /* renamed from: lambda$-354076594, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f432lambda$354076594 = ComposableLambdaKt.composableLambdaInstance(-354076594, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__354076594$lambda$5;
            lambda__354076594$lambda$5 = ComposableSingletons$IbbotsonChartKt.lambda__354076594$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__354076594$lambda$5;
        }
    });

    /* renamed from: lambda$-684072721, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f433lambda$684072721 = ComposableLambdaKt.composableLambdaInstance(-684072721, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__684072721$lambda$14;
            lambda__684072721$lambda$14 = ComposableSingletons$IbbotsonChartKt.lambda__684072721$lambda$14((Composer) obj, ((Integer) obj2).intValue());
            return lambda__684072721$lambda$14;
        }
    });

    /* renamed from: getLambda$-1268149065$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12251getLambda$1268149065$designSystem_playStoreRelease() {
        return f431lambda$1268149065;
    }

    /* renamed from: getLambda$-354076594$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12252getLambda$354076594$designSystem_playStoreRelease() {
        return f432lambda$354076594;
    }

    /* renamed from: getLambda$-684072721$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12253getLambda$684072721$designSystem_playStoreRelease() {
        return f433lambda$684072721;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1268149065$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C525@19517L6,523@19437L115:IbbotsonChart.kt#9vfvqh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1268149065, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt.lambda$-1268149065.<anonymous> (IbbotsonChart.kt:523)");
            }
            IbbotsonChartKt.m12276TooltipValueFNF3uiM(null, "£20,344", MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getPrimary().m12438getMain0d7_KjU(), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__354076594$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C549@20213L65,550@20308L65,535@19688L695:IbbotsonChart.kt#9vfvqh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-354076594, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt.lambda$-354076594.<anonymous> (IbbotsonChart.kt:535)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            TooltipData tooltipData = new TooltipData(0.0f, Double.valueOf(15000.0d), Double.valueOf(10000.0d), LocalDate.of(2025, 6, 15));
            Double valueOf = Double.valueOf(15000.0d);
            Double valueOf2 = Double.valueOf(10000.0d);
            LocalDate of = LocalDate.of(2025, 6, 15);
            ComposerKt.sourceInformationMarkerStart(composer, -965173265, "CC(remember):IbbotsonChart.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String lambda__354076594$lambda$5$lambda$2$lambda$1;
                        lambda__354076594$lambda$5$lambda$2$lambda$1 = ComposableSingletons$IbbotsonChartKt.lambda__354076594$lambda$5$lambda$2$lambda$1(((Double) obj).doubleValue(), (String) obj2);
                        return lambda__354076594$lambda$5$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -965170225, "CC(remember):IbbotsonChart.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String lambda__354076594$lambda$5$lambda$4$lambda$3;
                        lambda__354076594$lambda$5$lambda$4$lambda$3 = ComposableSingletons$IbbotsonChartKt.lambda__354076594$lambda$5$lambda$4$lambda$3((Date) obj);
                        return lambda__354076594$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IbbotsonChartKt.ChartTooltip(companion, tooltipData, valueOf, valueOf2, of, "£", 100.0f, "Year", function2, (Function1) rememberedValue2, composer, 920325510, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__354076594$lambda$5$lambda$2$lambda$1(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return currency + format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__354076594$lambda$5$lambda$4$lambda$3(Date it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String format = new SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(it);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__684072721$lambda$14(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C564@20692L57,565@20786L57,567@20968L65,566@20878L60,559@20500L543:IbbotsonChart.kt#9vfvqh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-684072721, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt.lambda$-684072721.<anonymous> (IbbotsonChart.kt:559)");
            }
            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(311));
            IbbotsonChartData mockedExpectedPerformanceData = IbbotsonChartKt.getMockedExpectedPerformanceData();
            ComposerKt.sourceInformationMarkerStart(composer, -263882072, "CC(remember):IbbotsonChart.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String lambda__684072721$lambda$14$lambda$7$lambda$6;
                        lambda__684072721$lambda$14$lambda$7$lambda$6 = ComposableSingletons$IbbotsonChartKt.lambda__684072721$lambda$14$lambda$7$lambda$6(((Double) obj).doubleValue(), (String) obj2);
                        return lambda__684072721$lambda$14$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -263879064, "CC(remember):IbbotsonChart.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String lambda__684072721$lambda$14$lambda$9$lambda$8;
                        lambda__684072721$lambda$14$lambda$9$lambda$8 = ComposableSingletons$IbbotsonChartKt.lambda__684072721$lambda$14$lambda$9$lambda$8(((Double) obj).doubleValue(), (String) obj2);
                        return lambda__684072721$lambda$14$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function2 function22 = (Function2) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -263873232, "CC(remember):IbbotsonChart.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String lambda__684072721$lambda$14$lambda$11$lambda$10;
                        lambda__684072721$lambda$14$lambda$11$lambda$10 = ComposableSingletons$IbbotsonChartKt.lambda__684072721$lambda$14$lambda$11$lambda$10((Date) obj);
                        return lambda__684072721$lambda$14$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function1 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -263876117, "CC(remember):IbbotsonChart.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$IbbotsonChartKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String lambda__684072721$lambda$14$lambda$13$lambda$12;
                        lambda__684072721$lambda$14$lambda$13$lambda$12 = ComposableSingletons$IbbotsonChartKt.lambda__684072721$lambda$14$lambda$13$lambda$12((Date) obj);
                        return lambda__684072721$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IbbotsonChartKt.IbbotsonChart(m1259height3ABfNKs, mockedExpectedPerformanceData, null, function2, function22, function1, (Function1) rememberedValue4, composer, 1797126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__684072721$lambda$14$lambda$7$lambda$6(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return currency + format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__684072721$lambda$14$lambda$9$lambda$8(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        String format = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return currency + format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__684072721$lambda$14$lambda$13$lambda$12(Date it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String format = new SimpleDateFormat("yyyy", Locale.getDefault()).format(it);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__684072721$lambda$14$lambda$11$lambda$10(Date it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String format = new SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(it);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
