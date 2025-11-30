package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1Kt {
    public static final ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1Kt INSTANCE = new ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$2120538870 = ComposableLambdaKt.composableLambdaInstance(2120538870, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2120538870$lambda$0;
            lambda_2120538870$lambda$0 = ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1Kt.lambda_2120538870$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2120538870$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2120538870$designSystem_playStoreRelease() {
        return lambda$2120538870;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2120538870$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L37:EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2120538870, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1Kt.lambda$2120538870.<anonymous> (EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview1.kt:14)");
            }
            EmptyStateKt.EmptyStateErrorWithLongTextsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
