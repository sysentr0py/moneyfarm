package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1060655140 = ComposableLambdaKt.composableLambdaInstance(1060655140, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1060655140$lambda$0;
            lambda_1060655140$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreviewKt.lambda_1060655140$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1060655140$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1060655140$designSystem_playStoreRelease() {
        return lambda$1060655140;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1060655140$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@729L38:ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1060655140, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreviewKt.lambda$1060655140.<anonymous> (ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview.kt:14)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithLinkPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
