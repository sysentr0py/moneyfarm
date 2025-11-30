package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreviewKt();

    /* renamed from: lambda$-833163292, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f105lambda$833163292 = ComposableLambdaKt.composableLambdaInstance(-833163292, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__833163292$lambda$0;
            lambda__833163292$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreviewKt.lambda__833163292$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__833163292$lambda$0;
        }
    });

    /* renamed from: getLambda$-833163292$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11424getLambda$833163292$designSystem_playStoreRelease() {
        return f105lambda$833163292;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__833163292$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@788L49:ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-833163292, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreviewKt.lambda$-833163292.<anonymous> (ActionCardDuoToneLeftWithCheckboxPartialPreviewActionCardActionCardDuoToneLeftWithCheckboxPartialPreview.kt:15)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithCheckboxPartialPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
