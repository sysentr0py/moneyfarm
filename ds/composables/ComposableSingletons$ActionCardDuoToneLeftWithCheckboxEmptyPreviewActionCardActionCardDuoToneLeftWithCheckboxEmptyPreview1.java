package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1Kt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1Kt();

    /* renamed from: lambda$-1947575438, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f101lambda$1947575438 = ComposableLambdaKt.composableLambdaInstance(-1947575438, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1947575438$lambda$0;
            lambda__1947575438$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1Kt.lambda__1947575438$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1947575438$lambda$0;
        }
    });

    /* renamed from: getLambda$-1947575438$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11416getLambda$1947575438$designSystem_playStoreRelease() {
        return f101lambda$1947575438;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1947575438$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@779L47:ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1947575438, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1Kt.lambda$-1947575438.<anonymous> (ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview1.kt:15)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithCheckboxEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
