package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardImageNonePreviewActionCardActionCardImageNonePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreviewKt {
    public static final ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreviewKt INSTANCE = new ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$195031332 = ComposableLambdaKt.composableLambdaInstance(195031332, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_195031332$lambda$0;
            lambda_195031332$lambda$0 = ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreviewKt.lambda_195031332$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_195031332$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$195031332$designSystem_playStoreRelease() {
        return lambda$195031332;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_195031332$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@679L28:ActionCardImageNonePreviewActionCardActionCardImageNonePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(195031332, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardImageNonePreviewActionCardActionCardImageNonePreviewKt.lambda$195031332.<anonymous> (ActionCardImageNonePreviewActionCardActionCardImageNonePreview.kt:14)");
            }
            ActionCardKt.ActionCardImageNonePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
