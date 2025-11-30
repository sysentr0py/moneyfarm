package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxEmptyPreviewTickersCheckboxEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreviewKt {
    public static final ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreviewKt INSTANCE = new ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1458188110 = ComposableLambdaKt.composableLambdaInstance(1458188110, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1458188110$lambda$0;
            lambda_1458188110$lambda$0 = ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreviewKt.lambda_1458188110$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1458188110$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1458188110$designSystem_playStoreRelease() {
        return lambda$1458188110;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1458188110$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@640L22:CheckboxEmptyPreviewTickersCheckboxEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1458188110, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreviewKt.lambda$1458188110.<anonymous> (CheckboxEmptyPreviewTickersCheckboxEmptyPreview.kt:14)");
            }
            TickersKt.CheckboxEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
