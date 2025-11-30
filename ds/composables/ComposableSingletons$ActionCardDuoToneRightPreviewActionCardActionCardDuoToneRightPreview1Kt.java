package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$958029106 = ComposableLambdaKt.composableLambdaInstance(958029106, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_958029106$lambda$0;
            lambda_958029106$lambda$0 = ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1Kt.lambda_958029106$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_958029106$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$958029106$designSystem_playStoreRelease() {
        return lambda$958029106;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_958029106$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@695L31:ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(958029106, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1Kt.lambda$958029106.<anonymous> (ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview1.kt:14)");
            }
            ActionCardKt.ActionCardDuoToneRightPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
