package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1Kt {
    public static final ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1Kt INSTANCE = new ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$644121284 = ComposableLambdaKt.composableLambdaInstance(644121284, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_644121284$lambda$0;
            lambda_644121284$lambda$0 = ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1Kt.lambda_644121284$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_644121284$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$644121284$designSystem_playStoreRelease() {
        return lambda$644121284;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_644121284$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@707L28:ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(644121284, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1Kt.lambda$644121284.<anonymous> (ResultScreenContentPreviewResultScreenContentResultScreenContentPreview1.kt:14)");
            }
            ResultScreenContentKt.ResultScreenContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
