package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1Kt();

    /* renamed from: lambda$-1389179290, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f109lambda$1389179290 = ComposableLambdaKt.composableLambdaInstance(-1389179290, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1389179290$lambda$0;
            lambda__1389179290$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1Kt.lambda__1389179290$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1389179290$lambda$0;
        }
    });

    /* renamed from: getLambda$-1389179290$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11430getLambda$1389179290$designSystem_playStoreRelease() {
        return f109lambda$1389179290;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1389179290$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@730L38:ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1389179290, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1Kt.lambda$-1389179290.<anonymous> (ActionCardDuoToneLeftWithLinkPreviewActionCardActionCardDuoToneLeftWithLinkPreview1.kt:14)");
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
