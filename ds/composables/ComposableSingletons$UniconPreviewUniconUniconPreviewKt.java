package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconPreviewUniconUniconPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconPreviewUniconUniconPreviewKt {
    public static final ComposableSingletons$UniconPreviewUniconUniconPreviewKt INSTANCE = new ComposableSingletons$UniconPreviewUniconUniconPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1235262564 = ComposableLambdaKt.composableLambdaInstance(1235262564, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconPreviewUniconUniconPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1235262564$lambda$0;
            lambda_1235262564$lambda$0 = ComposableSingletons$UniconPreviewUniconUniconPreviewKt.lambda_1235262564$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1235262564$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1235262564$designSystem_playStoreRelease() {
        return lambda$1235262564;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1235262564$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C13@598L15:UniconPreviewUniconUniconPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1235262564, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconPreviewUniconUniconPreviewKt.lambda$1235262564.<anonymous> (UniconPreviewUniconUniconPreview.kt:13)");
            }
            UniconKt.UniconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
