package com.moneyfarm.ds.composables.charts;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.HorizontalBarData;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: HorizontalBarChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$HorizontalBarChartKt {
    public static final ComposableSingletons$HorizontalBarChartKt INSTANCE = new ComposableSingletons$HorizontalBarChartKt();
    private static Function2<Composer, Integer, Unit> lambda$2110934333 = ComposableLambdaKt.composableLambdaInstance(2110934333, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$HorizontalBarChartKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2110934333$lambda$0;
            lambda_2110934333$lambda$0 = ComposableSingletons$HorizontalBarChartKt.lambda_2110934333$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2110934333$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$803829965 = ComposableLambdaKt.composableLambdaInstance(803829965, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$HorizontalBarChartKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_803829965$lambda$1;
            lambda_803829965$lambda$1 = ComposableSingletons$HorizontalBarChartKt.lambda_803829965$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_803829965$lambda$1;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2110934333$designSystem_playStoreRelease() {
        return lambda$2110934333;
    }

    public final Function2<Composer, Integer, Unit> getLambda$803829965$designSystem_playStoreRelease() {
        return lambda$803829965;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2110934333$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:HorizontalBarChart.kt#9vfvqh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2110934333, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$HorizontalBarChartKt.lambda$2110934333.<anonymous> (HorizontalBarChart.kt:28)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_803829965$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1868L6,41@1952L6,42@2038L6,43@2125L6,38@1764L413:HorizontalBarChart.kt#9vfvqh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803829965, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$HorizontalBarChartKt.lambda$803829965.<anonymous> (HorizontalBarChart.kt:38)");
            }
            HorizontalBarChartKt.m12265HorizontalBarChart3IgeMak(null, 0L, CollectionsKt.listOf((Object[]) new HorizontalBarData[]{new HorizontalBarData(0.01f, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getStacked().m12463getFifth0d7_KjU(), null), new HorizontalBarData(0.2f, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getStacked().m12466getPrimary0d7_KjU(), null), new HorizontalBarData(0.1f, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getStacked().m12462getEleventh0d7_KjU(), null), new HorizontalBarData(0.2f, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getChart().getStacked().m12461getEighth0d7_KjU(), null)}), composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
