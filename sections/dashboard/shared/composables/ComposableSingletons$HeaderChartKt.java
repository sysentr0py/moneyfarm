package com.moneyfarm.sections.dashboard.shared.composables;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.pdfview.subsamplincscaleimageview.SubsamplingScaleImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: HeaderChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$HeaderChartKt {
    public static final ComposableSingletons$HeaderChartKt INSTANCE = new ComposableSingletons$HeaderChartKt();

    /* renamed from: lambda$-1274331311, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f507lambda$1274331311 = ComposableLambdaKt.composableLambdaInstance(-1274331311, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.composables.ComposableSingletons$HeaderChartKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1274331311$lambda$6;
            lambda__1274331311$lambda$6 = ComposableSingletons$HeaderChartKt.lambda__1274331311$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1274331311$lambda$6;
        }
    });

    /* renamed from: getLambda$-1274331311$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18582getLambda$1274331311$app_playStoreRelease() {
        return f507lambda$1274331311;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1274331311$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C189@6697L2,190@6725L2,191@6761L2,160@5570L1263:HeaderChart.kt#9fyham");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1274331311, i, -1, "com.moneyfarm.sections.dashboard.shared.composables.ComposableSingletons$HeaderChartKt.lambda$-1274331311.<anonymous> (HeaderChart.kt:160)");
            }
            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(SubsamplingScaleImageView.ORIENTATION_180));
            List listOf = CollectionsKt.listOf((Object[]) new HistorySeries[]{new HistorySeries("2025-10-20", Double.valueOf(100.0d), Double.valueOf(90.0d), null, null), new HistorySeries("2025-10-21", Double.valueOf(110.0d), Double.valueOf(90.0d), null, null), new HistorySeries("2025-10-22", Double.valueOf(115.0d), Double.valueOf(90.0d), null, null)});
            List listOf2 = CollectionsKt.listOf((Object[]) new String[]{"Segment 1", "Segment 2", "Segment 3"});
            ComposerKt.sourceInformationMarkerStart(composer, -566674125, "CC(remember):HeaderChart.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.composables.ComposableSingletons$HeaderChartKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1274331311$lambda$6$lambda$1$lambda$0;
                        lambda__1274331311$lambda$6$lambda$1$lambda$0 = ComposableSingletons$HeaderChartKt.lambda__1274331311$lambda$6$lambda$1$lambda$0((HistorySeries) obj);
                        return lambda__1274331311$lambda$6$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -566673229, "CC(remember):HeaderChart.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.composables.ComposableSingletons$HeaderChartKt$$ExternalSyntheticLambda2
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
            ComposerKt.sourceInformationMarkerStart(composer, -566672077, "CC(remember):HeaderChart.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.composables.ComposableSingletons$HeaderChartKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1274331311$lambda$6$lambda$5$lambda$4;
                        lambda__1274331311$lambda$6$lambda$5$lambda$4 = ComposableSingletons$HeaderChartKt.lambda__1274331311$lambda$6$lambda$5$lambda$4(((Integer) obj).intValue());
                        return lambda__1274331311$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            HeaderChartKt.HeaderChart(listOf, listOf2, 0, function1, function0, (Function1) rememberedValue3, m1259height3ABfNKs, "Min", "Max", composer, 115043760, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1274331311$lambda$6$lambda$1$lambda$0(HistorySeries historySeries) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1274331311$lambda$6$lambda$5$lambda$4(int i) {
        return Unit.INSTANCE;
    }
}
