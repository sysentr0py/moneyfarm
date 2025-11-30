package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxPartialPreviewTickersCheckboxPartialPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreview1Kt {
    public static final ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreview1Kt INSTANCE = new ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$458404260 = ComposableLambdaKt.composableLambdaInstance(458404260, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_458404260$lambda$0;
            lambda_458404260$lambda$0 = ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreview1Kt.lambda_458404260$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_458404260$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$458404260$designSystem_playStoreRelease() {
        return lambda$458404260;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_458404260$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@651L24:CheckboxPartialPreviewTickersCheckboxPartialPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(458404260, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreview1Kt.lambda$458404260.<anonymous> (CheckboxPartialPreviewTickersCheckboxPartialPreview1.kt:14)");
            }
            TickersKt.CheckboxPartialPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
