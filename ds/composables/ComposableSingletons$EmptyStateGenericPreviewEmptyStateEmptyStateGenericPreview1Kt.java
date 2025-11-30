package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1Kt {
    public static final ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1Kt INSTANCE = new ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$892800410 = ComposableLambdaKt.composableLambdaInstance(892800410, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_892800410$lambda$0;
            lambda_892800410$lambda$0 = ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1Kt.lambda_892800410$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_892800410$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$892800410$designSystem_playStoreRelease() {
        return lambda$892800410;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_892800410$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@670L26:EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(892800410, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1Kt.lambda$892800410.<anonymous> (EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview1.kt:14)");
            }
            EmptyStateKt.EmptyStateGenericPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
