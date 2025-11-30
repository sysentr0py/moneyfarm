package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreviewKt();

    /* renamed from: lambda$-318183964, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f110lambda$318183964 = ComposableLambdaKt.composableLambdaInstance(-318183964, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__318183964$lambda$0;
            lambda__318183964$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreviewKt.lambda__318183964$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__318183964$lambda$0;
        }
    });

    /* renamed from: getLambda$-318183964$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11431getLambda$318183964$designSystem_playStoreRelease() {
        return f110lambda$318183964;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__318183964$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@768L45:ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-318183964, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreviewKt.lambda$-318183964.<anonymous> (ActionCardDuoToneLeftWithRadioFilledPreviewActionCardActionCardDuoToneLeftWithRadioFilledPreview.kt:15)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithRadioFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
