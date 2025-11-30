package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$571061476 = ComposableLambdaKt.composableLambdaInstance(571061476, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_571061476$lambda$0;
            lambda_571061476$lambda$0 = ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreviewKt.lambda_571061476$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_571061476$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$571061476$designSystem_playStoreRelease() {
        return lambda$571061476;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_571061476$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@694L31:ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(571061476, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreviewKt.lambda$571061476.<anonymous> (ActionCardDuoToneRightPreviewActionCardActionCardDuoToneRightPreview.kt:14)");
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
