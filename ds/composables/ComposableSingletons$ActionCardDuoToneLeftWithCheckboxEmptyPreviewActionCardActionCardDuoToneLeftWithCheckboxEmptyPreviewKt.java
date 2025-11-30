package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreviewKt {
    public static final ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreviewKt INSTANCE = new ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreviewKt();

    /* renamed from: lambda$-1921326876, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f102lambda$1921326876 = ComposableLambdaKt.composableLambdaInstance(-1921326876, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1921326876$lambda$0;
            lambda__1921326876$lambda$0 = ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreviewKt.lambda__1921326876$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1921326876$lambda$0;
        }
    });

    /* renamed from: getLambda$-1921326876$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11418getLambda$1921326876$designSystem_playStoreRelease() {
        return f102lambda$1921326876;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1921326876$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@778L47:ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1921326876, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreviewKt.lambda$-1921326876.<anonymous> (ActionCardDuoToneLeftWithCheckboxEmptyPreviewActionCardActionCardDuoToneLeftWithCheckboxEmptyPreview.kt:15)");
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
