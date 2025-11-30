package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1Kt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1Kt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1604329114 = ComposableLambdaKt.composableLambdaInstance(1604329114, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1604329114$lambda$0;
            lambda_1604329114$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1Kt.lambda_1604329114$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1604329114$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1604329114$designSystem_playStoreRelease() {
        return lambda$1604329114;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1604329114$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@747L43:UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1604329114, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1Kt.lambda$1604329114.<anonymous> (UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview1.kt:15)");
            }
            UniconKt.UniconWithRoundBGWithBadgeNegativePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
