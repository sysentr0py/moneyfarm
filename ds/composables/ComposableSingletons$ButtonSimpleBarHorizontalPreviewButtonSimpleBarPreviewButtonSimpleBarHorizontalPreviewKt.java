package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreviewKt {
    public static final ComposableSingletons$ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreviewKt INSTANCE = new ComposableSingletons$ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1153146820 = ComposableLambdaKt.composableLambdaInstance(1153146820, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1153146820$lambda$0;
            lambda_1153146820$lambda$0 = ComposableSingletons$ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreviewKt.lambda_1153146820$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1153146820$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1153146820$designSystem_playStoreRelease() {
        return lambda$1153146820;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1153146820$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@745L34:ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1153146820, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreviewKt.lambda$1153146820.<anonymous> (ButtonSimpleBarHorizontalPreviewButtonSimpleBarPreviewButtonSimpleBarHorizontalPreview.kt:14)");
            }
            ButtonSimpleBarKt.ButtonSimpleBarHorizontalPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
