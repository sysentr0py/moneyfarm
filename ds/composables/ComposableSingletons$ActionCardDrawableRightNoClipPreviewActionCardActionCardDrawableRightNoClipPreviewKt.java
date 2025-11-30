package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreviewKt {
    public static final ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreviewKt INSTANCE = new ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$299683364 = ComposableLambdaKt.composableLambdaInstance(299683364, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_299683364$lambda$0;
            lambda_299683364$lambda$0 = ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreviewKt.lambda_299683364$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_299683364$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$299683364$designSystem_playStoreRelease() {
        return lambda$299683364;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_299683364$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@729L38:ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(299683364, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreviewKt.lambda$299683364.<anonymous> (ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview.kt:14)");
            }
            ActionCardKt.ActionCardDrawableRightNoClipPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
