package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreviewKt();

    /* renamed from: lambda$-652018204, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f104lambda$652018204 = ComposableLambdaKt.composableLambdaInstance(-652018204, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__652018204$lambda$0;
            lambda__652018204$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreviewKt.lambda__652018204$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__652018204$lambda$0;
        }
    });

    /* renamed from: getLambda$-652018204$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11422getLambda$652018204$designSystem_playStoreRelease() {
        return f104lambda$652018204;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__652018204$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@783L48:ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-652018204, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreviewKt.lambda$-652018204.<anonymous> (ActionCardDuoToneLeftWithCheckboxFilledPreviewActionCardActionCardDuoToneLeftWithCheckboxFilledPreview.kt:15)");
            }
            ActionCardKt.ActionCardDuoToneLeftWithCheckboxFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
