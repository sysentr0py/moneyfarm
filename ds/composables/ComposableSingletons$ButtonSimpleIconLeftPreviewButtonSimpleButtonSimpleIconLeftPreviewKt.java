package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreviewKt {
    public static final ComposableSingletons$ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreviewKt INSTANCE = new ComposableSingletons$ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$293833508 = ComposableLambdaKt.composableLambdaInstance(293833508, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_293833508$lambda$0;
            lambda_293833508$lambda$0 = ComposableSingletons$ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreviewKt.lambda_293833508$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_293833508$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$293833508$designSystem_playStoreRelease() {
        return lambda$293833508;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_293833508$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@690L29:ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(293833508, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreviewKt.lambda$293833508.<anonymous> (ButtonSimpleIconLeftPreviewButtonSimpleButtonSimpleIconLeftPreview.kt:14)");
            }
            ButtonSimpleKt.ButtonSimpleIconLeftPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
