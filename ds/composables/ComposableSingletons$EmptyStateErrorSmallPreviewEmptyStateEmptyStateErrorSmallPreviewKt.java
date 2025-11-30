package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreviewKt {
    public static final ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreviewKt INSTANCE = new ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1566862372 = ComposableLambdaKt.composableLambdaInstance(1566862372, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1566862372$lambda$0;
            lambda_1566862372$lambda$0 = ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreviewKt.lambda_1566862372$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1566862372$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1566862372$designSystem_playStoreRelease() {
        return lambda$1566862372;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1566862372$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@684L29:EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1566862372, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreviewKt.lambda$1566862372.<anonymous> (EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview.kt:14)");
            }
            EmptyStateKt.EmptyStateErrorSmallPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
