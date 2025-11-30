package com.moneyfarm.ds.composables.charts;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: PieChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PieChartKt {
    public static final ComposableSingletons$PieChartKt INSTANCE = new ComposableSingletons$PieChartKt();

    /* renamed from: lambda$-184375761, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f434lambda$184375761 = ComposableLambdaKt.composableLambdaInstance(-184375761, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__184375761$lambda$0;
            lambda__184375761$lambda$0 = ComposableSingletons$PieChartKt.lambda__184375761$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__184375761$lambda$0;
        }
    });

    /* renamed from: lambda$-2074049813, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f435lambda$2074049813 = ComposableLambdaKt.composableLambdaInstance(-2074049813, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2074049813$lambda$1;
            lambda__2074049813$lambda$1 = ComposableSingletons$PieChartKt.lambda__2074049813$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2074049813$lambda$1;
        }
    });

    /* renamed from: getLambda$-184375761$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12254getLambda$184375761$designSystem_playStoreRelease() {
        return f434lambda$184375761;
    }

    /* renamed from: getLambda$-2074049813$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12255getLambda$2074049813$designSystem_playStoreRelease() {
        return f435lambda$2074049813;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2074049813$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2240L982:PieChart.kt#9vfvqh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2074049813, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt.lambda$-2074049813.<anonymous> (PieChart.kt:63)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f434lambda$184375761, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__184375761$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@2262L950:PieChart.kt#9vfvqh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-184375761, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt.lambda$-184375761.<anonymous> (PieChart.kt:64)");
            }
            PieChartKt.m12291PieChartuFdPcIQ(CollectionsKt.listOf((Object[]) new PieChartData[]{new PieChartData("Bonds", "", "34%", 34.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt$lambda$-184375761$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer2, Integer num) {
                    return Color.m6094boximpl(m12256invokeWaAFU9c(composer2, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12256invokeWaAFU9c(Composer composer2, int i2) {
                    composer2.startReplaceGroup(-2076378339);
                    ComposerKt.sourceInformation(composer2, "C72@2596L6:PieChart.kt#9vfvqh");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2076378339, i2, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt.lambda$-184375761.<anonymous>.<anonymous> (PieChart.kt:72)");
                    }
                    long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getAllocation().getBond().m12414getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceGroup();
                    return m12414getMain0d7_KjU;
                }
            }), new PieChartData("Equity", "", "59%", 59.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt$lambda$-184375761$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer2, Integer num) {
                    return Color.m6094boximpl(m12257invokeWaAFU9c(composer2, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12257invokeWaAFU9c(Composer composer2, int i2) {
                    composer2.startReplaceGroup(2084006268);
                    ComposerKt.sourceInformation(composer2, "C78@2869L6:PieChart.kt#9vfvqh");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2084006268, i2, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt.lambda$-184375761.<anonymous>.<anonymous> (PieChart.kt:78)");
                    }
                    long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getAllocation().getEquity().m12422getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceGroup();
                    return m12422getMain0d7_KjU;
                }
            }), new PieChartData("Cash and other", "", "7%", 7.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt$lambda$-184375761$1$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Color invoke(Composer composer2, Integer num) {
                    return Color.m6094boximpl(m12258invokeWaAFU9c(composer2, num.intValue()));
                }

                /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                public final long m12258invokeWaAFU9c(Composer composer2, int i2) {
                    composer2.startReplaceGroup(1949423579);
                    ComposerKt.sourceInformation(composer2, "C84@3150L6:PieChart.kt#9vfvqh");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1949423579, i2, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartKt.lambda$-184375761.<anonymous>.<anonymous> (PieChart.kt:84)");
                    }
                    long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getAllocation().getOther().m12430getMain0d7_KjU();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceGroup();
                    return m12430getMain0d7_KjU;
                }
            })}), 0.0f, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
