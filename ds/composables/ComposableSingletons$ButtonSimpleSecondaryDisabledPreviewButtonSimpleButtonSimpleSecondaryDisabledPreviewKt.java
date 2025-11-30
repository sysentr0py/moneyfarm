package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreviewKt {
    public static final ComposableSingletons$ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreviewKt INSTANCE = new ComposableSingletons$ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$988028452 = ComposableLambdaKt.composableLambdaInstance(988028452, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_988028452$lambda$0;
            lambda_988028452$lambda$0 = ComposableSingletons$ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreviewKt.lambda_988028452$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_988028452$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$988028452$designSystem_playStoreRelease() {
        return lambda$988028452;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_988028452$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@735L38:ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(988028452, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreviewKt.lambda$988028452.<anonymous> (ButtonSimpleSecondaryDisabledPreviewButtonSimpleButtonSimpleSecondaryDisabledPreview.kt:14)");
            }
            ButtonSimpleKt.ButtonSimpleSecondaryDisabledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
