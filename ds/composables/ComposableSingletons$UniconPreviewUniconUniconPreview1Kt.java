package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconPreviewUniconUniconPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconPreviewUniconUniconPreview1Kt {
    public static final ComposableSingletons$UniconPreviewUniconUniconPreview1Kt INSTANCE = new ComposableSingletons$UniconPreviewUniconUniconPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$2093525082 = ComposableLambdaKt.composableLambdaInstance(2093525082, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconPreviewUniconUniconPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2093525082$lambda$0;
            lambda_2093525082$lambda$0 = ComposableSingletons$UniconPreviewUniconUniconPreview1Kt.lambda_2093525082$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2093525082$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2093525082$designSystem_playStoreRelease() {
        return lambda$2093525082;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2093525082$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C13@599L15:UniconPreviewUniconUniconPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2093525082, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconPreviewUniconUniconPreview1Kt.lambda$2093525082.<anonymous> (UniconPreviewUniconUniconPreview1.kt:13)");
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
