package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreviewKt();

    /* renamed from: lambda$-1893085724, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f108lambda$1893085724 = ComposableLambdaKt.composableLambdaInstance(-1893085724, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1893085724$lambda$0;
            lambda__1893085724$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreviewKt.lambda__1893085724$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1893085724$lambda$0;
        }
    });

    /* renamed from: getLambda$-1893085724$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11428getLambda$1893085724$designSystem_playStoreRelease() {
        return f108lambda$1893085724;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1893085724$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@724L37:ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1893085724, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreviewKt.lambda$-1893085724.<anonymous> (ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview.kt:14)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithCtaPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
