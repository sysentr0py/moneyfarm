package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1Kt {
    public static final ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1Kt INSTANCE = new ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$370696918 = ComposableLambdaKt.composableLambdaInstance(370696918, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_370696918$lambda$0;
            lambda_370696918$lambda$0 = ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1Kt.lambda_370696918$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_370696918$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$370696918$designSystem_playStoreRelease() {
        return lambda$370696918;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_370696918$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@660L24:EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(370696918, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1Kt.lambda$370696918.<anonymous> (EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview1.kt:14)");
            }
            EmptyStateKt.EmptyStateErrorPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
