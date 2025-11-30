package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreviewKt {
    public static final ComposableSingletons$ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreviewKt INSTANCE = new ComposableSingletons$ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1469068740 = ComposableLambdaKt.composableLambdaInstance(1469068740, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1469068740$lambda$0;
            lambda_1469068740$lambda$0 = ComposableSingletons$ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreviewKt.lambda_1469068740$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1469068740$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1469068740$designSystem_playStoreRelease() {
        return lambda$1469068740;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1469068740$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@735L32:ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1469068740, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreviewKt.lambda$1469068740.<anonymous> (ButtonSimpleBarVerticalPreviewButtonSimpleBarPreviewButtonSimpleBarVerticalPreview.kt:14)");
            }
            ButtonSimpleBarKt.ButtonSimpleBarVerticalPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
