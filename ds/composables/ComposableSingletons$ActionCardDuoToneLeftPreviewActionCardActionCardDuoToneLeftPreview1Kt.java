package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1Kt();

    /* renamed from: lambda$-604550554, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f100lambda$604550554 = ComposableLambdaKt.composableLambdaInstance(-604550554, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__604550554$lambda$0;
            lambda__604550554$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1Kt.lambda__604550554$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__604550554$lambda$0;
        }
    });

    /* renamed from: getLambda$-604550554$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11414getLambda$604550554$designSystem_playStoreRelease() {
        return f100lambda$604550554;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__604550554$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@690L30:ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-604550554, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1Kt.lambda$-604550554.<anonymous> (ActionCardDuoToneLeftPreviewActionCardActionCardDuoToneLeftPreview1.kt:14)");
            }
            ActionCardKt.ActionCardDuoToneLeftPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
