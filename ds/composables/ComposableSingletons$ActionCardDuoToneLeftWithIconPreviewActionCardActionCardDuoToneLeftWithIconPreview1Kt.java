package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1851526378 = ComposableLambdaKt.composableLambdaInstance(1851526378, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1851526378$lambda$0;
            lambda_1851526378$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1Kt.lambda_1851526378$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1851526378$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1851526378$designSystem_playStoreRelease() {
        return lambda$1851526378;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1851526378$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@730L38:ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1851526378, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1Kt.lambda$1851526378.<anonymous> (ActionCardDuoToneLeftWithIconPreviewActionCardActionCardDuoToneLeftWithIconPreview1.kt:14)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithIconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
