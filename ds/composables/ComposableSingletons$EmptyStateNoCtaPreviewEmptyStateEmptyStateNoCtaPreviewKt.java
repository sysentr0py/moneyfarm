package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreviewKt {
    public static final ComposableSingletons$EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreviewKt INSTANCE = new ComposableSingletons$EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1022577124 = ComposableLambdaKt.composableLambdaInstance(1022577124, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1022577124$lambda$0;
            lambda_1022577124$lambda$0 = ComposableSingletons$EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreviewKt.lambda_1022577124$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1022577124$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1022577124$designSystem_playStoreRelease() {
        return lambda$1022577124;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1022577124$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@659L24:EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1022577124, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreviewKt.lambda$1022577124.<anonymous> (EmptyStateNoCtaPreviewEmptyStateEmptyStateNoCtaPreview.kt:14)");
            }
            EmptyStateKt.EmptyStateNoCtaPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
