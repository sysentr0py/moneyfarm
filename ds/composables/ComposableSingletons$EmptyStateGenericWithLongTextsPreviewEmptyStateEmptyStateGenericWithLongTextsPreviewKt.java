package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreviewKt {
    public static final ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreviewKt INSTANCE = new ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1312410148 = ComposableLambdaKt.composableLambdaInstance(1312410148, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1312410148$lambda$0;
            lambda_1312410148$lambda$0 = ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreviewKt.lambda_1312410148$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1312410148$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1312410148$designSystem_playStoreRelease() {
        return lambda$1312410148;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1312410148$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@734L39:EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1312410148, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreviewKt.lambda$1312410148.<anonymous> (EmptyStateGenericWithLongTextsPreviewEmptyStateEmptyStateGenericWithLongTextsPreview.kt:14)");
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
