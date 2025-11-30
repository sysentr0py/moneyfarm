package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreviewKt {
    public static final ComposableSingletons$ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreviewKt INSTANCE = new ComposableSingletons$ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1591778596 = ComposableLambdaKt.composableLambdaInstance(1591778596, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1591778596$lambda$0;
            lambda_1591778596$lambda$0 = ComposableSingletons$ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreviewKt.lambda_1591778596$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1591778596$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1591778596$designSystem_playStoreRelease() {
        return lambda$1591778596;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1591778596$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@685L28:ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1591778596, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreviewKt.lambda$1591778596.<anonymous> (ButtonSimpleLoadingPreviewButtonSimpleButtonSimpleLoadingPreview.kt:14)");
            }
            ButtonSimpleKt.ButtonSimpleLoadingPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
