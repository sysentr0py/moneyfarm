package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1Kt {
    public static final ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1Kt();

    /* renamed from: lambda$-307303630, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f95lambda$307303630 = ComposableLambdaKt.composableLambdaInstance(-307303630, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__307303630$lambda$0;
            lambda__307303630$lambda$0 = ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1Kt.lambda__307303630$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__307303630$lambda$0;
        }
    });

    /* renamed from: getLambda$-307303630$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11408getLambda$307303630$designSystem_playStoreRelease() {
        return f95lambda$307303630;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__307303630$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L37:ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-307303630, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1Kt.lambda$-307303630.<anonymous> (ActionCardDrawableLeftNoClipPreviewActionCardActionCardDrawableLeftNoClipPreview1.kt:14)");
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
