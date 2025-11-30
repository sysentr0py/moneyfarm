package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxPartialPreviewTickersCheckboxPartialPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreviewKt {
    public static final ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreviewKt INSTANCE = new ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1294067790 = ComposableLambdaKt.composableLambdaInstance(1294067790, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1294067790$lambda$0;
            lambda_1294067790$lambda$0 = ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreviewKt.lambda_1294067790$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1294067790$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1294067790$designSystem_playStoreRelease() {
        return lambda$1294067790;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1294067790$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@650L24:CheckboxPartialPreviewTickersCheckboxPartialPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1294067790, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxPartialPreviewTickersCheckboxPartialPreviewKt.lambda$1294067790.<anonymous> (CheckboxPartialPreviewTickersCheckboxPartialPreview.kt:14)");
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
