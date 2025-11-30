package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreviewKt {
    public static final ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreviewKt INSTANCE = new ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1014974244 = ComposableLambdaKt.composableLambdaInstance(1014974244, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1014974244$lambda$0;
            lambda_1014974244$lambda$0 = ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreviewKt.lambda_1014974244$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1014974244$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1014974244$designSystem_playStoreRelease() {
        return lambda$1014974244;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1014974244$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@659L24:EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1014974244, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreviewKt.lambda$1014974244.<anonymous> (EmptyStateErrorPreviewEmptyStateEmptyStateErrorPreview.kt:14)");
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
