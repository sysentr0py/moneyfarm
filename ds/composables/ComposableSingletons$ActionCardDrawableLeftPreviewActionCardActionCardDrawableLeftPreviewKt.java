package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreviewKt {
    public static final ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreviewKt INSTANCE = new ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$725600484 = ComposableLambdaKt.composableLambdaInstance(725600484, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_725600484$lambda$0;
            lambda_725600484$lambda$0 = ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreviewKt.lambda_725600484$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_725600484$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$725600484$designSystem_playStoreRelease() {
        return lambda$725600484;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_725600484$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@694L31:ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(725600484, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreviewKt.lambda$725600484.<anonymous> (ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview.kt:14)");
            }
            ActionCardKt.ActionCardDrawableLeftPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
