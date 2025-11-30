package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1Kt {
    public static final ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1Kt INSTANCE = new ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$385810870 = ComposableLambdaKt.composableLambdaInstance(385810870, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_385810870$lambda$0;
            lambda_385810870$lambda$0 = ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1Kt.lambda_385810870$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_385810870$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$385810870$designSystem_playStoreRelease() {
        return lambda$385810870;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_385810870$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@735L39:EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(385810870, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1Kt.lambda$385810870.<anonymous> (EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview1.kt:14)");
            }
            EmptyStateKt.EmptyStateGenericWithLongTextsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
