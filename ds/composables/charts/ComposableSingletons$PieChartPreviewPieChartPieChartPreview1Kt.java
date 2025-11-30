package com.moneyfarm.ds.composables.charts;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PieChartPreviewPieChartPieChartPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PieChartPreviewPieChartPieChartPreview1Kt {
    public static final ComposableSingletons$PieChartPreviewPieChartPieChartPreview1Kt INSTANCE = new ComposableSingletons$PieChartPreviewPieChartPieChartPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$712134101 = ComposableLambdaKt.composableLambdaInstance(712134101, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartPreviewPieChartPieChartPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_712134101$lambda$0;
            lambda_712134101$lambda$0 = ComposableSingletons$PieChartPreviewPieChartPieChartPreview1Kt.lambda_712134101$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_712134101$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$712134101$designSystem_playStoreRelease() {
        return lambda$712134101;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_712134101$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@633L17:PieChartPreviewPieChartPieChartPreview1.kt#9vfvqh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(712134101, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartPreviewPieChartPieChartPreview1Kt.lambda$712134101.<anonymous> (PieChartPreviewPieChartPieChartPreview1.kt:14)");
            }
            PieChartKt.PieChartPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
