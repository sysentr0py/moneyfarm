package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1Kt();

    /* renamed from: lambda$-397009678, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f107lambda$397009678 = ComposableLambdaKt.composableLambdaInstance(-397009678, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__397009678$lambda$0;
            lambda__397009678$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1Kt.lambda__397009678$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__397009678$lambda$0;
        }
    });

    /* renamed from: getLambda$-397009678$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11427getLambda$397009678$designSystem_playStoreRelease() {
        return f107lambda$397009678;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__397009678$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L37:ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-397009678, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1Kt.lambda$-397009678.<anonymous> (ActionCardDuoToneLeftWithCtaPreviewActionCardActionCardDuoToneLeftWithCtaPreview1.kt:14)");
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
