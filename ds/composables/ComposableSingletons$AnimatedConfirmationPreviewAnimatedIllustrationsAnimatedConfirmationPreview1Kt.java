package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1Kt {
    public static final ComposableSingletons$AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1Kt INSTANCE = new ComposableSingletons$AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$356723780 = ComposableLambdaKt.composableLambdaInstance(356723780, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_356723780$lambda$0;
            lambda_356723780$lambda$0 = ComposableSingletons$AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1Kt.lambda_356723780$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_356723780$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$356723780$designSystem_playStoreRelease() {
        return lambda$356723780;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_356723780$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@718L29:AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(356723780, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1Kt.lambda$356723780.<anonymous> (AnimatedConfirmationPreviewAnimatedIllustrationsAnimatedConfirmationPreview1.kt:14)");
            }
            AnimatedIllustrationsKt.AnimatedConfirmationPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
