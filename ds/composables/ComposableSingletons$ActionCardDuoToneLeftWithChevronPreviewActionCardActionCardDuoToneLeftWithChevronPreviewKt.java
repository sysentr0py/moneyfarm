package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreviewKt();

    /* renamed from: lambda$-1347338268, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f106lambda$1347338268 = ComposableLambdaKt.composableLambdaInstance(-1347338268, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1347338268$lambda$0;
            lambda__1347338268$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreviewKt.lambda__1347338268$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1347338268$lambda$0;
        }
    });

    /* renamed from: getLambda$-1347338268$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11425getLambda$1347338268$designSystem_playStoreRelease() {
        return f106lambda$1347338268;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1347338268$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@744L41:ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1347338268, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreviewKt.lambda$-1347338268.<anonymous> (ActionCardDuoToneLeftWithChevronPreviewActionCardActionCardDuoToneLeftWithChevronPreview.kt:14)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithChevronPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
