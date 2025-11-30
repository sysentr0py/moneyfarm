package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreviewKt {
    public static final ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreviewKt INSTANCE = new ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreviewKt();

    /* renamed from: lambda$-742600220, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f96lambda$742600220 = ComposableLambdaKt.composableLambdaInstance(-742600220, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__742600220$lambda$0;
            lambda__742600220$lambda$0 = ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreviewKt.lambda__742600220$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__742600220$lambda$0;
        }
    });

    /* renamed from: getLambda$-742600220$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11409getLambda$742600220$designSystem_playStoreRelease() {
        return f96lambda$742600220;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__742600220$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@724L37:ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-742600220, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreviewKt.lambda$-742600220.<anonymous> (ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview.kt:14)");
            }
            ActionCardKt.ActionCardDrawableLeftNoClipPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
