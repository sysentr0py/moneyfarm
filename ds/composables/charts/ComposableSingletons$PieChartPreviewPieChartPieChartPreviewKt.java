package com.moneyfarm.ds.composables.charts;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PieChartPreviewPieChartPieChartPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PieChartPreviewPieChartPieChartPreviewKt {
    public static final ComposableSingletons$PieChartPreviewPieChartPieChartPreviewKt INSTANCE = new ComposableSingletons$PieChartPreviewPieChartPieChartPreviewKt();

    /* renamed from: lambda$-389682393, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f436lambda$389682393 = ComposableLambdaKt.composableLambdaInstance(-389682393, false, new Function2() { // from class: com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartPreviewPieChartPieChartPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__389682393$lambda$0;
            lambda__389682393$lambda$0 = ComposableSingletons$PieChartPreviewPieChartPieChartPreviewKt.lambda__389682393$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__389682393$lambda$0;
        }
    });

    /* renamed from: getLambda$-389682393$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12260getLambda$389682393$designSystem_playStoreRelease() {
        return f436lambda$389682393;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__389682393$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@632L17:PieChartPreviewPieChartPieChartPreview.kt#9vfvqh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-389682393, i, -1, "com.moneyfarm.ds.composables.charts.ComposableSingletons$PieChartPreviewPieChartPieChartPreviewKt.lambda$-389682393.<anonymous> (PieChartPreviewPieChartPieChartPreview.kt:14)");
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
