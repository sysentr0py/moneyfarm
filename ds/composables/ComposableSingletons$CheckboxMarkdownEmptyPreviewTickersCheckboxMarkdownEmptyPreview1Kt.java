package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1Kt {
    public static final ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1Kt INSTANCE = new ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$604968356 = ComposableLambdaKt.composableLambdaInstance(604968356, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_604968356$lambda$0;
            lambda_604968356$lambda$0 = ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1Kt.lambda_604968356$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_604968356$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$604968356$designSystem_playStoreRelease() {
        return lambda$604968356;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_604968356$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@681L30:CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(604968356, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1Kt.lambda$604968356.<anonymous> (CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview1.kt:14)");
            }
            TickersKt.CheckboxMarkdownEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
