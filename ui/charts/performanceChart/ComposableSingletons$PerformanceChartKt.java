package com.moneyfarm.ui.charts.performanceChart;

import android.icu.util.Calendar;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.Formatters;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.TimeFrame;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: PerformanceChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$PerformanceChartKt {
    public static final ComposableSingletons$PerformanceChartKt INSTANCE = new ComposableSingletons$PerformanceChartKt();

    /* renamed from: lambda$-1370014666, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f861lambda$1370014666 = ComposableLambdaKt.composableLambdaInstance(-1370014666, false, new Function2() { // from class: com.moneyfarm.ui.charts.performanceChart.ComposableSingletons$PerformanceChartKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1370014666$lambda$1;
            lambda__1370014666$lambda$1 = ComposableSingletons$PerformanceChartKt.lambda__1370014666$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1370014666$lambda$1;
        }
    });

    /* renamed from: getLambda$-1370014666$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21256getLambda$1370014666$app_playStoreRelease() {
        return f861lambda$1370014666;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1370014666$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C716@26145L6,711@25922L495:PerformanceChart.kt#2a9ma6");
        int i2 = 0;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1370014666, i, -1, "com.moneyfarm.ui.charts.performanceChart.ComposableSingletons$PerformanceChartKt.lambda$-1370014666.<anonymous> (PerformanceChart.kt:685)");
            }
            Formatters.Companion companion = Formatters.INSTANCE;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            TimeZone timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
            companion.init(locale, timeZone);
            Calendar calendar = Calendar.getInstance();
            calendar.set(2025, 0, 1);
            long timeInMillis = calendar.getTimeInMillis();
            calendar.set(2025, 2, 1);
            long timeInMillis2 = (calendar.getTimeInMillis() - timeInMillis) / 49;
            ArrayList arrayList = new ArrayList(50);
            while (i2 < 50) {
                arrayList.add(new ChartEntry(i2, i2 > 30 ? 1.0f : RangesKt.random(new IntRange(100, 200), Random.INSTANCE), new Date((i2 * timeInMillis2) + timeInMillis)));
                i2++;
            }
            PerformanceChartKt.m21260PerformanceChartx_PqTlM(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(400)), false, true, false, Float.valueOf(88.0f), null, arrayList, TimeFrame.Preset.ONE_DAY, Color.INSTANCE.m6138getRed0d7_KjU(), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), new PerformanceLinearChartView.OnPerformanceLinearChartListener() { // from class: com.moneyfarm.ui.charts.performanceChart.ComposableSingletons$PerformanceChartKt$lambda$-1370014666$1$1
            }, composer, 113271222, 0, 40);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
