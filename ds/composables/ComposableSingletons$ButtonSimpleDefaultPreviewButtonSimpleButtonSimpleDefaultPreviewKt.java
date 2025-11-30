package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreviewKt {
    public static final ComposableSingletons$ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreviewKt INSTANCE = new ComposableSingletons$ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1371659748 = ComposableLambdaKt.composableLambdaInstance(1371659748, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1371659748$lambda$0;
            lambda_1371659748$lambda$0 = ComposableSingletons$ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreviewKt.lambda_1371659748$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1371659748$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1371659748$designSystem_playStoreRelease() {
        return lambda$1371659748;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1371659748$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@685L28:ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1371659748, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreviewKt.lambda$1371659748.<anonymous> (ButtonSimpleDefaultPreviewButtonSimpleButtonSimpleDefaultPreview.kt:14)");
            }
            ButtonSimpleKt.ButtonSimpleDefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
