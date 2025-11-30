package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreviewKt {
    public static final ComposableSingletons$TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreviewKt INSTANCE = new ComposableSingletons$TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1096969643 = ComposableLambdaKt.composableLambdaInstance(1096969643, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1096969643$lambda$0;
            lambda_1096969643$lambda$0 = ComposableSingletons$TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreviewKt.lambda_1096969643$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1096969643$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1096969643$app_playStoreRelease() {
        return lambda$1096969643;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1096969643$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@780L38:TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1096969643, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreviewKt.lambda$1096969643.<anonymous> (TOValidationDatePickerDialogPreviewDefaultGroupTOValidationDatePickerDialogPreview.kt:14)");
            }
            TOValidationDatePickerDialogKt.TOValidationDatePickerDialog_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
